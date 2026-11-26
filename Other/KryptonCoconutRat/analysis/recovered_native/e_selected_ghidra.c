// ===== 0x7ffaf57d4000 (SEL_7ffaf57d4000) =====

void SEL_7ffaf57d4000(undefined4 *param_1,undefined4 *param_2,undefined4 *param_3,
                     undefined4 *param_4)

{
  *param_1 = 0xccfd5365;
  *param_2 = 0xf7f86e57;
  *param_3 = 0x365833d9;
  *param_4 = 0x30b4d46c;
  return;
}


// ===== 0x7ffaf57d4020 (FUN_7ffaf57d4020) =====

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_7ffaf57d4020(longlong param_1,uint param_2,uint param_3,uint param_4,uint param_5,
                     uint param_6)

{
  byte *pbVar1;
  byte *pbVar2;
  short sVar3;
  short sVar4;
  short sVar5;
  short sVar6;
  short sVar7;
  short sVar8;
  short sVar9;
  short sVar10;
  short sVar11;
  short sVar12;
  short sVar13;
  short sVar14;
  short sVar15;
  char cVar19;
  char cVar18;
  char cVar17;
  char cVar16;
  char cVar27;
  char cVar26;
  char cVar25;
  char cVar24;
  char cVar23;
  char cVar22;
  char cVar21;
  char cVar20;
  char cVar31;
  char cVar30;
  char cVar29;
  char cVar28;
  byte bVar32;
  byte bVar33;
  byte bVar34;
  byte bVar35;
  byte bVar36;
  byte bVar37;
  byte bVar38;
  byte bVar39;
  byte bVar40;
  byte bVar41;
  byte bVar42;
  byte bVar43;
  byte bVar44;
  byte bVar45;
  byte bVar46;
  uint uVar47;
  uint uVar48;
  uint uVar49;
  ulonglong uVar50;
  int iVar51;
  uint uVar52;
  ulonglong uVar53;
  uint uVar54;
  uint uVar55;
  uint uVar60;
  uint uVar61;
  undefined1 auVar56 [16];
  undefined1 auVar57 [16];
  undefined1 auVar58 [16];
  undefined1 auVar59 [16];
  short sVar62;
  uint uVar63;
  undefined6 uVar64;
  undefined8 uVar65;
  undefined1 auVar66 [12];
  undefined1 auVar67 [14];
  undefined1 auVar68 [16];
  undefined4 uVar77;
  undefined1 auVar69 [16];
  undefined1 auVar70 [16];
  int iVar75;
  uint uVar78;
  undefined1 auVar71 [16];
  uint uVar76;
  uint uVar79;
  undefined1 auVar72 [16];
  undefined1 auVar73 [16];
  undefined1 auVar74 [16];
  short sVar80;
  uint uVar81;
  undefined4 uVar82;
  undefined6 uVar83;
  undefined8 uVar84;
  undefined1 auVar85 [12];
  undefined1 auVar86 [14];
  undefined1 auVar87 [16];
  undefined1 auVar88 [16];
  undefined1 auVar89 [16];
  int iVar92;
  uint uVar93;
  uint uVar94;
  undefined1 auVar90 [16];
  undefined1 auVar91 [16];
  uint uVar95;
  int iVar99;
  uint uVar101;
  undefined1 auVar96 [16];
  undefined1 auVar97 [16];
  uint uVar100;
  undefined1 auVar98 [16];
  uint uVar102;
  uint uVar103;
  uint uVar104;
  uint uVar105;
  undefined1 auVar106 [16];
  ulonglong uVar107;
  int iVar108;
  uint uVar113;
  uint uVar115;
  undefined1 auVar109 [16];
  undefined1 auVar110 [16];
  undefined1 auVar111 [16];
  uint uVar114;
  undefined1 auVar112 [16];
  uint uVar116;
  uint uVar117;
  uint uVar118;
  uint uVar119;
  undefined1 auVar120 [16];
  undefined1 auVar121 [16];
  short sVar122;
  uint uVar123;
  uint uVar127;
  uint uVar128;
  uint uVar129;
  undefined1 auVar124 [16];
  undefined1 auVar125 [16];
  undefined1 auVar126 [16];
  undefined1 auVar130 [16];
  undefined1 auVar131 [16];
  undefined1 auVar132 [16];
  undefined1 auVar133 [16];
  undefined1 auVar134 [16];
  uint uVar135;
  uint uVar136;
  uint uVar137;
  uint uVar138;
  
  uVar49 = _UNK_7ffaf555f57c;
  uVar48 = _UNK_7ffaf555f578;
  uVar47 = _UNK_7ffaf555f574;
  uVar52 = _UNK_7ffaf555f570;
  if (param_2 == 0) {
    return;
  }
  uVar54 = param_5 | 1;
  if (param_2 < 4) {
    uVar50 = 0;
  }
  else {
    if (param_2 < 0x10) {
      uVar53 = 0;
    }
    else {
      uVar50 = (ulonglong)(param_2 & 0xfffffff0);
      auVar106._4_4_ = param_3;
      auVar106._0_4_ = param_3;
      auVar106._8_4_ = param_3;
      auVar106._12_4_ = param_3;
      uVar107 = CONCAT44(param_5,param_5) | 0x100000001;
      uVar53 = 0;
      uVar123 = _UNK_7ffaf555f550;
      uVar127 = _UNK_7ffaf555f554;
      uVar128 = _UNK_7ffaf555f558;
      uVar129 = _UNK_7ffaf555f55c;
      uVar105 = _UNK_7ffaf555f540;
      uVar102 = _UNK_7ffaf555f544;
      uVar103 = _UNK_7ffaf555f548;
      uVar104 = _UNK_7ffaf555f54c;
      uVar116 = _UNK_7ffaf555f530;
      uVar117 = _UNK_7ffaf555f534;
      uVar118 = _UNK_7ffaf555f538;
      uVar119 = _UNK_7ffaf555f53c;
      uVar135 = _UNK_7ffaf555f520;
      uVar136 = _UNK_7ffaf555f524;
      uVar137 = _UNK_7ffaf555f528;
      uVar138 = _UNK_7ffaf555f52c;
      do {
        auVar109._0_4_ = (uVar135 * 2 & uVar52) + (uVar135 ^ _UNK_7ffaf555f560);
        auVar109._4_4_ = (uVar136 * 2 & uVar47) + (uVar136 ^ _UNK_7ffaf555f564);
        auVar109._8_4_ = (uVar137 * 2 & uVar48) + (uVar137 ^ _UNK_7ffaf555f568);
        auVar109._12_4_ = (uVar138 * 2 & uVar49) + (uVar138 ^ _UNK_7ffaf555f56c);
        auVar68._0_4_ = (uVar116 * 2 & uVar52) + (uVar116 ^ _UNK_7ffaf555f560);
        auVar68._4_4_ = (uVar117 * 2 & uVar47) + (uVar117 ^ _UNK_7ffaf555f564);
        auVar68._8_4_ = (uVar118 * 2 & uVar48) + (uVar118 ^ _UNK_7ffaf555f568);
        auVar68._12_4_ = (uVar119 * 2 & uVar49) + (uVar119 ^ _UNK_7ffaf555f56c);
        auVar120._0_4_ = (uVar105 * 2 & uVar52) + (uVar105 ^ _UNK_7ffaf555f560);
        auVar120._4_4_ = (uVar102 * 2 & uVar47) + (uVar102 ^ _UNK_7ffaf555f564);
        auVar120._8_4_ = (uVar103 * 2 & uVar48) + (uVar103 ^ _UNK_7ffaf555f568);
        auVar120._12_4_ = (uVar104 * 2 & uVar49) + (uVar104 ^ _UNK_7ffaf555f56c);
        auVar56._0_4_ = (uVar123 * 2 & uVar52) + (uVar123 ^ _UNK_7ffaf555f560);
        auVar56._4_4_ = (uVar127 * 2 & uVar47) + (uVar127 ^ _UNK_7ffaf555f564);
        auVar56._8_4_ = (uVar128 * 2 & uVar48) + (uVar128 ^ _UNK_7ffaf555f568);
        auVar56._12_4_ = (uVar129 * 2 & uVar49) + (uVar129 ^ _UNK_7ffaf555f56c);
        auVar87._4_4_ = auVar109._4_4_;
        auVar87._0_4_ = auVar109._4_4_;
        auVar87._8_4_ = auVar109._12_4_;
        auVar87._12_4_ = auVar109._12_4_;
        uVar77 = (undefined4)((auVar109._8_8_ & 0xffffffff) * (ulonglong)param_4);
        auVar96._4_4_ = uVar77;
        auVar96._0_4_ = auVar109._0_4_ * param_4;
        auVar96._8_4_ = uVar77;
        auVar96._12_4_ = (int)((auVar87._8_8_ & 0xffffffff) * (ulonglong)param_4);
        auVar97._8_8_ = auVar96._8_8_;
        auVar97._4_4_ = auVar109._4_4_ * param_4;
        auVar97._0_4_ = auVar109._0_4_ * param_4;
        auVar130._4_4_ = auVar68._4_4_;
        auVar130._0_4_ = auVar68._4_4_;
        auVar130._8_4_ = auVar68._12_4_;
        auVar130._12_4_ = auVar68._12_4_;
        uVar77 = (undefined4)((auVar68._8_8_ & 0xffffffff) * (ulonglong)param_4);
        auVar88._4_4_ = uVar77;
        auVar88._0_4_ = auVar68._0_4_ * param_4;
        auVar88._8_4_ = uVar77;
        auVar88._12_4_ = (int)((auVar130._8_8_ & 0xffffffff) * (ulonglong)param_4);
        auVar89._8_8_ = auVar88._8_8_;
        auVar89._4_4_ = auVar68._4_4_ * param_4;
        auVar89._0_4_ = auVar68._0_4_ * param_4;
        auVar131._4_4_ = auVar120._4_4_;
        auVar131._0_4_ = auVar120._4_4_;
        auVar131._8_4_ = auVar120._12_4_;
        auVar131._12_4_ = auVar120._12_4_;
        uVar77 = (undefined4)((auVar120._8_8_ & 0xffffffff) * (ulonglong)param_4);
        auVar69._4_4_ = uVar77;
        auVar69._0_4_ = auVar120._0_4_ * param_4;
        auVar69._8_4_ = uVar77;
        auVar69._12_4_ = (int)((auVar131._8_8_ & 0xffffffff) * (ulonglong)param_4);
        auVar70._8_8_ = auVar69._8_8_;
        auVar70._4_4_ = auVar120._4_4_ * param_4;
        auVar70._0_4_ = auVar120._0_4_ * param_4;
        auVar121._4_4_ = auVar56._4_4_;
        auVar121._0_4_ = auVar56._4_4_;
        auVar121._8_4_ = auVar56._12_4_;
        auVar121._12_4_ = auVar56._12_4_;
        auVar58._0_4_ = auVar56._0_4_ * param_4;
        auVar57._8_4_ = (undefined4)((auVar56._8_8_ & 0xffffffff) * (ulonglong)param_4);
        auVar57._4_4_ = auVar57._8_4_;
        auVar57._0_4_ = auVar58._0_4_;
        auVar57._12_4_ = (int)((auVar121._8_8_ & 0xffffffff) * (ulonglong)param_4);
        auVar58._8_8_ = auVar57._8_8_;
        auVar58._4_4_ = auVar56._4_4_ * param_4;
        auVar58 = auVar58 ^ auVar106;
        auVar70 = auVar70 ^ auVar106;
        auVar89 = auVar89 ^ auVar106;
        auVar97 = auVar97 ^ auVar106;
        iVar99 = auVar97._4_4_;
        auVar110._4_4_ = iVar99;
        auVar110._0_4_ = iVar99;
        auVar110._8_4_ = auVar97._12_4_;
        auVar110._12_4_ = auVar97._12_4_;
        uVar95 = (uint)((ulonglong)auVar97._0_4_ * (uVar107 & 0xffffffff));
        uVar101 = (uint)((auVar97._8_8_ & 0xffffffff) * (ulonglong)uVar54);
        iVar108 = (int)(uVar107 >> 0x20);
        uVar113 = (uint)((auVar110._8_8_ & 0xffffffff) * (ulonglong)uVar54);
        iVar92 = auVar89._4_4_;
        auVar111._4_4_ = iVar92;
        auVar111._0_4_ = iVar92;
        auVar111._8_4_ = auVar89._12_4_;
        auVar111._12_4_ = auVar89._12_4_;
        uVar81 = (uint)((ulonglong)auVar89._0_4_ * (uVar107 & 0xffffffff));
        uVar94 = (uint)((auVar89._8_8_ & 0xffffffff) * (ulonglong)uVar54);
        uVar114 = (uint)((auVar111._8_8_ & 0xffffffff) * (ulonglong)uVar54);
        iVar75 = auVar70._4_4_;
        auVar112._4_4_ = iVar75;
        auVar112._0_4_ = iVar75;
        auVar112._8_4_ = auVar70._12_4_;
        auVar112._12_4_ = auVar70._12_4_;
        uVar63 = (uint)((ulonglong)auVar70._0_4_ * (uVar107 & 0xffffffff));
        uVar78 = (uint)((auVar70._8_8_ & 0xffffffff) * (ulonglong)uVar54);
        uVar115 = (uint)((auVar112._8_8_ & 0xffffffff) * (ulonglong)uVar54);
        iVar51 = auVar58._4_4_;
        auVar71._4_4_ = iVar51;
        auVar71._0_4_ = iVar51;
        auVar71._8_4_ = auVar58._12_4_;
        auVar71._12_4_ = auVar58._12_4_;
        uVar55 = (uint)((ulonglong)auVar58._0_4_ * (uVar107 & 0xffffffff));
        uVar61 = (uint)((auVar58._8_8_ & 0xffffffff) * (ulonglong)uVar54);
        uVar79 = (uint)((auVar71._8_8_ & 0xffffffff) * (ulonglong)uVar54);
        uVar95 = uVar95 >> 0x10 ^ uVar95;
        uVar60 = (uint)(iVar99 * iVar108) >> 0x10 ^ iVar99 * iVar108;
        uVar101 = uVar101 >> 0x10 ^ uVar101;
        uVar113 = uVar113 >> 0x10 ^ uVar113;
        uVar81 = uVar81 >> 0x10 ^ uVar81;
        uVar76 = (uint)(iVar92 * iVar108) >> 0x10 ^ iVar92 * iVar108;
        uVar94 = uVar94 >> 0x10 ^ uVar94;
        uVar114 = uVar114 >> 0x10 ^ uVar114;
        uVar63 = uVar63 >> 0x10 ^ uVar63;
        uVar100 = (uint)(iVar75 * iVar108) >> 0x10 ^ iVar75 * iVar108;
        uVar78 = uVar78 >> 0x10 ^ uVar78;
        uVar115 = uVar115 >> 0x10 ^ uVar115;
        uVar55 = uVar55 >> 0x10 ^ uVar55;
        uVar93 = (uint)(iVar51 * iVar108) >> 0x10 ^ iVar51 * iVar108;
        uVar61 = uVar61 >> 0x10 ^ uVar61;
        uVar79 = uVar79 >> 0x10 ^ uVar79;
        auVar90._0_4_ = (uVar55 & param_6) * 2 + (uVar55 ^ param_6);
        auVar90._4_4_ = (uVar93 & param_6) * 2 + (uVar93 ^ param_6);
        auVar90._8_4_ = (uVar61 & param_6) * 2 + (uVar61 ^ param_6);
        auVar90._12_4_ = (uVar79 & param_6) * 2 + (uVar79 ^ param_6);
        auVar98._0_4_ = (uVar63 & param_6) * 2 + (uVar63 ^ param_6);
        auVar98._4_4_ = (uVar100 & param_6) * 2 + (uVar100 ^ param_6);
        auVar98._8_4_ = (uVar78 & param_6) * 2 + (uVar78 ^ param_6);
        auVar98._12_4_ = (uVar115 & param_6) * 2 + (uVar115 ^ param_6);
        auVar72._0_4_ = (uVar81 & param_6) * 2 + (uVar81 ^ param_6);
        auVar72._4_4_ = (uVar76 & param_6) * 2 + (uVar76 ^ param_6);
        auVar72._8_4_ = (uVar94 & param_6) * 2 + (uVar94 ^ param_6);
        auVar72._12_4_ = (uVar114 & param_6) * 2 + (uVar114 ^ param_6);
        auVar59._0_4_ = (uVar95 & param_6) * 2 + (uVar95 ^ param_6);
        auVar59._4_4_ = (uVar60 & param_6) * 2 + (uVar60 ^ param_6);
        auVar59._8_4_ = (uVar101 & param_6) * 2 + (uVar101 ^ param_6);
        auVar59._12_4_ = (uVar113 & param_6) * 2 + (uVar113 ^ param_6);
        auVar90 = auVar90 & _UNK_7ffaf555f590;
        auVar98 = auVar98 & _UNK_7ffaf555f590;
        sVar3 = auVar90._0_2_;
        cVar16 = (0 < sVar3) * (sVar3 < 0x100) * auVar90[0] - (0xff < sVar3);
        sVar3 = auVar90._2_2_;
        sVar80 = CONCAT11((0 < sVar3) * (sVar3 < 0x100) * auVar90[2] - (0xff < sVar3),cVar16);
        sVar3 = auVar90._4_2_;
        cVar28 = (0 < sVar3) * (sVar3 < 0x100) * auVar90[4] - (0xff < sVar3);
        sVar3 = auVar90._6_2_;
        uVar82 = CONCAT13((0 < sVar3) * (sVar3 < 0x100) * auVar90[6] - (0xff < sVar3),
                          CONCAT12(cVar28,sVar80));
        sVar3 = auVar90._8_2_;
        cVar29 = (0 < sVar3) * (sVar3 < 0x100) * auVar90[8] - (0xff < sVar3);
        sVar3 = auVar90._10_2_;
        uVar83 = CONCAT15((0 < sVar3) * (sVar3 < 0x100) * auVar90[10] - (0xff < sVar3),
                          CONCAT14(cVar29,uVar82));
        sVar3 = auVar90._12_2_;
        cVar30 = (0 < sVar3) * (sVar3 < 0x100) * auVar90[0xc] - (0xff < sVar3);
        sVar3 = auVar90._14_2_;
        uVar84 = CONCAT17((0 < sVar3) * (sVar3 < 0x100) * auVar90[0xe] - (0xff < sVar3),
                          CONCAT16(cVar30,uVar83));
        sVar3 = auVar98._0_2_;
        cVar31 = (0 < sVar3) * (sVar3 < 0x100) * auVar98[0] - (0xff < sVar3);
        sVar3 = auVar98._2_2_;
        auVar85._0_10_ =
             CONCAT19((0 < sVar3) * (sVar3 < 0x100) * auVar98[2] - (0xff < sVar3),
                      CONCAT18(cVar31,uVar84));
        sVar3 = auVar98._4_2_;
        cVar17 = (0 < sVar3) * (sVar3 < 0x100) * auVar98[4] - (0xff < sVar3);
        auVar85[10] = cVar17;
        sVar3 = auVar98._6_2_;
        auVar85[0xb] = (0 < sVar3) * (sVar3 < 0x100) * auVar98[6] - (0xff < sVar3);
        sVar3 = auVar98._8_2_;
        cVar18 = (0 < sVar3) * (sVar3 < 0x100) * auVar98[8] - (0xff < sVar3);
        auVar86[0xc] = cVar18;
        auVar86._0_12_ = auVar85;
        sVar3 = auVar98._10_2_;
        auVar86[0xd] = (0 < sVar3) * (sVar3 < 0x100) * auVar98[10] - (0xff < sVar3);
        sVar3 = auVar98._12_2_;
        cVar19 = (0 < sVar3) * (sVar3 < 0x100) * auVar98[0xc] - (0xff < sVar3);
        auVar91[0xe] = cVar19;
        auVar91._0_14_ = auVar86;
        sVar3 = auVar98._14_2_;
        auVar91[0xf] = (0 < sVar3) * (sVar3 < 0x100) * auVar98[0xe] - (0xff < sVar3);
        auVar72 = auVar72 & _UNK_7ffaf555f590;
        auVar59 = auVar59 & _UNK_7ffaf555f590;
        sVar3 = auVar72._0_2_;
        cVar20 = (0 < sVar3) * (sVar3 < 0x100) * auVar72[0] - (0xff < sVar3);
        sVar3 = auVar72._2_2_;
        sVar62 = CONCAT11((0 < sVar3) * (sVar3 < 0x100) * auVar72[2] - (0xff < sVar3),cVar20);
        sVar3 = auVar72._4_2_;
        cVar21 = (0 < sVar3) * (sVar3 < 0x100) * auVar72[4] - (0xff < sVar3);
        sVar3 = auVar72._6_2_;
        uVar77 = CONCAT13((0 < sVar3) * (sVar3 < 0x100) * auVar72[6] - (0xff < sVar3),
                          CONCAT12(cVar21,sVar62));
        sVar3 = auVar72._8_2_;
        cVar22 = (0 < sVar3) * (sVar3 < 0x100) * auVar72[8] - (0xff < sVar3);
        sVar3 = auVar72._10_2_;
        uVar64 = CONCAT15((0 < sVar3) * (sVar3 < 0x100) * auVar72[10] - (0xff < sVar3),
                          CONCAT14(cVar22,uVar77));
        sVar3 = auVar72._12_2_;
        cVar23 = (0 < sVar3) * (sVar3 < 0x100) * auVar72[0xc] - (0xff < sVar3);
        sVar3 = auVar72._14_2_;
        uVar65 = CONCAT17((0 < sVar3) * (sVar3 < 0x100) * auVar72[0xe] - (0xff < sVar3),
                          CONCAT16(cVar23,uVar64));
        sVar3 = auVar59._0_2_;
        cVar24 = (0 < sVar3) * (sVar3 < 0x100) * auVar59[0] - (0xff < sVar3);
        sVar3 = auVar59._2_2_;
        auVar66._0_10_ =
             CONCAT19((0 < sVar3) * (sVar3 < 0x100) * auVar59[2] - (0xff < sVar3),
                      CONCAT18(cVar24,uVar65));
        sVar3 = auVar59._4_2_;
        cVar25 = (0 < sVar3) * (sVar3 < 0x100) * auVar59[4] - (0xff < sVar3);
        auVar66[10] = cVar25;
        sVar3 = auVar59._6_2_;
        auVar66[0xb] = (0 < sVar3) * (sVar3 < 0x100) * auVar59[6] - (0xff < sVar3);
        sVar3 = auVar59._8_2_;
        cVar26 = (0 < sVar3) * (sVar3 < 0x100) * auVar59[8] - (0xff < sVar3);
        auVar67[0xc] = cVar26;
        auVar67._0_12_ = auVar66;
        sVar3 = auVar59._10_2_;
        auVar67[0xd] = (0 < sVar3) * (sVar3 < 0x100) * auVar59[10] - (0xff < sVar3);
        sVar3 = auVar59._12_2_;
        cVar27 = (0 < sVar3) * (sVar3 < 0x100) * auVar59[0xc] - (0xff < sVar3);
        auVar73[0xe] = cVar27;
        auVar73._0_14_ = auVar67;
        sVar3 = auVar59._14_2_;
        auVar73[0xf] = (0 < sVar3) * (sVar3 < 0x100) * auVar59[0xe] - (0xff < sVar3);
        sVar3 = (short)((uint)uVar82 >> 0x10);
        sVar4 = (short)((uint6)uVar83 >> 0x20);
        sVar5 = (short)((ulonglong)uVar84 >> 0x30);
        sVar122 = (short)((unkuint10)auVar85._0_10_ >> 0x40);
        sVar6 = auVar85._10_2_;
        sVar7 = auVar86._12_2_;
        sVar8 = auVar91._14_2_;
        sVar9 = (short)((uint)uVar77 >> 0x10);
        sVar10 = (short)((uint6)uVar64 >> 0x20);
        sVar11 = (short)((ulonglong)uVar65 >> 0x30);
        sVar12 = (short)((unkuint10)auVar66._0_10_ >> 0x40);
        sVar13 = auVar66._10_2_;
        sVar14 = auVar67._12_2_;
        sVar15 = auVar73._14_2_;
        pbVar1 = (byte *)(param_1 + uVar53);
        bVar32 = pbVar1[1];
        bVar33 = pbVar1[2];
        bVar34 = pbVar1[3];
        bVar35 = pbVar1[4];
        bVar36 = pbVar1[5];
        bVar37 = pbVar1[6];
        bVar38 = pbVar1[7];
        bVar39 = pbVar1[8];
        bVar40 = pbVar1[9];
        bVar41 = pbVar1[10];
        bVar42 = pbVar1[0xb];
        bVar43 = pbVar1[0xc];
        bVar44 = pbVar1[0xd];
        bVar45 = pbVar1[0xe];
        bVar46 = pbVar1[0xf];
        pbVar2 = (byte *)(param_1 + uVar53);
        *pbVar2 = (0 < sVar80) * (sVar80 < 0x100) * cVar16 - (0xff < sVar80) ^ *pbVar1;
        pbVar2[1] = (0 < sVar3) * (sVar3 < 0x100) * cVar28 - (0xff < sVar3) ^ bVar32;
        pbVar2[2] = (0 < sVar4) * (sVar4 < 0x100) * cVar29 - (0xff < sVar4) ^ bVar33;
        pbVar2[3] = (0 < sVar5) * (sVar5 < 0x100) * cVar30 - (0xff < sVar5) ^ bVar34;
        pbVar2[4] = (0 < sVar122) * (sVar122 < 0x100) * cVar31 - (0xff < sVar122) ^ bVar35;
        pbVar2[5] = (0 < sVar6) * (sVar6 < 0x100) * cVar17 - (0xff < sVar6) ^ bVar36;
        pbVar2[6] = (0 < sVar7) * (sVar7 < 0x100) * cVar18 - (0xff < sVar7) ^ bVar37;
        pbVar2[7] = (0 < sVar8) * (sVar8 < 0x100) * cVar19 - (0xff < sVar8) ^ bVar38;
        pbVar2[8] = (0 < sVar62) * (sVar62 < 0x100) * cVar20 - (0xff < sVar62) ^ bVar39;
        pbVar2[9] = (0 < sVar9) * (sVar9 < 0x100) * cVar21 - (0xff < sVar9) ^ bVar40;
        pbVar2[10] = (0 < sVar10) * (sVar10 < 0x100) * cVar22 - (0xff < sVar10) ^ bVar41;
        pbVar2[0xb] = (0 < sVar11) * (sVar11 < 0x100) * cVar23 - (0xff < sVar11) ^ bVar42;
        pbVar2[0xc] = (0 < sVar12) * (sVar12 < 0x100) * cVar24 - (0xff < sVar12) ^ bVar43;
        pbVar2[0xd] = (0 < sVar13) * (sVar13 < 0x100) * cVar25 - (0xff < sVar13) ^ bVar44;
        pbVar2[0xe] = (0 < sVar14) * (sVar14 < 0x100) * cVar26 - (0xff < sVar14) ^ bVar45;
        pbVar2[0xf] = (0 < sVar15) * (sVar15 < 0x100) * cVar27 - (0xff < sVar15) ^ bVar46;
        uVar53 = uVar53 + 0x10;
        uVar123 = uVar123 + _UNK_7ffaf555f580;
        uVar127 = uVar127 + _UNK_7ffaf555f584;
        uVar128 = uVar128 + _UNK_7ffaf555f588;
        uVar129 = uVar129 + _UNK_7ffaf555f58c;
        uVar105 = uVar105 + _UNK_7ffaf555f580;
        uVar102 = uVar102 + _UNK_7ffaf555f584;
        uVar103 = uVar103 + _UNK_7ffaf555f588;
        uVar104 = uVar104 + _UNK_7ffaf555f58c;
        uVar116 = uVar116 + _UNK_7ffaf555f580;
        uVar117 = uVar117 + _UNK_7ffaf555f584;
        uVar118 = uVar118 + _UNK_7ffaf555f588;
        uVar119 = uVar119 + _UNK_7ffaf555f58c;
        uVar135 = uVar135 + _UNK_7ffaf555f580;
        uVar136 = uVar136 + _UNK_7ffaf555f584;
        uVar137 = uVar137 + _UNK_7ffaf555f588;
        uVar138 = uVar138 + _UNK_7ffaf555f58c;
      } while (uVar50 != uVar53);
      if ((param_2 & 0xfffffff0) == param_2) {
        return;
      }
      uVar53 = uVar50;
      if ((param_2 & 0xc) == 0) goto code_r0x7ffaf57d4505;
    }
    iVar99 = _UNK_7ffaf555f5ac;
    iVar92 = _UNK_7ffaf555f5a8;
    iVar75 = _UNK_7ffaf555f5a4;
    iVar51 = _UNK_7ffaf555f5a0;
    auVar106 = _UNK_7ffaf555f590;
    uVar129 = _UNK_7ffaf555f57c;
    uVar128 = _UNK_7ffaf555f578;
    uVar127 = _UNK_7ffaf555f574;
    uVar123 = _UNK_7ffaf555f570;
    uVar49 = _UNK_7ffaf555f56c;
    uVar48 = _UNK_7ffaf555f568;
    uVar47 = _UNK_7ffaf555f564;
    uVar52 = _UNK_7ffaf555f560;
    uVar50 = (ulonglong)(param_2 & 0xfffffffc);
    uVar105 = (uint)uVar53;
    uVar102 = uVar105 | _UNK_7ffaf555f550;
    uVar103 = uVar105 | _UNK_7ffaf555f554;
    uVar104 = uVar105 | _UNK_7ffaf555f558;
    uVar105 = uVar105 | _UNK_7ffaf555f55c;
    auVar74._4_4_ = param_3;
    auVar74._0_4_ = param_3;
    auVar74._8_4_ = param_3;
    auVar74._12_4_ = param_3;
    do {
      auVar132._0_4_ = (uVar102 * 2 & uVar123) + (uVar102 ^ uVar52);
      auVar132._4_4_ = (uVar103 * 2 & uVar127) + (uVar103 ^ uVar47);
      auVar132._8_4_ = (uVar104 * 2 & uVar128) + (uVar104 ^ uVar48);
      auVar132._12_4_ = (uVar105 * 2 & uVar129) + (uVar105 ^ uVar49);
      auVar124._4_4_ = auVar132._4_4_;
      auVar124._0_4_ = auVar132._4_4_;
      auVar124._8_4_ = auVar132._12_4_;
      auVar124._12_4_ = auVar132._12_4_;
      auVar134._0_4_ = auVar132._0_4_ * param_4;
      auVar133._8_4_ = (undefined4)((auVar132._8_8_ & 0xffffffff) * (ulonglong)param_4);
      auVar133._4_4_ = auVar133._8_4_;
      auVar133._0_4_ = auVar134._0_4_;
      auVar133._12_4_ = (int)((auVar124._8_8_ & 0xffffffff) * (ulonglong)param_4);
      auVar134._8_8_ = auVar133._8_8_;
      auVar134._4_4_ = auVar132._4_4_ * param_4;
      auVar134 = auVar134 ^ auVar74;
      iVar108 = auVar134._4_4_;
      auVar125._4_4_ = iVar108;
      auVar125._0_4_ = iVar108;
      auVar125._8_4_ = auVar134._12_4_;
      auVar125._12_4_ = auVar134._12_4_;
      uVar116 = auVar134._0_4_ * uVar54;
      uVar119 = (uint)((auVar134._8_8_ & 0xffffffff) * (ulonglong)uVar54);
      uVar118 = (uint)((auVar125._8_8_ & 0xffffffff) * (ulonglong)uVar54);
      uVar116 = uVar116 >> 0x10 ^ uVar116;
      uVar117 = iVar108 * uVar54 >> 0x10 ^ iVar108 * uVar54;
      uVar119 = uVar119 >> 0x10 ^ uVar119;
      uVar118 = uVar118 >> 0x10 ^ uVar118;
      auVar126._0_4_ = (uVar116 & param_6) * 2 + (uVar116 ^ param_6);
      auVar126._4_4_ = (uVar117 & param_6) * 2 + (uVar117 ^ param_6);
      auVar126._8_4_ = (uVar119 & param_6) * 2 + (uVar119 ^ param_6);
      auVar126._12_4_ = (uVar118 & param_6) * 2 + (uVar118 ^ param_6);
      auVar126 = auVar126 & auVar106;
      sVar3 = auVar126._0_2_;
      cVar28 = (0 < sVar3) * (sVar3 < 0x100) * auVar126[0] - (0xff < sVar3);
      sVar3 = auVar126._2_2_;
      sVar122 = CONCAT11((0 < sVar3) * (sVar3 < 0x100) * auVar126[2] - (0xff < sVar3),cVar28);
      sVar3 = auVar126._4_2_;
      cVar29 = (0 < sVar3) * (sVar3 < 0x100) * auVar126[4] - (0xff < sVar3);
      sVar3 = auVar126._6_2_;
      uVar77 = CONCAT13((0 < sVar3) * (sVar3 < 0x100) * auVar126[6] - (0xff < sVar3),
                        CONCAT12(cVar29,sVar122));
      sVar3 = auVar126._8_2_;
      cVar30 = (0 < sVar3) * (sVar3 < 0x100) * auVar126[8] - (0xff < sVar3);
      sVar3 = auVar126._10_2_;
      uVar64 = CONCAT15((0 < sVar3) * (sVar3 < 0x100) * auVar126[10] - (0xff < sVar3),
                        CONCAT14(cVar30,uVar77));
      sVar3 = auVar126._12_2_;
      cVar31 = (0 < sVar3) * (sVar3 < 0x100) * auVar126[0xc] - (0xff < sVar3);
      sVar5 = auVar126._14_2_;
      sVar3 = (short)((uint)uVar77 >> 0x10);
      sVar4 = (short)((uint6)uVar64 >> 0x20);
      sVar5 = (short)(CONCAT17((0 < sVar5) * (sVar5 < 0x100) * auVar126[0xe] - (0xff < sVar5),
                               CONCAT16(cVar31,uVar64)) >> 0x30);
      *(uint *)(param_1 + uVar53) =
           *(uint *)(param_1 + uVar53) ^
           CONCAT13((0 < sVar5) * (sVar5 < 0x100) * cVar31 - (0xff < sVar5),
                    CONCAT12((0 < sVar4) * (sVar4 < 0x100) * cVar30 - (0xff < sVar4),
                             CONCAT11((0 < sVar3) * (sVar3 < 0x100) * cVar29 - (0xff < sVar3),
                                      (0 < sVar122) * (sVar122 < 0x100) * cVar28 - (0xff < sVar122))
                            ));
      uVar53 = uVar53 + 4;
      uVar102 = uVar102 + iVar51;
      uVar103 = uVar103 + iVar75;
      uVar104 = uVar104 + iVar92;
      uVar105 = uVar105 + iVar99;
    } while (uVar50 != uVar53);
    if ((param_2 & 0xfffffffc) == param_2) {
      return;
    }
  }
code_r0x7ffaf57d4505:
  uVar52 = 0;
  do {
    iVar51 = (((uVar52 & 2) + ((uint)uVar50 ^ 1)) * param_4 ^ param_3) * uVar54;
    bVar32 = (byte)((uint)iVar51 >> 0x10) ^ (byte)iVar51;
    *(byte *)(param_1 + uVar50) =
         *(byte *)(param_1 + uVar50) ^ (bVar32 ^ (byte)param_6) + (bVar32 & (byte)param_6) * '\x02';
    uVar50 = uVar50 + 1;
    uVar52 = uVar52 + 2;
  } while (param_2 != uVar50);
  return;
}


// ===== 0x7ffaf57d45a0 (FUN_7ffaf57d45a0) =====

bool FUN_7ffaf57d45a0(void)

{
  int iVar1;
  
  iVar1 = IsDebuggerPresent();
  return iVar1 != 0;
}


// ===== 0x7ffaf57d45c0 (FUN_7ffaf57d45c0) =====

void FUN_7ffaf57d45c0(void)

{
  undefined8 uVar1;
  
  uVar1 = GetCurrentProcess();
                    /* WARNING: Could not recover jumptable at 0x7ffaf57d45d6. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  TerminateProcess(uVar1,0xdead);
  return;
}


// ===== 0x7ffaf57d45e0 (FUN_7ffaf57d45e0) =====

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_7ffaf57d45e0(void)

{
  int iVar1;
  char cVar2;
  int iVar3;
  undefined8 uVar4;
  undefined *puVar5;
  int iStack_28;
  undefined4 uStack_24;
  undefined4 uStack_20;
  undefined4 uStack_1c;
  undefined4 uStack_18;
  undefined4 uStack_14;
  
  iVar1 = iRam00007ffaf57d500c;
  if (_DAT_7ffaf57d5000 == 0x4a564d5450414b31) {
    if ((iRam00007ffaf57d5008 == 1) &&
       ((iRam00007ffaf57d5008 * iRam00007ffaf57d5008 - iRam00007ffaf57d5008 & 1U) == 0)) {
      iStack_28 = iRam00007ffaf57d500c;
      if ((iRam00007ffaf57d500c != 0) &&
         ((iRam00007ffaf57d500c * iRam00007ffaf57d500c - iRam00007ffaf57d500c & 1U) == 0)) {
        cVar2 = FUN_7ffaf57d45a0();
        if (cVar2 != '\0') {
          FUN_7ffaf57d45c0();
        }
        puVar5 = &DAT_7ffaf57d5000 + lRam00007ffaf57d5010;
        SEL_7ffaf57d4000(&iStack_28,&uStack_14,&uStack_18,&uStack_1c);
        uStack_24 = 0;
        iVar3 = VirtualProtect(puVar5,iVar1,0x40,&uStack_24);
        if (iVar3 != 0) {
          FUN_7ffaf57d4020(puVar5,iVar1,iStack_28,uStack_14,uStack_18,uStack_1c);
          uStack_20 = 0;
          VirtualProtect(puVar5,iVar1,uStack_24,&uStack_20);
          uVar4 = GetCurrentProcess();
          FlushInstructionCache(uVar4,puVar5,iVar1);
          iRam00007ffaf57d5008 = 2;
        }
      }
    }
  }
  return;
}


// ===== 0x7ffaf57d4720 (SEL_7ffaf57d4720) =====

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void SEL_7ffaf57d4720(undefined8 param_1,int param_2)

{
  int iVar1;
  char cVar2;
  int iVar3;
  undefined8 uVar4;
  undefined *puVar5;
  int iStack_28;
  undefined4 uStack_24;
  undefined4 uStack_20;
  undefined4 uStack_1c;
  undefined4 uStack_18;
  undefined4 uStack_14;
  
  iVar1 = iRam00007ffaf57d500c;
  if (param_2 != 1) {
    return;
  }
  if (_DAT_7ffaf57d5000 == 0x4a564d5450414b31) {
    if ((iRam00007ffaf57d5008 == 1) &&
       ((iRam00007ffaf57d5008 * iRam00007ffaf57d5008 - iRam00007ffaf57d5008 & 1U) == 0)) {
      iStack_28 = iRam00007ffaf57d500c;
      if ((iRam00007ffaf57d500c != 0) &&
         ((iRam00007ffaf57d500c * iRam00007ffaf57d500c - iRam00007ffaf57d500c & 1U) == 0)) {
        cVar2 = FUN_7ffaf57d45a0();
        if (cVar2 != '\0') {
          FUN_7ffaf57d45c0();
        }
        puVar5 = &DAT_7ffaf57d5000 + lRam00007ffaf57d5010;
        SEL_7ffaf57d4000(&iStack_28,&uStack_14,&uStack_18,&uStack_1c);
        uStack_24 = 0;
        iVar3 = VirtualProtect(puVar5,iVar1,0x40,&uStack_24);
        if (iVar3 != 0) {
          FUN_7ffaf57d4020(puVar5,iVar1,iStack_28,uStack_14,uStack_18,uStack_1c);
          uStack_20 = 0;
          VirtualProtect(puVar5,iVar1,uStack_24,&uStack_20);
          uVar4 = GetCurrentProcess();
          FlushInstructionCache(uVar4,puVar5,iVar1);
          iRam00007ffaf57d5008 = 2;
        }
      }
    }
  }
  return;
}


// ===== 0x7ffaf57d4730 (JNI_OnLoad) =====

undefined8 JNI_OnLoad(void)

{
                    /* 0x1044730  1  JNI_OnLoad */
  FUN_7ffaf57d45e0();
  return 0x10006;
}


// ===== 0x7ffaf5303af0 (SEL_7ffaf5303af0) =====

void SEL_7ffaf5303af0(longlong param_1,int param_2)

{
  code *UNRECOVERED_JUMPTABLE;
  
                    /* 0xb73af0  3  jvmtp_seed */
  if (param_2 < 0x20 || param_1 == 0) {
    return;
  }
  FUN_7ffaf5316ae0();
  UNRECOVERED_JUMPTABLE =
       (code *)FUN_7ffaf47be070(uRam00007ffaf57b8050,uRam00007ffaf57b8040,uRam00007ffaf57b8044,
                                uRam00007ffaf57b8048,uRam00007ffaf57b804c);
                    /* WARNING: Could not recover jumptable at 0x7ffaf5303b4f. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*UNRECOVERED_JUMPTABLE)(param_1);
  return;
}


// ===== 0x7ffaf5303b60 (Java_a_b804821ee8d998c32_a_init) =====
// DECOMPILE FAILED: Exception while decompiling 7ffaf5303b60: Response buffer size exceeded for: e.dll

// ===== 0x7ffaf47913a0 (tls_callback_1) =====

/* WARNING: Removing unreachable block (ram,0x7ffaf47913f9) */
/* WARNING: Removing unreachable block (ram,0x7ffaf4791401) */
/* WARNING: Removing unreachable block (ram,0x7ffaf47913f0) */
/* WARNING: Removing unreachable block (ram,0x7ffaf47923d3) */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int * tls_callback_1(undefined8 param_1,int param_2)

{
  int *piVar1;
  
  piVar1 = _UNK_7ffaf5355078;
  if (*_UNK_7ffaf5355078 != 2) {
    *_UNK_7ffaf5355078 = 2;
  }
  if (param_2 == 1) {
                    /* WARNING: Could not recover jumptable at 0x7ffaf4792268. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    piVar1 = (int *)(*(code *)(&UNK_7ffaf5356930 + _UNK_7ffaf5356934))();
    return piVar1;
  }
  return piVar1;
}


