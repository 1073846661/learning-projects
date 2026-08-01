# 题1：打印 1~100，能被 3 整除输出 "Fizz"，能被 5 整除输出 "Buzz"，同时整除输出 "FizzBuzz"，否则输出数字本身。
for x in range(1, 101):
    if x % 3 == 0 and x % 5 == 0:
        print('FizzBuzz')
    elif x % 3 == 0:
        print('Fizz')
    elif x % 5 == 0:
        print('Buzz')
    else:
        print(x)

#题2：给定 nums = [4, 2, 2, 8, 3, 3, 1]，返回去重后升序排列的列表。
nums = [4, 2, 2, 8, 3, 3, 1]
result = sorted(set(nums))
print(result)

#题3：
# 输出成绩最高的学生姓名和分数
# 输出平均分
# 输出不及格（<60）的学生名单
scores = {"张三": 85, "李四": 92, "王五": 78, "赵六": 95, "钱七": 88}

top_student = max(scores, key = scores.get)
print(f'最高分：{top_student} {scores[top_student]}分')

avg_score = sum(scores.values()) / len(scores)
print(f'平均分：{avg_score:.1f}')

failed = [name for name, score in scores.items() if score < 60]
print(f'不及格名单：{failed}')

#题4：
# 计算总价（单价 × 数量）
# 打印「商品名 × 数量 = 小计」的明细
# 如果总价超过 50，打印 "满50包邮！"，否则打印 "还差X元包邮"
cart = [
    {"name": "苹果", "price": 5, "count": 3},
    {"name": "香蕉", "price": 3, "count": 5},
    {"name": "牛奶", "price": 12, "count": 1},
]

total = 0
for item in cart:
    subtotal = item["price"] * item["count"]
    total += subtotal
    print(f"{item['name']} × {item['count']} = {subtotal}")

print(f"总价：{total}")

if total >= 50:
    print("满50包邮")
else:
    print(f"还差{50 - total}元包邮")

#题5：
# 统计每个单词出现次数，输出降序排列的结果。
text = "apple banana apple orange banana apple grape orange banana banana"

word_count = {}
for word in text.split():
    word_count[word] = word_count.get(word, 0) + 1

sotred_words = sorted(word_count.items(), key=lambda x: x[1], reverse=True)
for word, count in sotred_words:
    print(f"{word}:{count}")