/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 97 {
    private float[] 88;
    private float[] 8C;
    private float[] 8M;
    private int 5;
    private float[] 82;
    private int 8W;
    private float 8l;
    private float[] 8T;
    private float[] 8q = new float[32];
    private static final double 8Y = Math.PI;
    private static final float 8 = (float)(1.0 / (2.0 * Math.cos(0.04908738521234052)));
    private static final float 2 = (float)(1.0 / (2.0 * Math.cos(0.14726215563702155)));
    private static final float 3 = (float)(1.0 / (2.0 * Math.cos(0.2454369260617026)));
    private static final float 8H = (float)(1.0 / (2.0 * Math.cos(0.3436116964863836)));
    private static final float 8D = (float)(1.0 / (2.0 * Math.cos(0.44178646691106466)));
    private static final float 8a = (float)(1.0 / (2.0 * Math.cos(0.5399612373357456)));
    private static final float 85 = (float)(1.0 / (2.0 * Math.cos(0.6381360077604268)));
    private static final float 9 = (float)(1.0 / (2.0 * Math.cos(0.7363107781851077)));
    private static final float 8e = (float)(1.0 / (2.0 * Math.cos(0.8344855486097889)));
    private static final float 7 = (float)(1.0 / (2.0 * Math.cos(0.9326603190344698)));
    private static final float 8S = (float)(1.0 / (2.0 * Math.cos(1.030835089459151)));
    private static final float 8A = (float)(1.0 / (2.0 * Math.cos(1.1290098598838318)));
    private static final float 6 = (float)(1.0 / (2.0 * Math.cos(1.227184630308513)));
    private static final float 8_ = (float)(1.0 / (2.0 * Math.cos(1.325359400733194)));
    private static final float 83 = (float)(1.0 / (2.0 * Math.cos(1.423534171157875)));
    private static final float 4 = (float)(1.0 / (2.0 * Math.cos(1.521708941582556)));
    private static final float 8w = (float)(1.0 / (2.0 * Math.cos(0.09817477042468103)));
    private static final float 8N = (float)(1.0 / (2.0 * Math.cos(0.2945243112740431)));
    private static final float 8U = (float)(1.0 / (2.0 * Math.cos(0.4908738521234052)));
    private static final float 8R = (float)(1.0 / (2.0 * Math.cos(0.6872233929727672)));
    private static final float 1 = (float)(1.0 / (2.0 * Math.cos(0.8835729338221293)));
    private static final float 87 = (float)(1.0 / (2.0 * Math.cos(1.0799224746714913)));
    private static final float 8L = (float)(1.0 / (2.0 * Math.cos(1.2762720155208536)));
    private static final float 8O = (float)(1.0 / (2.0 * Math.cos(1.4726215563702154)));
    private static final float 8Z = (float)(1.0 / (2.0 * Math.cos(0.19634954084936207)));
    private static final float 0 = (float)(1.0 / (2.0 * Math.cos(0.5890486225480862)));
    private static final float 8F = (float)(1.0 / (2.0 * Math.cos(0.9817477042468103)));
    private static final float 8n = (float)(1.0 / (2.0 * Math.cos(1.3744467859455345)));
    private static final float 8b = (float)(1.0 / (2.0 * Math.cos(0.39269908169872414)));
    private static final float 8E = (float)(1.0 / (2.0 * Math.cos(1.1780972450961724)));
    private static final float 8k = (float)(1.0 / (2.0 * Math.cos(0.7853981633974483)));
    private static float[] 8B = null;
    private static float[][] 8i = null;
    private static transient /* synthetic */ String PekjPrXeta = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 97(int n, float f, float[] fArray) {
        if (8B == null) {
            8B = 97.6();
            8i = 97.2(8B, 16);
        }
        this.88 = new float[512];
        this.8C = new float[512];
        this.82 = new float[32];
        this.8W = n;
        this.8l = f;
        this.0(this.8T);
        this.2();
    }

    public void 0(float[] fArray) {
        this.8T = fArray;
        if (this.8T == null) {
            this.8T = new float[32];
            for (int i = 0; i < 32; ++i) {
                this.8T[i] = 1.0f;
            }
        }
        if (this.8T.length < 32) {
            throw new IllegalArgumentException("eq0");
        }
    }

    public void 2() {
        int n;
        for (n = 0; n < 512; ++n) {
            this.8C[n] = 0.0f;
            this.88[n] = 0.0f;
        }
        for (n = 0; n < 32; ++n) {
            this.82[n] = 0.0f;
        }
        this.8M = this.88;
        this.5 = 15;
    }

    public void 6(float f, int n) {
        this.82[n] = this.8T[n] * f;
    }

    public void 2(float[] fArray) {
        for (int i = 31; i >= 0; --i) {
            this.82[i] = fArray[i] * this.8T[i];
        }
    }

    private void 3() {
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        float f20 = 0.0f;
        float f21 = 0.0f;
        float f22 = 0.0f;
        float f23 = 0.0f;
        float f24 = 0.0f;
        float f25 = 0.0f;
        float f26 = 0.0f;
        float f27 = 0.0f;
        float f28 = 0.0f;
        float f29 = 0.0f;
        float f30 = 0.0f;
        float f31 = 0.0f;
        float f32 = 0.0f;
        float[] fArray = this.82;
        float f33 = fArray[0];
        float f34 = fArray[1];
        float f35 = fArray[2];
        float f36 = fArray[3];
        float f37 = fArray[4];
        float f38 = fArray[5];
        float f39 = fArray[6];
        float f40 = fArray[7];
        float f41 = fArray[8];
        float f42 = fArray[9];
        float f43 = fArray[10];
        float f44 = fArray[11];
        float f45 = fArray[12];
        float f46 = fArray[13];
        float f47 = fArray[14];
        float f48 = fArray[15];
        float f49 = fArray[16];
        float f50 = fArray[17];
        float f51 = fArray[18];
        float f52 = fArray[19];
        float f53 = fArray[20];
        float f54 = fArray[21];
        float f55 = fArray[22];
        float f56 = fArray[23];
        float f57 = fArray[24];
        float f58 = fArray[25];
        float f59 = fArray[26];
        float f60 = fArray[27];
        float f61 = fArray[28];
        float f62 = fArray[29];
        float f63 = fArray[30];
        float f64 = fArray[31];
        float f65 = f33 + f64;
        float f66 = f34 + f63;
        float f67 = f35 + f62;
        float f68 = f36 + f61;
        float f69 = f37 + f60;
        float f70 = f38 + f59;
        float f71 = f39 + f58;
        float f72 = f40 + f57;
        float f73 = f41 + f56;
        float f74 = f42 + f55;
        float f75 = f43 + f54;
        float f76 = f44 + f53;
        float f77 = f45 + f52;
        float f78 = f46 + f51;
        float f79 = f47 + f50;
        float f80 = f48 + f49;
        float f81 = f65 + f80;
        float f82 = f66 + f79;
        float f83 = f67 + f78;
        float f84 = f68 + f77;
        float f85 = f69 + f76;
        float f86 = f70 + f75;
        float f87 = f71 + f74;
        float f88 = f72 + f73;
        float f89 = (f65 - f80) * 8w;
        float f90 = (f66 - f79) * 8N;
        float f91 = (f67 - f78) * 8U;
        float f92 = (f68 - f77) * 8R;
        float f93 = (f69 - f76) * 1;
        float f94 = (f70 - f75) * 87;
        float f95 = (f71 - f74) * 8L;
        float f96 = (f72 - f73) * 8O;
        f65 = f81 + f88;
        f66 = f82 + f87;
        f67 = f83 + f86;
        f68 = f84 + f85;
        f69 = (f81 - f88) * 8Z;
        f70 = (f82 - f87) * 0;
        f71 = (f83 - f86) * 8F;
        f72 = (f84 - f85) * 8n;
        f73 = f89 + f96;
        f74 = f90 + f95;
        f75 = f91 + f94;
        f76 = f92 + f93;
        f77 = (f89 - f96) * 8Z;
        f78 = (f90 - f95) * 0;
        f79 = (f91 - f94) * 8F;
        f80 = (f92 - f93) * 8n;
        f81 = f65 + f68;
        f82 = f66 + f67;
        f83 = (f65 - f68) * 8b;
        f84 = (f66 - f67) * 8E;
        f85 = f69 + f72;
        f86 = f70 + f71;
        f87 = (f69 - f72) * 8b;
        f88 = (f70 - f71) * 8E;
        f89 = f73 + f76;
        f90 = f74 + f75;
        f91 = (f73 - f76) * 8b;
        f92 = (f74 - f75) * 8E;
        f93 = f77 + f80;
        f94 = f78 + f79;
        f95 = (f77 - f80) * 8b;
        f96 = (f78 - f79) * 8E;
        f65 = f81 + f82;
        f66 = (f81 - f82) * 8k;
        f67 = f83 + f84;
        f68 = (f83 - f84) * 8k;
        f69 = f85 + f86;
        f70 = (f85 - f86) * 8k;
        f71 = f87 + f88;
        f72 = (f87 - f88) * 8k;
        f73 = f89 + f90;
        f74 = (f89 - f90) * 8k;
        f75 = f91 + f92;
        f76 = (f91 - f92) * 8k;
        f77 = f93 + f94;
        f78 = (f93 - f94) * 8k;
        f79 = f95 + f96;
        f80 = (f95 - f96) * 8k;
        f20 = f72;
        f28 = f20 + f70;
        f13 = -f28 - f71;
        f5 = -f71 - f72 - f69;
        f18 = f80;
        f22 = f18 + f76;
        f26 = f22 + f78;
        f30 = f80 + f78 + f74;
        f15 = -f30 - f79;
        float f97 = -f79 - f80 - f75 - f76;
        f11 = f97 - f78;
        f3 = -f79 - f80 - f77 - f73;
        f7 = f97 - f77;
        f = -f65;
        f32 = f66;
        f24 = f68;
        f9 = -f24 - f67;
        f65 = (f33 - f64) * 8;
        f66 = (f34 - f63) * 2;
        f67 = (f35 - f62) * 3;
        f68 = (f36 - f61) * 8H;
        f69 = (f37 - f60) * 8D;
        f70 = (f38 - f59) * 8a;
        f71 = (f39 - f58) * 85;
        f72 = (f40 - f57) * 9;
        f73 = (f41 - f56) * 8e;
        f74 = (f42 - f55) * 7;
        f75 = (f43 - f54) * 8S;
        f76 = (f44 - f53) * 8A;
        f77 = (f45 - f52) * 6;
        f78 = (f46 - f51) * 8_;
        f79 = (f47 - f50) * 83;
        f80 = (f48 - f49) * 4;
        f81 = f65 + f80;
        f82 = f66 + f79;
        f83 = f67 + f78;
        f84 = f68 + f77;
        f85 = f69 + f76;
        f86 = f70 + f75;
        f87 = f71 + f74;
        f88 = f72 + f73;
        f89 = (f65 - f80) * 8w;
        f90 = (f66 - f79) * 8N;
        f91 = (f67 - f78) * 8U;
        f92 = (f68 - f77) * 8R;
        f93 = (f69 - f76) * 1;
        f94 = (f70 - f75) * 87;
        f95 = (f71 - f74) * 8L;
        f96 = (f72 - f73) * 8O;
        f65 = f81 + f88;
        f66 = f82 + f87;
        f67 = f83 + f86;
        f68 = f84 + f85;
        f69 = (f81 - f88) * 8Z;
        f70 = (f82 - f87) * 0;
        f71 = (f83 - f86) * 8F;
        f72 = (f84 - f85) * 8n;
        f73 = f89 + f96;
        f74 = f90 + f95;
        f75 = f91 + f94;
        f76 = f92 + f93;
        f77 = (f89 - f96) * 8Z;
        f78 = (f90 - f95) * 0;
        f79 = (f91 - f94) * 8F;
        f80 = (f92 - f93) * 8n;
        f81 = f65 + f68;
        f82 = f66 + f67;
        f83 = (f65 - f68) * 8b;
        f84 = (f66 - f67) * 8E;
        f85 = f69 + f72;
        f86 = f70 + f71;
        f87 = (f69 - f72) * 8b;
        f88 = (f70 - f71) * 8E;
        f89 = f73 + f76;
        f90 = f74 + f75;
        f91 = (f73 - f76) * 8b;
        f92 = (f74 - f75) * 8E;
        f93 = f77 + f80;
        f94 = f78 + f79;
        f95 = (f77 - f80) * 8b;
        f96 = (f78 - f79) * 8E;
        f65 = f81 + f82;
        f66 = (f81 - f82) * 8k;
        f67 = f83 + f84;
        f68 = (f83 - f84) * 8k;
        f69 = f85 + f86;
        f70 = (f85 - f86) * 8k;
        f71 = f87 + f88;
        f72 = (f87 - f88) * 8k;
        f73 = f89 + f90;
        f74 = (f89 - f90) * 8k;
        f75 = f91 + f92;
        f76 = (f91 - f92) * 8k;
        f77 = f93 + f94;
        f78 = (f93 - f94) * 8k;
        f79 = f95 + f96;
        f17 = f80 = (f95 - f96) * 8k;
        f19 = f17 + f72;
        f21 = f19 + f76;
        f27 = f21 + f70 + f78;
        f23 = f80 + f76 + f68;
        f25 = f23 + f78;
        f97 = f78 + f80 + f74;
        f31 = f97 + f66;
        f16 = -f31 - f79;
        f29 = f97 + f70 + f72;
        f14 = -f29 - f71 - f79;
        f97 = -f75 - f76 - f79 - f80;
        f10 = f97 - f78 - f67 - f68;
        f12 = f97 - f78 - f70 - f71 - f72;
        f8 = f97 - f77 - f67 - f68;
        float f98 = f69 + f71 + f72;
        f6 = f97 - f77 - f98;
        f97 = -f73 - f77 - f79 - f80;
        f2 = f97 - f65;
        f4 = f97 - f98;
        float[] fArray2 = this.8M;
        int n = this.5;
        fArray2[0 + n] = f32;
        fArray2[16 + n] = f31;
        fArray2[32 + n] = f30;
        fArray2[48 + n] = f29;
        fArray2[64 + n] = f28;
        fArray2[80 + n] = f27;
        fArray2[96 + n] = f26;
        fArray2[112 + n] = f25;
        fArray2[128 + n] = f24;
        fArray2[144 + n] = f23;
        fArray2[160 + n] = f22;
        fArray2[176 + n] = f21;
        fArray2[192 + n] = f20;
        fArray2[208 + n] = f19;
        fArray2[224 + n] = f18;
        fArray2[240 + n] = f17;
        fArray2[256 + n] = 0.0f;
        fArray2[272 + n] = -f17;
        fArray2[288 + n] = -f18;
        fArray2[304 + n] = -f19;
        fArray2[320 + n] = -f20;
        fArray2[336 + n] = -f21;
        fArray2[352 + n] = -f22;
        fArray2[368 + n] = -f23;
        fArray2[384 + n] = -f24;
        fArray2[400 + n] = -f25;
        fArray2[416 + n] = -f26;
        fArray2[432 + n] = -f27;
        fArray2[448 + n] = -f28;
        fArray2[464 + n] = -f29;
        fArray2[480 + n] = -f30;
        fArray2[496 + n] = -f31;
        fArray2 = this.8M == this.88 ? this.8C : this.88;
        fArray2[0 + n] = -f32;
        fArray2[16 + n] = f16;
        fArray2[32 + n] = f15;
        fArray2[48 + n] = f14;
        fArray2[64 + n] = f13;
        fArray2[80 + n] = f12;
        fArray2[96 + n] = f11;
        fArray2[112 + n] = f10;
        fArray2[128 + n] = f9;
        fArray2[144 + n] = f8;
        fArray2[160 + n] = f7;
        fArray2[176 + n] = f6;
        fArray2[192 + n] = f5;
        fArray2[208 + n] = f4;
        fArray2[224 + n] = f3;
        fArray2[240 + n] = f2;
        fArray2[256 + n] = f;
        fArray2[272 + n] = f2;
        fArray2[288 + n] = f3;
        fArray2[304 + n] = f4;
        fArray2[320 + n] = f5;
        fArray2[336 + n] = f6;
        fArray2[352 + n] = f7;
        fArray2[368 + n] = f8;
        fArray2[384 + n] = f9;
        fArray2[400 + n] = f10;
        fArray2[416 + n] = f11;
        fArray2[432 + n] = f12;
        fArray2[448 + n] = f13;
        fArray2[464 + n] = f14;
        fArray2[480 + n] = f15;
        fArray2[496 + n] = f16;
    }

    private void 0() {
        float[] fArray = new float[32];
        float[] fArray2 = new float[16];
        float[] fArray3 = new float[16];
        for (int i = 31; i >= 0; --i) {
            fArray[i] = 0.0f;
        }
        float[] fArray4 = this.82;
        fArray2[0] = fArray4[0] + fArray4[31];
        fArray2[1] = fArray4[1] + fArray4[30];
        fArray2[2] = fArray4[2] + fArray4[29];
        fArray2[3] = fArray4[3] + fArray4[28];
        fArray2[4] = fArray4[4] + fArray4[27];
        fArray2[5] = fArray4[5] + fArray4[26];
        fArray2[6] = fArray4[6] + fArray4[25];
        fArray2[7] = fArray4[7] + fArray4[24];
        fArray2[8] = fArray4[8] + fArray4[23];
        fArray2[9] = fArray4[9] + fArray4[22];
        fArray2[10] = fArray4[10] + fArray4[21];
        fArray2[11] = fArray4[11] + fArray4[20];
        fArray2[12] = fArray4[12] + fArray4[19];
        fArray2[13] = fArray4[13] + fArray4[18];
        fArray2[14] = fArray4[14] + fArray4[17];
        fArray2[15] = fArray4[15] + fArray4[16];
        fArray3[0] = fArray2[0] + fArray2[15];
        fArray3[1] = fArray2[1] + fArray2[14];
        fArray3[2] = fArray2[2] + fArray2[13];
        fArray3[3] = fArray2[3] + fArray2[12];
        fArray3[4] = fArray2[4] + fArray2[11];
        fArray3[5] = fArray2[5] + fArray2[10];
        fArray3[6] = fArray2[6] + fArray2[9];
        fArray3[7] = fArray2[7] + fArray2[8];
        fArray3[8] = (fArray2[0] - fArray2[15]) * 8w;
        fArray3[9] = (fArray2[1] - fArray2[14]) * 8N;
        fArray3[10] = (fArray2[2] - fArray2[13]) * 8U;
        fArray3[11] = (fArray2[3] - fArray2[12]) * 8R;
        fArray3[12] = (fArray2[4] - fArray2[11]) * 1;
        fArray3[13] = (fArray2[5] - fArray2[10]) * 87;
        fArray3[14] = (fArray2[6] - fArray2[9]) * 8L;
        fArray3[15] = (fArray2[7] - fArray2[8]) * 8O;
        fArray2[0] = fArray3[0] + fArray3[7];
        fArray2[1] = fArray3[1] + fArray3[6];
        fArray2[2] = fArray3[2] + fArray3[5];
        fArray2[3] = fArray3[3] + fArray3[4];
        fArray2[4] = (fArray3[0] - fArray3[7]) * 8Z;
        fArray2[5] = (fArray3[1] - fArray3[6]) * 0;
        fArray2[6] = (fArray3[2] - fArray3[5]) * 8F;
        fArray2[7] = (fArray3[3] - fArray3[4]) * 8n;
        fArray2[8] = fArray3[8] + fArray3[15];
        fArray2[9] = fArray3[9] + fArray3[14];
        fArray2[10] = fArray3[10] + fArray3[13];
        fArray2[11] = fArray3[11] + fArray3[12];
        fArray2[12] = (fArray3[8] - fArray3[15]) * 8Z;
        fArray2[13] = (fArray3[9] - fArray3[14]) * 0;
        fArray2[14] = (fArray3[10] - fArray3[13]) * 8F;
        fArray2[15] = (fArray3[11] - fArray3[12]) * 8n;
        fArray3[0] = fArray2[0] + fArray2[3];
        fArray3[1] = fArray2[1] + fArray2[2];
        fArray3[2] = (fArray2[0] - fArray2[3]) * 8b;
        fArray3[3] = (fArray2[1] - fArray2[2]) * 8E;
        fArray3[4] = fArray2[4] + fArray2[7];
        fArray3[5] = fArray2[5] + fArray2[6];
        fArray3[6] = (fArray2[4] - fArray2[7]) * 8b;
        fArray3[7] = (fArray2[5] - fArray2[6]) * 8E;
        fArray3[8] = fArray2[8] + fArray2[11];
        fArray3[9] = fArray2[9] + fArray2[10];
        fArray3[10] = (fArray2[8] - fArray2[11]) * 8b;
        fArray3[11] = (fArray2[9] - fArray2[10]) * 8E;
        fArray3[12] = fArray2[12] + fArray2[15];
        fArray3[13] = fArray2[13] + fArray2[14];
        fArray3[14] = (fArray2[12] - fArray2[15]) * 8b;
        fArray3[15] = (fArray2[13] - fArray2[14]) * 8E;
        fArray2[0] = fArray3[0] + fArray3[1];
        fArray2[1] = (fArray3[0] - fArray3[1]) * 8k;
        fArray2[2] = fArray3[2] + fArray3[3];
        fArray2[3] = (fArray3[2] - fArray3[3]) * 8k;
        fArray2[4] = fArray3[4] + fArray3[5];
        fArray2[5] = (fArray3[4] - fArray3[5]) * 8k;
        fArray2[6] = fArray3[6] + fArray3[7];
        fArray2[7] = (fArray3[6] - fArray3[7]) * 8k;
        fArray2[8] = fArray3[8] + fArray3[9];
        fArray2[9] = (fArray3[8] - fArray3[9]) * 8k;
        fArray2[10] = fArray3[10] + fArray3[11];
        fArray2[11] = (fArray3[10] - fArray3[11]) * 8k;
        fArray2[12] = fArray3[12] + fArray3[13];
        fArray2[13] = (fArray3[12] - fArray3[13]) * 8k;
        fArray2[14] = fArray3[14] + fArray3[15];
        fArray2[15] = (fArray3[14] - fArray3[15]) * 8k;
        fArray[12] = fArray2[7];
        fArray[4] = fArray[12] + fArray2[5];
        fArray[19] = -fArray[4] - fArray2[6];
        fArray[27] = -fArray2[6] - fArray2[7] - fArray2[4];
        fArray[14] = fArray2[15];
        fArray[10] = fArray[14] + fArray2[11];
        fArray[6] = fArray[10] + fArray2[13];
        fArray[2] = fArray2[15] + fArray2[13] + fArray2[9];
        fArray[17] = -fArray[2] - fArray2[14];
        float f = -fArray2[14] - fArray2[15] - fArray2[10] - fArray2[11];
        fArray[21] = f - fArray2[13];
        fArray[29] = -fArray2[14] - fArray2[15] - fArray2[12] - fArray2[8];
        fArray[25] = f - fArray2[12];
        fArray[31] = -fArray2[0];
        fArray[0] = fArray2[1];
        fArray[8] = fArray2[3];
        fArray[23] = -fArray[8] - fArray2[2];
        fArray2[0] = (fArray4[0] - fArray4[31]) * 8;
        fArray2[1] = (fArray4[1] - fArray4[30]) * 2;
        fArray2[2] = (fArray4[2] - fArray4[29]) * 3;
        fArray2[3] = (fArray4[3] - fArray4[28]) * 8H;
        fArray2[4] = (fArray4[4] - fArray4[27]) * 8D;
        fArray2[5] = (fArray4[5] - fArray4[26]) * 8a;
        fArray2[6] = (fArray4[6] - fArray4[25]) * 85;
        fArray2[7] = (fArray4[7] - fArray4[24]) * 9;
        fArray2[8] = (fArray4[8] - fArray4[23]) * 8e;
        fArray2[9] = (fArray4[9] - fArray4[22]) * 7;
        fArray2[10] = (fArray4[10] - fArray4[21]) * 8S;
        fArray2[11] = (fArray4[11] - fArray4[20]) * 8A;
        fArray2[12] = (fArray4[12] - fArray4[19]) * 6;
        fArray2[13] = (fArray4[13] - fArray4[18]) * 8_;
        fArray2[14] = (fArray4[14] - fArray4[17]) * 83;
        fArray2[15] = (fArray4[15] - fArray4[16]) * 4;
        fArray3[0] = fArray2[0] + fArray2[15];
        fArray3[1] = fArray2[1] + fArray2[14];
        fArray3[2] = fArray2[2] + fArray2[13];
        fArray3[3] = fArray2[3] + fArray2[12];
        fArray3[4] = fArray2[4] + fArray2[11];
        fArray3[5] = fArray2[5] + fArray2[10];
        fArray3[6] = fArray2[6] + fArray2[9];
        fArray3[7] = fArray2[7] + fArray2[8];
        fArray3[8] = (fArray2[0] - fArray2[15]) * 8w;
        fArray3[9] = (fArray2[1] - fArray2[14]) * 8N;
        fArray3[10] = (fArray2[2] - fArray2[13]) * 8U;
        fArray3[11] = (fArray2[3] - fArray2[12]) * 8R;
        fArray3[12] = (fArray2[4] - fArray2[11]) * 1;
        fArray3[13] = (fArray2[5] - fArray2[10]) * 87;
        fArray3[14] = (fArray2[6] - fArray2[9]) * 8L;
        fArray3[15] = (fArray2[7] - fArray2[8]) * 8O;
        fArray2[0] = fArray3[0] + fArray3[7];
        fArray2[1] = fArray3[1] + fArray3[6];
        fArray2[2] = fArray3[2] + fArray3[5];
        fArray2[3] = fArray3[3] + fArray3[4];
        fArray2[4] = (fArray3[0] - fArray3[7]) * 8Z;
        fArray2[5] = (fArray3[1] - fArray3[6]) * 0;
        fArray2[6] = (fArray3[2] - fArray3[5]) * 8F;
        fArray2[7] = (fArray3[3] - fArray3[4]) * 8n;
        fArray2[8] = fArray3[8] + fArray3[15];
        fArray2[9] = fArray3[9] + fArray3[14];
        fArray2[10] = fArray3[10] + fArray3[13];
        fArray2[11] = fArray3[11] + fArray3[12];
        fArray2[12] = (fArray3[8] - fArray3[15]) * 8Z;
        fArray2[13] = (fArray3[9] - fArray3[14]) * 0;
        fArray2[14] = (fArray3[10] - fArray3[13]) * 8F;
        fArray2[15] = (fArray3[11] - fArray3[12]) * 8n;
        fArray3[0] = fArray2[0] + fArray2[3];
        fArray3[1] = fArray2[1] + fArray2[2];
        fArray3[2] = (fArray2[0] - fArray2[3]) * 8b;
        fArray3[3] = (fArray2[1] - fArray2[2]) * 8E;
        fArray3[4] = fArray2[4] + fArray2[7];
        fArray3[5] = fArray2[5] + fArray2[6];
        fArray3[6] = (fArray2[4] - fArray2[7]) * 8b;
        fArray3[7] = (fArray2[5] - fArray2[6]) * 8E;
        fArray3[8] = fArray2[8] + fArray2[11];
        fArray3[9] = fArray2[9] + fArray2[10];
        fArray3[10] = (fArray2[8] - fArray2[11]) * 8b;
        fArray3[11] = (fArray2[9] - fArray2[10]) * 8E;
        fArray3[12] = fArray2[12] + fArray2[15];
        fArray3[13] = fArray2[13] + fArray2[14];
        fArray3[14] = (fArray2[12] - fArray2[15]) * 8b;
        fArray3[15] = (fArray2[13] - fArray2[14]) * 8E;
        fArray2[0] = fArray3[0] + fArray3[1];
        fArray2[1] = (fArray3[0] - fArray3[1]) * 8k;
        fArray2[2] = fArray3[2] + fArray3[3];
        fArray2[3] = (fArray3[2] - fArray3[3]) * 8k;
        fArray2[4] = fArray3[4] + fArray3[5];
        fArray2[5] = (fArray3[4] - fArray3[5]) * 8k;
        fArray2[6] = fArray3[6] + fArray3[7];
        fArray2[7] = (fArray3[6] - fArray3[7]) * 8k;
        fArray2[8] = fArray3[8] + fArray3[9];
        fArray2[9] = (fArray3[8] - fArray3[9]) * 8k;
        fArray2[10] = fArray3[10] + fArray3[11];
        fArray2[11] = (fArray3[10] - fArray3[11]) * 8k;
        fArray2[12] = fArray3[12] + fArray3[13];
        fArray2[13] = (fArray3[12] - fArray3[13]) * 8k;
        fArray2[14] = fArray3[14] + fArray3[15];
        fArray2[15] = (fArray3[14] - fArray3[15]) * 8k;
        fArray[15] = fArray2[15];
        fArray[13] = fArray[15] + fArray2[7];
        fArray[11] = fArray[13] + fArray2[11];
        fArray[5] = fArray[11] + fArray2[5] + fArray2[13];
        fArray[9] = fArray2[15] + fArray2[11] + fArray2[3];
        fArray[7] = fArray[9] + fArray2[13];
        f = fArray2[13] + fArray2[15] + fArray2[9];
        fArray[1] = f + fArray2[1];
        fArray[16] = -fArray[1] - fArray2[14];
        fArray[3] = f + fArray2[5] + fArray2[7];
        fArray[18] = -fArray[3] - fArray2[6] - fArray2[14];
        f = -fArray2[10] - fArray2[11] - fArray2[14] - fArray2[15];
        fArray[22] = f - fArray2[13] - fArray2[2] - fArray2[3];
        fArray[20] = f - fArray2[13] - fArray2[5] - fArray2[6] - fArray2[7];
        fArray[24] = f - fArray2[12] - fArray2[2] - fArray2[3];
        float f2 = fArray2[4] + fArray2[6] + fArray2[7];
        fArray[26] = f - fArray2[12] - f2;
        f = -fArray2[8] - fArray2[12] - fArray2[14] - fArray2[15];
        fArray[30] = f - fArray2[0];
        fArray[28] = f - f2;
        fArray4 = fArray;
        float[] fArray5 = this.8M;
        fArray5[0 + this.5] = fArray4[0];
        fArray5[16 + this.5] = fArray4[1];
        fArray5[32 + this.5] = fArray4[2];
        fArray5[48 + this.5] = fArray4[3];
        fArray5[64 + this.5] = fArray4[4];
        fArray5[80 + this.5] = fArray4[5];
        fArray5[96 + this.5] = fArray4[6];
        fArray5[112 + this.5] = fArray4[7];
        fArray5[128 + this.5] = fArray4[8];
        fArray5[144 + this.5] = fArray4[9];
        fArray5[160 + this.5] = fArray4[10];
        fArray5[176 + this.5] = fArray4[11];
        fArray5[192 + this.5] = fArray4[12];
        fArray5[208 + this.5] = fArray4[13];
        fArray5[224 + this.5] = fArray4[14];
        fArray5[240 + this.5] = fArray4[15];
        fArray5[256 + this.5] = 0.0f;
        fArray5[272 + this.5] = -fArray4[15];
        fArray5[288 + this.5] = -fArray4[14];
        fArray5[304 + this.5] = -fArray4[13];
        fArray5[320 + this.5] = -fArray4[12];
        fArray5[336 + this.5] = -fArray4[11];
        fArray5[352 + this.5] = -fArray4[10];
        fArray5[368 + this.5] = -fArray4[9];
        fArray5[384 + this.5] = -fArray4[8];
        fArray5[400 + this.5] = -fArray4[7];
        fArray5[416 + this.5] = -fArray4[6];
        fArray5[432 + this.5] = -fArray4[5];
        fArray5[448 + this.5] = -fArray4[4];
        fArray5[464 + this.5] = -fArray4[3];
        fArray5[480 + this.5] = -fArray4[2];
        fArray5[496 + this.5] = -fArray4[1];
    }

    private void 2(0k k) {
        float[] fArray = this.8M;
        float[] fArray2 = this.8q;
        int n = 0;
        for (int i = 0; i < 32; ++i) {
            float f;
            float[] fArray3 = 8i[i];
            fArray2[i] = f = (fArray[0 + n] * fArray3[0] + fArray[15 + n] * fArray3[1] + fArray[14 + n] * fArray3[2] + fArray[13 + n] * fArray3[3] + fArray[12 + n] * fArray3[4] + fArray[11 + n] * fArray3[5] + fArray[10 + n] * fArray3[6] + fArray[9 + n] * fArray3[7] + fArray[8 + n] * fArray3[8] + fArray[7 + n] * fArray3[9] + fArray[6 + n] * fArray3[10] + fArray[5 + n] * fArray3[11] + fArray[4 + n] * fArray3[12] + fArray[3 + n] * fArray3[13] + fArray[2 + n] * fArray3[14] + fArray[1 + n] * fArray3[15]) * this.8l;
            n += 16;
        }
    }

    private void 6i(0k k) {
        float[] fArray = this.8M;
        float[] fArray2 = this.8q;
        int n = 0;
        for (int i = 0; i < 32; ++i) {
            float f;
            float[] fArray3 = 8i[i];
            fArray2[i] = f = (fArray[1 + n] * fArray3[0] + fArray[0 + n] * fArray3[1] + fArray[15 + n] * fArray3[2] + fArray[14 + n] * fArray3[3] + fArray[13 + n] * fArray3[4] + fArray[12 + n] * fArray3[5] + fArray[11 + n] * fArray3[6] + fArray[10 + n] * fArray3[7] + fArray[9 + n] * fArray3[8] + fArray[8 + n] * fArray3[9] + fArray[7 + n] * fArray3[10] + fArray[6 + n] * fArray3[11] + fArray[5 + n] * fArray3[12] + fArray[4 + n] * fArray3[13] + fArray[3 + n] * fArray3[14] + fArray[2 + n] * fArray3[15]) * this.8l;
            n += 16;
        }
    }

    private void 60(0k k) {
        float[] fArray = this.8M;
        float[] fArray2 = this.8q;
        int n = 0;
        for (int i = 0; i < 32; ++i) {
            float f;
            float[] fArray3 = 8i[i];
            fArray2[i] = f = (fArray[2 + n] * fArray3[0] + fArray[1 + n] * fArray3[1] + fArray[0 + n] * fArray3[2] + fArray[15 + n] * fArray3[3] + fArray[14 + n] * fArray3[4] + fArray[13 + n] * fArray3[5] + fArray[12 + n] * fArray3[6] + fArray[11 + n] * fArray3[7] + fArray[10 + n] * fArray3[8] + fArray[9 + n] * fArray3[9] + fArray[8 + n] * fArray3[10] + fArray[7 + n] * fArray3[11] + fArray[6 + n] * fArray3[12] + fArray[5 + n] * fArray3[13] + fArray[4 + n] * fArray3[14] + fArray[3 + n] * fArray3[15]) * this.8l;
            n += 16;
        }
    }

    private void 6(0k k) {
        float[] fArray = this.8M;
        boolean bl = false;
        float[] fArray2 = this.8q;
        int n = 0;
        for (int i = 0; i < 32; ++i) {
            float f;
            float[] fArray3 = 8i[i];
            fArray2[i] = f = (fArray[3 + n] * fArray3[0] + fArray[2 + n] * fArray3[1] + fArray[1 + n] * fArray3[2] + fArray[0 + n] * fArray3[3] + fArray[15 + n] * fArray3[4] + fArray[14 + n] * fArray3[5] + fArray[13 + n] * fArray3[6] + fArray[12 + n] * fArray3[7] + fArray[11 + n] * fArray3[8] + fArray[10 + n] * fArray3[9] + fArray[9 + n] * fArray3[10] + fArray[8 + n] * fArray3[11] + fArray[7 + n] * fArray3[12] + fArray[6 + n] * fArray3[13] + fArray[5 + n] * fArray3[14] + fArray[4 + n] * fArray3[15]) * this.8l;
            n += 16;
        }
    }

    private void 1(0k k) {
        float[] fArray = this.8M;
        float[] fArray2 = this.8q;
        int n = 0;
        for (int i = 0; i < 32; ++i) {
            float f;
            float[] fArray3 = 8i[i];
            fArray2[i] = f = (fArray[4 + n] * fArray3[0] + fArray[3 + n] * fArray3[1] + fArray[2 + n] * fArray3[2] + fArray[1 + n] * fArray3[3] + fArray[0 + n] * fArray3[4] + fArray[15 + n] * fArray3[5] + fArray[14 + n] * fArray3[6] + fArray[13 + n] * fArray3[7] + fArray[12 + n] * fArray3[8] + fArray[11 + n] * fArray3[9] + fArray[10 + n] * fArray3[10] + fArray[9 + n] * fArray3[11] + fArray[8 + n] * fArray3[12] + fArray[7 + n] * fArray3[13] + fArray[6 + n] * fArray3[14] + fArray[5 + n] * fArray3[15]) * this.8l;
            n += 16;
        }
    }

    private void 67(0k k) {
        float[] fArray = this.8M;
        float[] fArray2 = this.8q;
        int n = 0;
        for (int i = 0; i < 32; ++i) {
            float f;
            float[] fArray3 = 8i[i];
            fArray2[i] = f = (fArray[5 + n] * fArray3[0] + fArray[4 + n] * fArray3[1] + fArray[3 + n] * fArray3[2] + fArray[2 + n] * fArray3[3] + fArray[1 + n] * fArray3[4] + fArray[0 + n] * fArray3[5] + fArray[15 + n] * fArray3[6] + fArray[14 + n] * fArray3[7] + fArray[13 + n] * fArray3[8] + fArray[12 + n] * fArray3[9] + fArray[11 + n] * fArray3[10] + fArray[10 + n] * fArray3[11] + fArray[9 + n] * fArray3[12] + fArray[8 + n] * fArray3[13] + fArray[7 + n] * fArray3[14] + fArray[6 + n] * fArray3[15]) * this.8l;
            n += 16;
        }
    }

    private void 7(0k k) {
        float[] fArray = this.8M;
        float[] fArray2 = this.8q;
        int n = 0;
        for (int i = 0; i < 32; ++i) {
            float f;
            float[] fArray3 = 8i[i];
            fArray2[i] = f = (fArray[6 + n] * fArray3[0] + fArray[5 + n] * fArray3[1] + fArray[4 + n] * fArray3[2] + fArray[3 + n] * fArray3[3] + fArray[2 + n] * fArray3[4] + fArray[1 + n] * fArray3[5] + fArray[0 + n] * fArray3[6] + fArray[15 + n] * fArray3[7] + fArray[14 + n] * fArray3[8] + fArray[13 + n] * fArray3[9] + fArray[12 + n] * fArray3[10] + fArray[11 + n] * fArray3[11] + fArray[10 + n] * fArray3[12] + fArray[9 + n] * fArray3[13] + fArray[8 + n] * fArray3[14] + fArray[7 + n] * fArray3[15]) * this.8l;
            n += 16;
        }
    }

    private void 5(0k k) {
        float[] fArray = this.8M;
        float[] fArray2 = this.8q;
        int n = 0;
        for (int i = 0; i < 32; ++i) {
            float f;
            float[] fArray3 = 8i[i];
            fArray2[i] = f = (fArray[7 + n] * fArray3[0] + fArray[6 + n] * fArray3[1] + fArray[5 + n] * fArray3[2] + fArray[4 + n] * fArray3[3] + fArray[3 + n] * fArray3[4] + fArray[2 + n] * fArray3[5] + fArray[1 + n] * fArray3[6] + fArray[0 + n] * fArray3[7] + fArray[15 + n] * fArray3[8] + fArray[14 + n] * fArray3[9] + fArray[13 + n] * fArray3[10] + fArray[12 + n] * fArray3[11] + fArray[11 + n] * fArray3[12] + fArray[10 + n] * fArray3[13] + fArray[9 + n] * fArray3[14] + fArray[8 + n] * fArray3[15]) * this.8l;
            n += 16;
        }
    }

    private void 64(0k k) {
        float[] fArray = this.8M;
        float[] fArray2 = this.8q;
        int n = 0;
        for (int i = 0; i < 32; ++i) {
            float f;
            float[] fArray3 = 8i[i];
            fArray2[i] = f = (fArray[8 + n] * fArray3[0] + fArray[7 + n] * fArray3[1] + fArray[6 + n] * fArray3[2] + fArray[5 + n] * fArray3[3] + fArray[4 + n] * fArray3[4] + fArray[3 + n] * fArray3[5] + fArray[2 + n] * fArray3[6] + fArray[1 + n] * fArray3[7] + fArray[0 + n] * fArray3[8] + fArray[15 + n] * fArray3[9] + fArray[14 + n] * fArray3[10] + fArray[13 + n] * fArray3[11] + fArray[12 + n] * fArray3[12] + fArray[11 + n] * fArray3[13] + fArray[10 + n] * fArray3[14] + fArray[9 + n] * fArray3[15]) * this.8l;
            n += 16;
        }
    }

    private void 3(0k k) {
        float[] fArray = this.8M;
        float[] fArray2 = this.8q;
        int n = 0;
        for (int i = 0; i < 32; ++i) {
            float f;
            float[] fArray3 = 8i[i];
            fArray2[i] = f = (fArray[9 + n] * fArray3[0] + fArray[8 + n] * fArray3[1] + fArray[7 + n] * fArray3[2] + fArray[6 + n] * fArray3[3] + fArray[5 + n] * fArray3[4] + fArray[4 + n] * fArray3[5] + fArray[3 + n] * fArray3[6] + fArray[2 + n] * fArray3[7] + fArray[1 + n] * fArray3[8] + fArray[0 + n] * fArray3[9] + fArray[15 + n] * fArray3[10] + fArray[14 + n] * fArray3[11] + fArray[13 + n] * fArray3[12] + fArray[12 + n] * fArray3[13] + fArray[11 + n] * fArray3[14] + fArray[10 + n] * fArray3[15]) * this.8l;
            n += 16;
        }
    }

    private void 9(0k k) {
        float[] fArray = this.8M;
        float[] fArray2 = this.8q;
        int n = 0;
        for (int i = 0; i < 32; ++i) {
            float f;
            float[] fArray3 = 8i[i];
            fArray2[i] = f = (fArray[10 + n] * fArray3[0] + fArray[9 + n] * fArray3[1] + fArray[8 + n] * fArray3[2] + fArray[7 + n] * fArray3[3] + fArray[6 + n] * fArray3[4] + fArray[5 + n] * fArray3[5] + fArray[4 + n] * fArray3[6] + fArray[3 + n] * fArray3[7] + fArray[2 + n] * fArray3[8] + fArray[1 + n] * fArray3[9] + fArray[0 + n] * fArray3[10] + fArray[15 + n] * fArray3[11] + fArray[14 + n] * fArray3[12] + fArray[13 + n] * fArray3[13] + fArray[12 + n] * fArray3[14] + fArray[11 + n] * fArray3[15]) * this.8l;
            n += 16;
        }
    }

    private void 4(0k k) {
        float[] fArray = this.8M;
        float[] fArray2 = this.8q;
        int n = 0;
        for (int i = 0; i < 32; ++i) {
            float f;
            float[] fArray3 = 8i[i];
            fArray2[i] = f = (fArray[11 + n] * fArray3[0] + fArray[10 + n] * fArray3[1] + fArray[9 + n] * fArray3[2] + fArray[8 + n] * fArray3[3] + fArray[7 + n] * fArray3[4] + fArray[6 + n] * fArray3[5] + fArray[5 + n] * fArray3[6] + fArray[4 + n] * fArray3[7] + fArray[3 + n] * fArray3[8] + fArray[2 + n] * fArray3[9] + fArray[1 + n] * fArray3[10] + fArray[0 + n] * fArray3[11] + fArray[15 + n] * fArray3[12] + fArray[14 + n] * fArray3[13] + fArray[13 + n] * fArray3[14] + fArray[12 + n] * fArray3[15]) * this.8l;
            n += 16;
        }
    }

    private void 6w(0k k) {
        float[] fArray = this.8M;
        float[] fArray2 = this.8q;
        int n = 0;
        for (int i = 0; i < 32; ++i) {
            float f;
            float[] fArray3 = 8i[i];
            fArray2[i] = f = (fArray[12 + n] * fArray3[0] + fArray[11 + n] * fArray3[1] + fArray[10 + n] * fArray3[2] + fArray[9 + n] * fArray3[3] + fArray[8 + n] * fArray3[4] + fArray[7 + n] * fArray3[5] + fArray[6 + n] * fArray3[6] + fArray[5 + n] * fArray3[7] + fArray[4 + n] * fArray3[8] + fArray[3 + n] * fArray3[9] + fArray[2 + n] * fArray3[10] + fArray[1 + n] * fArray3[11] + fArray[0 + n] * fArray3[12] + fArray[15 + n] * fArray3[13] + fArray[14 + n] * fArray3[14] + fArray[13 + n] * fArray3[15]) * this.8l;
            n += 16;
        }
    }

    private void 6Y(0k k) {
        float[] fArray = this.8M;
        float[] fArray2 = this.8q;
        int n = 0;
        for (int i = 0; i < 32; ++i) {
            float f;
            float[] fArray3 = 8i[i];
            fArray2[i] = f = (fArray[13 + n] * fArray3[0] + fArray[12 + n] * fArray3[1] + fArray[11 + n] * fArray3[2] + fArray[10 + n] * fArray3[3] + fArray[9 + n] * fArray3[4] + fArray[8 + n] * fArray3[5] + fArray[7 + n] * fArray3[6] + fArray[6 + n] * fArray3[7] + fArray[5 + n] * fArray3[8] + fArray[4 + n] * fArray3[9] + fArray[3 + n] * fArray3[10] + fArray[2 + n] * fArray3[11] + fArray[1 + n] * fArray3[12] + fArray[0 + n] * fArray3[13] + fArray[15 + n] * fArray3[14] + fArray[14 + n] * fArray3[15]) * this.8l;
            n += 16;
        }
    }

    private void 0(0k k) {
        float[] fArray = this.8M;
        float[] fArray2 = this.8q;
        int n = 0;
        for (int i = 0; i < 32; ++i) {
            float f;
            float[] fArray3 = 8i[i];
            fArray2[i] = f = (fArray[14 + n] * fArray3[0] + fArray[13 + n] * fArray3[1] + fArray[12 + n] * fArray3[2] + fArray[11 + n] * fArray3[3] + fArray[10 + n] * fArray3[4] + fArray[9 + n] * fArray3[5] + fArray[8 + n] * fArray3[6] + fArray[7 + n] * fArray3[7] + fArray[6 + n] * fArray3[8] + fArray[5 + n] * fArray3[9] + fArray[4 + n] * fArray3[10] + fArray[3 + n] * fArray3[11] + fArray[2 + n] * fArray3[12] + fArray[1 + n] * fArray3[13] + fArray[0 + n] * fArray3[14] + fArray[15 + n] * fArray3[15]) * this.8l;
            n += 16;
        }
    }

    private void 6n(0k k) {
        float[] fArray = this.8M;
        float[] fArray2 = this.8q;
        int n = 0;
        for (int i = 0; i < 32; ++i) {
            float f;
            float[] fArray3 = 8i[i];
            fArray2[i] = f = (fArray[15 + n] * fArray3[0] + fArray[14 + n] * fArray3[1] + fArray[13 + n] * fArray3[2] + fArray[12 + n] * fArray3[3] + fArray[11 + n] * fArray3[4] + fArray[10 + n] * fArray3[5] + fArray[9 + n] * fArray3[6] + fArray[8 + n] * fArray3[7] + fArray[7 + n] * fArray3[8] + fArray[6 + n] * fArray3[9] + fArray[5 + n] * fArray3[10] + fArray[4 + n] * fArray3[11] + fArray[3 + n] * fArray3[12] + fArray[2 + n] * fArray3[13] + fArray[1 + n] * fArray3[14] + fArray[0 + n] * fArray3[15]) * this.8l;
            n += 16;
        }
    }

    private void 8(0k k) {
        switch (this.5) {
            case 0: {
                this.2(k);
                break;
            }
            case 1: {
                this.6i(k);
                break;
            }
            case 2: {
                this.60(k);
                break;
            }
            case 3: {
                this.6(k);
                break;
            }
            case 4: {
                this.1(k);
                break;
            }
            case 5: {
                this.67(k);
                break;
            }
            case 6: {
                this.7(k);
                break;
            }
            case 7: {
                this.5(k);
                break;
            }
            case 8: {
                this.64(k);
                break;
            }
            case 9: {
                this.3(k);
                break;
            }
            case 10: {
                this.9(k);
                break;
            }
            case 11: {
                this.4(k);
                break;
            }
            case 12: {
                this.6w(k);
                break;
            }
            case 13: {
                this.6Y(k);
                break;
            }
            case 14: {
                this.0(k);
                break;
            }
            case 15: {
                this.6n(k);
            }
        }
        if (k != null) {
            k.3(this.8W, this.8q);
        }
    }

    public void 6z(0k k) {
        this.3();
        this.8(k);
        this.5 = this.5 + 1 & 0xF;
        this.8M = this.8M == this.88 ? this.8C : this.88;
        for (int i = 0; i < 32; ++i) {
            this.82[i] = 0.0f;
        }
    }

    private static float[] 6() {
        try {
            Class<Float> clazz = Float.TYPE;
            Object object = 6.9("sfd.ser", clazz, 512);
            return (float[])object;
        }
        catch (IOException iOException) {
            throw new ExceptionInInitializerError(iOException);
        }
    }

    private static float[][] 2(float[] fArray, int n) {
        int n2 = fArray.length / n;
        float[][] fArrayArray = new float[n2][];
        for (int i = 0; i < n2; ++i) {
            fArrayArray[i] = 97.2(fArray, i * n, n);
        }
        return fArrayArray;
    }

    private static float[] 2(float[] fArray, int n, int n2) {
        if (n + n2 > fArray.length) {
            n2 = fArray.length - n;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        float[] fArray2 = new float[n2];
        for (int i = 0; i < n2; ++i) {
            fArray2[i] = fArray[n + i];
        }
        return fArray2;
    }
}

