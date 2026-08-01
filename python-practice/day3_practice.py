# 题 1：学生管理系统
# 创建 3 个 Student 对象
# 存入列表，遍历调用 introduce()
# 试试直接 stu.__score 访问 — 看报什么错
class Student:
    def __init__(self, name, age, score):
        self.name = name
        self.age = age
        self.__score = score

    def introduce(self):
        return f"我是{self.name}, {self.age}岁"

    def get_score(self):
        return self.__score

    def set_score(self, score):
        if 0 <= score <= 100:
            self.__score = score
        else:
            print(f"分数{score}不合法（应在0~100），修改被拒绝")

# ========== 1. 创建 3 个 Student 对象 ==========
stu1 = Student("张三", 19, 88)
stu2 = Student("李四", 20, 95)
stu3 = Student("王五", 18, 72)

# ========== 2. 存入列表，遍历调用 introduce() ==========
students = [stu1, stu2, stu3]

print("=" * 40)
print("📋 学生列表：")
print("=" * 40)
for stu in students:
    print(stu.introduce())

# ========== 3. 测试 setter 校验 ==========
print("\n" + "=" * 40)
print("📝 测试修改成绩：")
print("=" * 40)
stu1.set_score(92)              # 合法，修改成功
print(f"张三新成绩: {stu1.get_score()}")

stu2.set_score(150)             # 非法，被拒绝
print(f"李四成绩不变: {stu2.get_score()}")


# ========== 4. 直接访问 __score（会报错） ==========
print("\n" + "=" * 40)
print("🚫 测试直接访问私有属性：")
print("=" * 40)
try:
    print(stu1.__score)         # 报错！
except AttributeError as e:
    print(f"❌ 报错: AttributeError - {e}")
    print(f"✅ 正确访问方式: stu1.get_score() = {stu1.get_score()}")


# 题 2：动物继承链（继承 + super）
# ========== 1. 定义基类 Animal ==========
class Animal:
    def __init__(self, name):
        self.name = name

    def make_sound(self):
        raise NotImplementedError("子类必须实现make_sound()方法")

# ========== 2. 定义子类 Dog 和 Cat ==========
class Dog(Animal):
    def __init__(self, name):
        super().__init__(name)

    def make_sound(self):
        return "汪汪"

class Cat(Animal):
    def __init__(self, name):
        super().__init__(name)

    def make_sound(self):
        return "喵喵"

# ========== 3. 实例化并测试 ==========
dog = Dog("旺财")
cat = Cat("咪咪")

print(f"{dog.name} 的叫声: {dog.make_sound()}")
print(f"{cat.name} 的叫声: {cat.make_sound()}")

# 测试基类的 NotImplementedError（如果子类没重写就会报错）
try:
    base_animal = Animal("无名氏")
    base_animal.make_sound()
except NotImplementedError as e:
    print(f"\n⚠️ 基类直接调用报错: {e}")

# ========== 4. isinstance 验证 ==========
print("\n" + "=" * 30)
print("🔍 isinstance 类型验证：")
print("=" * 30)
print(f"isinstance(dog, Animal) -> {isinstance(dog, Animal)}")  # True (狗是动物)
print(f"isinstance(dog, Dog)    -> {isinstance(dog, Dog)}")     # True (狗是狗)
print(f"isinstance(dog, Cat)    -> {isinstance(dog, Cat)}")     # False (狗不是猫)


# 题 3：鸭子类型 — 和 Java 接口对比 ⭐
# 不写继承，不写接口，只靠"有方法就能用"
class Car:
    def move(self):
        return "汽车在公路上跑"

class Bird:
    def move(self):
        return "小鸟在天上飞"

class Tree:
    def grow(self):
        return "树木在生长"

def start_journey(thing):
    try:
        print(f"开始旅程: {thing.move()}")
    except AttributeError as e:
        print(f"旅程失败: {type(thing).__name__} 没有 move 方法！({e})")

car = Car()
bird = Bird()
tree = Tree()

start_journey(car)
start_journey(bird)
start_journey(tree)


# 题 4：简易银行账户（封装 + 类变量）
class BankAccount:
    bank_name = "Python银行"    # 类变量，所有实例共享
    total_accounts = 0          # 类变量，统计账户数
    
    def __init__(self, owner, balance=0):
        self.owner = owner
        self.__balance = balance
        BankAccount.total_accounts += 1
    
    def deposit(self, amount):    # 存钱
        if amount <= 0:
            raise ValueError("存款金额必须大于 0！")
        self.__balance += amount
        print(f"[{self.owner}] 成功存款 {amount} 元，当前余额: {self.__balance} 元")
    
    def withdraw(self, amount):   # 取钱，余额不足抛异常
        if amount <= 0:
            raise ValueError("取款金额必须大于 0！")
        if amount > self.__balance:
            # 余额不足时抛出 ValueError
            raise ValueError(f"[{self.owner}] 余额不足！当前余额 {self.__balance} 元，尝试取款 {amount} 元")

        self.__balance -= amount
        print(f"[{self.owner}] 成功取款 {amount} 元，当前余额: {self.__balance} 元")
    
    def get_balance(self):
        return self.__balance
    
    @classmethod
    def get_bank_info(cls):       # 类方法
        return f"{cls.bank_name} 共有 {cls.total_accounts} 个账户"

# ========== 1. 测试类变量和类方法 ==========
print("=" * 50)
print("银行初始状态：")
print("=" * 50)
print(BankAccount.get_bank_info())

# 创建账户（触发 __init__ 中的 total_accounts += 1）
acc1 = BankAccount("张三", 1000)
acc2 = BankAccount("李四", 500)
print(f"创建两个账户后 -> {BankAccount.get_bank_info()}")


# ========== 2. 测试存钱和取钱（封装与正常流程） ==========
print("\n" + "=" * 50)
print("正常存取款测试：")
print("=" * 50)
acc1.deposit(500)       # 张三存 500
acc1.withdraw(200)      # 张三取 200
acc2.deposit(100)       # 李四存 100


# ========== 3. 测试异常处理（取钱超额 / 非法金额） ==========
print("\n" + "=" * 50)
print("异常操作测试（捕获 ValueError）：")
print("=" * 50)

# 测试 1：取款超额
try:
    acc2.withdraw(9999)  # 李四只有 600，取 9999 会报错
except ValueError as e:
    print(f"捕获到异常: {e}")

# 测试 2：存款金额为负数
try:
    acc1.deposit(-100)   # 存负数会报错
except ValueError as e:
    print(f"捕获到异常: {e}")

# 验证最终余额
print(f"\n最终状态 -> 张三余额: {acc1.get_balance()}，李四余额: {acc2.get_balance()}")


# 文字版格斗游戏
import random
import time

class Fighter:
    # 类变量：定义招式和受伤描述（所有实例共享）
    ATTACKS_DESC = [
        "⚔️ {attacker} 使出一招【背心钉】，转到对方身后，一掌向 {defender} 的灵台穴拍去！",
        "🦅 {attacker} 使出一招【游空探爪】，飞起身形自半空中变掌为爪锁向 {defender}！",
        "🔥 {attacker} 运气于掌，一瞬间掌心变得血红，一式【掌心雷】推向 {defender}！"
    ]
    
    INJURED_DESC = {
        "high": "结果 {defender} 退了半步，毫发无伤。",
        "mid":  "结果给 {defender} 造成一处重伤！",
        "low":  "结果 {defender} 惨叫一声，倒地不起..."
    }

    def __init__(self, name, hp, attack):
        self.name = name
        self.hp = hp
        self.attack = attack  # 基础攻击力

    def attack_target(self, other):
        """攻击目标，计算伤害并打印战斗日志"""
        # 1. 计算伤害 (基础攻击力 ± 随机浮动，模拟原版 10-20 的伤害)
        damage = self.attack + random.randint(-3, 5)
        damage = max(1, damage)  # 保证最少扣 1 滴血
        
        # 2. 扣除对方血量 (最低为 0)
        other.hp -= damage
        if other.hp < 0:
            other.hp = 0

        # 3. 打印攻击招式日志
        skill = random.choice(self.ATTACKS_DESC)
        print(skill.format(attacker=self.name, defender=other.name))
        print(f"   💥 造成 {damage} 点伤害！")

        # 4. 根据剩余血量打印受伤状态描述
        if other.hp > 60:
            status = self.INJURED_DESC["high"]
        elif 10 <= other.hp <= 60:
            status = self.INJURED_DESC["mid"]
        else:
            status = self.INJURED_DESC["low"]
            
        print(f"   🩸 {status.format(defender=other.name)}")
        print(f"   [状态] {other.name} 剩余血量: {other.hp}\n")


def start_fight(fighter1, fighter2):
    """循环对战直到一方 HP ≤ 0"""
    print("=" * 40)
    print(f"🥊 格斗开始：{fighter1.name} (HP:{fighter1.hp}) VS {fighter2.name} (HP:{fighter2.hp})")
    print("=" * 40)
    
    round_num = 1
    while True:
        print(f"--- 第 {round_num} 回合 ---")
        
        # 玩家 1 攻击 玩家 2
        fighter1.attack_target(fighter2)
        if fighter2.hp <= 0:
            print(f"🏆 游戏结束！{fighter1.name} K.O. {fighter2.name}！")
            break
            
        time.sleep(1)  # 暂停 1 秒，让战斗过程更有节奏感
        
        # 玩家 2 攻击 玩家 1
        fighter2.attack_target(fighter1)
        if fighter1.hp <= 0:
            print(f"🏆 游戏结束！{fighter2.name} K.O. {fighter1.name}！")
            break
            
        round_num += 1
        time.sleep(1)


# ========== 测试运行 ==========
if __name__ == "__main__":
    # 创建角色 (对应原 Java 笔记中的 叶长风 和 赵无极)
    # 参数: name, hp, attack
    f1 = Fighter("叶长风", 100, 12)
    f2 = Fighter("赵无极", 100, 10)
    
    # 开始格斗
    start_fight(f1, f2)