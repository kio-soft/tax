import os
import docx

def read_docx(file_path):
    try:
        doc = docx.Document(file_path)
        full_text = []
        for para in doc.paragraphs:
            full_text.append(para.text)
        return '\n'.join(full_text)
    except Exception as e:
        return f"Error reading file: {str(e)}"

def read_doc(file_path):
    # 对于.doc文件，我们可以使用antiword（如果安装）或其他方法
    # 这里暂时返回一个提示
    return "Please convert .doc to .docx first or install antiword"

def main():
    files = [
        "d:\\tax\\doc\\0_制度规范\\附件1-个人税收居民身份声明文件（样表）.doc",
        "d:\\tax\\doc\\0_制度规范\\附件2-机构税收居民身份声明文件（样表）.doc",
        "d:\\tax\\doc\\0_制度规范\\附件3-控制人税收居民身份声明文件（样表）.doc",
        "d:\\tax\\doc\\0_制度规范\\国家税务总局 财政部 中国人民银行 中国银行业监督管理委员会 中国证券监督管理委员会 中国保险监督管理委员会关于发布《非居民金融账户涉税信息尽职调查管理办法》的公告.doc"
    ]
    
    for file in files:
        print(f"\n=== Reading {file} ===")
        if file.endswith('.docx'):
            content = read_docx(file)
        else:
            content = read_doc(file)
        print(content[:2000])  # 只打印前2000字符，避免输出过多

if __name__ == "__main__":
    main()