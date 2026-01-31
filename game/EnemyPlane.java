/*     */ package game;
/*     */ 
/*     */ public class EnemyPlane
/*     */ {
/*     */   public short type;
/*     */   public byte colors;
/*     */   public short x;
/*     */   public short y;
/*     */   public byte speedX;
/*     */   public byte speedY;
/*     */   public byte offset;
/*     */   public short health;
/*     */   public short aliveTime;
/*     */   public short pauseDelay;
/*     */   public byte picId;
/*     */   public byte item;
/*     */   public short reward;
/*     */   public byte fireDelay;
/*     */   public byte bulletMax;
/*     */   public byte bulletType;
/*     */   public byte explode;
/*     */   
/*     */   public EnemyPlane() {
/*  24 */     this.type = 0;
/*  25 */     this.colors = 0;
/*  26 */     this.x = 0;
/*  27 */     this.y = 0;
/*  28 */     this.speedX = 0;
/*  29 */     this.speedY = 0;
/*  30 */     this.offset = 0;
/*  31 */     this.health = 0;
/*  32 */     this.aliveTime = 0;
/*  33 */     this.pauseDelay = 0;
/*  34 */     this.picId = 0;
/*  35 */     this.item = 0;
/*  36 */     this.reward = 0;
/*  37 */     this.fireDelay = 0;
/*  38 */     this.bulletMax = 0;
/*  39 */     this.bulletType = 0;
/*  40 */     this.explode = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EnemyPlane(short type, byte colors, short x, short y, byte speedX, byte speedY, byte offset, short health, short aliveTime, short pauseDelay, byte picId, byte item, short reward, byte fireDelay, byte bulletMax, byte bulletType, byte explode) {
/*  47 */     this.type = type;
/*  48 */     this.colors = colors;
/*  49 */     this.x = x;
/*  50 */     this.y = y;
/*  51 */     this.speedX = speedX;
/*  52 */     this.speedY = speedY;
/*  53 */     this.offset = offset;
/*  54 */     this.health = health;
/*  55 */     this.aliveTime = aliveTime;
/*  56 */     this.pauseDelay = pauseDelay;
/*  57 */     this.picId = picId;
/*  58 */     this.item = item;
/*  59 */     this.reward = reward;
/*  60 */     this.fireDelay = fireDelay;
/*  61 */     this.bulletMax = bulletMax;
/*  62 */     this.bulletType = bulletType;
/*  63 */     this.explode = explode;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValue(short type, byte colors, short x, short y, byte speedX, byte speedY, byte offset, short health, short aliveTime, short pauseDelay, byte picId, byte item, short reward, byte fireDelay, byte bulletMax, byte bulletType, byte explode) {
/*  71 */     this.type = type;
/*  72 */     this.colors = colors;
/*  73 */     this.x = x;
/*  74 */     this.y = y;
/*  75 */     this.speedX = speedX;
/*  76 */     this.speedY = speedY;
/*  77 */     this.offset = offset;
/*  78 */     this.health = health;
/*  79 */     this.aliveTime = aliveTime;
/*  80 */     this.pauseDelay = pauseDelay;
/*  81 */     this.picId = picId;
/*  82 */     this.item = item;
/*  83 */     this.reward = reward;
/*  84 */     this.fireDelay = fireDelay;
/*  85 */     this.bulletMax = bulletMax;
/*  86 */     this.bulletType = bulletType;
/*  87 */     this.explode = explode;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setValue(short value) {
/*  93 */     this.type = value;
/*  94 */     this.colors = (byte)value;
/*  95 */     this.x = value;
/*  96 */     this.y = value;
/*  97 */     this.speedX = (byte)value;
/*  98 */     this.speedY = (byte)value;
/*  99 */     this.offset = (byte)value;
/* 100 */     this.health = value;
/* 101 */     this.aliveTime = value;
/* 102 */     this.pauseDelay = value;
/* 103 */     this.picId = (byte)value;
/* 104 */     this.item = (byte)value;
/* 105 */     this.reward = value;
/* 106 */     this.fireDelay = (byte)value;
/* 107 */     this.bulletMax = (byte)value;
/* 108 */     this.bulletType = (byte)value;
/* 109 */     this.explode = (byte)value;
/*     */   }
/*     */ }


/* Location:              D:\20-KEmulator\games\leitingzhanji-kongzhongbazhu.jar!\game\EnemyPlane.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */