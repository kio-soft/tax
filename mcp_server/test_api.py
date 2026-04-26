import requests
import os

# 测试文件路径
file_path = r'D:\tax\doc\0_制度规范\附件1-个人税收居民身份声明文件（样表）.doc'

# 确保文件存在
if not os.path.exists(file_path):
    print(f"文件不存在: {file_path}")
    exit(1)

# 发送请求
url = 'http://localhost:5000/extract-doc'
try:
    with open(file_path, 'rb') as f:
        files = {'file': f}
        response = requests.post(url, files=files)
    
    print(f"响应状态码: {response.status_code}")
    print(f"响应内容: {response.json()}")
except Exception as e:
    print(f"测试失败: {str(e)}")