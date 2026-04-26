import requests
import os

class DocReaderSkill:
    def __init__(self):
        self.api_url = "http://localhost:5000/extract-doc"
    
    def extract_doc_content(self, file_path):
        """
        提取Word文档的内容
        
        Args:
            file_path (str): Word文件的路径
            
        Returns:
            str: 提取的文本内容
        """
        try:
            # 检查文件是否存在
            if not os.path.exists(file_path):
                return f"文件不存在: {file_path}"
            
            # 检查文件格式
            if not (file_path.endswith('.doc') or file_path.endswith('.docx')):
                return "仅支持 .doc 和 .docx 格式的文件"
            
            # 发送请求到 MCP Server
            with open(file_path, 'rb') as f:
                files = {'file': f}
                response = requests.post(self.api_url, files=files, timeout=30)
            
            # 解析响应
            if response.status_code == 200:
                result = response.json()
                if 'text' in result:
                    return result['text']
                elif 'error' in result:
                    return f"提取失败: {result['error']}"
                else:
                    return "提取失败: 未知响应格式"
            else:
                return f"提取失败: HTTP {response.status_code}"
        except Exception as e:
            return f"提取失败: {str(e)}"
    
    def handle_request(self, user_input, file_path=None):
        """
        处理用户请求
        
        Args:
            user_input (str): 用户输入
            file_path (str): 文件路径
            
        Returns:
            str: 处理结果
        """
        if not file_path:
            return "请提供Word文件的路径"
        
        return self.extract_doc_content(file_path)

# 测试代码
if __name__ == "__main__":
    skill = DocReaderSkill()
    test_file = "../doc/0_制度规范/国家税务总局 财政部 中国人民银行 中国银行业监督管理委员会 中国证券监督管理委员会 中国保险监督管理委员会关于发布《非居民金融账户涉税信息尽职调查管理办法》的公告.doc"
    result = skill.extract_doc_content(test_file)
    print(result[:500] + "..." if len(result) > 500 else result)