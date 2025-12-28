# 简单游戏演示 - 猜数字游戏

print("=== 猜数字游戏模拟 ===")
print()

class NumberGuessingGame:
    def __init__(self, max_num, max_tries):
        self.max_num = max_num
        self.max_tries = max_tries
        self.secret = 42  # 固定数字用于演示
        self.tries = 0
    
    def check_guess(self, guess):
        self.tries = self.tries + 1
        
        if guess == self.secret:
            return "correct"
        elif guess < self.secret:
            return "too_low"
        else:
            return "too_high"
    
    def play_demo(self, guesses):
        print("我想了一个1到", self.max_num, "之间的数字")
        print("你有", self.max_tries, "次机会猜")
        print()
        
        for guess in guesses:
            if self.tries >= self.max_tries:
                print("机会用完了! 正确答案是", self.secret)
                break
            
            result = self.check_guess(guess)
            print("第", self.tries, "次猜测:", guess)
            
            if result == "correct":
                print("恭喜你猜对了! 用了", self.tries, "次")
                break
            elif result == "too_low":
                print("太小了,再试试")
            else:
                print("太大了,再试试")

# 演示游戏过程
game = NumberGuessingGame(100, 7)
demo_guesses = [50, 30, 40, 45, 42]  # 预设的猜测序列
game.play_demo(demo_guesses)

print()
print("=== 简单RPG角色系统 ===")
print()

class Character:
    def __init__(self, name, hp, attack, defense):
        self.name = name
        self.hp = hp
        self.max_hp = hp
        self.attack = attack
        self.defense = defense
        self.level = 1
    
    def take_damage(self, damage):
        actual_damage = damage - self.defense
        if actual_damage < 0:
            actual_damage = 0
        self.hp = self.hp - actual_damage
        if self.hp < 0:
            self.hp = 0
        return actual_damage
    
    def heal(self, amount):
        self.hp = self.hp + amount
        if self.hp > self.max_hp:
            self.hp = self.max_hp
    
    def is_alive(self):
        return self.hp > 0
    
    def display_status(self):
        print(self.name, "- HP:", str(self.hp) + "/" + str(self.max_hp), 
              "ATK:", self.attack, "DEF:", self.defense)

class Warrior(Character):
    def __init__(self, name):
        Character.__init__(self, name, 120, 25, 10)
        self.rage = 0
    
    def power_attack(self):
        if self.rage >= 50:
            self.rage = self.rage - 50
            return self.attack * 2
        return self.attack
    
    def gain_rage(self):
        self.rage = self.rage + 20
        if self.rage > 100:
            self.rage = 100

class Mage(Character):
    def __init__(self, name):
        Character.__init__(self, name, 80, 35, 5)
        self.mana = 100
    
    def cast_fireball(self):
        if self.mana >= 30:
            self.mana = self.mana - 30
            return self.attack * 2
        return self.attack

# 创建角色
warrior = Warrior("勇士阿瑟")
mage = Mage("法师梅林")

print("角色创建:")
warrior.display_status()
mage.display_status()

print()
print("战斗模拟:")
print()

# 回合1
print("回合 1:")
mage_damage = mage.cast_fireball()
warrior.take_damage(mage_damage)
print("梅林施放火球术! 造成", mage_damage, "点伤害")
warrior.display_status()

warrior.gain_rage()
warrior_damage = warrior.attack
mage.take_damage(warrior_damage)
print("阿瑟普通攻击! 造成", warrior_damage, "点伤害")
mage.display_status()

print()
print("回合 2:")
mage_damage = mage.attack
warrior.take_damage(mage_damage)
print("梅林普通攻击! 造成", mage_damage, "点伤害")
warrior.display_status()

warrior.gain_rage()
warrior.gain_rage()
warrior_damage = warrior.power_attack()
mage.take_damage(warrior_damage)
print("阿瑟使用强力攻击! 造成", warrior_damage, "点伤害")
mage.display_status()

print()
print("=== 简单状态机演示 ===")
print()

class TrafficLight:
    def __init__(self):
        self.state = "red"
        self.timer = 0
    
    def update(self):
        self.timer = self.timer + 1
        
        if self.state == "red" and self.timer >= 5:
            self.state = "green"
            self.timer = 0
        elif self.state == "green" and self.timer >= 5:
            self.state = "yellow"
            self.timer = 0
        elif self.state == "yellow" and self.timer >= 2:
            self.state = "red"
            self.timer = 0
    
    def get_state(self):
        return self.state

light = TrafficLight()
print("红绿灯模拟 (红5秒 -> 绿5秒 -> 黄2秒):")
for i in range(15):
    print("时刻", i, ":", light.get_state())
    light.update()
