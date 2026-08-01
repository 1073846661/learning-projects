# 题 1：灵活计算器（默认参数 + 关键字参数）
# 写函数 calc(a, b, op="+")：
# op="+" → 返回 a + b
# op="*" → 返回 a * b
# 未知 op → 返回 None
def calc(a, b, op="+"):
     if op == "+":
          return a + b
     elif op == "*":
          return a * b
     else:
          return None

print(calc(3, 5))
print(calc(3, 5, "*"))
print(calc(3, 5, op="-"))

# 题 2：不定数量分数求平均（*args）
# 写函数 average(*scores)，接收任意数量分数，去掉一个最高分和一个最低分后求平均（评委打分）。
def average(*scores):
     if len(scores) <= 2:
          return sum(scores) / len(scores) if scores else 0

     sorted_scores = sorted(scores)
     trimmed = sorted_scores[1:-1]
     return sum(trimmed) / len(trimmed)

print(average(85, 92, 78, 95, 88))
print(average(60, 70, 80))

# 题 3：班级课程分析（set 交集并集差集）
math_students = {"张三", "李四", "王五", "赵六"}
eng_students  = {"李四", "王五", "钱七", "孙八"}

both = math_students & eng_students
print(f"两门都选：{both}")

at_least_one = math_students | eng_students
print(f"至少选了一门：{at_least_one}")

only_math = math_students - eng_students
print(f"只选了数学：{only_math}")


# 题 4：敏感词过滤器（字符串方法）
def censor(text, bad_words):
     for word in bad_words:
          text = text.replace(word, "*" * len(word))
     return text

result = censor("你是笨蛋吗你这个傻瓜", ["笨蛋", "傻瓜"])
print(result)
    

 # 题 5：词频统计升级版
def word_freq(filepath, top_n=5):
     try:
          with open(filepath, "r", encoding = "utf-8") as f:
              text = f.read()
     except FileNotFoundError:
          return {}

      #全部转小写/按空白字符分词/去掉长度<=1的词
     words=[w for w in text.lower().split() if len(w) > 1]

      #统计词频
     freq={}
     for word in words:
          freq[word] = freq.get(word, 0) + 1

      #按频率降序排列，取前top_n个
     sorted_freq=sorted(freq.items(), key=lambda x: x[1], reverse=True)[:top_n]

     return dict(sorted_freq)

print(word_freq("E:/Desktop/Python/字符串/字符串.txt"))


