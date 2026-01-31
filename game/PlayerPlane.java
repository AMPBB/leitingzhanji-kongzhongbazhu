/*    */ package game;
/*    */ 
/*    */ 
/*    */ public class PlayerPlane
/*    */ {
/*    */   public byte type;
/*    */   public short x;
/*    */   public short y;
/*    */   public byte speed;
/*    */   public byte life;
/*    */   public byte bomb;
/*    */   public byte picId;
/*    */   public byte power;
/*    */   
/*    */   public PlayerPlane() {
/* 16 */     this.type = 0;
/* 17 */     this.x = 0;
/* 18 */     this.y = 0;
/* 19 */     this.speed = 0;
/* 20 */     this.life = 0;
/* 21 */     this.bomb = 0;
/* 22 */     this.picId = 0;
/* 23 */     this.power = 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public PlayerPlane(byte type, short x, short y, byte speed, byte life, byte bomb, byte picId, byte power) {
/* 28 */     this.type = type;
/* 29 */     this.x = x;
/* 30 */     this.y = y;
/* 31 */     this.speed = speed;
/* 32 */     this.life = life;
/* 33 */     this.bomb = bomb;
/* 34 */     this.picId = picId;
/* 35 */     this.power = power;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setValue(byte type, short x, short y, byte speed, byte life, byte bomb, byte picId, byte power) {
/* 41 */     this.type = type;
/* 42 */     this.x = x;
/* 43 */     this.y = y;
/* 44 */     this.speed = speed;
/* 45 */     this.life = life;
/* 46 */     this.bomb = bomb;
/* 47 */     this.picId = picId;
/* 48 */     this.power = power;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setValue(short value) {
/* 54 */     this.type = (byte)value;
/* 55 */     this.x = value;
/* 56 */     this.y = value;
/* 57 */     this.speed = (byte)value;
/* 58 */     this.life = (byte)value;
/* 59 */     this.bomb = (byte)value;
/* 60 */     this.picId = (byte)value;
/* 61 */     this.power = (byte)value;
/*    */   }
/*    */ }


/* Location:              D:\20-KEmulator\games\leitingzhanji-kongzhongbazhu.jar!\game\PlayerPlane.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */