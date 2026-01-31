/*     */ package resource;
/*     */ import javax.microedition.rms.RecordStore;
/*     */ import javax.microedition.rms.RecordStoreException;
/*     */ import javax.microedition.rms.RecordStoreNotOpenException;
/*     */ 
/*     */ public class RMS {
/*   7 */   public static int[][] gSaveData = new int[11][2];
/*   8 */   public static byte[] gConfigData = new byte[3];
/*     */   public static byte lastScoreIndex;
/*  10 */   private static RecordStore rmsSave = null; private static RecordStore rmsConfig = null;
/*  11 */   private static byte[] bytes = new byte[4];
/*     */ 
/*     */   
/*     */   private static int aint;
/*     */ 
/*     */ 
/*     */   
/*     */   private static void init(boolean isConfig) {
/*     */     try {
/*  20 */       if (isConfig) {
/*  21 */         if (rmsConfig == null) {
/*  22 */           rmsConfig = RecordStore.openRecordStore("Config", true);
/*  23 */           if (rmsConfig.getNumRecords() == 0) {
/*  24 */             bytes[0] = 1;
/*  25 */             bytes[1] = 1;
/*  26 */             bytes[2] = 0;
/*  27 */             rmsConfig.addRecord(bytes, 0, 3);
/*     */           }
/*     */         
/*     */         } 
/*  31 */       } else if (rmsSave == null) {
/*  32 */         rmsSave = RecordStore.openRecordStore("Ranking", true);
/*  33 */         if (rmsSave.getNumRecords() == 0) {
/*  34 */           bytes = intToBytes(0);
/*  35 */           for (int i = 0; i < 23; i++) {
/*  36 */             rmsSave.addRecord(bytes, 0, bytes.length);
/*     */           }
/*     */         }
/*     */       
/*     */       }
/*     */     
/*  42 */     } catch (RecordStoreFullException e) {
/*  43 */       e.printStackTrace();
/*  44 */     } catch (RecordStoreNotFoundException e) {
/*  45 */       e.printStackTrace();
/*  46 */     } catch (RecordStoreException e) {
/*  47 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static int getRecord(RecordStore rms, int i) {
/*     */     try {
/*  53 */       bytes = rms.getRecord(i);
/*  54 */       aint = bytesToInt(bytes);
/*  55 */     } catch (RecordStoreNotOpenException e) {
/*  56 */       e.printStackTrace();
/*  57 */     } catch (InvalidRecordIDException e) {
/*  58 */       e.printStackTrace();
/*  59 */     } catch (RecordStoreException e) {
/*  60 */       e.printStackTrace();
/*     */     } 
/*  62 */     return aint;
/*     */   }
/*     */   
/*     */   private static void setRecord(RecordStore rms, int i, int d) {
/*  66 */     bytes = intToBytes(d);
/*     */     try {
/*  68 */       rms.setRecord(i, bytes, 0, bytes.length);
/*  69 */     } catch (RecordStoreNotOpenException e) {
/*  70 */       e.printStackTrace();
/*  71 */     } catch (InvalidRecordIDException e) {
/*  72 */       System.out.println("ID错误：" + i + " 储存的数据：" + d);
/*     */     }
/*  74 */     catch (RecordStoreFullException e) {
/*  75 */       e.printStackTrace();
/*  76 */     } catch (RecordStoreException e) {
/*  77 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void closeRMS() {
/*     */     try {
/*  83 */       if (rmsConfig != null)
/*  84 */         rmsConfig.closeRecordStore(); 
/*  85 */       if (rmsSave != null)
/*  86 */         rmsSave.closeRecordStore(); 
/*  87 */       rmsConfig = null;
/*  88 */       rmsSave = null;
/*  89 */     } catch (RecordStoreNotOpenException e) {
/*  90 */       e.printStackTrace();
/*  91 */     } catch (RecordStoreException e) {
/*  92 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static byte[] intToBytes(int i) {
/*  98 */     byte[] abyte0 = new byte[4];
/*     */     
/* 100 */     abyte0[0] = (byte)(0xFF & i);
/* 101 */     abyte0[1] = (byte)((0xFF00 & i) >> 8);
/* 102 */     abyte0[2] = (byte)((0xFF0000 & i) >> 16);
/* 103 */     abyte0[3] = (byte)((0xFF000000 & i) >> 24);
/*     */     
/* 105 */     return abyte0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int bytesToInt(byte[] bytes) {
/* 111 */     int addr = bytes[0] & 0xFF;
/*     */     
/* 113 */     addr |= bytes[1] << 8 & 0xFF00;
/* 114 */     addr |= bytes[2] << 16 & 0xFF0000;
/* 115 */     addr |= bytes[3] << 24 & 0xFF000000;
/*     */     
/* 117 */     return addr;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void saveScoreData(int[] data) {
/* 123 */     byte offset = 0;
/*     */     
/* 125 */     init(false);
/* 126 */     readScoreData();
/*     */     
/* 128 */     gSaveData[0][0] = data[0];
/* 129 */     gSaveData[0][1] = data[1];
/* 130 */     setRecord(rmsSave, 1, data[0]);
/* 131 */     setRecord(rmsSave, 2, data[1]);
/*     */     
/* 133 */     if (gSaveData[1][1] == 0) {
/* 134 */       setRecord(rmsSave, 3, data[0]);
/* 135 */       setRecord(rmsSave, 4, data[1]);
/* 136 */       setRecord(rmsSave, 23, 1);
/* 137 */       gSaveData[1][0] = data[0];
/* 138 */       gSaveData[1][1] = data[1];
/* 139 */       lastScoreIndex = 1; return;
/*     */     } 
/*     */     byte i;
/* 142 */     for (i = 10; i > 0; i = (byte)(i - 1)) {
/* 143 */       if (data[1] < gSaveData[i][1]) {
/* 144 */         offset = (byte)(i + 1);
/*     */         break;
/*     */       } 
/* 147 */       if (i == 1) {
/* 148 */         offset = 1;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 153 */     if (offset == 11) {
/* 154 */       setRecord(rmsSave, 23, 0);
/* 155 */       lastScoreIndex = 0;
/*     */       return;
/*     */     } 
/* 158 */     for (i = 9; i >= offset; i = (byte)(i - 1)) {
/* 159 */       if (gSaveData[i][1] != 0) {
/* 160 */         setRecord(rmsSave, i * 2 + 3, gSaveData[i][0]);
/* 161 */         setRecord(rmsSave, i * 2 + 4, gSaveData[i][1]);
/* 162 */         gSaveData[i + 1][0] = gSaveData[i][0];
/* 163 */         gSaveData[i + 1][1] = gSaveData[i][1];
/*     */       } 
/*     */     } 
/* 166 */     i = (byte)(i + 1);
/* 167 */     setRecord(rmsSave, i * 2 + 1, data[0]);
/* 168 */     setRecord(rmsSave, i * 2 + 2, data[1]);
/* 169 */     setRecord(rmsSave, 23, i + 1);
/* 170 */     gSaveData[i][0] = data[0];
/* 171 */     gSaveData[i][1] = data[1];
/* 172 */     lastScoreIndex = (byte)(i + 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void readScoreData() {
/* 180 */     init(false);
/* 181 */     if (getRecord(rmsSave, 1) == 0)
/*     */       return; 
/* 183 */     for (byte i = 0; i < 11; i = (byte)(i + 1)) {
/* 184 */       gSaveData[i][0] = getRecord(rmsSave, i * 2 + 1);
/* 185 */       gSaveData[i][1] = getRecord(rmsSave, i * 2 + 2);
/*     */     } 
/*     */     
/* 188 */     lastScoreIndex = (byte)getRecord(rmsSave, 23);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void readConfigData() {
/* 194 */     init(true);
/*     */     try {
/* 196 */       gConfigData = rmsConfig.getRecord(1);
/* 197 */     } catch (RecordStoreNotOpenException e) {
/* 198 */       e.printStackTrace();
/* 199 */     } catch (InvalidRecordIDException e) {
/* 200 */       e.printStackTrace();
/* 201 */     } catch (RecordStoreException e) {
/* 202 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setConfigData(byte[] data) {
/* 209 */     init(true);
/* 210 */     gConfigData = data;
/*     */     try {
/* 212 */       rmsConfig.setRecord(1, data, 0, data.length);
/* 213 */     } catch (RecordStoreNotOpenException e) {
/* 214 */       e.printStackTrace();
/* 215 */     } catch (InvalidRecordIDException e) {
/* 216 */       e.printStackTrace();
/* 217 */     } catch (RecordStoreFullException e) {
/* 218 */       e.printStackTrace();
/* 219 */     } catch (RecordStoreException e) {
/* 220 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\20-KEmulator\games\leitingzhanji-kongzhongbazhu.jar!\resource\RMS.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */