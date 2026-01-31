/*     */ package resource;
/*     */ 
/*     */ import game.GameCanvas;
/*     */ import java.io.IOException;
/*     */ import javax.microedition.lcdui.Image;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ResInit
/*     */ {
/*  11 */   public static Image[] menuImage = null, mainFormImage = null, helpImage = null, configNumImage = null;
/*  12 */   public static Image[] configImage = null; public static Image[] playerSelectImage = null;
/*  13 */   public static Image titleImage = null; public static Image rankingImage = null;
/*     */ 
/*     */   
/*  16 */   public static Image[] BackgroundImage = null, playerImage = null, playerBullet = null, enemyBullet = null;
/*  17 */   public static Image[] pauseImage = null, bombIcon = null, lifeIcon = null, characterImage = null, numberImage = null;
/*  18 */   public static Image[] itemImage = null; public static Image[] explodeImage = null; public static Image[] bombImage = null; public static Image[] levelImage = null; public static Image[] otherImage = null;
/*  19 */   public static Image[][] enemyImage = null;
/*  20 */   public static Image[] bulletImage = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void loadPicInit() {
/*  31 */     otherImage = new Image[12];
/*     */     try {
/*  33 */       otherImage[1] = Image.createImage("/Fly/Resource/Fly_MissionBack.png");
/*  34 */       otherImage[2] = Image.createImage("/Fly/Resource/Fly_MissionLoad.png");
/*  35 */       otherImage[2] = createAlphaImage(otherImage[2]);
/*  36 */     } catch (IOException e) {
/*  37 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/*  41 */     numberImage = new Image[3];
/*     */     try {
/*  43 */       for (int i = 0; i < 3; i++) {
/*  44 */         numberImage[i] = Image.createImage("/Fly/Resource/Fly_StrNumber" + (i + 1) + ".png");
/*  45 */         numberImage[i] = createAlphaImage(numberImage[i]);
/*     */       } 
/*  47 */     } catch (IOException e) {
/*  48 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void loadMenuPic(boolean mode) {
/*  57 */     if (mode) {
/*     */       int i;
/*  59 */       for (i = 0; i < 5; i++) {
/*  60 */         menuImage[i] = null;
/*     */       }
/*  62 */       menuImage = null;
/*     */       
/*  64 */       for (i = 0; i < 4; i++) {
/*  65 */         mainFormImage[i] = null;
/*     */       }
/*  67 */       mainFormImage = null;
/*     */       
/*  69 */       titleImage = null;
/*     */       
/*  71 */       for (i = 0; i < 4; i++) {
/*  72 */         configImage[i] = null;
/*     */       }
/*  74 */       configImage = null;
/*     */       
/*  76 */       for (i = 0; i < 4; i++) {
/*  77 */         configNumImage[i] = null;
/*     */       }
/*  79 */       configNumImage = null;
/*     */       
/*  81 */       for (i = 0; i < 3; i++) {
/*  82 */         helpImage[i] = null;
/*     */       }
/*  84 */       helpImage = null;
/*     */       
/*  86 */       for (i = 0; i < 5; i++) {
/*  87 */         playerSelectImage[i] = null;
/*     */       }
/*  89 */       playerSelectImage = null;
/*     */       
/*  91 */       loadRankingPic(true);
/*     */ 
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*  97 */     menuImage = new Image[5];
/*     */     try {
/*  99 */       for (int i = 0; i < 5; i++) {
/* 100 */         menuImage[i] = Image.createImage("/Fly/StartSelect/Fly_StartSelect" + (i + 1) + ".png");
/* 101 */         menuImage[i] = createAlphaImage(menuImage[i]);
/*     */       } 
/* 103 */     } catch (IOException e) {
/* 104 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 108 */     mainFormImage = new Image[4];
/*     */     try {
/* 110 */       for (int i = 0; i < 4; i++) {
/* 111 */         mainFormImage[i] = Image.createImage("/Fly/Resource/Fly_Mission0" + (i + 1) + ".png");
/*     */       }
/* 113 */     } catch (IOException e) {
/* 114 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 119 */       titleImage = Image.createImage("/Fly/Resource/Fly_GameTitle.png");
/* 120 */       titleImage = createAlphaImage(titleImage);
/* 121 */     } catch (IOException e) {
/* 122 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 126 */     configImage = new Image[4];
/*     */     try {
/* 128 */       for (int i = 0; i < 4; i++) {
/* 129 */         configImage[i] = Image.createImage("/Fly/Config/Fly_Config" + (i + 1) + ".png");
/* 130 */         configImage[i] = createAlphaImage(configImage[i]);
/*     */       } 
/* 132 */     } catch (IOException e) {
/* 133 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 137 */     configNumImage = new Image[4];
/*     */     try {
/* 139 */       for (int i = 0; i < 4; i++) {
/* 140 */         configNumImage[i] = Image.createImage("/Fly/Config/Fly_number" + i + ".png");
/*     */       }
/* 142 */     } catch (IOException e) {
/* 143 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 147 */     helpImage = new Image[3];
/*     */     try {
/* 149 */       for (int i = 0; i < 3; i++) {
/* 150 */         helpImage[i] = Image.createImage("/Fly/Help/Fly_Help" + (i + 1) + ".png");
/* 151 */         helpImage[i] = createAlphaImage(helpImage[i]);
/*     */       } 
/* 153 */     } catch (IOException e) {
/* 154 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 158 */     playerSelectImage = new Image[5];
/*     */     try {
/* 160 */       for (int i = 0; i < 5; i++) {
/* 161 */         playerSelectImage[i] = Image.createImage("/Fly/SelectPlayer/Fly_SelectPlayer" + (i + 1) + ".png");
/* 162 */         playerSelectImage[i] = createAlphaImage(playerSelectImage[i]);
/*     */       } 
/* 164 */     } catch (IOException e) {
/* 165 */       e.printStackTrace();
/*     */     } 
/*     */     
/* 168 */     loadRankingPic(false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void loadRankingPic(boolean mode) {
/* 176 */     if (mode) {
/*     */       
/* 178 */       rankingImage = null;
/*     */       int i;
/* 180 */       for (i = 0; i < 3; i++) {
/* 181 */         characterImage[i] = null;
/*     */       }
/* 183 */       characterImage = null;
/*     */       
/* 185 */       for (i = 0; i < 26; i++) {
/* 186 */         levelImage[i] = null;
/*     */       }
/* 188 */       levelImage = null;
/*     */       
/* 190 */       otherImage[7] = null;
/* 191 */       otherImage[8] = null;
/*     */ 
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*     */     try {
/* 198 */       rankingImage = Image.createImage("/Fly/Resource/Fly_Hero.png");
/* 199 */       rankingImage = createAlphaImage(rankingImage);
/* 200 */     } catch (IOException e1) {
/* 201 */       e1.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 205 */     characterImage = new Image[3];
/*     */     try {
/* 207 */       for (int i = 0; i < 3; i++) {
/* 208 */         characterImage[i] = Image.createImage("/Fly/Resource/Fly_SelectName" + (i + 1) + ".png");
/* 209 */         characterImage[i] = createAlphaImage(characterImage[i]);
/*     */       } 
/* 211 */     } catch (IOException e) {
/* 212 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 216 */     levelImage = new Image[26];
/*     */     try {
/* 218 */       for (int i = 0; i < 26; i++) {
/* 219 */         if (i < 9) {
/* 220 */           levelImage[i] = Image.createImage("/Fly/Level/Fly_Level0" + (i + 1) + ".png");
/*     */         } else {
/* 222 */           levelImage[i] = Image.createImage("/Fly/Level/Fly_Level" + (i + 1) + ".png");
/* 223 */         }  levelImage[i] = createAlphaImage(levelImage[i]);
/*     */       } 
/* 225 */     } catch (IOException e) {
/* 226 */       e.printStackTrace();
/*     */     } 
/*     */     
/*     */     try {
/* 230 */       otherImage[7] = Image.createImage("/Fly/Resource/Fly_StrLine2.png");
/* 231 */       otherImage[7] = createAlphaImage(otherImage[7]);
/* 232 */       otherImage[8] = Image.createImage("/Fly/Resource/Fly_StrLine3.png");
/* 233 */       otherImage[8] = createAlphaImage(otherImage[8]);
/* 234 */     } catch (IOException e) {
/* 235 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void loadStagePic(int stage, boolean mode) {
/* 243 */     if (mode) {
/*     */       int i;
/* 245 */       for (i = 0; i < 5; i++) {
/* 246 */         BackgroundImage[i] = null;
/*     */       }
/* 248 */       BackgroundImage = null;
/*     */       
/* 250 */       for (i = 0; i < 51; i++) {
/* 251 */         for (int j = 0; j < 4; j++) {
/* 252 */           enemyImage[i][j] = null;
/*     */         }
/*     */       } 
/* 255 */       enemyImage = null;
/*     */ 
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 261 */     BackgroundImage = new Image[5];
/*     */     
/*     */     try {
/* 264 */       BackgroundImage[stage - 1] = Image.createImage("/Fly/BackScr/Fly_BackScr" + stage + ".png");
/* 265 */     } catch (IOException e) {
/* 266 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 270 */     enemyImage = new Image[51][4];
/*     */     try {
/* 272 */       int len = (GameCanvas.stageEnemy[stage - 1]).length;
/* 273 */       if (stage < 5) {
/* 274 */         for (int i = 0; i < len; i++) {
/* 275 */           int type = GameCanvas.stageEnemy[stage - 1][i] - 1;
/* 276 */           int kinds = type + 1;
/* 277 */           if (type < 6)
/* 278 */             kinds = (type + 1) * 3; 
/* 279 */           for (; type < kinds; type++) {
/* 280 */             for (int j = 0; j < GameCanvas.enemyData[type][1]; j++) {
/*     */               
/* 282 */               if (type < 9) {
/* 283 */                 enemyImage[type][j] = Image.createImage("/Fly/Enemy/Fly_Enemy0" + (type + 1) + (j + 1) + 
/* 284 */                     ".png");
/*     */               } else {
/* 286 */                 enemyImage[type][j] = Image.createImage("/Fly/Enemy/Fly_Enemy" + (type + 1) + (j + 1) + 
/* 287 */                     ".png");
/* 288 */               }  enemyImage[type][j] = createAlphaImage(enemyImage[type][j]);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } else {
/* 293 */         for (int i = 17; i < 46; i++) {
/* 294 */           for (int j = 0; j < GameCanvas.enemyData[i][1]; j++) {
/*     */             
/* 296 */             if (i < 9) {
/* 297 */               enemyImage[i][j] = Image.createImage("/Fly/Enemy/Fly_Enemy0" + (i + 1) + (j + 1) + ".png");
/*     */             } else {
/* 299 */               enemyImage[i][j] = Image.createImage("/Fly/Enemy/Fly_Enemy" + (i + 1) + (j + 1) + ".png");
/* 300 */             }  enemyImage[i][j] = createAlphaImage(enemyImage[i][j]);
/*     */           } 
/*     */         } 
/*     */       } 
/* 304 */       enemyImage[stage - 1 + 46][0] = Image.createImage("/Fly/Boss/Fly_EnemyBoss" + stage + ".png");
/* 305 */       enemyImage[stage - 1 + 46][0] = createAlphaImage(enemyImage[stage - 1 + 46][0]);
/* 306 */     } catch (IOException e) {
/* 307 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void gamePicInit(byte player, boolean mode) {
/* 315 */     if (mode) {
/*     */       int j;
/* 317 */       for (j = 0; j < 3; j++) {
/* 318 */         bombIcon[j] = null;
/*     */       }
/* 320 */       bombIcon = null;
/*     */       
/* 322 */       for (j = 0; j < 3; j++) {
/* 323 */         playerImage[j] = null;
/*     */       }
/* 325 */       playerImage = null;
/*     */       
/* 327 */       for (j = 0; j < 8; j++) {
/* 328 */         bombImage[j] = null;
/*     */       }
/* 330 */       bombImage = null;
/*     */       
/* 332 */       for (j = 0; j < 3; j++) {
/* 333 */         lifeIcon[j] = null;
/*     */       }
/* 335 */       lifeIcon = null;
/*     */       
/* 337 */       for (j = 0; j < 60; j++) {
/* 338 */         bulletImage[j] = null;
/*     */       }
/* 340 */       bulletImage = null;
/*     */       
/* 342 */       for (j = 0; j < 14; j++) {
/* 343 */         itemImage[j] = null;
/*     */       }
/* 345 */       itemImage = null;
/*     */       
/* 347 */       for (j = 0; j < 14; j++) {
/* 348 */         explodeImage[j] = null;
/*     */       }
/* 350 */       explodeImage = null;
/*     */       
/* 352 */       for (j = 0; j < 2; j++) {
/* 353 */         pauseImage[j] = null;
/*     */       }
/* 355 */       pauseImage = null;
/*     */       
/* 357 */       for (j = 0; j < 12; j++) {
/* 358 */         if (j != 1 && j != 2 && j != 7 && j != 8)
/*     */         {
/* 360 */           otherImage[j] = null;
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*     */     try {
/* 369 */       otherImage[0] = Image.createImage("/Fly/Resource/Fly_GameComplete.png");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 375 */       otherImage[3] = Image.createImage("/Fly/Resource/Fly_StrComplete.png");
/* 376 */       otherImage[3] = createAlphaImage(otherImage[3]);
/* 377 */       otherImage[4] = Image.createImage("/Fly/Resource/Fly_StrContinue.png");
/* 378 */       otherImage[4] = createAlphaImage(otherImage[4]);
/* 379 */       otherImage[5] = Image.createImage("/Fly/Resource/Fly_StrGame.png");
/* 380 */       otherImage[5] = createAlphaImage(otherImage[5]);
/* 381 */       otherImage[6] = Image.createImage("/Fly/Resource/Fly_StrGameOver.png");
/* 382 */       otherImage[6] = createAlphaImage(otherImage[6]);
/*     */       
/* 384 */       otherImage[9] = Image.createImage("/Fly/Resource/Fly_StrStage.png");
/* 385 */       otherImage[9] = createAlphaImage(otherImage[9]);
/* 386 */       otherImage[10] = Image.createImage("/Fly/Resource/Fly_LastMission.png");
/* 387 */       otherImage[10] = createAlphaImage(otherImage[10]);
/* 388 */       otherImage[11] = Image.createImage("/Fly/Resource/ContinueTips.png");
/* 389 */       otherImage[11] = createAlphaImage(otherImage[11]);
/* 390 */     } catch (IOException e) {
/* 391 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 395 */     playerImage = new Image[3]; int i;
/* 396 */     for (i = 0; i < 3; i++) {
/* 397 */       playerImage[i] = null;
/*     */     }
/*     */     try {
/* 400 */       playerImage[player] = Image.createImage("/Fly/Player/Fly_Player" + (player + 1) + ".png");
/* 401 */       playerImage[player] = createAlphaImage(playerImage[player]);
/* 402 */     } catch (IOException e) {
/* 403 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 407 */     bombImage = new Image[8];
/*     */     try {
/* 409 */       for (i = 0; i < 3; i++) {
/* 410 */         bombImage[i] = Image.createImage("/Fly/Bomb/Fly_Bomb1" + (i + 1) + ".png");
/* 411 */         bombImage[i] = createAlphaImage(bombImage[i]);
/*     */       } 
/* 413 */       bombImage[3] = Image.createImage("/Fly/Bomb/Fly_Bomb2.png");
/* 414 */       bombImage[3] = createAlphaImage(bombImage[3]);
/* 415 */       for (i = 4; i < 7; i++) {
/* 416 */         bombImage[i] = Image.createImage("/Fly/Bomb/Fly_Bomb3" + (i - 3) + ".png");
/* 417 */         bombImage[i] = createAlphaImage(bombImage[i]);
/*     */       } 
/*     */       
/* 420 */       bombImage[7] = Image.createImage("/Fly/Bomb/Fly_Bomb4.png");
/* 421 */       bombImage[7] = createAlphaImage(bombImage[7]);
/* 422 */     } catch (IOException e) {
/* 423 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 427 */     bombIcon = new Image[3];
/*     */     try {
/* 429 */       for (i = 0; i < 3; i++) {
/* 430 */         bombIcon[i] = Image.createImage("/Fly/Resource/Fly_DisBomb" + (i + 1) + ".png");
/* 431 */         bombIcon[i] = createAlphaImage(bombIcon[i]);
/*     */       } 
/* 433 */     } catch (IOException e) {
/* 434 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 438 */     lifeIcon = new Image[3];
/* 439 */     for (i = 0; i < 3; i++) {
/* 440 */       lifeIcon[i] = null;
/*     */     }
/*     */     try {
/* 443 */       lifeIcon[player] = Image.createImage("/Fly/Resource/Fly_PlayerLife" + (player + 1) + ".png");
/* 444 */       lifeIcon[player] = createAlphaImage(lifeIcon[player]);
/* 445 */     } catch (IOException e) {
/* 446 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 485 */     bulletImage = new Image[60]; try {
/*     */       int j;
/* 487 */       for (i = 0, j = 0; i < 2; i++, j++) {
/* 488 */         bulletImage[j] = Image.createImage("/Fly/Bullet/Fly_PlayerBullet1" + (i + 1) + ".png");
/* 489 */         bulletImage[j] = createAlphaImage(bulletImage[j]);
/*     */       } 
/* 491 */       for (i = 0; i < 3; i++, j++) {
/* 492 */         bulletImage[j] = Image.createImage("/Fly/Bullet/Fly_PlayerBullet2" + (i + 1) + ".png");
/* 493 */         bulletImage[j] = createAlphaImage(bulletImage[j]);
/*     */       } 
/* 495 */       for (i = 0; i < 3; i++, j++) {
/* 496 */         bulletImage[j] = Image.createImage("/Fly/Bullet/Fly_PlayerBullet3" + (i + 1) + ".png");
/* 497 */         bulletImage[j] = createAlphaImage(bulletImage[j]);
/*     */       } 
/* 499 */       bulletImage[j] = Image.createImage("/Fly/Bullet/Fly_TEnemyBullet04.png");
/* 500 */       bulletImage[j] = createAlphaImage(bulletImage[j]);
/* 501 */       j++;
/*     */       
/* 503 */       for (i = 4; i < 20; i++) {
/* 504 */         for (int k = 0; k < GameCanvas.bulletPic[i]; k++, j++) {
/* 505 */           if (i < 9) {
/* 506 */             bulletImage[j] = 
/* 507 */               Image.createImage("/Fly/Bullet/Fly_TEnemyBullet0" + (i + 1) + (k + 1) + ".png");
/*     */           } else {
/* 509 */             bulletImage[j] = Image.createImage("/Fly/Bullet/Fly_TEnemyBullet" + (i + 1) + (k + 1) + ".png");
/* 510 */           }  bulletImage[j] = createAlphaImage(bulletImage[j]);
/*     */         } 
/*     */       } 
/*     */       
/* 514 */       for (i = 0; i < 2; i++, j++) {
/* 515 */         bulletImage[j] = Image.createImage("/Fly/Bullet/Fly_MisBullet" + (i + 1) + ".png");
/* 516 */         bulletImage[j] = createAlphaImage(bulletImage[j]);
/*     */       } 
/* 518 */       bulletImage[59] = Image.createImage("/Fly/Bullet/Fly_TEnemyBullet21.png");
/* 519 */       bulletImage[59] = createAlphaImage(bulletImage[59]);
/*     */     }
/* 521 */     catch (IOException e) {
/* 522 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 526 */     itemImage = new Image[14];
/*     */     try {
/* 528 */       for (i = 0; i < 14; i++) {
/* 529 */         if (i < 9) {
/* 530 */           itemImage[i] = Image.createImage("/Fly/Goods/Fly_Goods0" + (i + 1) + ".png");
/*     */         } else {
/* 532 */           itemImage[i] = Image.createImage("/Fly/Goods/Fly_Goods" + (i + 1) + ".png");
/* 533 */         }  itemImage[i] = createAlphaImage(itemImage[i]);
/*     */       } 
/* 535 */     } catch (IOException e) {
/* 536 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 540 */     explodeImage = new Image[14];
/*     */     try {
/* 542 */       for (i = 0; i < 4; i++) {
/* 543 */         explodeImage[i] = Image.createImage("/Fly/Blast/Fly_Blast1" + (i + 1) + ".png");
/* 544 */         explodeImage[i] = createAlphaImage(explodeImage[i]);
/*     */       } 
/* 546 */       for (i = 4; i < 8; i++) {
/* 547 */         explodeImage[i] = Image.createImage("/Fly/Blast/Fly_Blast2" + (i - 3) + ".png");
/* 548 */         explodeImage[i] = createAlphaImage(explodeImage[i]);
/*     */       } 
/* 550 */       for (i = 8; i < 14; i++) {
/* 551 */         explodeImage[i] = Image.createImage("/Fly/Blast/Fly_Blast" + (i - 5) + ".png");
/* 552 */         explodeImage[i] = createAlphaImage(explodeImage[i]);
/*     */       } 
/* 554 */     } catch (IOException e) {
/* 555 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */     
/* 559 */     pauseImage = new Image[2];
/*     */     try {
/* 561 */       for (i = 0; i < 2; i++) {
/* 562 */         pauseImage[i] = Image.createImage("/Fly/Pause/Fly_Pause" + (i + 2) + ".png");
/* 563 */         pauseImage[i] = createAlphaImage(pauseImage[i]);
/*     */       } 
/* 565 */     } catch (IOException e) {
/* 566 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Image createAlphaImage(Image img) {
/* 574 */     int alphaColor = 16711935;
/* 575 */     int w = img.getWidth();
/* 576 */     int h = img.getHeight();
/* 577 */     int[] imgData = new int[w * h];
/* 578 */     img.getRGB(imgData, 0, w, 0, 0, w, h);
/* 579 */     for (int i = 0; i < imgData.length; i++) {
/* 580 */       if ((imgData[i] & 0xFFFFFF) == alphaColor) {
/* 581 */         imgData[i] = alphaColor;
/*     */       }
/*     */     } 
/* 584 */     return Image.createRGBImage(imgData, w, h, true);
/*     */   }
/*     */ }


/* Location:              D:\20-KEmulator\games\leitingzhanji-kongzhongbazhu.jar!\resource\ResInit.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */