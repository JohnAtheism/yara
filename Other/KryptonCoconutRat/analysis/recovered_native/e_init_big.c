
void Java_a_b804821ee8d998c32_a_init
               (undefined8 param_1,undefined8 param_2,undefined8 param_3,int param_4)

{
  byte bVar1;
  char cVar2;
  longlong lVar3;
  bool bVar4;
  undefined1 auStack_a6f [7];
  undefined4 uStack_a68;
  undefined4 uStack_a64;
  undefined4 uStack_a60;
  undefined4 uStack_a5c;
  code *pcStack_a58;
  undefined8 uStack_a50;
  undefined8 uStack_a48;
  code *pcStack_a40;
  undefined8 uStack_a38;
  undefined8 uStack_a30;
  code *pcStack_a28;
  undefined8 uStack_a20;
  undefined8 uStack_a18;
  code *pcStack_a10;
  undefined8 uStack_a08;
  undefined8 uStack_a00;
  code *pcStack_9f8;
  
                    /* 0xb73b60  2  Java_a_b804821ee8d998c32_a_init */
  LOCK();
  bVar4 = iRam00007ffaf559f400 == 0;
  if (bVar4) {
    iRam00007ffaf559f400 = 1;
  }
  UNLOCK();
  if (bVar4) {
    FUN_7ffaf5315230(param_1);
    FUN_7ffaf5315280(param_1);
    FUN_7ffaf53152d0();
    FUN_7ffaf5315310(param_1);
    FUN_7ffaf5315360(param_1);
    if ((((cRam00007ffaf559f490 != '\x01') || (cRam00007ffaf559f46c != '\x01')) ||
        (cRam00007ffaf559f431 != '\x01')) ||
       ((cRam00007ffaf559f440 != '\x01' || (cRam00007ffaf559f430 == '\0')))) {
      func_0x7ffaf5354e50(1);
      goto code_r0x7ffaf530508a;
    }
    iRam00007ffaf559f400 = 2;
  }
  else {
    do {
    } while (iRam00007ffaf559f400 != 2);
  }
  bVar1 = FUN_7ffaf48325a0();
  cVar2 = FUN_7ffaf47c1260(param_4 == 0 & bVar1);
  if (cVar2 != '\0') {
    pcStack_a28 = FUN_7ffaf4bbf7f0;
    uStack_a38 = 0x7ffaf5576a11;
    uStack_a30 = 0x7ffaf558ec73;
    uStack_a48 = 0x7ffaf558ec73;
    pcStack_a40 = FUN_7ffaf4bbf660;
    pcStack_a58 = FUN_7ffaf4bbf580;
    uStack_a50 = 0x7ffaf557f8cb;
    uStack_a68 = 0xf5576a11;
    uStack_a64 = 0x7ffa;
    uStack_a60 = 0xf558ec4b;
    uStack_a5c = 0x7ffa;
    FUN_7ffaf53153b0(8,param_1,param_3,&uStack_a68,3);
    return;
  }
  bVar1 = FUN_7ffaf47ee150();
  cVar2 = FUN_7ffaf482f7d0(param_4 == 1 & bVar1);
  if (cVar2 != '\0') {
    uStack_a18 = 0x7ffaf558ecdb;
    pcStack_a10 = FUN_7ffaf5010e60;
    pcStack_a28 = FUN_7ffaf5010c60;
    uStack_a20 = 0x7ffaf557532d;
    uStack_a38 = 0x7ffaf55750df;
    uStack_a30 = 0x7ffaf558ec8b;
    uStack_a48 = 0x7ffaf558ec8b;
    pcStack_a40 = FUN_7ffaf50109a0;
    pcStack_a58 = FUN_7ffaf50100f0;
    uStack_a50 = 0x7ffaf557532d;
    uStack_a68 = 0xf557532d;
    uStack_a64 = 0x7ffa;
    uStack_a60 = 0xf557986d;
    uStack_a5c = 0x7ffa;
    FUN_7ffaf5315430(param_1,param_3,&uStack_a68);
    return;
  }
  bVar1 = FUN_7ffaf4836ea0();
  cVar2 = FUN_7ffaf4838080(param_4 == 2 & bVar1);
  if (cVar2 != '\0') {
    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf5556f30,0x270);
    FUN_7ffaf53154a0(param_1,param_3,&uStack_a68,0x1a);
    lVar3 = 7;
    do {
      auStack_a6f[lVar3] = 0;
      auStack_a6f[lVar3 + 1] = 0;
      auStack_a6f[lVar3 + 2] = 0;
      auStack_a6f[lVar3 + 3] = 0;
      auStack_a6f[lVar3 + 4] = 0;
      auStack_a6f[lVar3 + 5] = 0;
      auStack_a6f[lVar3 + 6] = 0;
      auStack_a6f[lVar3 + 7] = 0;
      lVar3 = lVar3 + 8;
    } while (lVar3 != 0x277);
    return;
  }
  bVar1 = FUN_7ffaf4831300();
  cVar2 = FUN_7ffaf4832470(param_4 == 3 & bVar1);
  if (cVar2 != '\0') {
    pcStack_a28 = FUN_7ffaf4ef2ee0;
    uStack_a38 = 0x7ffaf5575da0;
    uStack_a30 = 0x7ffaf558ee93;
    uStack_a48 = 0x7ffaf557977a;
    pcStack_a40 = FUN_7ffaf4ef29e0;
    pcStack_a58 = FUN_7ffaf4ef1160;
    uStack_a50 = 0x7ffaf55798bc;
    uStack_a68 = 0xf55766c6;
    uStack_a64 = 0x7ffa;
    uStack_a60 = 0xf558ed7b;
    uStack_a5c = 0x7ffa;
    FUN_7ffaf5315510(param_1,param_3,&uStack_a68,3);
    return;
  }
  bVar1 = FUN_7ffaf4948a20();
  cVar2 = FUN_7ffaf4832bc0(param_4 == 4 & bVar1);
  if (cVar2 != '\0') {
    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf55571f0,0xa8);
    FUN_7ffaf5315580(10,param_1,param_3,&uStack_a68,7);
    lVar3 = 7;
    do {
      auStack_a6f[lVar3] = 0;
      auStack_a6f[lVar3 + 1] = 0;
      auStack_a6f[lVar3 + 2] = 0;
      auStack_a6f[lVar3 + 3] = 0;
      auStack_a6f[lVar3 + 4] = 0;
      auStack_a6f[lVar3 + 5] = 0;
      auStack_a6f[lVar3 + 6] = 0;
      auStack_a6f[lVar3 + 7] = 0;
      lVar3 = lVar3 + 8;
    } while (lVar3 != 0xaf);
    return;
  }
  bVar1 = FUN_7ffaf4945120();
  cVar2 = FUN_7ffaf47d3220(param_4 == 5 & bVar1);
  if (cVar2 != '\0') {
    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf55572a0,0x1f8);
    FUN_7ffaf53155f0(param_1,param_3,&uStack_a68,0x15);
    lVar3 = 7;
    do {
      auStack_a6f[lVar3] = 0;
      auStack_a6f[lVar3 + 1] = 0;
      auStack_a6f[lVar3 + 2] = 0;
      auStack_a6f[lVar3 + 3] = 0;
      auStack_a6f[lVar3 + 4] = 0;
      auStack_a6f[lVar3 + 5] = 0;
      auStack_a6f[lVar3 + 6] = 0;
      auStack_a6f[lVar3 + 7] = 0;
      lVar3 = lVar3 + 8;
    } while (lVar3 != 0x1ff);
    return;
  }
  bVar1 = FUN_7ffaf4836ea0();
  cVar2 = FUN_7ffaf4837f50(param_4 == 6 & bVar1);
  if (cVar2 != '\0') {
    pcStack_a58 = FUN_7ffaf51054e0;
    uStack_a68 = 0xf55750df;
    uStack_a64 = 0x7ffa;
    uStack_a60 = 0xf558ec8b;
    uStack_a5c = 0x7ffa;
    FUN_7ffaf5315670(8,param_1,param_3,&uStack_a68,1);
    return;
  }
  bVar1 = FUN_7ffaf494abc0();
  cVar2 = FUN_7ffaf47edb20(param_4 == 7 & bVar1);
  if (cVar2 != '\0') {
    pcStack_9f8 = FUN_7ffaf4f49500;
    uStack_a08 = 0x7ffaf5577110;
    uStack_a00 = 0x7ffaf558ec8b;
    uStack_a18 = 0x7ffaf558ee5f;
    pcStack_a10 = FUN_7ffaf4f48d40;
    pcStack_a28 = FUN_7ffaf4f48810;
    uStack_a20 = 0x7ffaf55796ac;
    uStack_a38 = 0x7ffaf557532d;
    uStack_a30 = 0x7ffaf558edd6;
    uStack_a48 = 0x7ffaf557977a;
    pcStack_a40 = FUN_7ffaf4f432f0;
    pcStack_a58 = FUN_7ffaf4f38640;
    uStack_a50 = 0x7ffaf55819cb;
    uStack_a68 = 0xf55766c6;
    uStack_a64 = 0x7ffa;
    uStack_a60 = 0xf558ed7b;
    uStack_a5c = 0x7ffa;
    FUN_7ffaf53156e0(param_1,param_3,&uStack_a68);
    lVar3 = 7;
    do {
      auStack_a6f[lVar3] = 0;
      auStack_a6f[lVar3 + 1] = 0;
      auStack_a6f[lVar3 + 2] = 0;
      auStack_a6f[lVar3 + 3] = 0;
      auStack_a6f[lVar3 + 4] = 0;
      auStack_a6f[lVar3 + 5] = 0;
      auStack_a6f[lVar3 + 6] = 0;
      auStack_a6f[lVar3 + 7] = 0;
      lVar3 = lVar3 + 8;
    } while (lVar3 != 0x7f);
    return;
  }
  bVar1 = FUN_7ffaf4948a80();
  cVar2 = FUN_7ffaf47d8f00(param_4 == 8 & bVar1);
  if (cVar2 != '\0') {
    pcStack_a58 = FUN_7ffaf4b8bc70;
    uStack_a68 = 0xf55750df;
    uStack_a64 = 0x7ffa;
    uStack_a60 = 0xf558ec8b;
    uStack_a5c = 0x7ffa;
    FUN_7ffaf5315740(0xf,param_1,param_3,&uStack_a68,1);
    return;
  }
  bVar1 = FUN_7ffaf4836c60();
  cVar2 = FUN_7ffaf47d3220(param_4 == 9 & bVar1);
  if (cVar2 != '\0') {
    pcStack_a58 = FUN_7ffaf51b3980;
    uStack_a68 = 0xf55750df;
    uStack_a64 = 0x7ffa;
    uStack_a60 = 0xf558ee5f;
    uStack_a5c = 0x7ffa;
    FUN_7ffaf53157c0(10,param_1,param_3,&uStack_a68,1);
    return;
  }
  bVar1 = FUN_7ffaf47c1390();
  cVar2 = FUN_7ffaf4832470(param_4 == 10 & bVar1);
  if (cVar2 != '\0') {
    uStack_a48 = 0x7ffaf558ec8b;
    pcStack_a40 = FUN_7ffaf498cf40;
    pcStack_a58 = FUN_7ffaf498ce20;
    uStack_a50 = 0x7ffaf557532d;
    uStack_a68 = 0xf557fb4d;
    uStack_a64 = 0x7ffa;
    uStack_a60 = 0xf558f13c;
    uStack_a5c = 0x7ffa;
    FUN_7ffaf53155f0(param_1,param_3,&uStack_a68,2);
    return;
  }
  bVar1 = FUN_7ffaf4943630();
  cVar2 = FUN_7ffaf47d8ce0(param_4 == 0xb & bVar1);
  if (cVar2 != '\0') {
    uStack_a48 = 0x7ffaf558ee93;
    pcStack_a40 = FUN_7ffaf51a2db0;
    pcStack_a58 = FUN_7ffaf51a24d0;
    uStack_a50 = 0x7ffaf55750df;
    uStack_a68 = 0xf557532d;
    uStack_a64 = 0x7ffa;
    uStack_a60 = 0xf557986d;
    uStack_a5c = 0x7ffa;
    FUN_7ffaf53157c0(8,param_1,param_3,&uStack_a68,2);
    return;
  }
  bVar1 = FUN_7ffaf47c0fa0();
  cVar2 = FUN_7ffaf4832d80(param_4 == 0xc & bVar1);
  if (cVar2 != '\0') {
    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf55575e0,0x288);
    FUN_7ffaf5315740(9,param_1,param_3,&uStack_a68,0x1b);
    lVar3 = 7;
    do {
      auStack_a6f[lVar3] = 0;
      auStack_a6f[lVar3 + 1] = 0;
      auStack_a6f[lVar3 + 2] = 0;
      auStack_a6f[lVar3 + 3] = 0;
      auStack_a6f[lVar3 + 4] = 0;
      auStack_a6f[lVar3 + 5] = 0;
      auStack_a6f[lVar3 + 6] = 0;
      auStack_a6f[lVar3 + 7] = 0;
      lVar3 = lVar3 + 8;
    } while (lVar3 != 0x28f);
    return;
  }
  bVar1 = FUN_7ffaf47c0fa0();
  cVar2 = FUN_7ffaf47c1260(param_4 == 0xd & bVar1);
  if (cVar2 != '\0') {
    uStack_a48 = 0x7ffaf558ed7b;
    pcStack_a40 = FUN_7ffaf4c179d0;
    pcStack_a58 = FUN_7ffaf4c12740;
    uStack_a50 = 0x7ffaf5576a11;
    uStack_a68 = 0xf55798bc;
    uStack_a64 = 0x7ffa;
    uStack_a60 = 0xf558ed7b;
    uStack_a5c = 0x7ffa;
    FUN_7ffaf5315670(10,param_1,param_3,&uStack_a68,2);
    return;
  }
  bVar1 = FUN_7ffaf4836ea0();
  cVar2 = FUN_7ffaf47d9110(param_4 == 0xe & bVar1);
  if (cVar2 != '\0') {
    uStack_a48 = 0x7ffaf558ed7b;
    pcStack_a40 = FUN_7ffaf4da5fb0;
    pcStack_a58 = FUN_7ffaf4da4520;
    uStack_a50 = 0x7ffaf5576a11;
    uStack_a68 = 0xf55798bc;
    uStack_a64 = 0x7ffa;
    uStack_a60 = 0xf558ed7b;
    uStack_a5c = 0x7ffa;
    FUN_7ffaf5315830(param_1,param_3,&uStack_a68,2);
    return;
  }
  bVar1 = FUN_7ffaf4834120();
  cVar2 = FUN_7ffaf4945d20(param_4 == 0xf & bVar1);
  if (cVar2 != '\0') {
    pcStack_a58 = FUN_7ffaf4f8f9c0;
    uStack_a68 = 0xf55766c6;
    uStack_a64 = 0x7ffa;
    uStack_a60 = 0xf558ed7b;
    uStack_a5c = 0x7ffa;
    FUN_7ffaf53158b0(param_1,param_3,&uStack_a68,1);
    return;
  }
  bVar1 = FUN_7ffaf4839030();
  cVar2 = FUN_7ffaf47c0d70(param_4 == 0x10 & bVar1);
  if (cVar2 != '\0') {
    uStack_a48 = 0x7ffaf558ed7b;
    pcStack_a40 = FUN_7ffaf4dc9150;
    pcStack_a58 = FUN_7ffaf4dc8800;
    uStack_a50 = 0x7ffaf5576a11;
    uStack_a68 = 0xf55798bc;
    uStack_a64 = 0x7ffa;
    uStack_a60 = 0xf558ed7b;
    uStack_a5c = 0x7ffa;
    FUN_7ffaf5315930(param_1,param_3,&uStack_a68,2);
    return;
  }
  bVar1 = FUN_7ffaf4837080();
  cVar2 = FUN_7ffaf494e1b0(param_4 == 0x11 & bVar1);
  if (cVar2 != '\0') {
    pcStack_a58 = FUN_7ffaf507a960;
    uStack_a68 = 0xf55766c6;
    uStack_a64 = 0x7ffa;
    uStack_a60 = 0xf558ed7b;
    uStack_a5c = 0x7ffa;
    FUN_7ffaf5315740(0xe,param_1,param_3,&uStack_a68,1);
    return;
  }
  bVar1 = FUN_7ffaf4832950();
  cVar2 = FUN_7ffaf482f7d0(param_4 == 0x12 & bVar1);
  if (cVar2 != '\0') {
    pcStack_a58 = FUN_7ffaf4888bf0;
    uStack_a68 = 0xf557532d;
    uStack_a64 = 0x7ffa;
    uStack_a60 = 0xf558ee93;
    uStack_a5c = 0x7ffa;
    FUN_7ffaf53159b0(param_1,param_3,&uStack_a68);
    return;
  }
code_r0x7ffaf530508a:
  bVar1 = FUN_7ffaf4832020();
  cVar2 = FUN_7ffaf4832600(param_4 == 0x13 & bVar1);
  if (cVar2 == '\0') {
    bVar1 = FUN_7ffaf4836c60();
    cVar2 = FUN_7ffaf48329f0(param_4 == 0x14 & bVar1);
    if (cVar2 == '\0') {
      bVar1 = FUN_7ffaf4831fc0();
      cVar2 = FUN_7ffaf47d8ce0(param_4 == 0x15 & bVar1);
      if (cVar2 == '\0') {
        bVar1 = FUN_7ffaf4839030();
        cVar2 = FUN_7ffaf4832820(param_4 == 0x16 & bVar1);
        if (cVar2 == '\0') {
          bVar1 = FUN_7ffaf482f900();
          cVar2 = FUN_7ffaf494d530(param_4 == 0x17 & bVar1);
          if (cVar2 == '\0') {
            bVar1 = FUN_7ffaf48340c0();
            cVar2 = FUN_7ffaf4945d20(param_4 == 0x18 & bVar1);
            if (cVar2 == '\0') {
              bVar1 = FUN_7ffaf47eec70();
              cVar2 = FUN_7ffaf4832d80(param_4 == 0x19 & bVar1);
              if (cVar2 == '\0') {
                bVar1 = FUN_7ffaf4835820();
                cVar2 = FUN_7ffaf47c0890(param_4 == 0x1a & bVar1);
                if (cVar2 == '\0') {
                  bVar1 = FUN_7ffaf4835820();
                  cVar2 = FUN_7ffaf4837f50(param_4 == 0x1b & bVar1);
                  if (cVar2 == '\0') {
                    bVar1 = FUN_7ffaf493d9c0();
                    cVar2 = FUN_7ffaf47eeb40(param_4 == 0x1c & bVar1);
                    if (cVar2 == '\0') {
                      bVar1 = FUN_7ffaf47c0cd0();
                      cVar2 = FUN_7ffaf494e1b0(param_4 == 0x1d & bVar1);
                      if (cVar2 == '\0') {
                        bVar1 = FUN_7ffaf4948a20();
                        cVar2 = FUN_7ffaf47ee020(param_4 == 0x1e & bVar1);
                        if (cVar2 == '\0') {
                          bVar1 = FUN_7ffaf4834180();
                          cVar2 = FUN_7ffaf47ee020(param_4 == 0x1f & bVar1);
                          if (cVar2 == '\0') {
                            bVar1 = FUN_7ffaf4830c30();
                            cVar2 = FUN_7ffaf4832820(param_4 == 0x20 & bVar1);
                            if (cVar2 == '\0') {
                              bVar1 = FUN_7ffaf47d8bc0();
                              cVar2 = FUN_7ffaf47ee020(param_4 == 0x21 & bVar1);
                              if (cVar2 == '\0') {
                                bVar1 = FUN_7ffaf47d3350();
                                cVar2 = FUN_7ffaf4832470(param_4 == 0x22 & bVar1);
                                if (cVar2 == '\0') {
                                  bVar1 = FUN_7ffaf4834180();
                                  cVar2 = FUN_7ffaf47eeb40(param_4 == 0x23 & bVar1);
                                  if (cVar2 == '\0') {
                                    bVar1 = FUN_7ffaf47ee150();
                                    cVar2 = FUN_7ffaf47d8f00(param_4 == 0x24 & bVar1);
                                    if (cVar2 == '\0') {
                                      bVar1 = FUN_7ffaf4830bd0();
                                      cVar2 = FUN_7ffaf47c10d0(param_4 == 0x25 & bVar1);
                                      if (cVar2 == '\0') {
                                        bVar1 = FUN_7ffaf48301f0();
                                        cVar2 = FUN_7ffaf47d8f00(param_4 == 0x26 & bVar1);
                                        if (cVar2 == '\0') {
                                          bVar1 = FUN_7ffaf4945180();
                                          cVar2 = FUN_7ffaf494c170(param_4 == 0x27 & bVar1);
                                          if (cVar2 == '\0') {
                                            bVar1 = FUN_7ffaf47c09c0();
                                            cVar2 = FUN_7ffaf48329f0(param_4 == 0x28 & bVar1);
                                            if (cVar2 == '\0') {
                                              bVar1 = FUN_7ffaf4945120();
                                              cVar2 = FUN_7ffaf482f7d0(param_4 == 0x29 & bVar1);
                                              if (cVar2 == '\0') {
                                                bVar1 = FUN_7ffaf4942120();
                                                cVar2 = FUN_7ffaf47d9110(param_4 == 0x2a & bVar1);
                                                if (cVar2 == '\0') {
                                                  bVar1 = FUN_7ffaf48325a0();
                                                  cVar2 = FUN_7ffaf49581b0(param_4 == 0x2b & bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf4839030();
                                                    cVar2 = FUN_7ffaf47c0ba0(param_4 == 0x2c & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf4948a20();
                                                      cVar2 = FUN_7ffaf493e010(param_4 == 0x2d &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf48340c0();
                                                        cVar2 = FUN_7ffaf47c0ba0(param_4 == 0x2e &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4839400();
                                                          cVar2 = FUN_7ffaf47c1440(param_4 == 0x2f &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf495dcc0();
                                                            cVar2 = FUN_7ffaf494d530(param_4 == 0x30
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf4834180();
                                                              cVar2 = FUN_7ffaf47d9110(param_4 ==
                                                                                       0x31 & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf494abc0();
                                                                cVar2 = FUN_7ffaf493e010(param_4 ==
                                                                                         0x32 & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf47ee150();
                                                    cVar2 = FUN_7ffaf494e1b0(param_4 == 0x33 & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf4948a80();
                                                      cVar2 = FUN_7ffaf4832d80(param_4 == 0x34 &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf4832730();
                                                        cVar2 = FUN_7ffaf47c1260(param_4 == 0x35 &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf48357c0();
                                                          cVar2 = FUN_7ffaf4836f50(param_4 == 0x36 &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf4837080();
                                                            cVar2 = FUN_7ffaf47d3220(param_4 == 0x37
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf4836ea0();
                                                              cVar2 = FUN_7ffaf4832820(param_4 ==
                                                                                       0x38 & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf47c09c0();
                                                                cVar2 = FUN_7ffaf47c10d0(param_4 ==
                                                                                         0x39 & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf4834180();
                                                    cVar2 = FUN_7ffaf47c0890(param_4 == 0x3a & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf49420c0();
                                                      cVar2 = FUN_7ffaf4837f50(param_4 == 0x3b &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf494e500();
                                                        cVar2 = FUN_7ffaf4945d20(param_4 == 0x3c &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf47d3350();
                                                          cVar2 = FUN_7ffaf4832820(param_4 == 0x3d &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf4830bd0();
                                                            cVar2 = FUN_7ffaf4836f50(param_4 == 0x3e
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf4830bd0();
                                                              cVar2 = FUN_7ffaf47eeb40(param_4 ==
                                                                                       0x3f & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf493d9c0();
                                                                cVar2 = FUN_7ffaf47c1260(param_4 ==
                                                                                         0x40 & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf4836ea0();
                                                    cVar2 = FUN_7ffaf4832820(param_4 == 0x41 & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf4830b10();
                                                      cVar2 = FUN_7ffaf4832600(param_4 == 0x42 &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf4832cf0();
                                                        cVar2 = FUN_7ffaf494d530(param_4 == 0x43 &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4836cc0();
                                                          cVar2 = FUN_7ffaf47d3220(param_4 == 0x44 &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf4830b10();
                                                            cVar2 = FUN_7ffaf47c0890(param_4 == 0x45
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf47eecd0();
                                                              cVar2 = FUN_7ffaf4832470(param_4 ==
                                                                                       0x46 & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf48369a0();
                                                                cVar2 = FUN_7ffaf4838080(param_4 ==
                                                                                         0x47 & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf47d8e10();
                                                    cVar2 = FUN_7ffaf49581b0(param_4 == 0x48 & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf47c0cd0();
                                                      cVar2 = FUN_7ffaf4832600(param_4 == 0x49 &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf4832cf0();
                                                        cVar2 = FUN_7ffaf47c0ba0(param_4 == 0x4a &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4836a00();
                                                          cVar2 = FUN_7ffaf4945d20(param_4 == 0x4b &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf4835820();
                                                            cVar2 = FUN_7ffaf47d8ce0(param_4 == 0x4c
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf4831fc0();
                                                              cVar2 = FUN_7ffaf494c170(param_4 ==
                                                                                       0x4d & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf493d9c0();
                                                                cVar2 = FUN_7ffaf4832d80(param_4 ==
                                                                                         0x4e & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf495dcc0();
                                                    cVar2 = FUN_7ffaf47c1260(param_4 == 0x4f & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf47c1200();
                                                      cVar2 = FUN_7ffaf47eeb40(param_4 == 0x50 &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf47eec70();
                                                        cVar2 = FUN_7ffaf4832d80(param_4 == 0x51 &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4954ca0();
                                                          cVar2 = FUN_7ffaf47c0ba0(param_4 == 0x52 &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf49435d0();
                                                            cVar2 = FUN_7ffaf4832470(param_4 == 0x53
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf47edf00();
                                                              cVar2 = FUN_7ffaf482f7d0(param_4 ==
                                                                                       0x54 & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf4944650();
                                                                cVar2 = FUN_7ffaf48392d0(param_4 ==
                                                                                         0x55 & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf4836c60();
                                                    cVar2 = FUN_7ffaf4836f50(param_4 == 0x56 & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf49420c0();
                                                      cVar2 = FUN_7ffaf4837f50(param_4 == 0x57 &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf4833660();
                                                        cVar2 = FUN_7ffaf47ee020(param_4 == 0x58 &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4835bc0();
                                                          cVar2 = FUN_7ffaf493e010(param_4 == 0x59 &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf48369a0();
                                                            cVar2 = FUN_7ffaf47d3220(param_4 == 0x5a
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf4831fc0();
                                                              cVar2 = FUN_7ffaf47c0ba0(param_4 ==
                                                                                       0x5b & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf48369a0();
                                                                cVar2 = FUN_7ffaf494d530(param_4 ==
                                                                                         0x5c & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf4839030();
                                                    cVar2 = FUN_7ffaf4836d70(param_4 == 0x5d & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf4833600();
                                                      cVar2 = FUN_7ffaf48329f0(param_4 == 0x5e &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf4945120();
                                                        cVar2 = FUN_7ffaf4836d70(param_4 == 0x5f &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4831300();
                                                          cVar2 = FUN_7ffaf47d3220(param_4 == 0x60 &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf4836ea0();
                                                            cVar2 = FUN_7ffaf49581b0(param_4 == 0x61
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf4945180();
                                                              cVar2 = FUN_7ffaf47d8f00(param_4 ==
                                                                                       0x62 & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf48369a0();
                                                                cVar2 = FUN_7ffaf47c1260(param_4 ==
                                                                                         99 & bVar1)
                                                                ;
                                                                if (cVar2 == '\0') {
                                                                  bVar1 = FUN_7ffaf4948a80();
                                                                  cVar2 = FUN_7ffaf4832600(param_4 
                                                  == 100 & bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf48301f0();
                                                    cVar2 = FUN_7ffaf49581b0(param_4 == 0x65 & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf4948a20();
                                                      cVar2 = FUN_7ffaf4832600(param_4 == 0x66 &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf47c0fa0();
                                                        cVar2 = FUN_7ffaf48329f0(param_4 == 0x67 &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4830c30();
                                                          cVar2 = FUN_7ffaf4832bc0(param_4 == 0x68 &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf49445f0();
                                                            cVar2 = FUN_7ffaf4832820(param_4 == 0x69
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf4832b20();
                                                              cVar2 = FUN_7ffaf4832820(param_4 ==
                                                                                       0x6a & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf4834120();
                                                                cVar2 = FUN_7ffaf47c1440(param_4 ==
                                                                                         0x6b & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf482f770();
                                                    cVar2 = FUN_7ffaf47c0890(param_4 == 0x6c & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf4948a20();
                                                      cVar2 = FUN_7ffaf494c170(param_4 == 0x6d &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf4832cf0();
                                                        cVar2 = FUN_7ffaf4945d20(param_4 == 0x6e &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4835820();
                                                          cVar2 = FUN_7ffaf4832bc0(param_4 == 0x6f &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf4948a20();
                                                            cVar2 = FUN_7ffaf47ee020(param_4 == 0x70
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf4836cc0();
                                                              cVar2 = FUN_7ffaf4836f50(param_4 ==
                                                                                       0x71 & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf47ee150();
                                                                cVar2 = FUN_7ffaf4945d20(param_4 ==
                                                                                         0x72 & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf49420c0();
                                                    cVar2 = FUN_7ffaf4832d80(param_4 == 0x73 & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf47eec70();
                                                      cVar2 = FUN_7ffaf4832bc0(param_4 == 0x74 &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf47d3350();
                                                        cVar2 = FUN_7ffaf4832470(param_4 == 0x75 &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4948a20();
                                                          cVar2 = FUN_7ffaf47c0ba0(param_4 == 0x76 &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf493e4c0();
                                                            cVar2 = FUN_7ffaf47d8f00(param_4 == 0x77
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf4832730();
                                                              cVar2 = FUN_7ffaf494c170(param_4 ==
                                                                                       0x78 & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf4831300();
                                                                cVar2 = FUN_7ffaf47c0d70(param_4 ==
                                                                                         0x79 & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf47c0cd0();
                                                    cVar2 = FUN_7ffaf47c0ba0(param_4 == 0x7a & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf47edf00();
                                                      cVar2 = FUN_7ffaf494e1b0(param_4 == 0x7b &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf48325a0();
                                                        cVar2 = FUN_7ffaf47ee020(param_4 == 0x7c &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4834120();
                                                          cVar2 = FUN_7ffaf47c10d0(param_4 == 0x7d &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf4954ca0();
                                                            cVar2 = FUN_7ffaf4837f50(param_4 == 0x7e
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf4835bc0();
                                                              cVar2 = FUN_7ffaf47d9110(param_4 ==
                                                                                       0x7f & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf4830b10();
                                                                cVar2 = FUN_7ffaf47ee020(param_4 ==
                                                                                         0x80 & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf49420c0();
                                                    cVar2 = FUN_7ffaf48329f0(param_4 == 0x81 & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf4835820();
                                                      cVar2 = FUN_7ffaf4836f50(param_4 == 0x82 &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf482f900();
                                                        cVar2 = FUN_7ffaf47eeb40(param_4 == 0x83 &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4954ca0();
                                                          cVar2 = FUN_7ffaf47edc50(param_4 == 0x84 &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf49435d0();
                                                            cVar2 = FUN_7ffaf4836d70(param_4 == 0x85
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf493e4c0();
                                                              cVar2 = FUN_7ffaf4832d80(param_4 ==
                                                                                       0x86 & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf47eec70();
                                                                cVar2 = FUN_7ffaf47eeb40(param_4 ==
                                                                                         0x87 & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf4945120();
                                                    cVar2 = FUN_7ffaf4832470(param_4 == 0x88 & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf4836cc0();
                                                      cVar2 = FUN_7ffaf47eeb40(param_4 == 0x89 &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf47eecd0();
                                                        cVar2 = FUN_7ffaf4832470(param_4 == 0x8a &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4830bd0();
                                                          cVar2 = FUN_7ffaf47c10d0(param_4 == 0x8b &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf47ee150();
                                                            cVar2 = FUN_7ffaf493e010(param_4 == 0x8c
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf4948a80();
                                                              cVar2 = FUN_7ffaf4945d20(param_4 ==
                                                                                       0x8d & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf47ee150();
                                                                cVar2 = FUN_7ffaf47c1260(param_4 ==
                                                                                         0x8e & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf4835760();
                                                    cVar2 = FUN_7ffaf47edc50(param_4 == 0x8f & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf494e500();
                                                      cVar2 = FUN_7ffaf47edc50(param_4 == 0x90 &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf4834180();
                                                        cVar2 = FUN_7ffaf47d8ce0(param_4 == 0x91 &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf47ee150();
                                                          cVar2 = FUN_7ffaf47c1440(param_4 == 0x92 &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf47edf00();
                                                            cVar2 = FUN_7ffaf4838080(param_4 == 0x93
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf48325a0();
                                                              cVar2 = FUN_7ffaf4832820(param_4 ==
                                                                                       0x94 & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf4948a80();
                                                                cVar2 = FUN_7ffaf47c0ba0(param_4 ==
                                                                                         0x95 & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf4836cc0();
                                                    cVar2 = FUN_7ffaf494e1b0(param_4 == 0x96 & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf4839030();
                                                      cVar2 = FUN_7ffaf494c170(param_4 == 0x97 &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf47ee150();
                                                        cVar2 = FUN_7ffaf47c0ba0(param_4 == 0x98 &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4835bc0();
                                                          cVar2 = FUN_7ffaf4832bc0(param_4 == 0x99 &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf4948a20();
                                                            cVar2 = FUN_7ffaf4832820(param_4 == 0x9a
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf482f770();
                                                              cVar2 = FUN_7ffaf494d530(param_4 ==
                                                                                       0x9b & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf47c1390();
                                                                cVar2 = FUN_7ffaf4832bc0(param_4 ==
                                                                                         0x9c & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf4836c60();
                                                    cVar2 = FUN_7ffaf48392d0(param_4 == 0x9d & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf4945120();
                                                      cVar2 = FUN_7ffaf4836f50(param_4 == 0x9e &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf4838fd0();
                                                        cVar2 = FUN_7ffaf4832d80(param_4 == 0xa0 &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf493e4c0();
                                                          cVar2 = FUN_7ffaf47ee020(param_4 == 0xa1 &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf4832b20();
                                                            cVar2 = FUN_7ffaf494e1b0(param_4 == 0xa2
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf48340c0();
                                                              cVar2 = FUN_7ffaf47edb20(param_4 ==
                                                                                       0xa3 & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf47d8e10();
                                                                cVar2 = FUN_7ffaf47c1260(param_4 ==
                                                                                         0xa4 & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf4945180();
                                                    cVar2 = FUN_7ffaf494c170(param_4 == 0xa5 & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf4837080();
                                                      cVar2 = FUN_7ffaf49581b0(param_4 == 0xa6 &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf4948a80();
                                                        cVar2 = FUN_7ffaf47edc50(param_4 == 0xa7 &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4830b70();
                                                          cVar2 = FUN_7ffaf48329f0(param_4 == 0xa8 &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf4832950();
                                                            cVar2 = FUN_7ffaf47eeb40(param_4 == 0xa9
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf4943630();
                                                              cVar2 = FUN_7ffaf493e010(param_4 ==
                                                                                       0xaa & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf48340c0();
                                                                cVar2 = FUN_7ffaf4836d70(param_4 ==
                                                                                         0xab & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf4831300();
                                                    cVar2 = FUN_7ffaf493e010(param_4 == 0xac & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf495dcc0();
                                                      cVar2 = FUN_7ffaf482f7d0(param_4 == 0xad &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf4834180();
                                                        cVar2 = FUN_7ffaf47c1260(param_4 == 0xae &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4834120();
                                                          cVar2 = FUN_7ffaf4832820(param_4 == 0xaf &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf49435d0();
                                                            cVar2 = FUN_7ffaf4832820(param_4 == 0xb0
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf4954ca0();
                                                              cVar2 = FUN_7ffaf4832820(param_4 ==
                                                                                       0xb1 & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf4831300();
                                                                cVar2 = FUN_7ffaf47c1440(param_4 ==
                                                                                         0xb2 & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf4830b70();
                                                    cVar2 = FUN_7ffaf47eeb40(param_4 == 0xb3 & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf47c0ea0();
                                                      cVar2 = FUN_7ffaf4836d70(param_4 == 0xb4 &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf47c0cd0();
                                                        cVar2 = FUN_7ffaf4945d20(param_4 == 0xb5 &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4832080();
                                                          cVar2 = FUN_7ffaf47c10d0(param_4 == 0xb6 &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf49435d0();
                                                            cVar2 = FUN_7ffaf4838080(param_4 == 0xb7
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf4836ea0();
                                                              cVar2 = FUN_7ffaf47c10d0(param_4 ==
                                                                                       0xb8 & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf48357c0();
                                                                cVar2 = FUN_7ffaf494d530(param_4 ==
                                                                                         0xb9 & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf4942180();
                                                    cVar2 = FUN_7ffaf482f7d0(param_4 == 0xba & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf4831300();
                                                      cVar2 = FUN_7ffaf47c0890(param_4 == 0xbb &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf4837080();
                                                        cVar2 = FUN_7ffaf4836f50(param_4 == 0xbc &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4830bd0();
                                                          cVar2 = FUN_7ffaf4832600(param_4 == 0xbd &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf49445f0();
                                                            cVar2 = FUN_7ffaf47c0890(param_4 == 0xbe
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf4835bc0();
                                                              cVar2 = FUN_7ffaf4832820(param_4 ==
                                                                                       0xbf & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf4942120();
                                                                cVar2 = FUN_7ffaf4832d80(param_4 ==
                                                                                         0xc0 & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf4948a80();
                                                    cVar2 = FUN_7ffaf482f7d0(param_4 == 0xc1 & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf47eecd0();
                                                      cVar2 = FUN_7ffaf494c170(param_4 == 0xc2 &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf47d8bc0();
                                                        cVar2 = FUN_7ffaf47d8f00(param_4 == 0xc3 &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4833600();
                                                          cVar2 = FUN_7ffaf4832820(param_4 == 0xc4 &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf47edf00();
                                                            cVar2 = FUN_7ffaf4832bc0(param_4 == 0xc5
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf4948a20();
                                                              cVar2 = FUN_7ffaf493e010(param_4 ==
                                                                                       0xc6 & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf4836c60();
                                                                cVar2 = FUN_7ffaf4836d70(param_4 ==
                                                                                         199 & bVar1
                                                                                        );
                                                                if (cVar2 == '\0') {
                                                                  bVar1 = FUN_7ffaf4832020();
                                                                  cVar2 = FUN_7ffaf47d8f00(param_4 
                                                  == 200 & bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf4943630();
                                                    cVar2 = FUN_7ffaf4832d80(param_4 == 0xc9 & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf47d8bc0();
                                                      cVar2 = FUN_7ffaf482f7d0(param_4 == 0xca &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf4836c60();
                                                        cVar2 = FUN_7ffaf47c0890(param_4 == 0xcb &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4836cc0();
                                                          cVar2 = FUN_7ffaf494e1b0(param_4 == 0xcc &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf4945120();
                                                            cVar2 = FUN_7ffaf493e010(param_4 == 0xcd
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf47c1390();
                                                              cVar2 = FUN_7ffaf47d9110(param_4 ==
                                                                                       0xce & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf47eecd0();
                                                                cVar2 = FUN_7ffaf482f7d0(param_4 ==
                                                                                         0xcf & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf4943630();
                                                    cVar2 = FUN_7ffaf4836d70(param_4 == 0xd0 & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf494e500();
                                                      cVar2 = FUN_7ffaf47edc50(param_4 == 0xd1 &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf4954ca0();
                                                        cVar2 = FUN_7ffaf493e010(param_4 == 0xd2 &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf4831fc0();
                                                          cVar2 = FUN_7ffaf47c10d0(param_4 == 0xd3 &
                                                                                   bVar1);
                                                          if (cVar2 == '\0') {
                                                            bVar1 = FUN_7ffaf4943630();
                                                            cVar2 = FUN_7ffaf494d530(param_4 == 0xd4
                                                                                     & bVar1);
                                                            if (cVar2 == '\0') {
                                                              bVar1 = FUN_7ffaf4836a00();
                                                              cVar2 = FUN_7ffaf4832d80(param_4 ==
                                                                                       0xd5 & bVar1)
                                                              ;
                                                              if (cVar2 == '\0') {
                                                                bVar1 = FUN_7ffaf47c0ea0();
                                                                cVar2 = FUN_7ffaf4832600(param_4 ==
                                                                                         0xd6 & 
                                                  bVar1);
                                                  if (cVar2 == '\0') {
                                                    bVar1 = FUN_7ffaf4835820();
                                                    cVar2 = FUN_7ffaf47c1440(param_4 == 0xd7 & bVar1
                                                                            );
                                                    if (cVar2 == '\0') {
                                                      bVar1 = FUN_7ffaf494e500();
                                                      cVar2 = FUN_7ffaf47d8f00(param_4 == 0xd8 &
                                                                               bVar1);
                                                      if (cVar2 == '\0') {
                                                        bVar1 = FUN_7ffaf4833600();
                                                        cVar2 = FUN_7ffaf482f7d0(param_4 == 0xd9 &
                                                                                 bVar1);
                                                        if (cVar2 == '\0') {
                                                          bVar1 = FUN_7ffaf49435d0();
                                                          cVar2 = FUN_7ffaf47c10d0(param_4 == 0xda &
                                                                                   bVar1);
                                                          if (cVar2 != '\0') {
                                                            pcStack_a58 = FUN_7ffaf513c660;
                                                            uStack_a68 = 0xf557532d;
                                                            uStack_a64 = 0x7ffa;
                                                            uStack_a60 = 0xf558ec8b;
                                                            uStack_a5c = 0x7ffa;
                                                            FUN_7ffaf53167e0(param_1,param_3,
                                                                             &uStack_a68,1);
                                                          }
                                                        }
                                                        else {
                                                          uStack_a48 = 0x7ffaf557986d;
                                                          pcStack_a40 = FUN_7ffaf4eba820;
                                                          pcStack_a58 = FUN_7ffaf4eb86e0;
                                                          uStack_a50 = 0x7ffaf5575e1e;
                                                          uStack_a68 = 0xf55766c6;
                                                          uStack_a64 = 0x7ffa;
                                                          uStack_a60 = 0xf558ed7b;
                                                          uStack_a5c = 0x7ffa;
                                                          FUN_7ffaf53157c0(0xe,param_1,param_3,
                                                                           &uStack_a68,2);
                                                        }
                                                      }
                                                      else {
                                                        uStack_a18 = 0x7ffaf558ecdb;
                                                        pcStack_a10 = FUN_7ffaf4f7d9f0;
                                                        pcStack_a28 = FUN_7ffaf4f7d740;
                                                        uStack_a20 = 0x7ffaf55750df;
                                                        uStack_a38 = 0x7ffaf5575da0;
                                                        uStack_a30 = 0x7ffaf558ec8b;
                                                        uStack_a48 = 0x7ffaf557986d;
                                                        pcStack_a40 = FUN_7ffaf4f7cf70;
                                                        pcStack_a58 = FUN_7ffaf4f783a0;
                                                        uStack_a50 = 0x7ffaf5575e1e;
                                                        uStack_a68 = 0xf55766c6;
                                                        uStack_a64 = 0x7ffa;
                                                        uStack_a60 = 0xf558ed7b;
                                                        uStack_a5c = 0x7ffa;
                                                        FUN_7ffaf5315f10(param_1,param_3,&uStack_a68
                                                                         ,4);
                                                      }
                                                    }
                                                    else {
                                                      uStack_a48 = 0x7ffaf557977a;
                                                      pcStack_a40 = FUN_7ffaf4da07e0;
                                                      pcStack_a58 = FUN_7ffaf4d9fa30;
                                                      uStack_a50 = 0x7ffaf55819cb;
                                                      uStack_a68 = 0xf55766c6;
                                                      uStack_a64 = 0x7ffa;
                                                      uStack_a60 = 0xf558ed7b;
                                                      uStack_a5c = 0x7ffa;
                                                      FUN_7ffaf5315580(0xb,param_1,param_3,
                                                                       &uStack_a68,2);
                                                    }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf51d58f0;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ec8b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53154a0(param_1,param_3,&uStack_a68,1);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ec8b;
                                                    pcStack_a40 = FUN_7ffaf4bc74e0;
                                                    pcStack_a58 = FUN_7ffaf4bc6bd0;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf557986d;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53153b0(0xf,param_1,param_3,&uStack_a68
                                                                     ,2);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a18 = 0x7ffaf558eded;
                                                    pcStack_a10 = FUN_7ffaf4ff98a0;
                                                    pcStack_a28 = FUN_7ffaf4ff9460;
                                                    uStack_a20 = 0x7ffaf557532d;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4ff8fb0;
                                                    pcStack_a58 = FUN_7ffaf4ff40b0;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(6,param_1,param_3,&uStack_a68,4
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf513d880;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558edd6;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316a80(param_1,param_3,&uStack_a68);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ec8b;
                                                    pcStack_a40 = FUN_7ffaf48880a0;
                                                    pcStack_a58 = FUN_7ffaf4887720;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf557986d;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316560(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555f2b0,
                                                                     0x90);
                                                    FUN_7ffaf5316a10(param_1,param_3,&uStack_a68);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x97);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf5041ab0;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(0xb,param_1,param_3,&uStack_a68
                                                                     ,1);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4daa1d0;
                                                    uStack_a38 = 0x7ffaf5575da0;
                                                    uStack_a30 = 0x7ffaf558ec8b;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4da9c60;
                                                    pcStack_a58 = FUN_7ffaf4da6f30;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315670(1,param_1,param_3,&uStack_a68,3
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4dfb080;
                                                    uStack_a38 = 0x7ffaf557532d;
                                                    uStack_a30 = 0x7ffaf558ecdb;
                                                    uStack_a48 = 0x7ffaf558ee93;
                                                    pcStack_a40 = FUN_7ffaf4dfac20;
                                                    pcStack_a58 = FUN_7ffaf4dfa350;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf557986d;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316500(param_1,param_3,&uStack_a68,3);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ee93;
                                                    pcStack_a40 = FUN_7ffaf497f2e0;
                                                    pcStack_a58 = FUN_7ffaf497ecd0;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558edd6;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(3,param_1,param_3,&uStack_a68,2
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf4e3ef00;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316710(param_1,param_3,&uStack_a68,1);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4e4c8b0;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4e47df0;
                                                    pcStack_a58 = FUN_7ffaf4e42820;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53153b0(4,param_1,param_3,&uStack_a68,3
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ed7b;
                                                    pcStack_a40 = FUN_7ffaf4ba5a70;
                                                    pcStack_a58 = FUN_7ffaf4ba3e00;
                                                    uStack_a50 = 0x7ffaf5576a11;
                                                    uStack_a68 = 0xf55798bc;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316930(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf50e14e0;
                                                    uStack_a38 = 0x7ffaf5577110;
                                                    uStack_a30 = 0x7ffaf558ee93;
                                                    uStack_a48 = 0x7ffaf558ec8b;
                                                    pcStack_a40 = FUN_7ffaf50e11c0;
                                                    pcStack_a58 = FUN_7ffaf50de170;
                                                    uStack_a50 = 0x7ffaf5575da0;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315670(0xd,param_1,param_3,&uStack_a68
                                                                     ,3);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4d0a570;
                                                    uStack_a38 = 0x7ffaf5575da0;
                                                    uStack_a30 = 0x7ffaf558ec8b;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4d0a100;
                                                    pcStack_a58 = FUN_7ffaf4d06e80;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315c50(param_1,param_3,&uStack_a68,3);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf50088a0;
                                                    uStack_a38 = 0x7ffaf5575e1e;
                                                    uStack_a30 = 0x7ffaf557986d;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf5008420;
                                                    pcStack_a58 = FUN_7ffaf5002eb0;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315670(0xe,param_1,param_3,&uStack_a68
                                                                     ,3);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ecdb;
                                                    pcStack_a40 = FUN_7ffaf5041100;
                                                    pcStack_a58 = FUN_7ffaf5040e30;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee93;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315d30(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ed7b;
                                                    pcStack_a40 = FUN_7ffaf4dc49b0;
                                                    pcStack_a58 = FUN_7ffaf4dc20a0;
                                                    uStack_a50 = 0x7ffaf5576a11;
                                                    uStack_a68 = 0xf55798bc;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315740(0xf,param_1,param_3,&uStack_a68
                                                                     ,2);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf50799a0;
                                                    pcStack_a58 = FUN_7ffaf506ba70;
                                                    uStack_a50 = 0x7ffaf55798bc;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316420(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555eda0,
                                                                     0x1f8);
                                                    FUN_7ffaf5315580(0xd,param_1,param_3,&uStack_a68
                                                                     ,0x15);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x1ff);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf480ac00;
                                                    uStack_a38 = 0x7ffaf55750df;
                                                    uStack_a30 = 0x7ffaf558ee93;
                                                    uStack_a48 = 0x7ffaf558ee5f;
                                                    pcStack_a40 = FUN_7ffaf480a0f0;
                                                    pcStack_a58 = FUN_7ffaf4809ae0;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558edd6;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315a90(param_1,param_3,&uStack_a68);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555eb40,
                                                                     0x210);
                                                    FUN_7ffaf5315a20(5,param_1,param_3,&uStack_a68,
                                                                     0x16);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x217);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555e960,
                                                                     0x1e0);
                                                    FUN_7ffaf5315b80(param_1,param_3,&uStack_a68,
                                                                     0x14);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x1e7);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ed7b;
                                                    pcStack_a40 = FUN_7ffaf4da2d20;
                                                    pcStack_a58 = FUN_7ffaf4da1de0;
                                                    uStack_a50 = 0x7ffaf5576a11;
                                                    uStack_a68 = 0xf55798bc;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53169a0(param_1,param_3,&uStack_a68);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ed7b;
                                                    pcStack_a40 = FUN_7ffaf4eb7720;
                                                    pcStack_a58 = FUN_7ffaf4eb5bc0;
                                                    uStack_a50 = 0x7ffaf5576a11;
                                                    uStack_a68 = 0xf55798bc;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315db0(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a18 = 0x7ffaf558ee5f;
                                                    pcStack_a10 = FUN_7ffaf4db3ec0;
                                                    pcStack_a28 = FUN_7ffaf4db36e0;
                                                    uStack_a20 = 0x7ffaf55796ac;
                                                    uStack_a38 = 0x7ffaf5575e1e;
                                                    uStack_a30 = 0x7ffaf557986d;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4db3280;
                                                    pcStack_a58 = FUN_7ffaf4dacb00;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315510(param_1,param_3,&uStack_a68,4);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555e640,
                                                                     600);
                                                    FUN_7ffaf5315a20(0xf,param_1,param_3,&uStack_a68
                                                                     ,0x19);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x25f);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ecdb;
                                                    pcStack_a40 = FUN_7ffaf4dc15f0;
                                                    pcStack_a58 = FUN_7ffaf4dc0c50;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53153b0(6,param_1,param_3,&uStack_a68,2
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ee93;
                                                    pcStack_a40 = FUN_7ffaf497c470;
                                                    pcStack_a58 = FUN_7ffaf497c1d0;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ec8b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315a20(2,param_1,param_3,&uStack_a68,2
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf513bb20;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558eded;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(1,param_1,param_3,&uStack_a68,1
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4ee0640;
                                                    pcStack_a58 = FUN_7ffaf4edc1f0;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316780(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a18 = 0x7ffaf558ee93;
                                                    pcStack_a10 = FUN_7ffaf4eafd40;
                                                    pcStack_a28 = FUN_7ffaf4eaf7f0;
                                                    uStack_a20 = 0x7ffaf5575da0;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4eaf380;
                                                    pcStack_a58 = FUN_7ffaf4eac450;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315f10(param_1,param_3,&uStack_a68,4);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4f77920;
                                                    uStack_a38 = 0x7ffaf5575da0;
                                                    uStack_a30 = 0x7ffaf558ec8b;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4f773e0;
                                                    pcStack_a58 = FUN_7ffaf4f737a0;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315740(0xb,param_1,param_3,&uStack_a68
                                                                     ,3);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ecdb;
                                                    pcStack_a40 = FUN_7ffaf49b03a0;
                                                    pcStack_a58 = FUN_7ffaf49afdf0;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee93;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53157c0(0xb,param_1,param_3,&uStack_a68
                                                                     ,2);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ee93;
                                                    pcStack_a40 = FUN_7ffaf4883fd0;
                                                    pcStack_a58 = FUN_7ffaf4883d20;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ec8b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53157c0(9,param_1,param_3,&uStack_a68,2
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4b8aeb0;
                                                    uStack_a38 = 0x7ffaf557532d;
                                                    uStack_a30 = 0x7ffaf558ee93;
                                                    uStack_a48 = 0x7ffaf558ee5f;
                                                    pcStack_a40 = FUN_7ffaf4b8a640;
                                                    pcStack_a58 = FUN_7ffaf4b8a030;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558edd6;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315740(8,param_1,param_3,&uStack_a68,3
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf48866b0;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee5f;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315a20(4,param_1,param_3,&uStack_a68,1
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ed7b;
                                                    pcStack_a40 = FUN_7ffaf4e22750;
                                                    pcStack_a58 = FUN_7ffaf4e21e20;
                                                    uStack_a50 = 0x7ffaf5576a11;
                                                    uStack_a68 = 0xf55798bc;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316060(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4d96d10;
                                                    uStack_a38 = 0x7ffaf55750df;
                                                    uStack_a30 = 0x7ffaf558ec8b;
                                                    uStack_a48 = 0x7ffaf558ec8b;
                                                    pcStack_a40 = FUN_7ffaf4d96a40;
                                                    pcStack_a58 = FUN_7ffaf4d96150;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee5f;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316420(param_1,param_3,&uStack_a68,3);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf511e760;
                                                    uStack_a38 = 0x7ffaf557532d;
                                                    uStack_a30 = 0x7ffaf558ec8b;
                                                    uStack_a48 = 0x7ffaf557986d;
                                                    pcStack_a40 = FUN_7ffaf511df10;
                                                    pcStack_a58 = FUN_7ffaf511d880;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558f3be;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(8,param_1,param_3,&uStack_a68,3
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ecdb;
                                                    pcStack_a40 = FUN_7ffaf5119510;
                                                    pcStack_a58 = FUN_7ffaf5118c30;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf557986d;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315740(0xe,param_1,param_3,&uStack_a68
                                                                     ,2);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf50499a0;
                                                    pcStack_a58 = FUN_7ffaf5042d40;
                                                    uStack_a50 = 0x7ffaf55798bc;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315a20(0,param_1,param_3,&uStack_a68,2
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555e230,
                                                                     0xa8);
                                                    FUN_7ffaf5315580(8,param_1,param_3,&uStack_a68,7
                                                                    );
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0xaf);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a18 = 0x7ffaf558ecdb;
                                                    pcStack_a10 = FUN_7ffaf4885bc0;
                                                    pcStack_a28 = FUN_7ffaf4885990;
                                                    uStack_a20 = 0x7ffaf557532d;
                                                    uStack_a38 = 0x7ffaf55750df;
                                                    uStack_a30 = 0x7ffaf558ee93;
                                                    uStack_a48 = 0x7ffaf558ec8b;
                                                    pcStack_a40 = FUN_7ffaf48856d0;
                                                    pcStack_a58 = FUN_7ffaf4884d30;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee5f;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315670(6,param_1,param_3,&uStack_a68,4
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_9f8 = FUN_7ffaf4f8ec90;
                                                    uStack_a08 = 0x7ffaf5577110;
                                                    uStack_a00 = 0x7ffaf558ee93;
                                                    uStack_a18 = 0x7ffaf557986d;
                                                    pcStack_a10 = FUN_7ffaf4f8e4c0;
                                                    pcStack_a28 = FUN_7ffaf4f8dc70;
                                                    uStack_a20 = 0x7ffaf5575e1e;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4f8c000;
                                                    pcStack_a58 = FUN_7ffaf4f895c0;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315740(0,param_1,param_3,&uStack_a68,5
                                                                    );
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x7f);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf5027060;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316930(param_1,param_3,&uStack_a68,1);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a18 = 0x7ffaf558ecdb;
                                                    pcStack_a10 = FUN_7ffaf5026710;
                                                    pcStack_a28 = FUN_7ffaf50264d0;
                                                    uStack_a20 = 0x7ffaf55750df;
                                                    uStack_a38 = 0x7ffaf5577110;
                                                    uStack_a30 = 0x7ffaf558ee93;
                                                    uStack_a48 = 0x7ffaf558ee5f;
                                                    pcStack_a40 = FUN_7ffaf5025ce0;
                                                    pcStack_a58 = FUN_7ffaf5023780;
                                                    uStack_a50 = 0x7ffaf55796ac;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53157c0(0,param_1,param_3,&uStack_a68,4
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4b9a420;
                                                    uStack_a38 = 0x7ffaf557532d;
                                                    uStack_a30 = 0x7ffaf558ee93;
                                                    uStack_a48 = 0x7ffaf558ec8b;
                                                    pcStack_a40 = FUN_7ffaf4b9a220;
                                                    pcStack_a58 = FUN_7ffaf4b998e0;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf557986d;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53168d0(param_1,param_3,&uStack_a68);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ed7b;
                                                    pcStack_a40 = FUN_7ffaf4d04b80;
                                                    pcStack_a58 = FUN_7ffaf4d01e80;
                                                    uStack_a50 = 0x7ffaf5576a11;
                                                    uStack_a68 = 0xf55798bc;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316350(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf4b98e50;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ec8b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316350(param_1,param_3,&uStack_a68,1);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a18 = 0x7ffaf558ec8b;
                                                    pcStack_a10 = FUN_7ffaf4d012a0;
                                                    pcStack_a28 = FUN_7ffaf4d00e70;
                                                    uStack_a20 = 0x7ffaf5575da0;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4cfc190;
                                                    pcStack_a58 = FUN_7ffaf4cfa970;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315a20(6,param_1,param_3,&uStack_a68,4
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf4cfa3c0;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ec8b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315a20(9,param_1,param_3,&uStack_a68,1
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4b8ef30;
                                                    uStack_a38 = 0x7ffaf557532d;
                                                    uStack_a30 = 0x7ffaf558ee93;
                                                    uStack_a48 = 0x7ffaf558ee5f;
                                                    pcStack_a40 = FUN_7ffaf4b8e760;
                                                    pcStack_a58 = FUN_7ffaf4b8de60;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf557986d;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316860(param_1,param_3,&uStack_a68);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ec8b;
                                                    pcStack_a40 = FUN_7ffaf4804970;
                                                    pcStack_a58 = FUN_7ffaf4803ee0;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee5f;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53167e0(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ee93;
                                                    pcStack_a40 = FUN_7ffaf4ba8b10;
                                                    pcStack_a58 = FUN_7ffaf4ba8230;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee5f;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53153b0(9,param_1,param_3,&uStack_a68,2
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ec8b;
                                                    pcStack_a40 = FUN_7ffaf51b4ff0;
                                                    pcStack_a58 = FUN_7ffaf51b4710;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf557986d;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316490(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555d960,
                                                                     0x570);
                                                    FUN_7ffaf5315580(8,param_1,param_3,&uStack_a68,
                                                                     0x3a);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x577);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4ee9bf0;
                                                    uStack_a38 = 0x7ffaf5577110;
                                                    uStack_a30 = 0x7ffaf558ec8b;
                                                    uStack_a48 = 0x7ffaf558ee5f;
                                                    pcStack_a40 = FUN_7ffaf4ee9410;
                                                    pcStack_a58 = FUN_7ffaf4ee8aa0;
                                                    uStack_a50 = 0x7ffaf55796ac;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53153b0(4,param_1,param_3,&uStack_a68,3
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf51b2990;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ec8b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315670(0xf,param_1,param_3,&uStack_a68
                                                                     ,1);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf51a3940;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf557986d;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315670(5,param_1,param_3,&uStack_a68,1
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4e8d0b0;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4e8c400;
                                                    pcStack_a58 = FUN_7ffaf4e89fb0;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(3,param_1,param_3,&uStack_a68,3
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf50fedb0;
                                                    pcStack_a58 = FUN_7ffaf50f6930;
                                                    uStack_a50 = 0x7ffaf55798bc;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315db0(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf513ce80;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ecdb;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53166a0(param_1,param_3,&uStack_a68,1);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ed7b;
                                                    pcStack_a40 = FUN_7ffaf4b9ece0;
                                                    pcStack_a58 = FUN_7ffaf4b9c180;
                                                    uStack_a50 = 0x7ffaf5576a11;
                                                    uStack_a68 = 0xf55798bc;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315bf0(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4f885f0;
                                                    pcStack_a58 = FUN_7ffaf4f864d0;
                                                    uStack_a50 = 0x7ffaf55798bc;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53167e0(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ec8b;
                                                    pcStack_a40 = FUN_7ffaf4805f50;
                                                    pcStack_a58 = FUN_7ffaf4805600;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee5f;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315a20(4,param_1,param_3,&uStack_a68,2
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4e89440;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4e88ab0;
                                                    pcStack_a58 = FUN_7ffaf4e84400;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316350(param_1,param_3,&uStack_a68,3);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf4ed5b60;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315930(param_1,param_3,&uStack_a68,1);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ecdb;
                                                    pcStack_a40 = FUN_7ffaf4ba17f0;
                                                    pcStack_a58 = FUN_7ffaf4ba1290;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee93;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(1,param_1,param_3,&uStack_a68,2
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555d0d0,
                                                                     0x630);
                                                    FUN_7ffaf5316150(param_1,param_3,&uStack_a68,
                                                                     0x42);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x637);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4e9a820;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4e99bc0;
                                                    pcStack_a58 = FUN_7ffaf4e95420;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315a20(10,param_1,param_3,&uStack_a68,
                                                                     3);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555cc90,
                                                                     0x3f0);
                                                    FUN_7ffaf5315a20(0xb,param_1,param_3,&uStack_a68
                                                                     ,0x2a);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x3f7);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf498bfe0;
                                                    uStack_a38 = 0x7ffaf55750df;
                                                    uStack_a30 = 0x7ffaf558ec8b;
                                                    uStack_a48 = 0x7ffaf557986d;
                                                    pcStack_a40 = FUN_7ffaf498b7c0;
                                                    pcStack_a58 = FUN_7ffaf498b1e0;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558edd6;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315b00(param_1,param_3,&uStack_a68,3);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555cbb0,
                                                                     0x90);
                                                    FUN_7ffaf5315830(param_1,param_3,&uStack_a68,6);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x97);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a18 = 0x7ffaf558ee93;
                                                    pcStack_a10 = FUN_7ffaf4807e10;
                                                    pcStack_a28 = FUN_7ffaf4807c00;
                                                    uStack_a20 = 0x7ffaf557532d;
                                                    uStack_a38 = 0x7ffaf55750df;
                                                    uStack_a30 = 0x7ffaf558ec8b;
                                                    uStack_a48 = 0x7ffaf558ee5f;
                                                    pcStack_a40 = FUN_7ffaf4807150;
                                                    pcStack_a58 = FUN_7ffaf4806860;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558eded;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315a20(10,param_1,param_3,&uStack_a68,
                                                                     4);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4e3e440;
                                                    pcStack_a58 = FUN_7ffaf4e38f10;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53157c0(0xf,param_1,param_3,&uStack_a68
                                                                     ,2);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf4b9b410;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee5f;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53157c0(7,param_1,param_3,&uStack_a68,1
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ed7b;
                                                    pcStack_a40 = FUN_7ffaf4ba2f00;
                                                    pcStack_a58 = FUN_7ffaf4ba25c0;
                                                    uStack_a50 = 0x7ffaf5576a11;
                                                    uStack_a68 = 0xf55798bc;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315a20(0xd,param_1,param_3,&uStack_a68
                                                                     ,2);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555c740,
                                                                     0x390);
                                                    FUN_7ffaf5315580(3,param_1,param_3,&uStack_a68,
                                                                     0x26);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x397);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4f4e280;
                                                    pcStack_a58 = FUN_7ffaf4f4a060;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315a20(2,param_1,param_3,&uStack_a68,2
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    uStack_a18 = 0x7ffaf558ecdb;
                                                    pcStack_a10 = FUN_7ffaf4f12fe0;
                                                    pcStack_a28 = FUN_7ffaf4f127f0;
                                                    uStack_a20 = 0x7ffaf55750df;
                                                    uStack_a38 = 0x7ffaf55796ac;
                                                    uStack_a30 = 0x7ffaf558ee5f;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4f11b50;
                                                    pcStack_a58 = FUN_7ffaf4f0ca20;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316780(param_1,param_3,&uStack_a68,4);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ee93;
                                                    pcStack_a40 = FUN_7ffaf4889ec0;
                                                    pcStack_a58 = FUN_7ffaf4889570;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf557986d;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315670(5,param_1,param_3,&uStack_a68,2
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf5020fa0;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf501f840;
                                                    pcStack_a58 = FUN_7ffaf50127e0;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316710(param_1,param_3,&uStack_a68,3);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ee93;
                                                    pcStack_a40 = FUN_7ffaf511fe00;
                                                    pcStack_a58 = FUN_7ffaf511f500;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee5f;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53166a0(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555c3f0,
                                                                     0x210);
                                                    FUN_7ffaf5315740(0xb,param_1,param_3,&uStack_a68
                                                                     ,0x16);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x217);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a18 = 0x7ffaf558ecdb;
                                                    pcStack_a10 = FUN_7ffaf4b92870;
                                                    pcStack_a28 = FUN_7ffaf4b92480;
                                                    uStack_a20 = 0x7ffaf557532d;
                                                    uStack_a38 = 0x7ffaf557532d;
                                                    uStack_a30 = 0x7ffaf558ee93;
                                                    uStack_a48 = 0x7ffaf558ec8b;
                                                    pcStack_a40 = FUN_7ffaf4b92160;
                                                    pcStack_a58 = FUN_7ffaf4b918a0;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee5f;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315740(0xe,param_1,param_3,&uStack_a68
                                                                     ,4);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4d95190;
                                                    uStack_a38 = 0x7ffaf557532d;
                                                    uStack_a30 = 0x7ffaf558ee93;
                                                    uStack_a48 = 0x7ffaf558ee5f;
                                                    pcStack_a40 = FUN_7ffaf4d94990;
                                                    pcStack_a58 = FUN_7ffaf4d940b0;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf557986d;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315740(1,param_1,param_3,&uStack_a68,3
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ec8b;
                                                    pcStack_a40 = FUN_7ffaf4cf9ad0;
                                                    pcStack_a58 = FUN_7ffaf4cf9200;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee5f;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315670(7,param_1,param_3,&uStack_a68,2
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4f6a480;
                                                    uStack_a38 = 0x7ffaf557532d;
                                                    uStack_a30 = 0x7ffaf558ee93;
                                                    uStack_a48 = 0x7ffaf558ec8b;
                                                    pcStack_a40 = FUN_7ffaf4f6a290;
                                                    pcStack_a58 = FUN_7ffaf4f699a0;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf557986d;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53157c0(0xc,param_1,param_3,&uStack_a68
                                                                     ,3);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf502baf0;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315a20(4,param_1,param_3,&uStack_a68,1
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    uStack_a18 = 0x7ffaf558ec8b;
                                                    pcStack_a10 = FUN_7ffaf49af410;
                                                    pcStack_a28 = FUN_7ffaf49af110;
                                                    uStack_a20 = 0x7ffaf55750df;
                                                    uStack_a38 = 0x7ffaf557532d;
                                                    uStack_a30 = 0x7ffaf558ec8b;
                                                    uStack_a48 = 0x7ffaf558ee5f;
                                                    pcStack_a40 = FUN_7ffaf49ae8c0;
                                                    pcStack_a58 = FUN_7ffaf49ae3f0;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed92;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53160e0(param_1,param_3,&uStack_a68,4);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf4ee1c70;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315740(0xb,param_1,param_3,&uStack_a68
                                                                     ,1);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf50da320;
                                                    pcStack_a58 = FUN_7ffaf507fe50;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316630(param_1,param_3,&uStack_a68);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf49b0ec0;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee5f;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316420(param_1,param_3,&uStack_a68,1);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf4b912b0;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee93;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(8,param_1,param_3,&uStack_a68,1
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4d9d790;
                                                    uStack_a38 = 0x7ffaf5575da0;
                                                    uStack_a30 = 0x7ffaf558ec8b;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4d9d200;
                                                    pcStack_a58 = FUN_7ffaf4d996c0;
                                                    uStack_a50 = 0x7ffaf55798bc;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53165c0(param_1,param_3,&uStack_a68);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555bc60,
                                                                     0x4f8);
                                                    FUN_7ffaf5316000(param_1,param_3,&uStack_a68,
                                                                     0x35);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x4ff);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf4e7bfd0;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(0xf,param_1,param_3,&uStack_a68
                                                                     ,1);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4bc61c0;
                                                    uStack_a38 = 0x7ffaf55750df;
                                                    uStack_a30 = 0x7ffaf558ee93;
                                                    uStack_a48 = 0x7ffaf558ee5f;
                                                    pcStack_a40 = FUN_7ffaf4bc59d0;
                                                    pcStack_a58 = FUN_7ffaf4bc5400;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558edd6;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316560(param_1,param_3,&uStack_a68,3);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ecdb;
                                                    pcStack_a40 = FUN_7ffaf498a750;
                                                    pcStack_a58 = FUN_7ffaf4989e10;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee5f;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315bf0(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4dbf800;
                                                    pcStack_a58 = FUN_7ffaf4db5170;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53157c0(5,param_1,param_3,&uStack_a68,2
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555b8f0,
                                                                     0x2a0);
                                                    FUN_7ffaf5316500(param_1,param_3,&uStack_a68,
                                                                     0x1c);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x2a7);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf50f3580;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf50eb840;
                                                    pcStack_a58 = FUN_7ffaf50e1d50;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53153b0(0xd,param_1,param_3,&uStack_a68
                                                                     ,3);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf4884520;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ec8b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(10,param_1,param_3,&uStack_a68,
                                                                     1);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ee93;
                                                    pcStack_a40 = FUN_7ffaf513b440;
                                                    pcStack_a58 = FUN_7ffaf513af10;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee93;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316000(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4f68ef0;
                                                    pcStack_a58 = FUN_7ffaf4f64490;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53157c0(0xf,param_1,param_3,&uStack_a68
                                                                     ,2);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf483d650;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee93;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316060(param_1,param_3,&uStack_a68,1);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4ff35f0;
                                                    uStack_a38 = 0x7ffaf55750df;
                                                    uStack_a30 = 0x7ffaf558ecdb;
                                                    uStack_a48 = 0x7ffaf558ec8b;
                                                    pcStack_a40 = FUN_7ffaf4ff3340;
                                                    pcStack_a58 = FUN_7ffaf4fecba0;
                                                    uStack_a50 = 0x7ffaf5575da0;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(10,param_1,param_3,&uStack_a68,
                                                                     3);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ec8b;
                                                    pcStack_a40 = FUN_7ffaf5139100;
                                                    pcStack_a58 = FUN_7ffaf5138d80;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ec8b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315a20(3,param_1,param_3,&uStack_a68,2
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    uStack_a18 = 0x7ffaf558ee93;
                                                    pcStack_a10 = FUN_7ffaf4e37e50;
                                                    pcStack_a28 = FUN_7ffaf4e37680;
                                                    uStack_a20 = 0x7ffaf5575da0;
                                                    uStack_a38 = 0x7ffaf5575e1e;
                                                    uStack_a30 = 0x7ffaf557986d;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4e36840;
                                                    pcStack_a58 = FUN_7ffaf4e30e60;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(0xd,param_1,param_3,&uStack_a68
                                                                     ,4);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555b5e0,
                                                                     0x138);
                                                    FUN_7ffaf5316490(param_1,param_3,&uStack_a68,0xd
                                                                    );
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x13f);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ee93;
                                                    pcStack_a40 = FUN_7ffaf4f01490;
                                                    pcStack_a58 = FUN_7ffaf4efe820;
                                                    uStack_a50 = 0x7ffaf5575da0;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53163c0(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf50538b0;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(3,param_1,param_3,&uStack_a68,1
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    uStack_a18 = 0x7ffaf558ee93;
                                                    pcStack_a10 = FUN_7ffaf4f85c60;
                                                    pcStack_a28 = FUN_7ffaf4f85750;
                                                    uStack_a20 = 0x7ffaf5577110;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4f84890;
                                                    pcStack_a58 = FUN_7ffaf4f7e970;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316420(param_1,param_3,&uStack_a68,4);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_9f8 = FUN_7ffaf4eb4da0;
                                                    uStack_a08 = 0x7ffaf55750df;
                                                    uStack_a00 = 0x7ffaf558ecdb;
                                                    uStack_a18 = 0x7ffaf558ec8b;
                                                    pcStack_a10 = FUN_7ffaf4eb4ae0;
                                                    pcStack_a28 = FUN_7ffaf4eb46c0;
                                                    uStack_a20 = 0x7ffaf5575da0;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4eb3680;
                                                    pcStack_a58 = FUN_7ffaf4eb09b0;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315740(10,param_1,param_3,&uStack_a68,
                                                                     5);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x7f);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555b3d0,
                                                                     0xd8);
                                                    FUN_7ffaf5315a20(2,param_1,param_3,&uStack_a68,9
                                                                    );
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0xdf);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ee93;
                                                    pcStack_a40 = FUN_7ffaf4dac230;
                                                    pcStack_a58 = FUN_7ffaf4dabee0;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ec8b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53157c0(0xd,param_1,param_3,&uStack_a68
                                                                     ,2);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ecdb;
                                                    pcStack_a40 = FUN_7ffaf49b1f20;
                                                    pcStack_a58 = FUN_7ffaf49b1c80;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ec8b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315e30(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf4ba9590;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee5f;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315bf0(param_1,param_3,&uStack_a68,1);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ed7b;
                                                    pcStack_a40 = FUN_7ffaf4b96830;
                                                    pcStack_a58 = FUN_7ffaf4b94f20;
                                                    uStack_a50 = 0x7ffaf5576a11;
                                                    uStack_a68 = 0xf55798bc;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315a20(8,param_1,param_3,&uStack_a68,2
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_9f8 = FUN_7ffaf5104560;
                                                    uStack_a08 = 0x7ffaf55750df;
                                                    uStack_a00 = 0x7ffaf558ecdb;
                                                    uStack_a18 = 0x7ffaf558f0ae;
                                                    pcStack_a10 = FUN_7ffaf5104020;
                                                    pcStack_a28 = FUN_7ffaf5103a60;
                                                    uStack_a20 = 0x7ffaf557532d;
                                                    uStack_a38 = 0x7ffaf557532d;
                                                    uStack_a30 = 0x7ffaf558edd6;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf5102dd0;
                                                    pcStack_a58 = FUN_7ffaf50fff90;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53163c0(param_1,param_3,&uStack_a68,5);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x7f);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf513e490;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ecdb;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53157c0(9,param_1,param_3,&uStack_a68,1
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4e7b560;
                                                    uStack_a38 = 0x7ffaf5575da0;
                                                    uStack_a30 = 0x7ffaf558eded;
                                                    uStack_a48 = 0x7ffaf558f0ae;
                                                    pcStack_a40 = FUN_7ffaf4e7b010;
                                                    pcStack_a58 = FUN_7ffaf4e71a30;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53157c0(1,param_1,param_3,&uStack_a68,3
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf5052b20;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf504ea30;
                                                    pcStack_a58 = FUN_7ffaf504a350;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315db0(param_1,param_3,&uStack_a68,3);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf557986d;
                                                    pcStack_a40 = FUN_7ffaf49e7820;
                                                    pcStack_a58 = FUN_7ffaf49e71f0;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558f0ae;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53157c0(0xe,param_1,param_3,&uStack_a68
                                                                     ,2);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a18 = 0x7ffaf558ecdb;
                                                    pcStack_a10 = FUN_7ffaf4e70f30;
                                                    pcStack_a28 = FUN_7ffaf4e6d640;
                                                    uStack_a20 = 0x7ffaf55750df;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4e51f50;
                                                    pcStack_a58 = FUN_7ffaf4e4fb60;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53163c0(param_1,param_3,&uStack_a68,4);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555ae20,
                                                                     0x330);
                                                    FUN_7ffaf5315740(1,param_1,param_3,&uStack_a68,
                                                                     0x22);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x337);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_9f8 = FUN_7ffaf4803450;
                                                    uStack_a08 = 0x7ffaf558f8e8;
                                                    uStack_a00 = 0x7ffaf558f8eb;
                                                    uStack_a18 = 0x7ffaf558f899;
                                                    pcStack_a10 = FUN_7ffaf48033f0;
                                                    pcStack_a28 = FUN_7ffaf4803390;
                                                    uStack_a20 = 0x7ffaf558f896;
                                                    uStack_a38 = 0x7ffaf558f844;
                                                    uStack_a30 = 0x7ffaf558f847;
                                                    uStack_a48 = 0x7ffaf558f7f5;
                                                    pcStack_a40 = FUN_7ffaf4803330;
                                                    pcStack_a58 = FUN_7ffaf48032d0;
                                                    uStack_a50 = 0x7ffaf558f7f2;
                                                    uStack_a68 = 0xf558f7a0;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558f7a3;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316350(param_1,param_3,&uStack_a68,5);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x7f);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555ab10,
                                                                     0x288);
                                                    FUN_7ffaf5315bf0(param_1,param_3,&uStack_a68,
                                                                     0x1b);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x28f);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf5002900;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ec8b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315ea0(param_1,param_3,&uStack_a68,1);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4b94210;
                                                    uStack_a38 = 0x7ffaf55750df;
                                                    uStack_a30 = 0x7ffaf558ee93;
                                                    uStack_a48 = 0x7ffaf558ec8b;
                                                    pcStack_a40 = FUN_7ffaf4b93f50;
                                                    pcStack_a58 = FUN_7ffaf4b935f0;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf557986d;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316350(param_1,param_3,&uStack_a68,3);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4ed8990;
                                                    pcStack_a58 = FUN_7ffaf4ed6de0;
                                                    uStack_a50 = 0x7ffaf55798bc;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315f90(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4ee7e80;
                                                    pcStack_a58 = FUN_7ffaf4ee2dd0;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315740(0xb,param_1,param_3,&uStack_a68
                                                                     ,2);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4df8810;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4df3400;
                                                    pcStack_a58 = FUN_7ffaf4de97e0;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315740(0,param_1,param_3,&uStack_a68,3
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_9f8 = FUN_7ffaf4eab790;
                                                    uStack_a08 = 0x7ffaf5577110;
                                                    uStack_a00 = 0x7ffaf558ec8b;
                                                    uStack_a18 = 0x7ffaf558edd6;
                                                    pcStack_a10 = FUN_7ffaf4eab200;
                                                    pcStack_a28 = FUN_7ffaf4ea9bd0;
                                                    uStack_a20 = 0x7ffaf557532d;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4ea75f0;
                                                    pcStack_a58 = FUN_7ffaf4e9bec0;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53162e0(param_1,param_3,&uStack_a68);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x7f);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf485f160;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ec8b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53157c0(0xf,param_1,param_3,&uStack_a68
                                                                     ,1);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf555a290,
                                                                     0x6c0);
                                                    FUN_7ffaf5316280(param_1,param_3,&uStack_a68);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x6c7);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4f212e0;
                                                    pcStack_a58 = FUN_7ffaf4f158b0;
                                                    uStack_a50 = 0x7ffaf55798bc;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53153b0(0,param_1,param_3,&uStack_a68,2
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf5559f00,
                                                                     0x360);
                                                    FUN_7ffaf53153b0(0xb,param_1,param_3,&uStack_a68
                                                                     ,0x24);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x367);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4e28a60;
                                                    uStack_a38 = 0x7ffaf55750df;
                                                    uStack_a30 = 0x7ffaf558ee93;
                                                    uStack_a48 = 0x7ffaf558ec8b;
                                                    pcStack_a40 = FUN_7ffaf4e287d0;
                                                    pcStack_a58 = FUN_7ffaf4e28110;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558eded;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(0xb,param_1,param_3,&uStack_a68
                                                                     ,3);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf557986d;
                                                    pcStack_a40 = FUN_7ffaf4b8c940;
                                                    pcStack_a58 = FUN_7ffaf4b8c380;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558edd6;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316220(param_1,param_3,&uStack_a68);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_9f8 = FUN_7ffaf5001cd0;
                                                    uStack_a08 = 0x7ffaf5575da0;
                                                    uStack_a00 = 0x7ffaf558ee93;
                                                    uStack_a18 = 0x7ffaf558ee5f;
                                                    pcStack_a10 = FUN_7ffaf5001510;
                                                    pcStack_a28 = FUN_7ffaf4ffffd0;
                                                    uStack_a20 = 0x7ffaf55796ac;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4ffe060;
                                                    pcStack_a58 = FUN_7ffaf4ffa4a0;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53161c0(param_1,param_3,&uStack_a68);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x7f);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf5559c20,
                                                                     0x1e0);
                                                    FUN_7ffaf5315e30(param_1,param_3,&uStack_a68,
                                                                     0x14);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x1e7);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4f61ee0;
                                                    pcStack_a58 = FUN_7ffaf4f4fa90;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53158b0(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf51364d0;
                                                    uStack_a38 = 0x7ffaf55750df;
                                                    uStack_a30 = 0x7ffaf558ee93;
                                                    uStack_a48 = 0x7ffaf558ec8b;
                                                    pcStack_a40 = FUN_7ffaf51362e0;
                                                    pcStack_a58 = FUN_7ffaf5135c50;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558eded;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(10,param_1,param_3,&uStack_a68,
                                                                     3);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ee93;
                                                    pcStack_a40 = FUN_7ffaf51381f0;
                                                    pcStack_a58 = FUN_7ffaf5137950;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf557986d;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53153b0(1,param_1,param_3,&uStack_a68,2
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf4ee10f0;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee93;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315f90(param_1,param_3,&uStack_a68,1);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf4f97810;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315740(2,param_1,param_3,&uStack_a68,1
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4ef03c0;
                                                    uStack_a38 = 0x7ffaf5575da0;
                                                    uStack_a30 = 0x7ffaf558ec8b;
                                                    uStack_a48 = 0x7ffaf557986d;
                                                    pcStack_a40 = FUN_7ffaf4eefb70;
                                                    pcStack_a58 = FUN_7ffaf4eea420;
                                                    uStack_a50 = 0x7ffaf5575e1e;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(7,param_1,param_3,&uStack_a68,3
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf4805010;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee93;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53157c0(0xc,param_1,param_3,&uStack_a68
                                                                     ,1);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a18 = 0x7ffaf557977a;
                                                    pcStack_a10 = FUN_7ffaf4e1d3b0;
                                                    pcStack_a28 = FUN_7ffaf4e18740;
                                                    uStack_a20 = 0x7ffaf55798bc;
                                                    uStack_a38 = 0x7ffaf55819cb;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf558ed7b;
                                                    pcStack_a40 = FUN_7ffaf4e15560;
                                                    pcStack_a58 = FUN_7ffaf4e0a8d0;
                                                    uStack_a50 = 0x7ffaf558f67c;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315740(0xc,param_1,param_3,&uStack_a68
                                                                     ,4);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf4e066b0;
                                                    uStack_a38 = 0x7ffaf5577110;
                                                    uStack_a30 = 0x7ffaf558ee93;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf4e06130;
                                                    pcStack_a58 = FUN_7ffaf4dfe4e0;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(0xd,param_1,param_3,&uStack_a68
                                                                     ,3);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf485e880;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ec8b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315670(0xb,param_1,param_3,&uStack_a68
                                                                     ,1);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a18 = 0x7ffaf558ecdb;
                                                    pcStack_a10 = FUN_7ffaf497def0;
                                                    pcStack_a28 = FUN_7ffaf497da90;
                                                    uStack_a20 = 0x7ffaf557532d;
                                                    uStack_a38 = 0x7ffaf557532d;
                                                    uStack_a30 = 0x7ffaf558ee93;
                                                    uStack_a48 = 0x7ffaf558ee5f;
                                                    pcStack_a40 = FUN_7ffaf497d210;
                                                    pcStack_a58 = FUN_7ffaf497cc50;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558edd6;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(7,param_1,param_3,&uStack_a68,4
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf55598e0,
                                                                     0xa8);
                                                    FUN_7ffaf5315b00(param_1,param_3,&uStack_a68,7);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0xaf);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf4f937f0;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316150(param_1,param_3,&uStack_a68,1);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf55597e0,
                                                                     0xd8);
                                                    FUN_7ffaf53160e0(param_1,param_3,&uStack_a68,9);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0xdf);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf5559580,
                                                                     600);
                                                    FUN_7ffaf5316060(param_1,param_3,&uStack_a68,
                                                                     0x19);
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x25f);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf511cd10;
                                                    uStack_a38 = 0x7ffaf5575da0;
                                                    uStack_a30 = 0x7ffaf558ee93;
                                                    uStack_a48 = 0x7ffaf558eded;
                                                    pcStack_a40 = FUN_7ffaf511c750;
                                                    pcStack_a58 = FUN_7ffaf511a330;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315580(0xf,param_1,param_3,&uStack_a68
                                                                     ,3);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ee93;
                                                    pcStack_a40 = FUN_7ffaf4cf85c0;
                                                    pcStack_a58 = FUN_7ffaf4cf60d0;
                                                    uStack_a50 = 0x7ffaf5575da0;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315510(param_1,param_3,&uStack_a68,2);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf503fd30;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf503e4a0;
                                                    pcStack_a58 = FUN_7ffaf502f4e0;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315670(3,param_1,param_3,&uStack_a68,3
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a28 = FUN_7ffaf5116030;
                                                    uStack_a38 = 0x7ffaf55798bc;
                                                    uStack_a30 = 0x7ffaf557977a;
                                                    uStack_a48 = 0x7ffaf557977a;
                                                    pcStack_a40 = FUN_7ffaf5111bc0;
                                                    pcStack_a58 = FUN_7ffaf510dd20;
                                                    uStack_a50 = 0x7ffaf55819cb;
                                                    uStack_a68 = 0xf55766c6;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5316000(param_1,param_3,&uStack_a68,3);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558eded;
                                                    pcStack_a40 = FUN_7ffaf528c120;
                                                    pcStack_a58 = FUN_7ffaf528bb60;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558edd6;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315740(0xf,param_1,param_3,&uStack_a68
                                                                     ,2);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ed7b;
                                                    pcStack_a40 = FUN_7ffaf4dfd060;
                                                    pcStack_a58 = FUN_7ffaf4dfc040;
                                                    uStack_a50 = 0x7ffaf5576a11;
                                                    uStack_a68 = 0xf55798bc;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ed7b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53157c0(0xd,param_1,param_3,&uStack_a68
                                                                     ,2);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf5136bc0;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee5f;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315740(7,param_1,param_3,&uStack_a68,1
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf4d98f90;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee93;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315f90(param_1,param_3,&uStack_a68,1);
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf5011df0;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ecdb;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf53153b0(10,param_1,param_3,&uStack_a68,
                                                                     1);
                                                  }
                                                  }
                                                  else {
                                                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf5559310,
                                                                     0x90);
                                                    FUN_7ffaf5315580(1,param_1,param_3,&uStack_a68,6
                                                                    );
                                                    lVar3 = 7;
                                                    do {
                                                      auStack_a6f[lVar3] = 0;
                                                      auStack_a6f[lVar3 + 1] = 0;
                                                      auStack_a6f[lVar3 + 2] = 0;
                                                      auStack_a6f[lVar3 + 3] = 0;
                                                      auStack_a6f[lVar3 + 4] = 0;
                                                      auStack_a6f[lVar3 + 5] = 0;
                                                      auStack_a6f[lVar3 + 6] = 0;
                                                      auStack_a6f[lVar3 + 7] = 0;
                                                      lVar3 = lVar3 + 8;
                                                    } while (lVar3 != 0x97);
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ee93;
                                                    pcStack_a40 = FUN_7ffaf4dab2b0;
                                                    pcStack_a58 = FUN_7ffaf4daacc0;
                                                    uStack_a50 = 0x7ffaf557532d;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558edd6;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315a20(5,param_1,param_3,&uStack_a68,2
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    pcStack_a58 = FUN_7ffaf528b1a0;
                                                    uStack_a68 = 0xf557532d;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ee93;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315a20(8,param_1,param_3,&uStack_a68,1
                                                                    );
                                                  }
                                                  }
                                                  else {
                                                    uStack_a48 = 0x7ffaf558ee93;
                                                    pcStack_a40 = FUN_7ffaf49add40;
                                                    pcStack_a58 = FUN_7ffaf49ada90;
                                                    uStack_a50 = 0x7ffaf55750df;
                                                    uStack_a68 = 0xf55750df;
                                                    uStack_a64 = 0x7ffa;
                                                    uStack_a60 = 0xf558ec8b;
                                                    uStack_a5c = 0x7ffa;
                                                    FUN_7ffaf5315f10(param_1,param_3,&uStack_a68,2);
                                                  }
                                                }
                                                else {
                                                  pcStack_9f8 = FUN_7ffaf510cdd0;
                                                  uStack_a08 = 0x7ffaf5575da0;
                                                  uStack_a00 = 0x7ffaf558ec8b;
                                                  uStack_a18 = 0x7ffaf558ee5f;
                                                  pcStack_a10 = FUN_7ffaf510c5f0;
                                                  pcStack_a28 = FUN_7ffaf510bdc0;
                                                  uStack_a20 = 0x7ffaf55796ac;
                                                  uStack_a38 = 0x7ffaf5575e1e;
                                                  uStack_a30 = 0x7ffaf557986d;
                                                  uStack_a48 = 0x7ffaf557977a;
                                                  pcStack_a40 = FUN_7ffaf510b950;
                                                  pcStack_a58 = FUN_7ffaf5105a90;
                                                  uStack_a50 = 0x7ffaf55819cb;
                                                  uStack_a68 = 0xf55766c6;
                                                  uStack_a64 = 0x7ffa;
                                                  uStack_a60 = 0xf558ed7b;
                                                  uStack_a5c = 0x7ffa;
                                                  FUN_7ffaf5315ea0(param_1,param_3,&uStack_a68,5);
                                                  lVar3 = 7;
                                                  do {
                                                    auStack_a6f[lVar3] = 0;
                                                    auStack_a6f[lVar3 + 1] = 0;
                                                    auStack_a6f[lVar3 + 2] = 0;
                                                    auStack_a6f[lVar3 + 3] = 0;
                                                    auStack_a6f[lVar3 + 4] = 0;
                                                    auStack_a6f[lVar3 + 5] = 0;
                                                    auStack_a6f[lVar3 + 6] = 0;
                                                    auStack_a6f[lVar3 + 7] = 0;
                                                    lVar3 = lVar3 + 8;
                                                  } while (lVar3 != 0x7f);
                                                }
                                              }
                                              else {
                                                uStack_a48 = 0x7ffaf558ecdb;
                                                pcStack_a40 = FUN_7ffaf513a110;
                                                pcStack_a58 = FUN_7ffaf51397c0;
                                                uStack_a50 = 0x7ffaf557532d;
                                                uStack_a68 = 0xf557532d;
                                                uStack_a64 = 0x7ffa;
                                                uStack_a60 = 0xf557986d;
                                                uStack_a5c = 0x7ffa;
                                                FUN_7ffaf5315e30(param_1,param_3,&uStack_a68,2);
                                              }
                                            }
                                            else {
                                              uStack_a18 = 0x7ffaf558ee93;
                                              pcStack_a10 = FUN_7ffaf4e274b0;
                                              pcStack_a28 = FUN_7ffaf4e272a0;
                                              uStack_a20 = 0x7ffaf5575da0;
                                              uStack_a38 = 0x7ffaf5577110;
                                              uStack_a30 = 0x7ffaf558ec8b;
                                              uStack_a48 = 0x7ffaf557977a;
                                              pcStack_a40 = FUN_7ffaf4e26d40;
                                              pcStack_a58 = FUN_7ffaf4e237f0;
                                              uStack_a50 = 0x7ffaf55819cb;
                                              uStack_a68 = 0xf55766c6;
                                              uStack_a64 = 0x7ffa;
                                              uStack_a60 = 0xf558ed7b;
                                              uStack_a5c = 0x7ffa;
                                              FUN_7ffaf5315830(param_1,param_3,&uStack_a68,4);
                                            }
                                          }
                                          else {
                                            uStack_a48 = 0x7ffaf558ec8b;
                                            pcStack_a40 = FUN_7ffaf480d600;
                                            pcStack_a58 = FUN_7ffaf480cf60;
                                            uStack_a50 = 0x7ffaf55750df;
                                            uStack_a68 = 0xf557532d;
                                            uStack_a64 = 0x7ffa;
                                            uStack_a60 = 0xf558edd6;
                                            uStack_a5c = 0x7ffa;
                                            FUN_7ffaf5315580(4,param_1,param_3,&uStack_a68,2);
                                          }
                                        }
                                        else {
                                          pcStack_9f8 = FUN_7ffaf4e09c90;
                                          uStack_a08 = 0x7ffaf55750df;
                                          uStack_a00 = 0x7ffaf558ecdb;
                                          uStack_a18 = 0x7ffaf558ee93;
                                          pcStack_a10 = FUN_7ffaf4e09890;
                                          pcStack_a28 = FUN_7ffaf4e09560;
                                          uStack_a20 = 0x7ffaf5575da0;
                                          uStack_a38 = 0x7ffaf5575da0;
                                          uStack_a30 = 0x7ffaf558ec8b;
                                          uStack_a48 = 0x7ffaf557977a;
                                          pcStack_a40 = FUN_7ffaf4e090f0;
                                          pcStack_a58 = FUN_7ffaf4e06f20;
                                          uStack_a50 = 0x7ffaf55819cb;
                                          uStack_a68 = 0xf55766c6;
                                          uStack_a64 = 0x7ffa;
                                          uStack_a60 = 0xf558ed7b;
                                          uStack_a5c = 0x7ffa;
                                          FUN_7ffaf5315a20(9,param_1,param_3,&uStack_a68,5);
                                          lVar3 = 7;
                                          do {
                                            auStack_a6f[lVar3] = 0;
                                            auStack_a6f[lVar3 + 1] = 0;
                                            auStack_a6f[lVar3 + 2] = 0;
                                            auStack_a6f[lVar3 + 3] = 0;
                                            auStack_a6f[lVar3 + 4] = 0;
                                            auStack_a6f[lVar3 + 5] = 0;
                                            auStack_a6f[lVar3 + 6] = 0;
                                            auStack_a6f[lVar3 + 7] = 0;
                                            lVar3 = lVar3 + 8;
                                          } while (lVar3 != 0x7f);
                                        }
                                      }
                                      else {
                                        FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf5558d20,0x3a8);
                                        FUN_7ffaf5315580(1,param_1,param_3,&uStack_a68,0x27);
                                        lVar3 = 7;
                                        do {
                                          auStack_a6f[lVar3] = 0;
                                          auStack_a6f[lVar3 + 1] = 0;
                                          auStack_a6f[lVar3 + 2] = 0;
                                          auStack_a6f[lVar3 + 3] = 0;
                                          auStack_a6f[lVar3 + 4] = 0;
                                          auStack_a6f[lVar3 + 5] = 0;
                                          auStack_a6f[lVar3 + 6] = 0;
                                          auStack_a6f[lVar3 + 7] = 0;
                                          lVar3 = lVar3 + 8;
                                        } while (lVar3 != 0x3af);
                                      }
                                    }
                                    else {
                                      pcStack_9f8 = FUN_7ffaf4d98710;
                                      uStack_a08 = 0x7ffaf55750df;
                                      uStack_a00 = 0x7ffaf558ee93;
                                      uStack_a18 = 0x7ffaf558ec8b;
                                      pcStack_a10 = FUN_7ffaf4d98520;
                                      pcStack_a28 = FUN_7ffaf4d98250;
                                      uStack_a20 = 0x7ffaf55750df;
                                      uStack_a38 = 0x7ffaf557532d;
                                      uStack_a30 = 0x7ffaf558ec8b;
                                      uStack_a48 = 0x7ffaf558eded;
                                      pcStack_a40 = FUN_7ffaf4d97cd0;
                                      pcStack_a58 = FUN_7ffaf4d976b0;
                                      uStack_a50 = 0x7ffaf55750df;
                                      uStack_a68 = 0xf557532d;
                                      uStack_a64 = 0x7ffa;
                                      uStack_a60 = 0xf558f0ae;
                                      uStack_a5c = 0x7ffa;
                                      FUN_7ffaf53157c0(6,param_1,param_3,&uStack_a68,5);
                                      lVar3 = 7;
                                      do {
                                        auStack_a6f[lVar3] = 0;
                                        auStack_a6f[lVar3 + 1] = 0;
                                        auStack_a6f[lVar3 + 2] = 0;
                                        auStack_a6f[lVar3 + 3] = 0;
                                        auStack_a6f[lVar3 + 4] = 0;
                                        auStack_a6f[lVar3 + 5] = 0;
                                        auStack_a6f[lVar3 + 6] = 0;
                                        auStack_a6f[lVar3 + 7] = 0;
                                        lVar3 = lVar3 + 8;
                                      } while (lVar3 != 0x7f);
                                    }
                                  }
                                  else {
                                    pcStack_a58 = FUN_7ffaf4e2de30;
                                    uStack_a68 = 0xf55766c6;
                                    uStack_a64 = 0x7ffa;
                                    uStack_a60 = 0xf558ed7b;
                                    uStack_a5c = 0x7ffa;
                                    FUN_7ffaf53157c0(0xe,param_1,param_3,&uStack_a68,1);
                                  }
                                }
                                else {
                                  FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf5558bf0,0x90);
                                  FUN_7ffaf5315db0(param_1,param_3,&uStack_a68,6);
                                  lVar3 = 7;
                                  do {
                                    auStack_a6f[lVar3] = 0;
                                    auStack_a6f[lVar3 + 1] = 0;
                                    auStack_a6f[lVar3 + 2] = 0;
                                    auStack_a6f[lVar3 + 3] = 0;
                                    auStack_a6f[lVar3 + 4] = 0;
                                    auStack_a6f[lVar3 + 5] = 0;
                                    auStack_a6f[lVar3 + 6] = 0;
                                    auStack_a6f[lVar3 + 7] = 0;
                                    lVar3 = lVar3 + 8;
                                  } while (lVar3 != 0x97);
                                }
                              }
                              else {
                                pcStack_a58 = FUN_7ffaf5009b90;
                                uStack_a68 = 0xf55766c6;
                                uStack_a64 = 0x7ffa;
                                uStack_a60 = 0xf558ed7b;
                                uStack_a5c = 0x7ffa;
                                FUN_7ffaf5315d30(param_1,param_3,&uStack_a68,1);
                              }
                            }
                            else {
                              FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf5558b10,0xc0);
                              FUN_7ffaf5315cd0(param_1,param_3,&uStack_a68);
                              lVar3 = 7;
                              do {
                                auStack_a6f[lVar3] = 0;
                                auStack_a6f[lVar3 + 1] = 0;
                                auStack_a6f[lVar3 + 2] = 0;
                                auStack_a6f[lVar3 + 3] = 0;
                                auStack_a6f[lVar3 + 4] = 0;
                                auStack_a6f[lVar3 + 5] = 0;
                                auStack_a6f[lVar3 + 6] = 0;
                                auStack_a6f[lVar3 + 7] = 0;
                                lVar3 = lVar3 + 8;
                              } while (lVar3 != 199);
                            }
                          }
                          else {
                            FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf55580c0,0xa50);
                            FUN_7ffaf5315c50(param_1,param_3,&uStack_a68,0x6e);
                            lVar3 = 7;
                            do {
                              auStack_a6f[lVar3] = 0;
                              auStack_a6f[lVar3 + 1] = 0;
                              auStack_a6f[lVar3 + 2] = 0;
                              auStack_a6f[lVar3 + 3] = 0;
                              auStack_a6f[lVar3 + 4] = 0;
                              auStack_a6f[lVar3 + 5] = 0;
                              auStack_a6f[lVar3 + 6] = 0;
                              auStack_a6f[lVar3 + 7] = 0;
                              lVar3 = lVar3 + 8;
                            } while (lVar3 != 0xa57);
                          }
                        }
                        else {
                          uStack_a48 = 0x7ffaf558ed7b;
                          pcStack_a40 = FUN_7ffaf4d9eaf0;
                          pcStack_a58 = FUN_7ffaf4d9e200;
                          uStack_a50 = 0x7ffaf5576a11;
                          uStack_a68 = 0xf55798bc;
                          uStack_a64 = 0x7ffa;
                          uStack_a60 = 0xf558ed7b;
                          uStack_a5c = 0x7ffa;
                          FUN_7ffaf5315b00(param_1,param_3,&uStack_a68,2);
                        }
                      }
                      else {
                        pcStack_a58 = FUN_7ffaf485f970;
                        uStack_a68 = 0xf55750df;
                        uStack_a64 = 0x7ffa;
                        uStack_a60 = 0xf558ee93;
                        uStack_a5c = 0x7ffa;
                        FUN_7ffaf5315580(0xc,param_1,param_3,&uStack_a68,1);
                      }
                    }
                    else {
                      pcStack_a28 = FUN_7ffaf4e8f540;
                      uStack_a38 = 0x7ffaf5577110;
                      uStack_a30 = 0x7ffaf558ec8b;
                      uStack_a48 = 0x7ffaf557986d;
                      pcStack_a40 = FUN_7ffaf4e8ed40;
                      pcStack_a58 = FUN_7ffaf4e8e1c0;
                      uStack_a50 = 0x7ffaf5575e1e;
                      uStack_a68 = 0xf55766c6;
                      uStack_a64 = 0x7ffa;
                      uStack_a60 = 0xf558ed7b;
                      uStack_a5c = 0x7ffa;
                      FUN_7ffaf5315bf0(param_1,param_3,&uStack_a68,3);
                    }
                  }
                  else {
                    FUN_7ffaf4791eb0(&uStack_a68,&UNK_7ffaf5557b80,0x498);
                    FUN_7ffaf5315580(8,param_1,param_3,&uStack_a68,0x31);
                    lVar3 = 7;
                    do {
                      auStack_a6f[lVar3] = 0;
                      auStack_a6f[lVar3 + 1] = 0;
                      auStack_a6f[lVar3 + 2] = 0;
                      auStack_a6f[lVar3 + 3] = 0;
                      auStack_a6f[lVar3 + 4] = 0;
                      auStack_a6f[lVar3 + 5] = 0;
                      auStack_a6f[lVar3 + 6] = 0;
                      auStack_a6f[lVar3 + 7] = 0;
                      lVar3 = lVar3 + 8;
                    } while (lVar3 != 0x49f);
                  }
                }
                else {
                  uStack_a18 = 0x7ffaf558ecdb;
                  pcStack_a10 = FUN_7ffaf4c11af0;
                  pcStack_a28 = FUN_7ffaf4c11670;
                  uStack_a20 = 0x7ffaf55750df;
                  uStack_a38 = 0x7ffaf5575da0;
                  uStack_a30 = 0x7ffaf558ee93;
                  uStack_a48 = 0x7ffaf558ec8b;
                  pcStack_a40 = FUN_7ffaf4c11470;
                  pcStack_a58 = FUN_7ffaf4c10ac0;
                  uStack_a50 = 0x7ffaf5577110;
                  uStack_a68 = 0xf55766c6;
                  uStack_a64 = 0x7ffa;
                  uStack_a60 = 0xf558ed7b;
                  uStack_a5c = 0x7ffa;
                  FUN_7ffaf5315b80(param_1,param_3,&uStack_a68,4);
                }
              }
              else {
                pcStack_a28 = FUN_7ffaf4ec0890;
                uStack_a38 = 0x7ffaf55796ac;
                uStack_a30 = 0x7ffaf558ee5f;
                uStack_a48 = 0x7ffaf557977a;
                pcStack_a40 = FUN_7ffaf4ec0410;
                pcStack_a58 = FUN_7ffaf4ebb9d0;
                uStack_a50 = 0x7ffaf55819cb;
                uStack_a68 = 0xf55766c6;
                uStack_a64 = 0x7ffa;
                uStack_a60 = 0xf558ed7b;
                uStack_a5c = 0x7ffa;
                FUN_7ffaf5315b00(param_1,param_3,&uStack_a68,3);
              }
            }
            else {
              pcStack_a28 = FUN_7ffaf502e670;
              uStack_a38 = 0x7ffaf557532d;
              uStack_a30 = 0x7ffaf558ee93;
              uStack_a48 = 0x7ffaf558f0ae;
              pcStack_a40 = FUN_7ffaf502e0f0;
              pcStack_a58 = FUN_7ffaf502dac0;
              uStack_a50 = 0x7ffaf557532d;
              uStack_a68 = 0xf557532d;
              uStack_a64 = 0x7ffa;
              uStack_a60 = 0xf558edd6;
              uStack_a5c = 0x7ffa;
              FUN_7ffaf53157c0(0,param_1,param_3,&uStack_a68,3);
            }
          }
          else {
            uStack_a48 = 0x7ffaf558eded;
            pcStack_a40 = FUN_7ffaf4b904e0;
            pcStack_a58 = FUN_7ffaf4b8ff00;
            uStack_a50 = 0x7ffaf557532d;
            uStack_a68 = 0xf557532d;
            uStack_a64 = 0x7ffa;
            uStack_a60 = 0xf558edd6;
            uStack_a5c = 0x7ffa;
            FUN_7ffaf5315670(8,param_1,param_3,&uStack_a68,2);
          }
        }
        else {
          pcStack_a58 = FUN_7ffaf480c720;
          uStack_a68 = 0xf557532d;
          uStack_a64 = 0x7ffa;
          uStack_a60 = 0xf558ec8b;
          uStack_a5c = 0x7ffa;
          FUN_7ffaf5315740(4,param_1,param_3,&uStack_a68,1);
        }
      }
      else {
        pcStack_a28 = FUN_7ffaf4f14e10;
        uStack_a38 = 0x7ffaf5575da0;
        uStack_a30 = 0x7ffaf558ec8b;
        uStack_a48 = 0x7ffaf558ee5f;
        pcStack_a40 = FUN_7ffaf4f14610;
        pcStack_a58 = FUN_7ffaf4f13c50;
        uStack_a50 = 0x7ffaf55796ac;
        uStack_a68 = 0xf55766c6;
        uStack_a64 = 0x7ffa;
        uStack_a60 = 0xf558ed7b;
        uStack_a5c = 0x7ffa;
        FUN_7ffaf5315a90(param_1,param_3,&uStack_a68);
      }
    }
    else {
      uStack_a18 = 0x7ffaf558ec8b;
      pcStack_a10 = FUN_7ffaf483cc70;
      pcStack_a28 = FUN_7ffaf483c380;
      uStack_a20 = 0x7ffaf55750df;
      uStack_a38 = 0x7ffaf55750df;
      uStack_a30 = 0x7ffaf558ee5f;
      uStack_a48 = 0x7ffaf558f0ae;
      pcStack_a40 = FUN_7ffaf483be30;
      pcStack_a58 = FUN_7ffaf483b7e0;
      uStack_a50 = 0x7ffaf557532d;
      uStack_a68 = 0xf557532d;
      uStack_a64 = 0x7ffa;
      uStack_a60 = 0xf558edd6;
      uStack_a5c = 0x7ffa;
      FUN_7ffaf5315740(2,param_1,param_3,&uStack_a68,4);
    }
  }
  else {
    pcStack_a58 = FUN_7ffaf51b3180;
    uStack_a68 = 0xf557532d;
    uStack_a64 = 0x7ffa;
    uStack_a60 = 0xf558ec8b;
    uStack_a5c = 0x7ffa;
    FUN_7ffaf5315a20(8,param_1,param_3,&uStack_a68,1);
  }
  return;
}


