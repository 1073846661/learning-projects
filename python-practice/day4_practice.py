# 题 1：日志文件分析器
# 写函数 analyze_log(filepath)：

# 读取一个文本文件，每行格式假设为：[2026-07-30 10:23:45] ERROR: xxx
# 统计每种日志级别的数量（INFO、WARNING、ERROR）
# 返回一个 dict
def analyze_log(filepath):
    counts = {}

    try:
        with open(filepath, "r", encoding="utf-8") as f:
            for line in f:
                if "]" not in line:
                    continue

                content_part = line.split("]")[-1].strip()

                if ":" in content_part:
                    level = content_part.split(":")[0].strip()

                    counts[level] = counts.get(level, 0) + 1

    except FileNotFoundError:
        print(f"错误，找不到文件{filepath}")
        return {}

    return counts

if __name__ == "__main__":

    test_content = """[2026-07-30 10:23:45] INFO: 系统启动成功
[2026-07-30 10:23:46] INFO: 加载配置文件
[2026-07-30 10:24:01] WARNING: 内存占用过高
[2026-07-30 10:25:12] ERROR: 数据库连接超时
[2026-07-30 10:25:15] INFO: 尝试重连数据库
[2026-07-30 10:25:18] ERROR: 数据库连接失败
[2026-07-30 10:26:00] WARNING: 磁盘空间不足"""

    with open("log.txt", "w", encoding="utf-8") as f:
        f.write(test_content)

    result = analyze_log("log.txt")
    print("日志统计结果", result)


# 题 2：Todo 管理器（综合实战）⭐
# 用文件持久化一个简单的 Todo 列表。
import os

def add_todo(filepath, task):      # 追加一行到文件
    with open(filepath, "a", encoding="utf-8") as f:
        f.write(task + "\n")
    print(f"已添加任务：{task}")


def list_todos(filepath):          # 读取并返回所有 todo（列表）
    if not os.path.exists(filepath):
        return []

    with open(filepath, "r", encoding="utf-8") as f:
        todos = [line.strip() for line in f if line.strip()]
    return todos

def complete_todo(filepath, num):  # 把第 N 行标记为 ✅ 完成
    todos = list_todos(filepath)

    if not todos:
        print("任务列表为空")
        return

    if num < 1 or num > len(todos):
        print(f"错误：序号{num}超出范围(当前共有{len(todos)}个任务)")
        return

    target_task = todos[num - 1]

    if "[✅]" in target_task:
        print(f"任务 '{target_task}'已经是完成状态")
        return

    todos[num - 1] = f"[✅] {target_task}"

    with open(filepath, "w", encoding="utf-8") as f:
        for task in todos:
            f.write(task + "\n")

    print(f"已完成任务: {todos[num - 1]}")

if __name__ == "__main__":
    FILE_PATH = "my_todos.txt"
    
    # 1. 清空旧文件以便测试
    if os.path.exists(FILE_PATH):
        os.remove(FILE_PATH)

    print("--- 1. 添加任务 ---")
    add_todo(FILE_PATH, "买菜")
    add_todo(FILE_PATH, "洗碗")
    add_todo(FILE_PATH, "跑步")
    add_todo(FILE_PATH, "看书")

    print("\n--- 2. 查看当前列表 ---")
    current_todos = list_todos(FILE_PATH)
    for i, task in enumerate(current_todos, 1):
        print(f"{i}. {task}")

    print("\n--- 3. 完成任务 (例如完成第 2 项和第 4 项) ---")
    complete_todo(FILE_PATH, 2)
    complete_todo(FILE_PATH, 4)

    print("\n--- 4. 最终列表 ---")
    final_todos = list_todos(FILE_PATH)
    for i, task in enumerate(final_todos, 1):
        print(f"{i}. {task}")
        
    print("\n--- 5. 测试异常处理 ---")
    complete_todo(FILE_PATH, 10) # 尝试完成不存在的第 10 项
