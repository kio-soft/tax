from flask import Flask, request, jsonify
from docx import Document
import os
import win32com.client
import pythoncom

app = Flask(__name__)

@app.route('/extract-doc', methods=['POST'])
def extract_doc():
    if 'file' not in request.files:
        return jsonify({'error': 'No file provided'}), 400
    
    file = request.files['file']
    
    if file.filename == '':
        return jsonify({'error': 'No file selected'}), 400
    
    try:
        # 保存上传的文件到临时目录
        uploads_dir = os.path.abspath('uploads')
        os.makedirs(uploads_dir, exist_ok=True)
        file_path = os.path.join(uploads_dir, file.filename)
        file.save(file_path)
        
        # 检查文件格式
        if file.filename.endswith('.docx'):
            # 使用 python-docx 读取 .docx 文件
            doc = Document(file_path)
            text = []
            for para in doc.paragraphs:
                text.append(para.text)
            text = '\n'.join(text)
        elif file.filename.endswith('.doc'):
            # 使用 win32com.client 读取 .doc 文件
            pythoncom.CoInitialize()
            word = win32com.client.Dispatch('Word.Application')
            word.Visible = False
            
            try:
                # 使用绝对路径，并且处理长路径
                file_path_abs = os.path.abspath(file_path)
                # 对于包含空格的路径，使用引号包围
                doc = word.Documents.Open(f'"{file_path_abs}"')
                text = doc.Content.Text
                doc.Close()
            finally:
                word.Quit()
                pythoncom.CoUninitialize()
        else:
            os.remove(file_path)
            return jsonify({'error': 'Only .doc and .docx files are supported'}), 400
        
        # 清理临时文件
        os.remove(file_path)
        
        return jsonify({'text': text})
    except Exception as e:
        return jsonify({'error': str(e)}), 500

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000, debug=True)