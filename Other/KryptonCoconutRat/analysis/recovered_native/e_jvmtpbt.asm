; objdump -d -M intel .jvmtpbt section (custom protector code)

e.dll:     file format pei-x86-64


Disassembly of section .jvmtpbt:

00007ffaf57d4000 <.jvmtpbt>:
    7ffaf57d4000:	c7 01 65 53 fd cc    	mov    DWORD PTR [rcx],0xccfd5365
    7ffaf57d4006:	c7 02 57 6e f8 f7    	mov    DWORD PTR [rdx],0xf7f86e57
    7ffaf57d400c:	41 c7 00 d9 33 58 36 	mov    DWORD PTR [r8],0x365833d9
    7ffaf57d4013:	41 c7 01 6c d4 b4 30 	mov    DWORD PTR [r9],0x30b4d46c
    7ffaf57d401a:	c3                   	ret
    7ffaf57d401b:	0f 1f 44 00 00       	nop    DWORD PTR [rax+rax*1+0x0]
    7ffaf57d4020:	56                   	push   rsi
    7ffaf57d4021:	57                   	push   rdi
    7ffaf57d4022:	53                   	push   rbx
    7ffaf57d4023:	48 81 ec e0 00 00 00 	sub    rsp,0xe0
    7ffaf57d402a:	66 44 0f 7f bc 24 d0 	movdqa XMMWORD PTR [rsp+0xd0],xmm15
    7ffaf57d4031:	00 00 00 
    7ffaf57d4034:	66 44 0f 7f b4 24 c0 	movdqa XMMWORD PTR [rsp+0xc0],xmm14
    7ffaf57d403b:	00 00 00 
    7ffaf57d403e:	66 44 0f 7f ac 24 b0 	movdqa XMMWORD PTR [rsp+0xb0],xmm13
    7ffaf57d4045:	00 00 00 
    7ffaf57d4048:	66 44 0f 7f a4 24 a0 	movdqa XMMWORD PTR [rsp+0xa0],xmm12
    7ffaf57d404f:	00 00 00 
    7ffaf57d4052:	66 44 0f 7f 9c 24 90 	movdqa XMMWORD PTR [rsp+0x90],xmm11
    7ffaf57d4059:	00 00 00 
    7ffaf57d405c:	66 44 0f 7f 94 24 80 	movdqa XMMWORD PTR [rsp+0x80],xmm10
    7ffaf57d4063:	00 00 00 
    7ffaf57d4066:	66 44 0f 7f 4c 24 70 	movdqa XMMWORD PTR [rsp+0x70],xmm9
    7ffaf57d406d:	66 44 0f 7f 44 24 60 	movdqa XMMWORD PTR [rsp+0x60],xmm8
    7ffaf57d4074:	66 0f 7f 7c 24 50    	movdqa XMMWORD PTR [rsp+0x50],xmm7
    7ffaf57d407a:	66 0f 7f 74 24 40    	movdqa XMMWORD PTR [rsp+0x40],xmm6
    7ffaf57d4080:	85 d2                	test   edx,edx
    7ffaf57d4082:	0f 84 bf 04 00 00    	je     0x7ffaf57d4547
    7ffaf57d4088:	8b 84 24 28 01 00 00 	mov    eax,DWORD PTR [rsp+0x128]
    7ffaf57d408f:	44 8b 94 24 20 01 00 	mov    r10d,DWORD PTR [rsp+0x120]
    7ffaf57d4096:	00 
    7ffaf57d4097:	41 83 ca 01          	or     r10d,0x1
    7ffaf57d409b:	41 89 d3             	mov    r11d,edx
    7ffaf57d409e:	83 fa 03             	cmp    edx,0x3
    7ffaf57d40a1:	77 07                	ja     0x7ffaf57d40aa
    7ffaf57d40a3:	31 d2                	xor    edx,edx
    7ffaf57d40a5:	e9 5b 04 00 00       	jmp    0x7ffaf57d4505
    7ffaf57d40aa:	66 41 0f 6e c9       	movd   xmm1,r9d
    7ffaf57d40af:	66 41 0f 6e d0       	movd   xmm2,r8d
    7ffaf57d40b4:	66 41 0f 6e da       	movd   xmm3,r10d
    7ffaf57d40b9:	66 0f 6e f8          	movd   xmm7,eax
    7ffaf57d40bd:	83 fa 10             	cmp    edx,0x10
    7ffaf57d40c0:	73 07                	jae    0x7ffaf57d40c9
    7ffaf57d40c2:	31 d2                	xor    edx,edx
    7ffaf57d40c4:	e9 16 03 00 00       	jmp    0x7ffaf57d43df
    7ffaf57d40c9:	44 89 da             	mov    edx,r11d
    7ffaf57d40cc:	83 e2 f0             	and    edx,0xfffffff0
    7ffaf57d40cf:	66 0f 7f 4c 24 30    	movdqa XMMWORD PTR [rsp+0x30],xmm1
    7ffaf57d40d5:	66 0f 70 e1 00       	pshufd xmm4,xmm1,0x0
    7ffaf57d40da:	66 0f 7f 54 24 20    	movdqa XMMWORD PTR [rsp+0x20],xmm2
    7ffaf57d40e0:	66 0f 70 ea 00       	pshufd xmm5,xmm2,0x0
    7ffaf57d40e5:	66 0f 7f 5c 24 10    	movdqa XMMWORD PTR [rsp+0x10],xmm3
    7ffaf57d40eb:	66 0f 70 f3 00       	pshufd xmm6,xmm3,0x0
    7ffaf57d40f0:	66 0f 7f 3c 24       	movdqa XMMWORD PTR [rsp],xmm7
    7ffaf57d40f5:	66 0f 70 ff 00       	pshufd xmm7,xmm7,0x0
    7ffaf57d40fa:	66 44 0f 6f 2d 1d b4 	movdqa xmm13,XMMWORD PTR [rip+0xffffffffffd8b41d]        # 0x7ffaf555f520
    7ffaf57d4101:	d8 ff 
    7ffaf57d4103:	66 44 0f 6f 0d 24 b4 	movdqa xmm9,XMMWORD PTR [rip+0xffffffffffd8b424]        # 0x7ffaf555f530
    7ffaf57d410a:	d8 ff 
    7ffaf57d410c:	66 44 0f 6f 35 2b b4 	movdqa xmm14,XMMWORD PTR [rip+0xffffffffffd8b42b]        # 0x7ffaf555f540
    7ffaf57d4113:	d8 ff 
    7ffaf57d4115:	66 44 0f 6f 1d 32 b4 	movdqa xmm11,XMMWORD PTR [rip+0xffffffffffd8b432]        # 0x7ffaf555f550
    7ffaf57d411c:	d8 ff 
    7ffaf57d411e:	31 f6                	xor    esi,esi
    7ffaf57d4120:	66 44 0f 6f 3d 47 b4 	movdqa xmm15,XMMWORD PTR [rip+0xffffffffffd8b447]        # 0x7ffaf555f570
    7ffaf57d4127:	d8 ff 
    7ffaf57d4129:	0f 1f 80 00 00 00 00 	nop    DWORD PTR [rax+0x0]
    7ffaf57d4130:	66 41 0f 6f cd       	movdqa xmm1,xmm13
    7ffaf57d4135:	66 0f 6f 05 23 b4 d8 	movdqa xmm0,XMMWORD PTR [rip+0xffffffffffd8b423]        # 0x7ffaf555f560
    7ffaf57d413c:	ff 
    7ffaf57d413d:	66 0f ef c8          	pxor   xmm1,xmm0
    7ffaf57d4141:	66 41 0f 6f d1       	movdqa xmm2,xmm9
    7ffaf57d4146:	66 0f ef d0          	pxor   xmm2,xmm0
    7ffaf57d414a:	66 41 0f 6f de       	movdqa xmm3,xmm14
    7ffaf57d414f:	66 0f ef d8          	pxor   xmm3,xmm0
    7ffaf57d4153:	66 45 0f 6f e3       	movdqa xmm12,xmm11
    7ffaf57d4158:	66 44 0f ef e0       	pxor   xmm12,xmm0
    7ffaf57d415d:	66 41 0f 6f c3       	movdqa xmm0,xmm11
    7ffaf57d4162:	66 41 0f fe c3       	paddd  xmm0,xmm11
    7ffaf57d4167:	66 45 0f 6f c5       	movdqa xmm8,xmm13
    7ffaf57d416c:	66 45 0f fe c5       	paddd  xmm8,xmm13
    7ffaf57d4171:	66 45 0f db c7       	pand   xmm8,xmm15
    7ffaf57d4176:	66 44 0f fe c1       	paddd  xmm8,xmm1
    7ffaf57d417b:	66 41 0f 6f c9       	movdqa xmm1,xmm9
    7ffaf57d4180:	66 41 0f fe c9       	paddd  xmm1,xmm9
    7ffaf57d4185:	66 41 0f db cf       	pand   xmm1,xmm15
    7ffaf57d418a:	66 0f fe ca          	paddd  xmm1,xmm2
    7ffaf57d418e:	66 45 0f 6f d6       	movdqa xmm10,xmm14
    7ffaf57d4193:	66 45 0f fe d6       	paddd  xmm10,xmm14
    7ffaf57d4198:	66 45 0f db d7       	pand   xmm10,xmm15
    7ffaf57d419d:	66 44 0f fe d3       	paddd  xmm10,xmm3
    7ffaf57d41a2:	66 41 0f db c7       	pand   xmm0,xmm15
    7ffaf57d41a7:	66 41 0f fe c4       	paddd  xmm0,xmm12
    7ffaf57d41ac:	66 41 0f 70 d0 f5    	pshufd xmm2,xmm8,0xf5
    7ffaf57d41b2:	66 44 0f f4 c4       	pmuludq xmm8,xmm4
    7ffaf57d41b7:	66 41 0f 70 d8 e8    	pshufd xmm3,xmm8,0xe8
    7ffaf57d41bd:	66 44 0f 70 c4 f5    	pshufd xmm8,xmm4,0xf5
    7ffaf57d41c3:	66 41 0f f4 d0       	pmuludq xmm2,xmm8
    7ffaf57d41c8:	66 0f 70 d2 e8       	pshufd xmm2,xmm2,0xe8
    7ffaf57d41cd:	66 0f 62 da          	punpckldq xmm3,xmm2
    7ffaf57d41d1:	66 44 0f 70 e1 f5    	pshufd xmm12,xmm1,0xf5
    7ffaf57d41d7:	66 0f f4 cc          	pmuludq xmm1,xmm4
    7ffaf57d41db:	66 0f 70 d1 e8       	pshufd xmm2,xmm1,0xe8
    7ffaf57d41e0:	66 45 0f f4 e0       	pmuludq xmm12,xmm8
    7ffaf57d41e5:	66 41 0f 70 cc e8    	pshufd xmm1,xmm12,0xe8
    7ffaf57d41eb:	66 0f 62 d1          	punpckldq xmm2,xmm1
    7ffaf57d41ef:	66 45 0f 70 e2 f5    	pshufd xmm12,xmm10,0xf5
    7ffaf57d41f5:	66 44 0f f4 d4       	pmuludq xmm10,xmm4
    7ffaf57d41fa:	66 41 0f 70 ca e8    	pshufd xmm1,xmm10,0xe8
    7ffaf57d4200:	66 45 0f f4 e0       	pmuludq xmm12,xmm8
    7ffaf57d4205:	66 45 0f 70 d4 e8    	pshufd xmm10,xmm12,0xe8
    7ffaf57d420b:	66 41 0f 62 ca       	punpckldq xmm1,xmm10
    7ffaf57d4210:	66 44 0f 70 d0 f5    	pshufd xmm10,xmm0,0xf5
    7ffaf57d4216:	66 0f f4 c4          	pmuludq xmm0,xmm4
    7ffaf57d421a:	66 0f 70 c0 e8       	pshufd xmm0,xmm0,0xe8
    7ffaf57d421f:	66 45 0f f4 d0       	pmuludq xmm10,xmm8
    7ffaf57d4224:	66 45 0f 70 c2 e8    	pshufd xmm8,xmm10,0xe8
    7ffaf57d422a:	66 41 0f 62 c0       	punpckldq xmm0,xmm8
    7ffaf57d422f:	66 0f ef c5          	pxor   xmm0,xmm5
    7ffaf57d4233:	66 0f ef cd          	pxor   xmm1,xmm5
    7ffaf57d4237:	66 0f ef d5          	pxor   xmm2,xmm5
    7ffaf57d423b:	66 0f ef dd          	pxor   xmm3,xmm5
    7ffaf57d423f:	66 44 0f 70 c3 f5    	pshufd xmm8,xmm3,0xf5
    7ffaf57d4245:	66 0f f4 de          	pmuludq xmm3,xmm6
    7ffaf57d4249:	66 0f 70 db e8       	pshufd xmm3,xmm3,0xe8
    7ffaf57d424e:	66 44 0f 70 d6 f5    	pshufd xmm10,xmm6,0xf5
    7ffaf57d4254:	66 45 0f f4 c2       	pmuludq xmm8,xmm10
    7ffaf57d4259:	66 45 0f 70 c0 e8    	pshufd xmm8,xmm8,0xe8
    7ffaf57d425f:	66 41 0f 62 d8       	punpckldq xmm3,xmm8
    7ffaf57d4264:	66 44 0f 70 c2 f5    	pshufd xmm8,xmm2,0xf5
    7ffaf57d426a:	66 0f f4 d6          	pmuludq xmm2,xmm6
    7ffaf57d426e:	66 0f 70 d2 e8       	pshufd xmm2,xmm2,0xe8
    7ffaf57d4273:	66 45 0f f4 c2       	pmuludq xmm8,xmm10
    7ffaf57d4278:	66 45 0f 70 c0 e8    	pshufd xmm8,xmm8,0xe8
    7ffaf57d427e:	66 41 0f 62 d0       	punpckldq xmm2,xmm8
    7ffaf57d4283:	66 44 0f 70 c1 f5    	pshufd xmm8,xmm1,0xf5
    7ffaf57d4289:	66 0f f4 ce          	pmuludq xmm1,xmm6
    7ffaf57d428d:	66 44 0f 70 e1 e8    	pshufd xmm12,xmm1,0xe8
    7ffaf57d4293:	66 45 0f f4 c2       	pmuludq xmm8,xmm10
    7ffaf57d4298:	66 41 0f 70 c8 e8    	pshufd xmm1,xmm8,0xe8
    7ffaf57d429e:	66 44 0f 62 e1       	punpckldq xmm12,xmm1
    7ffaf57d42a3:	66 0f 70 c8 f5       	pshufd xmm1,xmm0,0xf5
    7ffaf57d42a8:	66 41 0f f4 ca       	pmuludq xmm1,xmm10
    7ffaf57d42ad:	66 0f f4 c6          	pmuludq xmm0,xmm6
    7ffaf57d42b1:	66 44 0f 70 c0 e8    	pshufd xmm8,xmm0,0xe8
    7ffaf57d42b7:	66 0f 70 c1 e8       	pshufd xmm0,xmm1,0xe8
    7ffaf57d42bc:	66 44 0f 62 c0       	punpckldq xmm8,xmm0
    7ffaf57d42c1:	66 0f 6f c3          	movdqa xmm0,xmm3
    7ffaf57d42c5:	66 0f 72 d0 10       	psrld  xmm0,0x10
    7ffaf57d42ca:	66 0f ef c3          	pxor   xmm0,xmm3
    7ffaf57d42ce:	66 0f 6f ca          	movdqa xmm1,xmm2
    7ffaf57d42d2:	66 0f 72 d1 10       	psrld  xmm1,0x10
    7ffaf57d42d7:	66 0f ef ca          	pxor   xmm1,xmm2
    7ffaf57d42db:	66 41 0f 6f dc       	movdqa xmm3,xmm12
    7ffaf57d42e0:	66 0f 72 d3 10       	psrld  xmm3,0x10
    7ffaf57d42e5:	66 41 0f ef dc       	pxor   xmm3,xmm12
    7ffaf57d42ea:	66 41 0f 6f d0       	movdqa xmm2,xmm8
    7ffaf57d42ef:	66 0f 72 d2 10       	psrld  xmm2,0x10
    7ffaf57d42f4:	66 41 0f ef d0       	pxor   xmm2,xmm8
    7ffaf57d42f9:	66 44 0f 6f c2       	movdqa xmm8,xmm2
    7ffaf57d42fe:	66 44 0f ef c7       	pxor   xmm8,xmm7
    7ffaf57d4303:	66 0f db d7          	pand   xmm2,xmm7
    7ffaf57d4307:	66 0f fe d2          	paddd  xmm2,xmm2
    7ffaf57d430b:	66 41 0f fe d0       	paddd  xmm2,xmm8
    7ffaf57d4310:	66 44 0f 6f c3       	movdqa xmm8,xmm3
    7ffaf57d4315:	66 44 0f ef c7       	pxor   xmm8,xmm7
    7ffaf57d431a:	66 0f db df          	pand   xmm3,xmm7
    7ffaf57d431e:	66 0f fe db          	paddd  xmm3,xmm3
    7ffaf57d4322:	66 41 0f fe d8       	paddd  xmm3,xmm8
    7ffaf57d4327:	66 44 0f 6f c1       	movdqa xmm8,xmm1
    7ffaf57d432c:	66 44 0f ef c7       	pxor   xmm8,xmm7
    7ffaf57d4331:	66 0f db cf          	pand   xmm1,xmm7
    7ffaf57d4335:	66 0f fe c9          	paddd  xmm1,xmm1
    7ffaf57d4339:	66 41 0f fe c8       	paddd  xmm1,xmm8
    7ffaf57d433e:	66 44 0f 6f c0       	movdqa xmm8,xmm0
    7ffaf57d4343:	66 44 0f ef c7       	pxor   xmm8,xmm7
    7ffaf57d4348:	66 0f db c7          	pand   xmm0,xmm7
    7ffaf57d434c:	66 0f fe c0          	paddd  xmm0,xmm0
    7ffaf57d4350:	66 41 0f fe c0       	paddd  xmm0,xmm8
    7ffaf57d4355:	66 44 0f 6f 05 32 b2 	movdqa xmm8,XMMWORD PTR [rip+0xffffffffffd8b232]        # 0x7ffaf555f590
    7ffaf57d435c:	d8 ff 
    7ffaf57d435e:	66 41 0f db d0       	pand   xmm2,xmm8
    7ffaf57d4363:	66 41 0f db d8       	pand   xmm3,xmm8
    7ffaf57d4368:	66 0f 67 d3          	packuswb xmm2,xmm3
    7ffaf57d436c:	66 41 0f db c8       	pand   xmm1,xmm8
    7ffaf57d4371:	66 41 0f db c0       	pand   xmm0,xmm8
    7ffaf57d4376:	66 0f 67 c8          	packuswb xmm1,xmm0
    7ffaf57d437a:	66 0f 67 d1          	packuswb xmm2,xmm1
    7ffaf57d437e:	f3 0f 6f 04 31       	movdqu xmm0,XMMWORD PTR [rcx+rsi*1]
    7ffaf57d4383:	66 0f ef d0          	pxor   xmm2,xmm0
    7ffaf57d4387:	f3 0f 7f 14 31       	movdqu XMMWORD PTR [rcx+rsi*1],xmm2
    7ffaf57d438c:	48 83 c6 10          	add    rsi,0x10
    7ffaf57d4390:	66 0f 6f 05 e8 b1 d8 	movdqa xmm0,XMMWORD PTR [rip+0xffffffffffd8b1e8]        # 0x7ffaf555f580
    7ffaf57d4397:	ff 
    7ffaf57d4398:	66 44 0f fe d8       	paddd  xmm11,xmm0
    7ffaf57d439d:	66 44 0f fe f0       	paddd  xmm14,xmm0
    7ffaf57d43a2:	66 44 0f fe c8       	paddd  xmm9,xmm0
    7ffaf57d43a7:	66 44 0f fe e8       	paddd  xmm13,xmm0
    7ffaf57d43ac:	48 39 f2             	cmp    rdx,rsi
    7ffaf57d43af:	0f 85 7b fd ff ff    	jne    0x7ffaf57d4130
    7ffaf57d43b5:	44 39 da             	cmp    edx,r11d
    7ffaf57d43b8:	66 0f 6f 4c 24 30    	movdqa xmm1,XMMWORD PTR [rsp+0x30]
    7ffaf57d43be:	66 0f 6f 54 24 20    	movdqa xmm2,XMMWORD PTR [rsp+0x20]
    7ffaf57d43c4:	66 0f 6f 5c 24 10    	movdqa xmm3,XMMWORD PTR [rsp+0x10]
    7ffaf57d43ca:	66 0f 6f 3c 24       	movdqa xmm7,XMMWORD PTR [rsp]
    7ffaf57d43cf:	0f 84 72 01 00 00    	je     0x7ffaf57d4547
    7ffaf57d43d5:	41 f6 c3 0c          	test   r11b,0xc
    7ffaf57d43d9:	0f 84 26 01 00 00    	je     0x7ffaf57d4505
    7ffaf57d43df:	48 89 d6             	mov    rsi,rdx
    7ffaf57d43e2:	44 89 da             	mov    edx,r11d
    7ffaf57d43e5:	83 e2 fc             	and    edx,0xfffffffc
    7ffaf57d43e8:	66 0f 6e c6          	movd   xmm0,esi
    7ffaf57d43ec:	66 0f 70 e0 00       	pshufd xmm4,xmm0,0x0
    7ffaf57d43f1:	66 0f eb 25 57 b1 d8 	por    xmm4,XMMWORD PTR [rip+0xffffffffffd8b157]        # 0x7ffaf555f550
    7ffaf57d43f8:	ff 
    7ffaf57d43f9:	66 0f 70 c1 00       	pshufd xmm0,xmm1,0x0
    7ffaf57d43fe:	66 0f 70 ca 00       	pshufd xmm1,xmm2,0x0
    7ffaf57d4403:	66 0f 70 d3 00       	pshufd xmm2,xmm3,0x0
    7ffaf57d4408:	66 0f 70 df 00       	pshufd xmm3,xmm7,0x0
    7ffaf57d440d:	66 0f 6f 2d 4b b1 d8 	movdqa xmm5,XMMWORD PTR [rip+0xffffffffffd8b14b]        # 0x7ffaf555f560
    7ffaf57d4414:	ff 
    7ffaf57d4415:	66 0f 6f 35 53 b1 d8 	movdqa xmm6,XMMWORD PTR [rip+0xffffffffffd8b153]        # 0x7ffaf555f570
    7ffaf57d441c:	ff 
    7ffaf57d441d:	66 0f 70 f8 f5       	pshufd xmm7,xmm0,0xf5
    7ffaf57d4422:	66 44 0f 70 c2 f5    	pshufd xmm8,xmm2,0xf5
    7ffaf57d4428:	66 44 0f 6f 0d 5f b1 	movdqa xmm9,XMMWORD PTR [rip+0xffffffffffd8b15f]        # 0x7ffaf555f590
    7ffaf57d442f:	d8 ff 
    7ffaf57d4431:	66 44 0f 6f 15 66 b1 	movdqa xmm10,XMMWORD PTR [rip+0xffffffffffd8b166]        # 0x7ffaf555f5a0
    7ffaf57d4438:	d8 ff 
    7ffaf57d443a:	66 0f 1f 44 00 00    	nop    WORD PTR [rax+rax*1+0x0]
    7ffaf57d4440:	66 44 0f 6f dc       	movdqa xmm11,xmm4
    7ffaf57d4445:	66 44 0f ef dd       	pxor   xmm11,xmm5
    7ffaf57d444a:	66 44 0f 6f e4       	movdqa xmm12,xmm4
    7ffaf57d444f:	66 44 0f fe e4       	paddd  xmm12,xmm4
    7ffaf57d4454:	66 44 0f db e6       	pand   xmm12,xmm6
    7ffaf57d4459:	66 45 0f fe e3       	paddd  xmm12,xmm11
    7ffaf57d445e:	66 45 0f 70 dc f5    	pshufd xmm11,xmm12,0xf5
    7ffaf57d4464:	66 44 0f f4 e0       	pmuludq xmm12,xmm0
    7ffaf57d4469:	66 45 0f 70 e4 e8    	pshufd xmm12,xmm12,0xe8
    7ffaf57d446f:	66 44 0f f4 df       	pmuludq xmm11,xmm7
    7ffaf57d4474:	66 45 0f 70 db e8    	pshufd xmm11,xmm11,0xe8
    7ffaf57d447a:	66 45 0f 62 e3       	punpckldq xmm12,xmm11
    7ffaf57d447f:	66 44 0f ef e1       	pxor   xmm12,xmm1
    7ffaf57d4484:	66 45 0f 70 dc f5    	pshufd xmm11,xmm12,0xf5
    7ffaf57d448a:	66 44 0f f4 e2       	pmuludq xmm12,xmm2
    7ffaf57d448f:	66 45 0f 70 e4 e8    	pshufd xmm12,xmm12,0xe8
    7ffaf57d4495:	66 45 0f f4 d8       	pmuludq xmm11,xmm8
    7ffaf57d449a:	66 45 0f 70 db e8    	pshufd xmm11,xmm11,0xe8
    7ffaf57d44a0:	66 45 0f 62 e3       	punpckldq xmm12,xmm11
    7ffaf57d44a5:	66 45 0f 6f dc       	movdqa xmm11,xmm12
    7ffaf57d44aa:	66 41 0f 72 d3 10    	psrld  xmm11,0x10
    7ffaf57d44b0:	66 45 0f ef dc       	pxor   xmm11,xmm12
    7ffaf57d44b5:	66 45 0f 6f e3       	movdqa xmm12,xmm11
    7ffaf57d44ba:	66 44 0f ef e3       	pxor   xmm12,xmm3
    7ffaf57d44bf:	66 44 0f db db       	pand   xmm11,xmm3
    7ffaf57d44c4:	66 45 0f fe db       	paddd  xmm11,xmm11
    7ffaf57d44c9:	66 45 0f fe dc       	paddd  xmm11,xmm12
    7ffaf57d44ce:	66 45 0f db d9       	pand   xmm11,xmm9
    7ffaf57d44d3:	66 45 0f 67 db       	packuswb xmm11,xmm11
    7ffaf57d44d8:	66 45 0f 67 db       	packuswb xmm11,xmm11
    7ffaf57d44dd:	66 44 0f 6e 24 31    	movd   xmm12,DWORD PTR [rcx+rsi*1]
    7ffaf57d44e3:	66 45 0f ef e3       	pxor   xmm12,xmm11
    7ffaf57d44e8:	66 44 0f 7e 24 31    	movd   DWORD PTR [rcx+rsi*1],xmm12
    7ffaf57d44ee:	48 83 c6 04          	add    rsi,0x4
    7ffaf57d44f2:	66 41 0f fe e2       	paddd  xmm4,xmm10
    7ffaf57d44f7:	48 39 f2             	cmp    rdx,rsi
    7ffaf57d44fa:	0f 85 40 ff ff ff    	jne    0x7ffaf57d4440
    7ffaf57d4500:	44 39 da             	cmp    edx,r11d
    7ffaf57d4503:	74 42                	je     0x7ffaf57d4547
    7ffaf57d4505:	8d 34 12             	lea    esi,[rdx+rdx*1]
    7ffaf57d4508:	0f 1f 84 00 00 00 00 	nop    DWORD PTR [rax+rax*1+0x0]
    7ffaf57d450f:	00 
    7ffaf57d4510:	89 d7                	mov    edi,edx
    7ffaf57d4512:	83 f7 01             	xor    edi,0x1
    7ffaf57d4515:	89 f3                	mov    ebx,esi
    7ffaf57d4517:	83 e3 02             	and    ebx,0x2
    7ffaf57d451a:	01 fb                	add    ebx,edi
    7ffaf57d451c:	41 0f af d9          	imul   ebx,r9d
    7ffaf57d4520:	44 31 c3             	xor    ebx,r8d
    7ffaf57d4523:	41 0f af da          	imul   ebx,r10d
    7ffaf57d4527:	89 df                	mov    edi,ebx
    7ffaf57d4529:	c1 ef 10             	shr    edi,0x10
    7ffaf57d452c:	31 df                	xor    edi,ebx
    7ffaf57d452e:	89 fb                	mov    ebx,edi
    7ffaf57d4530:	31 c3                	xor    ebx,eax
    7ffaf57d4532:	21 c7                	and    edi,eax
    7ffaf57d4534:	8d 3c 7b             	lea    edi,[rbx+rdi*2]
    7ffaf57d4537:	40 30 3c 11          	xor    BYTE PTR [rcx+rdx*1],dil
    7ffaf57d453b:	48 83 c2 01          	add    rdx,0x1
    7ffaf57d453f:	83 c6 02             	add    esi,0x2
    7ffaf57d4542:	49 39 d3             	cmp    r11,rdx
    7ffaf57d4545:	75 c9                	jne    0x7ffaf57d4510
    7ffaf57d4547:	0f 28 74 24 40       	movaps xmm6,XMMWORD PTR [rsp+0x40]
    7ffaf57d454c:	0f 28 7c 24 50       	movaps xmm7,XMMWORD PTR [rsp+0x50]
    7ffaf57d4551:	44 0f 28 44 24 60    	movaps xmm8,XMMWORD PTR [rsp+0x60]
    7ffaf57d4557:	44 0f 28 4c 24 70    	movaps xmm9,XMMWORD PTR [rsp+0x70]
    7ffaf57d455d:	44 0f 28 94 24 80 00 	movaps xmm10,XMMWORD PTR [rsp+0x80]
    7ffaf57d4564:	00 00 
    7ffaf57d4566:	44 0f 28 9c 24 90 00 	movaps xmm11,XMMWORD PTR [rsp+0x90]
    7ffaf57d456d:	00 00 
    7ffaf57d456f:	44 0f 28 a4 24 a0 00 	movaps xmm12,XMMWORD PTR [rsp+0xa0]
    7ffaf57d4576:	00 00 
    7ffaf57d4578:	44 0f 28 ac 24 b0 00 	movaps xmm13,XMMWORD PTR [rsp+0xb0]
    7ffaf57d457f:	00 00 
    7ffaf57d4581:	44 0f 28 b4 24 c0 00 	movaps xmm14,XMMWORD PTR [rsp+0xc0]
    7ffaf57d4588:	00 00 
    7ffaf57d458a:	44 0f 28 bc 24 d0 00 	movaps xmm15,XMMWORD PTR [rsp+0xd0]
    7ffaf57d4591:	00 00 
    7ffaf57d4593:	48 81 c4 e0 00 00 00 	add    rsp,0xe0
    7ffaf57d459a:	5b                   	pop    rbx
    7ffaf57d459b:	5f                   	pop    rdi
    7ffaf57d459c:	5e                   	pop    rsi
    7ffaf57d459d:	c3                   	ret
    7ffaf57d459e:	66 90                	xchg   ax,ax
    7ffaf57d45a0:	48 83 ec 28          	sub    rsp,0x28
    7ffaf57d45a4:	ff 15 36 ce d8 ff    	call   QWORD PTR [rip+0xffffffffffd8ce36]        # 0x7ffaf55613e0
    7ffaf57d45aa:	85 c0                	test   eax,eax
    7ffaf57d45ac:	0f 95 c0             	setne  al
    7ffaf57d45af:	48 83 c4 28          	add    rsp,0x28
    7ffaf57d45b3:	c3                   	ret
    7ffaf57d45b4:	66 2e 0f 1f 84 00 00 	cs nop WORD PTR [rax+rax*1+0x0]
    7ffaf57d45bb:	00 00 00 
    7ffaf57d45be:	66 90                	xchg   ax,ax
    7ffaf57d45c0:	48 83 ec 28          	sub    rsp,0x28
    7ffaf57d45c4:	ff 15 86 cd d8 ff    	call   QWORD PTR [rip+0xffffffffffd8cd86]        # 0x7ffaf5561350
    7ffaf57d45ca:	48 89 c1             	mov    rcx,rax
    7ffaf57d45cd:	ba ad de 00 00       	mov    edx,0xdead
    7ffaf57d45d2:	48 83 c4 28          	add    rsp,0x28
    7ffaf57d45d6:	48 ff 25 53 ce d8 ff 	rex.W jmp QWORD PTR [rip+0xffffffffffd8ce53]        # 0x7ffaf5561430
    7ffaf57d45dd:	0f 1f 00             	nop    DWORD PTR [rax]
    7ffaf57d45e0:	56                   	push   rsi
    7ffaf57d45e1:	57                   	push   rdi
    7ffaf57d45e2:	48 83 ec 48          	sub    rsp,0x48
    7ffaf57d45e6:	48 8b 05 13 0a 00 00 	mov    rax,QWORD PTR [rip+0xa13]        # 0x7ffaf57d5000
    7ffaf57d45ed:	48 b9 31 4b 41 50 54 	movabs rcx,0x4a564d5450414b31
    7ffaf57d45f4:	4d 56 4a 
    7ffaf57d45f7:	48 39 c8             	cmp    rax,rcx
    7ffaf57d45fa:	0f 85 0b 01 00 00    	jne    0x7ffaf57d470b
    7ffaf57d4600:	8b 0d 02 0a 00 00    	mov    ecx,DWORD PTR [rip+0xa02]        # 0x7ffaf57d5008
    7ffaf57d4606:	89 4c 24 30          	mov    DWORD PTR [rsp+0x30],ecx
    7ffaf57d460a:	8b 44 24 30          	mov    eax,DWORD PTR [rsp+0x30]
    7ffaf57d460e:	0f af 44 24 30       	imul   eax,DWORD PTR [rsp+0x30]
    7ffaf57d4613:	2b 44 24 30          	sub    eax,DWORD PTR [rsp+0x30]
    7ffaf57d4617:	83 f9 01             	cmp    ecx,0x1
    7ffaf57d461a:	0f 85 eb 00 00 00    	jne    0x7ffaf57d470b
    7ffaf57d4620:	83 e0 01             	and    eax,0x1
    7ffaf57d4623:	0f 85 e2 00 00 00    	jne    0x7ffaf57d470b
    7ffaf57d4629:	8b 35 dd 09 00 00    	mov    esi,DWORD PTR [rip+0x9dd]        # 0x7ffaf57d500c
    7ffaf57d462f:	89 74 24 30          	mov    DWORD PTR [rsp+0x30],esi
    7ffaf57d4633:	8b 44 24 30          	mov    eax,DWORD PTR [rsp+0x30]
    7ffaf57d4637:	0f af 44 24 30       	imul   eax,DWORD PTR [rsp+0x30]
    7ffaf57d463c:	2b 44 24 30          	sub    eax,DWORD PTR [rsp+0x30]
    7ffaf57d4640:	48 85 f6             	test   rsi,rsi
    7ffaf57d4643:	0f 84 c2 00 00 00    	je     0x7ffaf57d470b
    7ffaf57d4649:	83 e0 01             	and    eax,0x1
    7ffaf57d464c:	0f 85 b9 00 00 00    	jne    0x7ffaf57d470b
    7ffaf57d4652:	e8 49 ff ff ff       	call   0x7ffaf57d45a0
    7ffaf57d4657:	84 c0                	test   al,al
    7ffaf57d4659:	74 05                	je     0x7ffaf57d4660
    7ffaf57d465b:	e8 60 ff ff ff       	call   0x7ffaf57d45c0
    7ffaf57d4660:	48 8d 3d 99 09 00 00 	lea    rdi,[rip+0x999]        # 0x7ffaf57d5000
    7ffaf57d4667:	48 03 3d a2 09 00 00 	add    rdi,QWORD PTR [rip+0x9a2]        # 0x7ffaf57d5010
    7ffaf57d466e:	48 8d 4c 24 30       	lea    rcx,[rsp+0x30]
    7ffaf57d4673:	48 8d 54 24 44       	lea    rdx,[rsp+0x44]
    7ffaf57d4678:	4c 8d 44 24 40       	lea    r8,[rsp+0x40]
    7ffaf57d467d:	4c 8d 4c 24 3c       	lea    r9,[rsp+0x3c]
    7ffaf57d4682:	e8 79 f9 ff ff       	call   0x7ffaf57d4000
    7ffaf57d4687:	c7 44 24 34 00 00 00 	mov    DWORD PTR [rsp+0x34],0x0
    7ffaf57d468e:	00 
    7ffaf57d468f:	4c 8d 4c 24 34       	lea    r9,[rsp+0x34]
    7ffaf57d4694:	48 89 f9             	mov    rcx,rdi
    7ffaf57d4697:	48 89 f2             	mov    rdx,rsi
    7ffaf57d469a:	41 b8 40 00 00 00    	mov    r8d,0x40
    7ffaf57d46a0:	ff 15 9a cd d8 ff    	call   QWORD PTR [rip+0xffffffffffd8cd9a]        # 0x7ffaf5561440
    7ffaf57d46a6:	85 c0                	test   eax,eax
    7ffaf57d46a8:	74 61                	je     0x7ffaf57d470b
    7ffaf57d46aa:	44 8b 44 24 30       	mov    r8d,DWORD PTR [rsp+0x30]
    7ffaf57d46af:	44 8b 4c 24 44       	mov    r9d,DWORD PTR [rsp+0x44]
    7ffaf57d46b4:	8b 44 24 40          	mov    eax,DWORD PTR [rsp+0x40]
    7ffaf57d46b8:	8b 4c 24 3c          	mov    ecx,DWORD PTR [rsp+0x3c]
    7ffaf57d46bc:	89 4c 24 28          	mov    DWORD PTR [rsp+0x28],ecx
    7ffaf57d46c0:	89 44 24 20          	mov    DWORD PTR [rsp+0x20],eax
    7ffaf57d46c4:	48 89 f9             	mov    rcx,rdi
    7ffaf57d46c7:	89 f2                	mov    edx,esi
    7ffaf57d46c9:	e8 52 f9 ff ff       	call   0x7ffaf57d4020
    7ffaf57d46ce:	c7 44 24 38 00 00 00 	mov    DWORD PTR [rsp+0x38],0x0
    7ffaf57d46d5:	00 
    7ffaf57d46d6:	44 8b 44 24 34       	mov    r8d,DWORD PTR [rsp+0x34]
    7ffaf57d46db:	4c 8d 4c 24 38       	lea    r9,[rsp+0x38]
    7ffaf57d46e0:	48 89 f9             	mov    rcx,rdi
    7ffaf57d46e3:	48 89 f2             	mov    rdx,rsi
    7ffaf57d46e6:	ff 15 54 cd d8 ff    	call   QWORD PTR [rip+0xffffffffffd8cd54]        # 0x7ffaf5561440
    7ffaf57d46ec:	ff 15 5e cc d8 ff    	call   QWORD PTR [rip+0xffffffffffd8cc5e]        # 0x7ffaf5561350
    7ffaf57d46f2:	48 89 c1             	mov    rcx,rax
    7ffaf57d46f5:	48 89 fa             	mov    rdx,rdi
    7ffaf57d46f8:	49 89 f0             	mov    r8,rsi
    7ffaf57d46fb:	ff 15 47 cc d8 ff    	call   QWORD PTR [rip+0xffffffffffd8cc47]        # 0x7ffaf5561348
    7ffaf57d4701:	c7 05 fd 08 00 00 02 	mov    DWORD PTR [rip+0x8fd],0x2        # 0x7ffaf57d5008
    7ffaf57d4708:	00 00 00 
    7ffaf57d470b:	48 83 c4 48          	add    rsp,0x48
    7ffaf57d470f:	5f                   	pop    rdi
    7ffaf57d4710:	5e                   	pop    rsi
    7ffaf57d4711:	c3                   	ret
    7ffaf57d4712:	66 2e 0f 1f 84 00 00 	cs nop WORD PTR [rax+rax*1+0x0]
    7ffaf57d4719:	00 00 00 
    7ffaf57d471c:	0f 1f 40 00          	nop    DWORD PTR [rax+0x0]
    7ffaf57d4720:	83 fa 01             	cmp    edx,0x1
    7ffaf57d4723:	0f 84 b7 fe ff ff    	je     0x7ffaf57d45e0
    7ffaf57d4729:	c3                   	ret
    7ffaf57d472a:	66 0f 1f 44 00 00    	nop    WORD PTR [rax+rax*1+0x0]
    7ffaf57d4730:	48 83 ec 28          	sub    rsp,0x28
    7ffaf57d4734:	e8 a7 fe ff ff       	call   0x7ffaf57d45e0
    7ffaf57d4739:	b8 06 00 01 00       	mov    eax,0x10006
    7ffaf57d473e:	48 83 c4 28          	add    rsp,0x28
    7ffaf57d4742:	c3                   	ret

; jvmtp_seed + Java_a_b804821ee8d998c32_a_init exports

e.dll:     file format pei-x86-64


Disassembly of section .text:

00007ffaf5303af0 <.text+0xb72af0>:
    7ffaf5303af0:	48 85 c9             	test   rcx,rcx
    7ffaf5303af3:	0f 94 c0             	sete   al
    7ffaf5303af6:	83 fa 20             	cmp    edx,0x20
    7ffaf5303af9:	0f 9c c2             	setl   dl
    7ffaf5303afc:	08 c2                	or     dl,al
    7ffaf5303afe:	0f 84 0c 00 00 00    	je     0x7ffaf5303b10
    7ffaf5303b04:	c3                   	ret
    7ffaf5303b05:	cc                   	int3
    7ffaf5303b06:	cc                   	int3
    7ffaf5303b07:	cc                   	int3
    7ffaf5303b08:	cc                   	int3
    7ffaf5303b09:	cc                   	int3
    7ffaf5303b0a:	cc                   	int3
    7ffaf5303b0b:	cc                   	int3
    7ffaf5303b0c:	cc                   	int3
    7ffaf5303b0d:	cc                   	int3
    7ffaf5303b0e:	cc                   	int3
    7ffaf5303b0f:	cc                   	int3
    7ffaf5303b10:	56                   	push   rsi
    7ffaf5303b11:	48 83 ec 30          	sub    rsp,0x30
    7ffaf5303b15:	48 89 ce             	mov    rsi,rcx
    7ffaf5303b18:	e8 c3 2f 01 00       	call   0x7ffaf5316ae0
    7ffaf5303b1d:	48 8b 0d 2c 45 4b 00 	mov    rcx,QWORD PTR [rip+0x4b452c]        # 0x7ffaf57b8050
    7ffaf5303b24:	8b 15 16 45 4b 00    	mov    edx,DWORD PTR [rip+0x4b4516]        # 0x7ffaf57b8040
    7ffaf5303b2a:	44 8b 05 13 45 4b 00 	mov    r8d,DWORD PTR [rip+0x4b4513]        # 0x7ffaf57b8044
    7ffaf5303b31:	44 8b 0d 10 45 4b 00 	mov    r9d,DWORD PTR [rip+0x4b4510]        # 0x7ffaf57b8048
    7ffaf5303b38:	8b 05 0e 45 4b 00    	mov    eax,DWORD PTR [rip+0x4b450e]        # 0x7ffaf57b804c
    7ffaf5303b3e:	89 44 24 20          	mov    DWORD PTR [rsp+0x20],eax
    7ffaf5303b42:	e8 29 a5 4b ff       	call   0x7ffaf47be070
    7ffaf5303b47:	48 89 f1             	mov    rcx,rsi
    7ffaf5303b4a:	48 83 c4 30          	add    rsp,0x30
    7ffaf5303b4e:	5e                   	pop    rsi
    7ffaf5303b4f:	48 ff e0             	rex.W jmp rax
    7ffaf5303b52:	cc                   	int3
    7ffaf5303b53:	cc                   	int3
    7ffaf5303b54:	cc                   	int3
    7ffaf5303b55:	cc                   	int3
    7ffaf5303b56:	cc                   	int3
    7ffaf5303b57:	cc                   	int3
    7ffaf5303b58:	cc                   	int3
    7ffaf5303b59:	cc                   	int3
    7ffaf5303b5a:	cc                   	int3
    7ffaf5303b5b:	cc                   	int3
    7ffaf5303b5c:	cc                   	int3
    7ffaf5303b5d:	cc                   	int3
    7ffaf5303b5e:	cc                   	int3
    7ffaf5303b5f:	cc                   	int3
    7ffaf5303b60:	56                   	push   rsi
    7ffaf5303b61:	57                   	push   rdi
    7ffaf5303b62:	53                   	push   rbx
    7ffaf5303b63:	48 81 ec 80 0a 00 00 	sub    rsp,0xa80
    7ffaf5303b6a:	44 89 cb             	mov    ebx,r9d
    7ffaf5303b6d:	4c 89 c6             	mov    rsi,r8
    7ffaf5303b70:	48 89 cf             	mov    rdi,rcx
    7ffaf5303b73:	b9 01 00 00 00       	mov    ecx,0x1
    7ffaf5303b78:	31 c0                	xor    eax,eax
    7ffaf5303b7a:	f0 0f b1 0d 7e b8 29 	lock cmpxchg DWORD PTR [rip+0x29b87e],ecx        # 0x7ffaf559f400
    7ffaf5303b81:	00 
    7ffaf5303b82:	75 7c                	jne    0x7ffaf5303c00
    7ffaf5303b84:	48 89 f9             	mov    rcx,rdi
    7ffaf5303b87:	e8 a4 16 01 00       	call   0x7ffaf5315230
    7ffaf5303b8c:	48 89 f9             	mov    rcx,rdi
    7ffaf5303b8f:	e8 ec 16 01 00       	call   0x7ffaf5315280
    7ffaf5303b94:	e8 37 17 01 00       	call   0x7ffaf53152d0
    7ffaf5303b99:	48 89 f9             	mov    rcx,rdi
    7ffaf5303b9c:	e8 6f 17 01 00       	call   0x7ffaf5315310
    7ffaf5303ba1:	48 89 f9             	mov    rcx,rdi
    7ffaf5303ba4:	e8 b7 17 01 00       	call   0x7ffaf5315360
    7ffaf5303ba9:	80 3d e0 b8 29 00 01 	cmp    BYTE PTR [rip+0x29b8e0],0x1        # 0x7ffaf559f490
    7ffaf5303bb0:	0f 85 ca 14 00 00    	jne    0x7ffaf5305080
    7ffaf5303bb6:	80 3d af b8 29 00 01 	cmp    BYTE PTR [rip+0x29b8af],0x1        # 0x7ffaf559f46c
    7ffaf5303bbd:	0f 85 bd 14 00 00    	jne    0x7ffaf5305080
    7ffaf5303bc3:	80 3d 67 b8 29 00 01 	cmp    BYTE PTR [rip+0x29b867],0x1        # 0x7ffaf559f431
    7ffaf5303bca:	0f 85 b0 14 00 00    	jne    0x7ffaf5305080
    7ffaf5303bd0:	80 3d 69 b8 29 00 01 	cmp    BYTE PTR [rip+0x29b869],0x1        # 0x7ffaf559f440
    7ffaf5303bd7:	0f 85 a3 14 00 00    	jne    0x7ffaf5305080
    7ffaf5303bdd:	80 3d 4c b8 29 00 00 	cmp    BYTE PTR [rip+0x29b84c],0x0        # 0x7ffaf559f430
    7ffaf5303be4:	0f 84 96 14 00 00    	je     0x7ffaf5305080
    7ffaf5303bea:	c7 05 0c b8 29 00 02 	mov    DWORD PTR [rip+0x29b80c],0x2        # 0x7ffaf559f400
    7ffaf5303bf1:	00 00 00 
    7ffaf5303bf4:	eb 15                	jmp    0x7ffaf5303c0b
    7ffaf5303bf6:	66 2e 0f 1f 84 00 00 	cs nop WORD PTR [rax+rax*1+0x0]
    7ffaf5303bfd:	00 00 00 
    7ffaf5303c00:	8b 05 fa b7 29 00    	mov    eax,DWORD PTR [rip+0x29b7fa]        # 0x7ffaf559f400
    7ffaf5303c06:	83 f8 02             	cmp    eax,0x2
    7ffaf5303c09:	75 f5                	jne    0x7ffaf5303c00
    7ffaf5303c0b:	e8 90 e9 52 ff       	call   0x7ffaf48325a0
    7ffaf5303c10:	85 db                	test   ebx,ebx
    7ffaf5303c12:	0f 94 c1             	sete   cl
    7ffaf5303c15:	20 c1                	and    cl,al
    7ffaf5303c17:	e8 44 d6 4b ff       	call   0x7ffaf47c1260
    7ffaf5303c1c:	84 c0                	test   al,al
    7ffaf5303c1e:	0f 84 c6 01 00 00    	je     0x7ffaf5303dea
    7ffaf5303c24:	48 8b 05 95 32 25 00 	mov    rax,QWORD PTR [rip+0x253295]        # 0x7ffaf5556ec0
    7ffaf5303c2b:	48 89 44 24 70       	mov    QWORD PTR [rsp+0x70],rax
    7ffaf5303c30:	0f 28 05 79 32 25 00 	movaps xmm0,XMMWORD PTR [rip+0x253279]        # 0x7ffaf5556eb0
    7ffaf5303c37:	0f 29 44 24 60       	movaps XMMWORD PTR [rsp+0x60],xmm0
    7ffaf5303c3c:	0f 28 05 5d 32 25 00 	movaps xmm0,XMMWORD PTR [rip+0x25325d]        # 0x7ffaf5556ea0
    7ffaf5303c43:	0f 29 44 24 50       	movaps XMMWORD PTR [rsp+0x50],xmm0
    7ffaf5303c48:	0f 28 05 41 32 25 00 	movaps xmm0,XMMWORD PTR [rip+0x253241]        # 0x7ffaf5556e90
    7ffaf5303c4f:	0f 29 44 24 40       	movaps XMMWORD PTR [rsp+0x40],xmm0
    7ffaf5303c54:	0f 28 05 25 32 25 00 	movaps xmm0,XMMWORD PTR [rip+0x253225]        # 0x7ffaf5556e80
    7ffaf5303c5b:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf5303c60:	c7 44 24 20 03 00 00 	mov    DWORD PTR [rsp+0x20],0x3
    7ffaf5303c67:	00 
    7ffaf5303c68:	4c 8d 4c 24 30       	lea    r9,[rsp+0x30]
    7ffaf5303c6d:	b9 08 00 00 00       	mov    ecx,0x8
    7ffaf5303c72:	48 89 fa             	mov    rdx,rdi
    7ffaf5303c75:	49 89 f0             	mov    r8,rsi
    7ffaf5303c78:	e8 33 17 01 00       	call   0x7ffaf53153b0
    7ffaf5303c7d:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf5303c82:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf5303c87:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf5303c8c:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf5303c91:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf5303c96:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf5303c9b:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf5303ca0:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf5303ca5:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5303caa:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf5303caf:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf5303cb4:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf5303cb9:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf5303cbe:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf5303cc3:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf5303cc8:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf5303ccd:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf5303cd2:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf5303cd7:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf5303cdc:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf5303ce1:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf5303ce6:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf5303ceb:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf5303cf0:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf5303cf5:	c6 44 24 48 00       	mov    BYTE PTR [rsp+0x48],0x0
    7ffaf5303cfa:	c6 44 24 49 00       	mov    BYTE PTR [rsp+0x49],0x0
    7ffaf5303cff:	c6 44 24 4a 00       	mov    BYTE PTR [rsp+0x4a],0x0
    7ffaf5303d04:	c6 44 24 4b 00       	mov    BYTE PTR [rsp+0x4b],0x0
    7ffaf5303d09:	c6 44 24 4c 00       	mov    BYTE PTR [rsp+0x4c],0x0
    7ffaf5303d0e:	c6 44 24 4d 00       	mov    BYTE PTR [rsp+0x4d],0x0
    7ffaf5303d13:	c6 44 24 4e 00       	mov    BYTE PTR [rsp+0x4e],0x0
    7ffaf5303d18:	c6 44 24 4f 00       	mov    BYTE PTR [rsp+0x4f],0x0
    7ffaf5303d1d:	c6 44 24 50 00       	mov    BYTE PTR [rsp+0x50],0x0
    7ffaf5303d22:	c6 44 24 51 00       	mov    BYTE PTR [rsp+0x51],0x0
    7ffaf5303d27:	c6 44 24 52 00       	mov    BYTE PTR [rsp+0x52],0x0
    7ffaf5303d2c:	c6 44 24 53 00       	mov    BYTE PTR [rsp+0x53],0x0
    7ffaf5303d31:	c6 44 24 54 00       	mov    BYTE PTR [rsp+0x54],0x0
    7ffaf5303d36:	c6 44 24 55 00       	mov    BYTE PTR [rsp+0x55],0x0
    7ffaf5303d3b:	c6 44 24 56 00       	mov    BYTE PTR [rsp+0x56],0x0
    7ffaf5303d40:	c6 44 24 57 00       	mov    BYTE PTR [rsp+0x57],0x0
    7ffaf5303d45:	c6 44 24 58 00       	mov    BYTE PTR [rsp+0x58],0x0
    7ffaf5303d4a:	c6 44 24 59 00       	mov    BYTE PTR [rsp+0x59],0x0
    7ffaf5303d4f:	c6 44 24 5a 00       	mov    BYTE PTR [rsp+0x5a],0x0
    7ffaf5303d54:	c6 44 24 5b 00       	mov    BYTE PTR [rsp+0x5b],0x0
    7ffaf5303d59:	c6 44 24 5c 00       	mov    BYTE PTR [rsp+0x5c],0x0
    7ffaf5303d5e:	c6 44 24 5d 00       	mov    BYTE PTR [rsp+0x5d],0x0
    7ffaf5303d63:	c6 44 24 5e 00       	mov    BYTE PTR [rsp+0x5e],0x0
    7ffaf5303d68:	c6 44 24 5f 00       	mov    BYTE PTR [rsp+0x5f],0x0
    7ffaf5303d6d:	c6 44 24 60 00       	mov    BYTE PTR [rsp+0x60],0x0
    7ffaf5303d72:	c6 44 24 61 00       	mov    BYTE PTR [rsp+0x61],0x0
    7ffaf5303d77:	c6 44 24 62 00       	mov    BYTE PTR [rsp+0x62],0x0
    7ffaf5303d7c:	c6 44 24 63 00       	mov    BYTE PTR [rsp+0x63],0x0
    7ffaf5303d81:	c6 44 24 64 00       	mov    BYTE PTR [rsp+0x64],0x0
    7ffaf5303d86:	c6 44 24 65 00       	mov    BYTE PTR [rsp+0x65],0x0
    7ffaf5303d8b:	c6 44 24 66 00       	mov    BYTE PTR [rsp+0x66],0x0
    7ffaf5303d90:	c6 44 24 67 00       	mov    BYTE PTR [rsp+0x67],0x0
    7ffaf5303d95:	c6 44 24 68 00       	mov    BYTE PTR [rsp+0x68],0x0
    7ffaf5303d9a:	c6 44 24 69 00       	mov    BYTE PTR [rsp+0x69],0x0
    7ffaf5303d9f:	c6 44 24 6a 00       	mov    BYTE PTR [rsp+0x6a],0x0
    7ffaf5303da4:	c6 44 24 6b 00       	mov    BYTE PTR [rsp+0x6b],0x0
    7ffaf5303da9:	c6 44 24 6c 00       	mov    BYTE PTR [rsp+0x6c],0x0
    7ffaf5303dae:	c6 44 24 6d 00       	mov    BYTE PTR [rsp+0x6d],0x0
    7ffaf5303db3:	c6 44 24 6e 00       	mov    BYTE PTR [rsp+0x6e],0x0
    7ffaf5303db8:	c6 44 24 6f 00       	mov    BYTE PTR [rsp+0x6f],0x0
    7ffaf5303dbd:	c6 44 24 70 00       	mov    BYTE PTR [rsp+0x70],0x0
    7ffaf5303dc2:	c6 44 24 71 00       	mov    BYTE PTR [rsp+0x71],0x0
    7ffaf5303dc7:	c6 44 24 72 00       	mov    BYTE PTR [rsp+0x72],0x0
    7ffaf5303dcc:	c6 44 24 73 00       	mov    BYTE PTR [rsp+0x73],0x0
    7ffaf5303dd1:	c6 44 24 74 00       	mov    BYTE PTR [rsp+0x74],0x0
    7ffaf5303dd6:	c6 44 24 75 00       	mov    BYTE PTR [rsp+0x75],0x0
    7ffaf5303ddb:	c6 44 24 76 00       	mov    BYTE PTR [rsp+0x76],0x0
    7ffaf5303de0:	c6 44 24 77 00       	mov    BYTE PTR [rsp+0x77],0x0
    7ffaf5303de5:	e9 38 14 01 00       	jmp    0x7ffaf5315222
    7ffaf5303dea:	e8 61 a3 4e ff       	call   0x7ffaf47ee150
    7ffaf5303def:	83 fb 01             	cmp    ebx,0x1
    7ffaf5303df2:	0f 94 c1             	sete   cl
    7ffaf5303df5:	20 c1                	and    cl,al
    7ffaf5303df7:	e8 d4 b9 52 ff       	call   0x7ffaf482f7d0
    7ffaf5303dfc:	84 c0                	test   al,al
    7ffaf5303dfe:	0f 84 70 02 00 00    	je     0x7ffaf5304074
    7ffaf5303e04:	0f 28 05 15 31 25 00 	movaps xmm0,XMMWORD PTR [rip+0x253115]        # 0x7ffaf5556f20
    7ffaf5303e0b:	0f 29 84 24 80 00 00 	movaps XMMWORD PTR [rsp+0x80],xmm0
    7ffaf5303e12:	00 
    7ffaf5303e13:	0f 28 05 f6 30 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2530f6]        # 0x7ffaf5556f10
    7ffaf5303e1a:	0f 29 44 24 70       	movaps XMMWORD PTR [rsp+0x70],xmm0
    7ffaf5303e1f:	0f 28 05 da 30 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2530da]        # 0x7ffaf5556f00
    7ffaf5303e26:	0f 29 44 24 60       	movaps XMMWORD PTR [rsp+0x60],xmm0
    7ffaf5303e2b:	0f 28 05 be 30 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2530be]        # 0x7ffaf5556ef0
    7ffaf5303e32:	0f 29 44 24 50       	movaps XMMWORD PTR [rsp+0x50],xmm0
    7ffaf5303e37:	0f 28 05 a2 30 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2530a2]        # 0x7ffaf5556ee0
    7ffaf5303e3e:	0f 29 44 24 40       	movaps XMMWORD PTR [rsp+0x40],xmm0
    7ffaf5303e43:	0f 28 05 86 30 25 00 	movaps xmm0,XMMWORD PTR [rip+0x253086]        # 0x7ffaf5556ed0
    7ffaf5303e4a:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf5303e4f:	4c 8d 44 24 30       	lea    r8,[rsp+0x30]
    7ffaf5303e54:	48 89 f9             	mov    rcx,rdi
    7ffaf5303e57:	48 89 f2             	mov    rdx,rsi
    7ffaf5303e5a:	e8 d1 15 01 00       	call   0x7ffaf5315430
    7ffaf5303e5f:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf5303e64:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf5303e69:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf5303e6e:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf5303e73:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf5303e78:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf5303e7d:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf5303e82:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf5303e87:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5303e8c:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf5303e91:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf5303e96:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf5303e9b:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf5303ea0:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf5303ea5:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf5303eaa:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf5303eaf:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf5303eb4:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf5303eb9:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf5303ebe:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf5303ec3:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf5303ec8:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf5303ecd:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf5303ed2:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf5303ed7:	c6 44 24 48 00       	mov    BYTE PTR [rsp+0x48],0x0
    7ffaf5303edc:	c6 44 24 49 00       	mov    BYTE PTR [rsp+0x49],0x0
    7ffaf5303ee1:	c6 44 24 4a 00       	mov    BYTE PTR [rsp+0x4a],0x0
    7ffaf5303ee6:	c6 44 24 4b 00       	mov    BYTE PTR [rsp+0x4b],0x0
    7ffaf5303eeb:	c6 44 24 4c 00       	mov    BYTE PTR [rsp+0x4c],0x0
    7ffaf5303ef0:	c6 44 24 4d 00       	mov    BYTE PTR [rsp+0x4d],0x0
    7ffaf5303ef5:	c6 44 24 4e 00       	mov    BYTE PTR [rsp+0x4e],0x0
    7ffaf5303efa:	c6 44 24 4f 00       	mov    BYTE PTR [rsp+0x4f],0x0
    7ffaf5303eff:	c6 44 24 50 00       	mov    BYTE PTR [rsp+0x50],0x0
    7ffaf5303f04:	c6 44 24 51 00       	mov    BYTE PTR [rsp+0x51],0x0
    7ffaf5303f09:	c6 44 24 52 00       	mov    BYTE PTR [rsp+0x52],0x0
    7ffaf5303f0e:	c6 44 24 53 00       	mov    BYTE PTR [rsp+0x53],0x0
    7ffaf5303f13:	c6 44 24 54 00       	mov    BYTE PTR [rsp+0x54],0x0
    7ffaf5303f18:	c6 44 24 55 00       	mov    BYTE PTR [rsp+0x55],0x0
    7ffaf5303f1d:	c6 44 24 56 00       	mov    BYTE PTR [rsp+0x56],0x0
    7ffaf5303f22:	c6 44 24 57 00       	mov    BYTE PTR [rsp+0x57],0x0
    7ffaf5303f27:	c6 44 24 58 00       	mov    BYTE PTR [rsp+0x58],0x0
    7ffaf5303f2c:	c6 44 24 59 00       	mov    BYTE PTR [rsp+0x59],0x0
    7ffaf5303f31:	c6 44 24 5a 00       	mov    BYTE PTR [rsp+0x5a],0x0
    7ffaf5303f36:	c6 44 24 5b 00       	mov    BYTE PTR [rsp+0x5b],0x0
    7ffaf5303f3b:	c6 44 24 5c 00       	mov    BYTE PTR [rsp+0x5c],0x0
    7ffaf5303f40:	c6 44 24 5d 00       	mov    BYTE PTR [rsp+0x5d],0x0
    7ffaf5303f45:	c6 44 24 5e 00       	mov    BYTE PTR [rsp+0x5e],0x0
    7ffaf5303f4a:	c6 44 24 5f 00       	mov    BYTE PTR [rsp+0x5f],0x0
    7ffaf5303f4f:	c6 44 24 60 00       	mov    BYTE PTR [rsp+0x60],0x0
    7ffaf5303f54:	c6 44 24 61 00       	mov    BYTE PTR [rsp+0x61],0x0
    7ffaf5303f59:	c6 44 24 62 00       	mov    BYTE PTR [rsp+0x62],0x0
    7ffaf5303f5e:	c6 44 24 63 00       	mov    BYTE PTR [rsp+0x63],0x0
    7ffaf5303f63:	c6 44 24 64 00       	mov    BYTE PTR [rsp+0x64],0x0
    7ffaf5303f68:	c6 44 24 65 00       	mov    BYTE PTR [rsp+0x65],0x0
    7ffaf5303f6d:	c6 44 24 66 00       	mov    BYTE PTR [rsp+0x66],0x0
    7ffaf5303f72:	c6 44 24 67 00       	mov    BYTE PTR [rsp+0x67],0x0
    7ffaf5303f77:	c6 44 24 68 00       	mov    BYTE PTR [rsp+0x68],0x0
    7ffaf5303f7c:	c6 44 24 69 00       	mov    BYTE PTR [rsp+0x69],0x0
    7ffaf5303f81:	c6 44 24 6a 00       	mov    BYTE PTR [rsp+0x6a],0x0
    7ffaf5303f86:	c6 44 24 6b 00       	mov    BYTE PTR [rsp+0x6b],0x0
    7ffaf5303f8b:	c6 44 24 6c 00       	mov    BYTE PTR [rsp+0x6c],0x0
    7ffaf5303f90:	c6 44 24 6d 00       	mov    BYTE PTR [rsp+0x6d],0x0
    7ffaf5303f95:	c6 44 24 6e 00       	mov    BYTE PTR [rsp+0x6e],0x0
    7ffaf5303f9a:	c6 44 24 6f 00       	mov    BYTE PTR [rsp+0x6f],0x0
    7ffaf5303f9f:	c6 44 24 70 00       	mov    BYTE PTR [rsp+0x70],0x0
    7ffaf5303fa4:	c6 44 24 71 00       	mov    BYTE PTR [rsp+0x71],0x0
    7ffaf5303fa9:	c6 44 24 72 00       	mov    BYTE PTR [rsp+0x72],0x0
    7ffaf5303fae:	c6 44 24 73 00       	mov    BYTE PTR [rsp+0x73],0x0
    7ffaf5303fb3:	c6 44 24 74 00       	mov    BYTE PTR [rsp+0x74],0x0
    7ffaf5303fb8:	c6 44 24 75 00       	mov    BYTE PTR [rsp+0x75],0x0
    7ffaf5303fbd:	c6 44 24 76 00       	mov    BYTE PTR [rsp+0x76],0x0
    7ffaf5303fc2:	c6 44 24 77 00       	mov    BYTE PTR [rsp+0x77],0x0
    7ffaf5303fc7:	c6 44 24 78 00       	mov    BYTE PTR [rsp+0x78],0x0
    7ffaf5303fcc:	c6 44 24 79 00       	mov    BYTE PTR [rsp+0x79],0x0
    7ffaf5303fd1:	c6 44 24 7a 00       	mov    BYTE PTR [rsp+0x7a],0x0
    7ffaf5303fd6:	c6 44 24 7b 00       	mov    BYTE PTR [rsp+0x7b],0x0
    7ffaf5303fdb:	c6 44 24 7c 00       	mov    BYTE PTR [rsp+0x7c],0x0
    7ffaf5303fe0:	c6 44 24 7d 00       	mov    BYTE PTR [rsp+0x7d],0x0
    7ffaf5303fe5:	c6 44 24 7e 00       	mov    BYTE PTR [rsp+0x7e],0x0
    7ffaf5303fea:	c6 44 24 7f 00       	mov    BYTE PTR [rsp+0x7f],0x0
    7ffaf5303fef:	c6 84 24 80 00 00 00 	mov    BYTE PTR [rsp+0x80],0x0
    7ffaf5303ff6:	00 
    7ffaf5303ff7:	c6 84 24 81 00 00 00 	mov    BYTE PTR [rsp+0x81],0x0
    7ffaf5303ffe:	00 
    7ffaf5303fff:	c6 84 24 82 00 00 00 	mov    BYTE PTR [rsp+0x82],0x0
    7ffaf5304006:	00 
    7ffaf5304007:	c6 84 24 83 00 00 00 	mov    BYTE PTR [rsp+0x83],0x0
    7ffaf530400e:	00 
    7ffaf530400f:	c6 84 24 84 00 00 00 	mov    BYTE PTR [rsp+0x84],0x0
    7ffaf5304016:	00 
    7ffaf5304017:	c6 84 24 85 00 00 00 	mov    BYTE PTR [rsp+0x85],0x0
    7ffaf530401e:	00 
    7ffaf530401f:	c6 84 24 86 00 00 00 	mov    BYTE PTR [rsp+0x86],0x0
    7ffaf5304026:	00 
    7ffaf5304027:	c6 84 24 87 00 00 00 	mov    BYTE PTR [rsp+0x87],0x0
    7ffaf530402e:	00 
    7ffaf530402f:	c6 84 24 88 00 00 00 	mov    BYTE PTR [rsp+0x88],0x0
    7ffaf5304036:	00 
    7ffaf5304037:	c6 84 24 89 00 00 00 	mov    BYTE PTR [rsp+0x89],0x0
    7ffaf530403e:	00 
    7ffaf530403f:	c6 84 24 8a 00 00 00 	mov    BYTE PTR [rsp+0x8a],0x0
    7ffaf5304046:	00 
    7ffaf5304047:	c6 84 24 8b 00 00 00 	mov    BYTE PTR [rsp+0x8b],0x0
    7ffaf530404e:	00 
    7ffaf530404f:	c6 84 24 8c 00 00 00 	mov    BYTE PTR [rsp+0x8c],0x0
    7ffaf5304056:	00 
    7ffaf5304057:	c6 84 24 8d 00 00 00 	mov    BYTE PTR [rsp+0x8d],0x0
    7ffaf530405e:	00 
    7ffaf530405f:	c6 84 24 8e 00 00 00 	mov    BYTE PTR [rsp+0x8e],0x0
    7ffaf5304066:	00 
    7ffaf5304067:	c6 84 24 8f 00 00 00 	mov    BYTE PTR [rsp+0x8f],0x0
    7ffaf530406e:	00 
    7ffaf530406f:	e9 ae 11 01 00       	jmp    0x7ffaf5315222
    7ffaf5304074:	e8 27 2e 53 ff       	call   0x7ffaf4836ea0
    7ffaf5304079:	83 fb 02             	cmp    ebx,0x2
    7ffaf530407c:	0f 94 c1             	sete   cl
    7ffaf530407f:	20 c1                	and    cl,al
    7ffaf5304081:	e8 fa 3f 53 ff       	call   0x7ffaf4838080
    7ffaf5304086:	84 c0                	test   al,al
    7ffaf5304088:	74 6f                	je     0x7ffaf53040f9
    7ffaf530408a:	48 8d 15 9f 2e 25 00 	lea    rdx,[rip+0x252e9f]        # 0x7ffaf5556f30
    7ffaf5304091:	48 8d 5c 24 30       	lea    rbx,[rsp+0x30]
    7ffaf5304096:	41 b8 70 02 00 00    	mov    r8d,0x270
    7ffaf530409c:	48 89 d9             	mov    rcx,rbx
    7ffaf530409f:	e8 0c de 48 ff       	call   0x7ffaf4791eb0
    7ffaf53040a4:	48 89 f9             	mov    rcx,rdi
    7ffaf53040a7:	48 89 f2             	mov    rdx,rsi
    7ffaf53040aa:	49 89 d8             	mov    r8,rbx
    7ffaf53040ad:	41 b9 1a 00 00 00    	mov    r9d,0x1a
    7ffaf53040b3:	e8 e8 13 01 00       	call   0x7ffaf53154a0
    7ffaf53040b8:	b8 07 00 00 00       	mov    eax,0x7
    7ffaf53040bd:	0f 1f 00             	nop    DWORD PTR [rax]
    7ffaf53040c0:	c6 44 04 29 00       	mov    BYTE PTR [rsp+rax*1+0x29],0x0
    7ffaf53040c5:	c6 44 04 2a 00       	mov    BYTE PTR [rsp+rax*1+0x2a],0x0
    7ffaf53040ca:	c6 44 04 2b 00       	mov    BYTE PTR [rsp+rax*1+0x2b],0x0
    7ffaf53040cf:	c6 44 04 2c 00       	mov    BYTE PTR [rsp+rax*1+0x2c],0x0
    7ffaf53040d4:	c6 44 04 2d 00       	mov    BYTE PTR [rsp+rax*1+0x2d],0x0
    7ffaf53040d9:	c6 44 04 2e 00       	mov    BYTE PTR [rsp+rax*1+0x2e],0x0
    7ffaf53040de:	c6 44 04 2f 00       	mov    BYTE PTR [rsp+rax*1+0x2f],0x0
    7ffaf53040e3:	c6 44 04 30 00       	mov    BYTE PTR [rsp+rax*1+0x30],0x0
    7ffaf53040e8:	48 83 c0 08          	add    rax,0x8
    7ffaf53040ec:	48 3d 77 02 00 00    	cmp    rax,0x277
    7ffaf53040f2:	75 cc                	jne    0x7ffaf53040c0
    7ffaf53040f4:	e9 29 11 01 00       	jmp    0x7ffaf5315222
    7ffaf53040f9:	e8 02 d2 52 ff       	call   0x7ffaf4831300
    7ffaf53040fe:	83 fb 03             	cmp    ebx,0x3
    7ffaf5304101:	0f 94 c1             	sete   cl
    7ffaf5304104:	20 c1                	and    cl,al
    7ffaf5304106:	e8 65 e3 52 ff       	call   0x7ffaf4832470
    7ffaf530410b:	84 c0                	test   al,al
    7ffaf530410d:	0f 84 bf 01 00 00    	je     0x7ffaf53042d2
    7ffaf5304113:	48 8b 05 c6 30 25 00 	mov    rax,QWORD PTR [rip+0x2530c6]        # 0x7ffaf55571e0
    7ffaf530411a:	48 89 44 24 70       	mov    QWORD PTR [rsp+0x70],rax
    7ffaf530411f:	0f 28 05 aa 30 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2530aa]        # 0x7ffaf55571d0
    7ffaf5304126:	0f 29 44 24 60       	movaps XMMWORD PTR [rsp+0x60],xmm0
    7ffaf530412b:	0f 28 05 8e 30 25 00 	movaps xmm0,XMMWORD PTR [rip+0x25308e]        # 0x7ffaf55571c0
    7ffaf5304132:	0f 29 44 24 50       	movaps XMMWORD PTR [rsp+0x50],xmm0
    7ffaf5304137:	0f 28 05 72 30 25 00 	movaps xmm0,XMMWORD PTR [rip+0x253072]        # 0x7ffaf55571b0
    7ffaf530413e:	0f 29 44 24 40       	movaps XMMWORD PTR [rsp+0x40],xmm0
    7ffaf5304143:	0f 28 05 56 30 25 00 	movaps xmm0,XMMWORD PTR [rip+0x253056]        # 0x7ffaf55571a0
    7ffaf530414a:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf530414f:	4c 8d 44 24 30       	lea    r8,[rsp+0x30]
    7ffaf5304154:	48 89 f9             	mov    rcx,rdi
    7ffaf5304157:	48 89 f2             	mov    rdx,rsi
    7ffaf530415a:	41 b9 03 00 00 00    	mov    r9d,0x3
    7ffaf5304160:	e8 ab 13 01 00       	call   0x7ffaf5315510
    7ffaf5304165:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf530416a:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf530416f:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf5304174:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf5304179:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf530417e:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf5304183:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf5304188:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf530418d:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5304192:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf5304197:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf530419c:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf53041a1:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf53041a6:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf53041ab:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf53041b0:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf53041b5:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf53041ba:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf53041bf:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf53041c4:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf53041c9:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf53041ce:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf53041d3:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf53041d8:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf53041dd:	c6 44 24 48 00       	mov    BYTE PTR [rsp+0x48],0x0
    7ffaf53041e2:	c6 44 24 49 00       	mov    BYTE PTR [rsp+0x49],0x0
    7ffaf53041e7:	c6 44 24 4a 00       	mov    BYTE PTR [rsp+0x4a],0x0
    7ffaf53041ec:	c6 44 24 4b 00       	mov    BYTE PTR [rsp+0x4b],0x0
    7ffaf53041f1:	c6 44 24 4c 00       	mov    BYTE PTR [rsp+0x4c],0x0
    7ffaf53041f6:	c6 44 24 4d 00       	mov    BYTE PTR [rsp+0x4d],0x0
    7ffaf53041fb:	c6 44 24 4e 00       	mov    BYTE PTR [rsp+0x4e],0x0
    7ffaf5304200:	c6 44 24 4f 00       	mov    BYTE PTR [rsp+0x4f],0x0
    7ffaf5304205:	c6 44 24 50 00       	mov    BYTE PTR [rsp+0x50],0x0
    7ffaf530420a:	c6 44 24 51 00       	mov    BYTE PTR [rsp+0x51],0x0
    7ffaf530420f:	c6 44 24 52 00       	mov    BYTE PTR [rsp+0x52],0x0
    7ffaf5304214:	c6 44 24 53 00       	mov    BYTE PTR [rsp+0x53],0x0
    7ffaf5304219:	c6 44 24 54 00       	mov    BYTE PTR [rsp+0x54],0x0
    7ffaf530421e:	c6 44 24 55 00       	mov    BYTE PTR [rsp+0x55],0x0
    7ffaf5304223:	c6 44 24 56 00       	mov    BYTE PTR [rsp+0x56],0x0
    7ffaf5304228:	c6 44 24 57 00       	mov    BYTE PTR [rsp+0x57],0x0
    7ffaf530422d:	c6 44 24 58 00       	mov    BYTE PTR [rsp+0x58],0x0
    7ffaf5304232:	c6 44 24 59 00       	mov    BYTE PTR [rsp+0x59],0x0
    7ffaf5304237:	c6 44 24 5a 00       	mov    BYTE PTR [rsp+0x5a],0x0
    7ffaf530423c:	c6 44 24 5b 00       	mov    BYTE PTR [rsp+0x5b],0x0
    7ffaf5304241:	c6 44 24 5c 00       	mov    BYTE PTR [rsp+0x5c],0x0
    7ffaf5304246:	c6 44 24 5d 00       	mov    BYTE PTR [rsp+0x5d],0x0
    7ffaf530424b:	c6 44 24 5e 00       	mov    BYTE PTR [rsp+0x5e],0x0
    7ffaf5304250:	c6 44 24 5f 00       	mov    BYTE PTR [rsp+0x5f],0x0
    7ffaf5304255:	c6 44 24 60 00       	mov    BYTE PTR [rsp+0x60],0x0
    7ffaf530425a:	c6 44 24 61 00       	mov    BYTE PTR [rsp+0x61],0x0
    7ffaf530425f:	c6 44 24 62 00       	mov    BYTE PTR [rsp+0x62],0x0
    7ffaf5304264:	c6 44 24 63 00       	mov    BYTE PTR [rsp+0x63],0x0
    7ffaf5304269:	c6 44 24 64 00       	mov    BYTE PTR [rsp+0x64],0x0
    7ffaf530426e:	c6 44 24 65 00       	mov    BYTE PTR [rsp+0x65],0x0
    7ffaf5304273:	c6 44 24 66 00       	mov    BYTE PTR [rsp+0x66],0x0
    7ffaf5304278:	c6 44 24 67 00       	mov    BYTE PTR [rsp+0x67],0x0
    7ffaf530427d:	c6 44 24 68 00       	mov    BYTE PTR [rsp+0x68],0x0
    7ffaf5304282:	c6 44 24 69 00       	mov    BYTE PTR [rsp+0x69],0x0
    7ffaf5304287:	c6 44 24 6a 00       	mov    BYTE PTR [rsp+0x6a],0x0
    7ffaf530428c:	c6 44 24 6b 00       	mov    BYTE PTR [rsp+0x6b],0x0
    7ffaf5304291:	c6 44 24 6c 00       	mov    BYTE PTR [rsp+0x6c],0x0
    7ffaf5304296:	c6 44 24 6d 00       	mov    BYTE PTR [rsp+0x6d],0x0
    7ffaf530429b:	c6 44 24 6e 00       	mov    BYTE PTR [rsp+0x6e],0x0
    7ffaf53042a0:	c6 44 24 6f 00       	mov    BYTE PTR [rsp+0x6f],0x0
    7ffaf53042a5:	c6 44 24 70 00       	mov    BYTE PTR [rsp+0x70],0x0
    7ffaf53042aa:	c6 44 24 71 00       	mov    BYTE PTR [rsp+0x71],0x0
    7ffaf53042af:	c6 44 24 72 00       	mov    BYTE PTR [rsp+0x72],0x0
    7ffaf53042b4:	c6 44 24 73 00       	mov    BYTE PTR [rsp+0x73],0x0
    7ffaf53042b9:	c6 44 24 74 00       	mov    BYTE PTR [rsp+0x74],0x0
    7ffaf53042be:	c6 44 24 75 00       	mov    BYTE PTR [rsp+0x75],0x0
    7ffaf53042c3:	c6 44 24 76 00       	mov    BYTE PTR [rsp+0x76],0x0
    7ffaf53042c8:	c6 44 24 77 00       	mov    BYTE PTR [rsp+0x77],0x0
    7ffaf53042cd:	e9 50 0f 01 00       	jmp    0x7ffaf5315222
    7ffaf53042d2:	e8 49 47 64 ff       	call   0x7ffaf4948a20
    7ffaf53042d7:	83 fb 04             	cmp    ebx,0x4
    7ffaf53042da:	0f 94 c1             	sete   cl
    7ffaf53042dd:	20 c1                	and    cl,al
    7ffaf53042df:	e8 dc e8 52 ff       	call   0x7ffaf4832bc0
    7ffaf53042e4:	84 c0                	test   al,al
    7ffaf53042e6:	0f 84 7d 00 00 00    	je     0x7ffaf5304369
    7ffaf53042ec:	48 8d 15 fd 2e 25 00 	lea    rdx,[rip+0x252efd]        # 0x7ffaf55571f0
    7ffaf53042f3:	48 8d 5c 24 30       	lea    rbx,[rsp+0x30]
    7ffaf53042f8:	41 b8 a8 00 00 00    	mov    r8d,0xa8
    7ffaf53042fe:	48 89 d9             	mov    rcx,rbx
    7ffaf5304301:	e8 aa db 48 ff       	call   0x7ffaf4791eb0
    7ffaf5304306:	c7 44 24 20 07 00 00 	mov    DWORD PTR [rsp+0x20],0x7
    7ffaf530430d:	00 
    7ffaf530430e:	b9 0a 00 00 00       	mov    ecx,0xa
    7ffaf5304313:	48 89 fa             	mov    rdx,rdi
    7ffaf5304316:	49 89 f0             	mov    r8,rsi
    7ffaf5304319:	49 89 d9             	mov    r9,rbx
    7ffaf530431c:	e8 5f 12 01 00       	call   0x7ffaf5315580
    7ffaf5304321:	b8 07 00 00 00       	mov    eax,0x7
    7ffaf5304326:	66 2e 0f 1f 84 00 00 	cs nop WORD PTR [rax+rax*1+0x0]
    7ffaf530432d:	00 00 00 
    7ffaf5304330:	c6 44 04 29 00       	mov    BYTE PTR [rsp+rax*1+0x29],0x0
    7ffaf5304335:	c6 44 04 2a 00       	mov    BYTE PTR [rsp+rax*1+0x2a],0x0
    7ffaf530433a:	c6 44 04 2b 00       	mov    BYTE PTR [rsp+rax*1+0x2b],0x0
    7ffaf530433f:	c6 44 04 2c 00       	mov    BYTE PTR [rsp+rax*1+0x2c],0x0
    7ffaf5304344:	c6 44 04 2d 00       	mov    BYTE PTR [rsp+rax*1+0x2d],0x0
    7ffaf5304349:	c6 44 04 2e 00       	mov    BYTE PTR [rsp+rax*1+0x2e],0x0
    7ffaf530434e:	c6 44 04 2f 00       	mov    BYTE PTR [rsp+rax*1+0x2f],0x0
    7ffaf5304353:	c6 44 04 30 00       	mov    BYTE PTR [rsp+rax*1+0x30],0x0
    7ffaf5304358:	48 83 c0 08          	add    rax,0x8
    7ffaf530435c:	48 3d af 00 00 00    	cmp    rax,0xaf
    7ffaf5304362:	75 cc                	jne    0x7ffaf5304330
    7ffaf5304364:	e9 b9 0e 01 00       	jmp    0x7ffaf5315222
    7ffaf5304369:	e8 b2 0d 64 ff       	call   0x7ffaf4945120
    7ffaf530436e:	83 fb 05             	cmp    ebx,0x5
    7ffaf5304371:	0f 94 c1             	sete   cl
    7ffaf5304374:	20 c1                	and    cl,al
    7ffaf5304376:	e8 a5 ee 4c ff       	call   0x7ffaf47d3220
    7ffaf530437b:	84 c0                	test   al,al
    7ffaf530437d:	74 7a                	je     0x7ffaf53043f9
    7ffaf530437f:	48 8d 15 1a 2f 25 00 	lea    rdx,[rip+0x252f1a]        # 0x7ffaf55572a0
    7ffaf5304386:	48 8d 5c 24 30       	lea    rbx,[rsp+0x30]
    7ffaf530438b:	41 b8 f8 01 00 00    	mov    r8d,0x1f8
    7ffaf5304391:	48 89 d9             	mov    rcx,rbx
    7ffaf5304394:	e8 17 db 48 ff       	call   0x7ffaf4791eb0
    7ffaf5304399:	48 89 f9             	mov    rcx,rdi
    7ffaf530439c:	48 89 f2             	mov    rdx,rsi
    7ffaf530439f:	49 89 d8             	mov    r8,rbx
    7ffaf53043a2:	41 b9 15 00 00 00    	mov    r9d,0x15
    7ffaf53043a8:	e8 43 12 01 00       	call   0x7ffaf53155f0
    7ffaf53043ad:	b8 07 00 00 00       	mov    eax,0x7
    7ffaf53043b2:	66 2e 0f 1f 84 00 00 	cs nop WORD PTR [rax+rax*1+0x0]
    7ffaf53043b9:	00 00 00 
    7ffaf53043bc:	0f 1f 40 00          	nop    DWORD PTR [rax+0x0]
    7ffaf53043c0:	c6 44 04 29 00       	mov    BYTE PTR [rsp+rax*1+0x29],0x0
    7ffaf53043c5:	c6 44 04 2a 00       	mov    BYTE PTR [rsp+rax*1+0x2a],0x0
    7ffaf53043ca:	c6 44 04 2b 00       	mov    BYTE PTR [rsp+rax*1+0x2b],0x0
    7ffaf53043cf:	c6 44 04 2c 00       	mov    BYTE PTR [rsp+rax*1+0x2c],0x0
    7ffaf53043d4:	c6 44 04 2d 00       	mov    BYTE PTR [rsp+rax*1+0x2d],0x0
    7ffaf53043d9:	c6 44 04 2e 00       	mov    BYTE PTR [rsp+rax*1+0x2e],0x0
    7ffaf53043de:	c6 44 04 2f 00       	mov    BYTE PTR [rsp+rax*1+0x2f],0x0
    7ffaf53043e3:	c6 44 04 30 00       	mov    BYTE PTR [rsp+rax*1+0x30],0x0
    7ffaf53043e8:	48 83 c0 08          	add    rax,0x8
    7ffaf53043ec:	48 3d ff 01 00 00    	cmp    rax,0x1ff
    7ffaf53043f2:	75 cc                	jne    0x7ffaf53043c0
    7ffaf53043f4:	e9 29 0e 01 00       	jmp    0x7ffaf5315222
    7ffaf53043f9:	e8 a2 2a 53 ff       	call   0x7ffaf4836ea0
    7ffaf53043fe:	83 fb 06             	cmp    ebx,0x6
    7ffaf5304401:	0f 94 c1             	sete   cl
    7ffaf5304404:	20 c1                	and    cl,al
    7ffaf5304406:	e8 45 3b 53 ff       	call   0x7ffaf4837f50
    7ffaf530440b:	84 c0                	test   al,al
    7ffaf530440d:	0f 84 b2 00 00 00    	je     0x7ffaf53044c5
    7ffaf5304413:	48 8b 05 96 30 25 00 	mov    rax,QWORD PTR [rip+0x253096]        # 0x7ffaf55574b0
    7ffaf530441a:	48 89 44 24 40       	mov    QWORD PTR [rsp+0x40],rax
    7ffaf530441f:	0f 28 05 7a 30 25 00 	movaps xmm0,XMMWORD PTR [rip+0x25307a]        # 0x7ffaf55574a0
    7ffaf5304426:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf530442b:	c7 44 24 20 01 00 00 	mov    DWORD PTR [rsp+0x20],0x1
    7ffaf5304432:	00 
    7ffaf5304433:	4c 8d 4c 24 30       	lea    r9,[rsp+0x30]
    7ffaf5304438:	b9 08 00 00 00       	mov    ecx,0x8
    7ffaf530443d:	48 89 fa             	mov    rdx,rdi
    7ffaf5304440:	49 89 f0             	mov    r8,rsi
    7ffaf5304443:	e8 28 12 01 00       	call   0x7ffaf5315670
    7ffaf5304448:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf530444d:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf5304452:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf5304457:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf530445c:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf5304461:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf5304466:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf530446b:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf5304470:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5304475:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf530447a:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf530447f:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf5304484:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf5304489:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf530448e:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf5304493:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf5304498:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf530449d:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf53044a2:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf53044a7:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf53044ac:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf53044b1:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf53044b6:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf53044bb:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf53044c0:	e9 5d 0d 01 00       	jmp    0x7ffaf5315222
    7ffaf53044c5:	e8 f6 66 64 ff       	call   0x7ffaf494abc0
    7ffaf53044ca:	83 fb 07             	cmp    ebx,0x7
    7ffaf53044cd:	0f 94 c1             	sete   cl
    7ffaf53044d0:	20 c1                	and    cl,al
    7ffaf53044d2:	e8 49 96 4e ff       	call   0x7ffaf47edb20
    7ffaf53044d7:	84 c0                	test   al,al
    7ffaf53044d9:	0f 84 b5 00 00 00    	je     0x7ffaf5304594
    7ffaf53044df:	48 8b 05 4a 30 25 00 	mov    rax,QWORD PTR [rip+0x25304a]        # 0x7ffaf5557530
    7ffaf53044e6:	48 89 84 24 a0 00 00 	mov    QWORD PTR [rsp+0xa0],rax
    7ffaf53044ed:	00 
    7ffaf53044ee:	0f 28 05 2b 30 25 00 	movaps xmm0,XMMWORD PTR [rip+0x25302b]        # 0x7ffaf5557520
    7ffaf53044f5:	0f 29 84 24 90 00 00 	movaps XMMWORD PTR [rsp+0x90],xmm0
    7ffaf53044fc:	00 
    7ffaf53044fd:	0f 28 05 0c 30 25 00 	movaps xmm0,XMMWORD PTR [rip+0x25300c]        # 0x7ffaf5557510
    7ffaf5304504:	0f 29 84 24 80 00 00 	movaps XMMWORD PTR [rsp+0x80],xmm0
    7ffaf530450b:	00 
    7ffaf530450c:	0f 28 05 ed 2f 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252fed]        # 0x7ffaf5557500
    7ffaf5304513:	0f 29 44 24 70       	movaps XMMWORD PTR [rsp+0x70],xmm0
    7ffaf5304518:	0f 28 05 d1 2f 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252fd1]        # 0x7ffaf55574f0
    7ffaf530451f:	0f 29 44 24 60       	movaps XMMWORD PTR [rsp+0x60],xmm0
    7ffaf5304524:	0f 28 05 b5 2f 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252fb5]        # 0x7ffaf55574e0
    7ffaf530452b:	0f 29 44 24 50       	movaps XMMWORD PTR [rsp+0x50],xmm0
    7ffaf5304530:	0f 28 05 99 2f 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252f99]        # 0x7ffaf55574d0
    7ffaf5304537:	0f 29 44 24 40       	movaps XMMWORD PTR [rsp+0x40],xmm0
    7ffaf530453c:	0f 28 05 7d 2f 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252f7d]        # 0x7ffaf55574c0
    7ffaf5304543:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf5304548:	4c 8d 44 24 30       	lea    r8,[rsp+0x30]
    7ffaf530454d:	48 89 f9             	mov    rcx,rdi
    7ffaf5304550:	48 89 f2             	mov    rdx,rsi
    7ffaf5304553:	e8 88 11 01 00       	call   0x7ffaf53156e0
    7ffaf5304558:	b8 07 00 00 00       	mov    eax,0x7
    7ffaf530455d:	c6 44 04 29 00       	mov    BYTE PTR [rsp+rax*1+0x29],0x0
    7ffaf5304562:	c6 44 04 2a 00       	mov    BYTE PTR [rsp+rax*1+0x2a],0x0
    7ffaf5304567:	c6 44 04 2b 00       	mov    BYTE PTR [rsp+rax*1+0x2b],0x0
    7ffaf530456c:	c6 44 04 2c 00       	mov    BYTE PTR [rsp+rax*1+0x2c],0x0
    7ffaf5304571:	c6 44 04 2d 00       	mov    BYTE PTR [rsp+rax*1+0x2d],0x0
    7ffaf5304576:	c6 44 04 2e 00       	mov    BYTE PTR [rsp+rax*1+0x2e],0x0
    7ffaf530457b:	c6 44 04 2f 00       	mov    BYTE PTR [rsp+rax*1+0x2f],0x0
    7ffaf5304580:	c6 44 04 30 00       	mov    BYTE PTR [rsp+rax*1+0x30],0x0
    7ffaf5304585:	48 83 c0 08          	add    rax,0x8
    7ffaf5304589:	48 83 f8 7f          	cmp    rax,0x7f
    7ffaf530458d:	75 ce                	jne    0x7ffaf530455d
    7ffaf530458f:	e9 8e 0c 01 00       	jmp    0x7ffaf5315222
    7ffaf5304594:	e8 e7 44 64 ff       	call   0x7ffaf4948a80
    7ffaf5304599:	83 fb 08             	cmp    ebx,0x8
    7ffaf530459c:	0f 94 c1             	sete   cl
    7ffaf530459f:	20 c1                	and    cl,al
    7ffaf53045a1:	e8 5a 49 4d ff       	call   0x7ffaf47d8f00
    7ffaf53045a6:	84 c0                	test   al,al
    7ffaf53045a8:	0f 84 b2 00 00 00    	je     0x7ffaf5304660
    7ffaf53045ae:	48 8b 05 9b 2f 25 00 	mov    rax,QWORD PTR [rip+0x252f9b]        # 0x7ffaf5557550
    7ffaf53045b5:	48 89 44 24 40       	mov    QWORD PTR [rsp+0x40],rax
    7ffaf53045ba:	0f 28 05 7f 2f 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252f7f]        # 0x7ffaf5557540
    7ffaf53045c1:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf53045c6:	c7 44 24 20 01 00 00 	mov    DWORD PTR [rsp+0x20],0x1
    7ffaf53045cd:	00 
    7ffaf53045ce:	4c 8d 4c 24 30       	lea    r9,[rsp+0x30]
    7ffaf53045d3:	b9 0f 00 00 00       	mov    ecx,0xf
    7ffaf53045d8:	48 89 fa             	mov    rdx,rdi
    7ffaf53045db:	49 89 f0             	mov    r8,rsi
    7ffaf53045de:	e8 5d 11 01 00       	call   0x7ffaf5315740
    7ffaf53045e3:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf53045e8:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf53045ed:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf53045f2:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf53045f7:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf53045fc:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf5304601:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf5304606:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf530460b:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5304610:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf5304615:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf530461a:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf530461f:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf5304624:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf5304629:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf530462e:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf5304633:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf5304638:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf530463d:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf5304642:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf5304647:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf530464c:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf5304651:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf5304656:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf530465b:	e9 c2 0b 01 00       	jmp    0x7ffaf5315222
    7ffaf5304660:	e8 fb 25 53 ff       	call   0x7ffaf4836c60
    7ffaf5304665:	83 fb 09             	cmp    ebx,0x9
    7ffaf5304668:	0f 94 c1             	sete   cl
    7ffaf530466b:	20 c1                	and    cl,al
    7ffaf530466d:	e8 ae eb 4c ff       	call   0x7ffaf47d3220
    7ffaf5304672:	84 c0                	test   al,al
    7ffaf5304674:	0f 84 b2 00 00 00    	je     0x7ffaf530472c
    7ffaf530467a:	48 8b 05 ef 2e 25 00 	mov    rax,QWORD PTR [rip+0x252eef]        # 0x7ffaf5557570
    7ffaf5304681:	48 89 44 24 40       	mov    QWORD PTR [rsp+0x40],rax
    7ffaf5304686:	0f 28 05 d3 2e 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252ed3]        # 0x7ffaf5557560
    7ffaf530468d:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf5304692:	c7 44 24 20 01 00 00 	mov    DWORD PTR [rsp+0x20],0x1
    7ffaf5304699:	00 
    7ffaf530469a:	4c 8d 4c 24 30       	lea    r9,[rsp+0x30]
    7ffaf530469f:	b9 0a 00 00 00       	mov    ecx,0xa
    7ffaf53046a4:	48 89 fa             	mov    rdx,rdi
    7ffaf53046a7:	49 89 f0             	mov    r8,rsi
    7ffaf53046aa:	e8 11 11 01 00       	call   0x7ffaf53157c0
    7ffaf53046af:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf53046b4:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf53046b9:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf53046be:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf53046c3:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf53046c8:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf53046cd:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf53046d2:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf53046d7:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf53046dc:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf53046e1:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf53046e6:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf53046eb:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf53046f0:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf53046f5:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf53046fa:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf53046ff:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf5304704:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf5304709:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf530470e:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf5304713:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf5304718:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf530471d:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf5304722:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf5304727:	e9 f6 0a 01 00       	jmp    0x7ffaf5315222
    7ffaf530472c:	e8 5f cc 4b ff       	call   0x7ffaf47c1390
    7ffaf5304731:	83 fb 0a             	cmp    ebx,0xa
    7ffaf5304734:	0f 94 c1             	sete   cl
    7ffaf5304737:	20 c1                	and    cl,al
    7ffaf5304739:	e8 32 dd 52 ff       	call   0x7ffaf4832470
    7ffaf530473e:	84 c0                	test   al,al
    7ffaf5304740:	0f 84 2f 01 00 00    	je     0x7ffaf5304875
    7ffaf5304746:	0f 28 05 53 2e 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252e53]        # 0x7ffaf55575a0
    7ffaf530474d:	0f 29 44 24 50       	movaps XMMWORD PTR [rsp+0x50],xmm0
    7ffaf5304752:	0f 28 05 37 2e 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252e37]        # 0x7ffaf5557590
    7ffaf5304759:	0f 29 44 24 40       	movaps XMMWORD PTR [rsp+0x40],xmm0
    7ffaf530475e:	0f 28 05 1b 2e 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252e1b]        # 0x7ffaf5557580
    7ffaf5304765:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf530476a:	4c 8d 44 24 30       	lea    r8,[rsp+0x30]
    7ffaf530476f:	48 89 f9             	mov    rcx,rdi
    7ffaf5304772:	48 89 f2             	mov    rdx,rsi
    7ffaf5304775:	41 b9 02 00 00 00    	mov    r9d,0x2
    7ffaf530477b:	e8 70 0e 01 00       	call   0x7ffaf53155f0
    7ffaf5304780:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf5304785:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf530478a:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf530478f:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf5304794:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf5304799:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf530479e:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf53047a3:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf53047a8:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf53047ad:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf53047b2:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf53047b7:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf53047bc:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf53047c1:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf53047c6:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf53047cb:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf53047d0:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf53047d5:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf53047da:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf53047df:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf53047e4:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf53047e9:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf53047ee:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf53047f3:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf53047f8:	c6 44 24 48 00       	mov    BYTE PTR [rsp+0x48],0x0
    7ffaf53047fd:	c6 44 24 49 00       	mov    BYTE PTR [rsp+0x49],0x0
    7ffaf5304802:	c6 44 24 4a 00       	mov    BYTE PTR [rsp+0x4a],0x0
    7ffaf5304807:	c6 44 24 4b 00       	mov    BYTE PTR [rsp+0x4b],0x0
    7ffaf530480c:	c6 44 24 4c 00       	mov    BYTE PTR [rsp+0x4c],0x0
    7ffaf5304811:	c6 44 24 4d 00       	mov    BYTE PTR [rsp+0x4d],0x0
    7ffaf5304816:	c6 44 24 4e 00       	mov    BYTE PTR [rsp+0x4e],0x0
    7ffaf530481b:	c6 44 24 4f 00       	mov    BYTE PTR [rsp+0x4f],0x0
    7ffaf5304820:	c6 44 24 50 00       	mov    BYTE PTR [rsp+0x50],0x0
    7ffaf5304825:	c6 44 24 51 00       	mov    BYTE PTR [rsp+0x51],0x0
    7ffaf530482a:	c6 44 24 52 00       	mov    BYTE PTR [rsp+0x52],0x0
    7ffaf530482f:	c6 44 24 53 00       	mov    BYTE PTR [rsp+0x53],0x0
    7ffaf5304834:	c6 44 24 54 00       	mov    BYTE PTR [rsp+0x54],0x0
    7ffaf5304839:	c6 44 24 55 00       	mov    BYTE PTR [rsp+0x55],0x0
    7ffaf530483e:	c6 44 24 56 00       	mov    BYTE PTR [rsp+0x56],0x0
    7ffaf5304843:	c6 44 24 57 00       	mov    BYTE PTR [rsp+0x57],0x0
    7ffaf5304848:	c6 44 24 58 00       	mov    BYTE PTR [rsp+0x58],0x0
    7ffaf530484d:	c6 44 24 59 00       	mov    BYTE PTR [rsp+0x59],0x0
    7ffaf5304852:	c6 44 24 5a 00       	mov    BYTE PTR [rsp+0x5a],0x0
    7ffaf5304857:	c6 44 24 5b 00       	mov    BYTE PTR [rsp+0x5b],0x0
    7ffaf530485c:	c6 44 24 5c 00       	mov    BYTE PTR [rsp+0x5c],0x0
    7ffaf5304861:	c6 44 24 5d 00       	mov    BYTE PTR [rsp+0x5d],0x0
    7ffaf5304866:	c6 44 24 5e 00       	mov    BYTE PTR [rsp+0x5e],0x0
    7ffaf530486b:	c6 44 24 5f 00       	mov    BYTE PTR [rsp+0x5f],0x0
    7ffaf5304870:	e9 ad 09 01 00       	jmp    0x7ffaf5315222
    7ffaf5304875:	e8 b6 ed 63 ff       	call   0x7ffaf4943630
    7ffaf530487a:	83 fb 0b             	cmp    ebx,0xb
    7ffaf530487d:	0f 94 c1             	sete   cl
    7ffaf5304880:	20 c1                	and    cl,al
    7ffaf5304882:	e8 59 44 4d ff       	call   0x7ffaf47d8ce0
    7ffaf5304887:	84 c0                	test   al,al
    7ffaf5304889:	0f 84 36 01 00 00    	je     0x7ffaf53049c5
    7ffaf530488f:	0f 28 05 3a 2d 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252d3a]        # 0x7ffaf55575d0
    7ffaf5304896:	0f 29 44 24 50       	movaps XMMWORD PTR [rsp+0x50],xmm0
    7ffaf530489b:	0f 28 05 1e 2d 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252d1e]        # 0x7ffaf55575c0
    7ffaf53048a2:	0f 29 44 24 40       	movaps XMMWORD PTR [rsp+0x40],xmm0
    7ffaf53048a7:	0f 28 05 02 2d 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252d02]        # 0x7ffaf55575b0
    7ffaf53048ae:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf53048b3:	c7 44 24 20 02 00 00 	mov    DWORD PTR [rsp+0x20],0x2
    7ffaf53048ba:	00 
    7ffaf53048bb:	4c 8d 4c 24 30       	lea    r9,[rsp+0x30]
    7ffaf53048c0:	b9 08 00 00 00       	mov    ecx,0x8
    7ffaf53048c5:	48 89 fa             	mov    rdx,rdi
    7ffaf53048c8:	49 89 f0             	mov    r8,rsi
    7ffaf53048cb:	e8 f0 0e 01 00       	call   0x7ffaf53157c0
    7ffaf53048d0:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf53048d5:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf53048da:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf53048df:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf53048e4:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf53048e9:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf53048ee:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf53048f3:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf53048f8:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf53048fd:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf5304902:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf5304907:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf530490c:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf5304911:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf5304916:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf530491b:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf5304920:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf5304925:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf530492a:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf530492f:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf5304934:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf5304939:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf530493e:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf5304943:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf5304948:	c6 44 24 48 00       	mov    BYTE PTR [rsp+0x48],0x0
    7ffaf530494d:	c6 44 24 49 00       	mov    BYTE PTR [rsp+0x49],0x0
    7ffaf5304952:	c6 44 24 4a 00       	mov    BYTE PTR [rsp+0x4a],0x0
    7ffaf5304957:	c6 44 24 4b 00       	mov    BYTE PTR [rsp+0x4b],0x0
    7ffaf530495c:	c6 44 24 4c 00       	mov    BYTE PTR [rsp+0x4c],0x0
    7ffaf5304961:	c6 44 24 4d 00       	mov    BYTE PTR [rsp+0x4d],0x0
    7ffaf5304966:	c6 44 24 4e 00       	mov    BYTE PTR [rsp+0x4e],0x0
    7ffaf530496b:	c6 44 24 4f 00       	mov    BYTE PTR [rsp+0x4f],0x0
    7ffaf5304970:	c6 44 24 50 00       	mov    BYTE PTR [rsp+0x50],0x0
    7ffaf5304975:	c6 44 24 51 00       	mov    BYTE PTR [rsp+0x51],0x0
    7ffaf530497a:	c6 44 24 52 00       	mov    BYTE PTR [rsp+0x52],0x0
    7ffaf530497f:	c6 44 24 53 00       	mov    BYTE PTR [rsp+0x53],0x0
    7ffaf5304984:	c6 44 24 54 00       	mov    BYTE PTR [rsp+0x54],0x0
    7ffaf5304989:	c6 44 24 55 00       	mov    BYTE PTR [rsp+0x55],0x0
    7ffaf530498e:	c6 44 24 56 00       	mov    BYTE PTR [rsp+0x56],0x0
    7ffaf5304993:	c6 44 24 57 00       	mov    BYTE PTR [rsp+0x57],0x0
    7ffaf5304998:	c6 44 24 58 00       	mov    BYTE PTR [rsp+0x58],0x0
    7ffaf530499d:	c6 44 24 59 00       	mov    BYTE PTR [rsp+0x59],0x0
    7ffaf53049a2:	c6 44 24 5a 00       	mov    BYTE PTR [rsp+0x5a],0x0
    7ffaf53049a7:	c6 44 24 5b 00       	mov    BYTE PTR [rsp+0x5b],0x0
    7ffaf53049ac:	c6 44 24 5c 00       	mov    BYTE PTR [rsp+0x5c],0x0
    7ffaf53049b1:	c6 44 24 5d 00       	mov    BYTE PTR [rsp+0x5d],0x0
    7ffaf53049b6:	c6 44 24 5e 00       	mov    BYTE PTR [rsp+0x5e],0x0
    7ffaf53049bb:	c6 44 24 5f 00       	mov    BYTE PTR [rsp+0x5f],0x0
    7ffaf53049c0:	e9 5d 08 01 00       	jmp    0x7ffaf5315222
    7ffaf53049c5:	e8 d6 c5 4b ff       	call   0x7ffaf47c0fa0
    7ffaf53049ca:	83 fb 0c             	cmp    ebx,0xc
    7ffaf53049cd:	0f 94 c1             	sete   cl
    7ffaf53049d0:	20 c1                	and    cl,al
    7ffaf53049d2:	e8 a9 e3 52 ff       	call   0x7ffaf4832d80
    7ffaf53049d7:	84 c0                	test   al,al
    7ffaf53049d9:	74 73                	je     0x7ffaf5304a4e
    7ffaf53049db:	48 8d 15 fe 2b 25 00 	lea    rdx,[rip+0x252bfe]        # 0x7ffaf55575e0
    7ffaf53049e2:	48 8d 5c 24 30       	lea    rbx,[rsp+0x30]
    7ffaf53049e7:	41 b8 88 02 00 00    	mov    r8d,0x288
    7ffaf53049ed:	48 89 d9             	mov    rcx,rbx
    7ffaf53049f0:	e8 bb d4 48 ff       	call   0x7ffaf4791eb0
    7ffaf53049f5:	c7 44 24 20 1b 00 00 	mov    DWORD PTR [rsp+0x20],0x1b
    7ffaf53049fc:	00 
    7ffaf53049fd:	b9 09 00 00 00       	mov    ecx,0x9
    7ffaf5304a02:	48 89 fa             	mov    rdx,rdi
    7ffaf5304a05:	49 89 f0             	mov    r8,rsi
    7ffaf5304a08:	49 89 d9             	mov    r9,rbx
    7ffaf5304a0b:	e8 30 0d 01 00       	call   0x7ffaf5315740
    7ffaf5304a10:	b8 07 00 00 00       	mov    eax,0x7
    7ffaf5304a15:	c6 44 04 29 00       	mov    BYTE PTR [rsp+rax*1+0x29],0x0
    7ffaf5304a1a:	c6 44 04 2a 00       	mov    BYTE PTR [rsp+rax*1+0x2a],0x0
    7ffaf5304a1f:	c6 44 04 2b 00       	mov    BYTE PTR [rsp+rax*1+0x2b],0x0
    7ffaf5304a24:	c6 44 04 2c 00       	mov    BYTE PTR [rsp+rax*1+0x2c],0x0
    7ffaf5304a29:	c6 44 04 2d 00       	mov    BYTE PTR [rsp+rax*1+0x2d],0x0
    7ffaf5304a2e:	c6 44 04 2e 00       	mov    BYTE PTR [rsp+rax*1+0x2e],0x0
    7ffaf5304a33:	c6 44 04 2f 00       	mov    BYTE PTR [rsp+rax*1+0x2f],0x0
    7ffaf5304a38:	c6 44 04 30 00       	mov    BYTE PTR [rsp+rax*1+0x30],0x0
    7ffaf5304a3d:	48 83 c0 08          	add    rax,0x8
    7ffaf5304a41:	48 3d 8f 02 00 00    	cmp    rax,0x28f
    7ffaf5304a47:	75 cc                	jne    0x7ffaf5304a15
    7ffaf5304a49:	e9 d4 07 01 00       	jmp    0x7ffaf5315222
    7ffaf5304a4e:	e8 4d c5 4b ff       	call   0x7ffaf47c0fa0
    7ffaf5304a53:	83 fb 0d             	cmp    ebx,0xd
    7ffaf5304a56:	0f 94 c1             	sete   cl
    7ffaf5304a59:	20 c1                	and    cl,al
    7ffaf5304a5b:	e8 00 c8 4b ff       	call   0x7ffaf47c1260
    7ffaf5304a60:	84 c0                	test   al,al
    7ffaf5304a62:	0f 84 36 01 00 00    	je     0x7ffaf5304b9e
    7ffaf5304a68:	0f 28 05 21 2e 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252e21]        # 0x7ffaf5557890
    7ffaf5304a6f:	0f 29 44 24 50       	movaps XMMWORD PTR [rsp+0x50],xmm0
    7ffaf5304a74:	0f 28 05 05 2e 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252e05]        # 0x7ffaf5557880
    7ffaf5304a7b:	0f 29 44 24 40       	movaps XMMWORD PTR [rsp+0x40],xmm0
    7ffaf5304a80:	0f 28 05 e9 2d 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252de9]        # 0x7ffaf5557870
    7ffaf5304a87:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf5304a8c:	c7 44 24 20 02 00 00 	mov    DWORD PTR [rsp+0x20],0x2
    7ffaf5304a93:	00 
    7ffaf5304a94:	4c 8d 4c 24 30       	lea    r9,[rsp+0x30]
    7ffaf5304a99:	b9 0a 00 00 00       	mov    ecx,0xa
    7ffaf5304a9e:	48 89 fa             	mov    rdx,rdi
    7ffaf5304aa1:	49 89 f0             	mov    r8,rsi
    7ffaf5304aa4:	e8 c7 0b 01 00       	call   0x7ffaf5315670
    7ffaf5304aa9:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf5304aae:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf5304ab3:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf5304ab8:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf5304abd:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf5304ac2:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf5304ac7:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf5304acc:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf5304ad1:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5304ad6:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf5304adb:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf5304ae0:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf5304ae5:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf5304aea:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf5304aef:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf5304af4:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf5304af9:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf5304afe:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf5304b03:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf5304b08:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf5304b0d:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf5304b12:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf5304b17:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf5304b1c:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf5304b21:	c6 44 24 48 00       	mov    BYTE PTR [rsp+0x48],0x0
    7ffaf5304b26:	c6 44 24 49 00       	mov    BYTE PTR [rsp+0x49],0x0
    7ffaf5304b2b:	c6 44 24 4a 00       	mov    BYTE PTR [rsp+0x4a],0x0
    7ffaf5304b30:	c6 44 24 4b 00       	mov    BYTE PTR [rsp+0x4b],0x0
    7ffaf5304b35:	c6 44 24 4c 00       	mov    BYTE PTR [rsp+0x4c],0x0
    7ffaf5304b3a:	c6 44 24 4d 00       	mov    BYTE PTR [rsp+0x4d],0x0
    7ffaf5304b3f:	c6 44 24 4e 00       	mov    BYTE PTR [rsp+0x4e],0x0
    7ffaf5304b44:	c6 44 24 4f 00       	mov    BYTE PTR [rsp+0x4f],0x0
    7ffaf5304b49:	c6 44 24 50 00       	mov    BYTE PTR [rsp+0x50],0x0
    7ffaf5304b4e:	c6 44 24 51 00       	mov    BYTE PTR [rsp+0x51],0x0
    7ffaf5304b53:	c6 44 24 52 00       	mov    BYTE PTR [rsp+0x52],0x0
    7ffaf5304b58:	c6 44 24 53 00       	mov    BYTE PTR [rsp+0x53],0x0
    7ffaf5304b5d:	c6 44 24 54 00       	mov    BYTE PTR [rsp+0x54],0x0
    7ffaf5304b62:	c6 44 24 55 00       	mov    BYTE PTR [rsp+0x55],0x0
    7ffaf5304b67:	c6 44 24 56 00       	mov    BYTE PTR [rsp+0x56],0x0
    7ffaf5304b6c:	c6 44 24 57 00       	mov    BYTE PTR [rsp+0x57],0x0
    7ffaf5304b71:	c6 44 24 58 00       	mov    BYTE PTR [rsp+0x58],0x0
    7ffaf5304b76:	c6 44 24 59 00       	mov    BYTE PTR [rsp+0x59],0x0
    7ffaf5304b7b:	c6 44 24 5a 00       	mov    BYTE PTR [rsp+0x5a],0x0
    7ffaf5304b80:	c6 44 24 5b 00       	mov    BYTE PTR [rsp+0x5b],0x0
    7ffaf5304b85:	c6 44 24 5c 00       	mov    BYTE PTR [rsp+0x5c],0x0
    7ffaf5304b8a:	c6 44 24 5d 00       	mov    BYTE PTR [rsp+0x5d],0x0
    7ffaf5304b8f:	c6 44 24 5e 00       	mov    BYTE PTR [rsp+0x5e],0x0
    7ffaf5304b94:	c6 44 24 5f 00       	mov    BYTE PTR [rsp+0x5f],0x0
    7ffaf5304b99:	e9 84 06 01 00       	jmp    0x7ffaf5315222
    7ffaf5304b9e:	e8 fd 22 53 ff       	call   0x7ffaf4836ea0
    7ffaf5304ba3:	83 fb 0e             	cmp    ebx,0xe
    7ffaf5304ba6:	0f 94 c1             	sete   cl
    7ffaf5304ba9:	20 c1                	and    cl,al
    7ffaf5304bab:	e8 60 45 4d ff       	call   0x7ffaf47d9110
    7ffaf5304bb0:	84 c0                	test   al,al
    7ffaf5304bb2:	0f 84 2f 01 00 00    	je     0x7ffaf5304ce7
    7ffaf5304bb8:	0f 28 05 01 2d 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252d01]        # 0x7ffaf55578c0
    7ffaf5304bbf:	0f 29 44 24 50       	movaps XMMWORD PTR [rsp+0x50],xmm0
    7ffaf5304bc4:	0f 28 05 e5 2c 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252ce5]        # 0x7ffaf55578b0
    7ffaf5304bcb:	0f 29 44 24 40       	movaps XMMWORD PTR [rsp+0x40],xmm0
    7ffaf5304bd0:	0f 28 05 c9 2c 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252cc9]        # 0x7ffaf55578a0
    7ffaf5304bd7:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf5304bdc:	4c 8d 44 24 30       	lea    r8,[rsp+0x30]
    7ffaf5304be1:	48 89 f9             	mov    rcx,rdi
    7ffaf5304be4:	48 89 f2             	mov    rdx,rsi
    7ffaf5304be7:	41 b9 02 00 00 00    	mov    r9d,0x2
    7ffaf5304bed:	e8 3e 0c 01 00       	call   0x7ffaf5315830
    7ffaf5304bf2:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf5304bf7:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf5304bfc:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf5304c01:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf5304c06:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf5304c0b:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf5304c10:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf5304c15:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf5304c1a:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5304c1f:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf5304c24:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf5304c29:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf5304c2e:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf5304c33:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf5304c38:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf5304c3d:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf5304c42:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf5304c47:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf5304c4c:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf5304c51:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf5304c56:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf5304c5b:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf5304c60:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf5304c65:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf5304c6a:	c6 44 24 48 00       	mov    BYTE PTR [rsp+0x48],0x0
    7ffaf5304c6f:	c6 44 24 49 00       	mov    BYTE PTR [rsp+0x49],0x0
    7ffaf5304c74:	c6 44 24 4a 00       	mov    BYTE PTR [rsp+0x4a],0x0
    7ffaf5304c79:	c6 44 24 4b 00       	mov    BYTE PTR [rsp+0x4b],0x0
    7ffaf5304c7e:	c6 44 24 4c 00       	mov    BYTE PTR [rsp+0x4c],0x0
    7ffaf5304c83:	c6 44 24 4d 00       	mov    BYTE PTR [rsp+0x4d],0x0
    7ffaf5304c88:	c6 44 24 4e 00       	mov    BYTE PTR [rsp+0x4e],0x0
    7ffaf5304c8d:	c6 44 24 4f 00       	mov    BYTE PTR [rsp+0x4f],0x0
    7ffaf5304c92:	c6 44 24 50 00       	mov    BYTE PTR [rsp+0x50],0x0
    7ffaf5304c97:	c6 44 24 51 00       	mov    BYTE PTR [rsp+0x51],0x0
    7ffaf5304c9c:	c6 44 24 52 00       	mov    BYTE PTR [rsp+0x52],0x0
    7ffaf5304ca1:	c6 44 24 53 00       	mov    BYTE PTR [rsp+0x53],0x0
    7ffaf5304ca6:	c6 44 24 54 00       	mov    BYTE PTR [rsp+0x54],0x0
    7ffaf5304cab:	c6 44 24 55 00       	mov    BYTE PTR [rsp+0x55],0x0
    7ffaf5304cb0:	c6 44 24 56 00       	mov    BYTE PTR [rsp+0x56],0x0
    7ffaf5304cb5:	c6 44 24 57 00       	mov    BYTE PTR [rsp+0x57],0x0
    7ffaf5304cba:	c6 44 24 58 00       	mov    BYTE PTR [rsp+0x58],0x0
    7ffaf5304cbf:	c6 44 24 59 00       	mov    BYTE PTR [rsp+0x59],0x0
    7ffaf5304cc4:	c6 44 24 5a 00       	mov    BYTE PTR [rsp+0x5a],0x0
    7ffaf5304cc9:	c6 44 24 5b 00       	mov    BYTE PTR [rsp+0x5b],0x0
    7ffaf5304cce:	c6 44 24 5c 00       	mov    BYTE PTR [rsp+0x5c],0x0
    7ffaf5304cd3:	c6 44 24 5d 00       	mov    BYTE PTR [rsp+0x5d],0x0
    7ffaf5304cd8:	c6 44 24 5e 00       	mov    BYTE PTR [rsp+0x5e],0x0
    7ffaf5304cdd:	c6 44 24 5f 00       	mov    BYTE PTR [rsp+0x5f],0x0
    7ffaf5304ce2:	e9 3b 05 01 00       	jmp    0x7ffaf5315222
    7ffaf5304ce7:	e8 34 f4 52 ff       	call   0x7ffaf4834120
    7ffaf5304cec:	83 fb 0f             	cmp    ebx,0xf
    7ffaf5304cef:	0f 94 c1             	sete   cl
    7ffaf5304cf2:	20 c1                	and    cl,al
    7ffaf5304cf4:	e8 27 10 64 ff       	call   0x7ffaf4945d20
    7ffaf5304cf9:	84 c0                	test   al,al
    7ffaf5304cfb:	0f 84 ab 00 00 00    	je     0x7ffaf5304dac
    7ffaf5304d01:	48 8b 05 d8 2b 25 00 	mov    rax,QWORD PTR [rip+0x252bd8]        # 0x7ffaf55578e0
    7ffaf5304d08:	48 89 44 24 40       	mov    QWORD PTR [rsp+0x40],rax
    7ffaf5304d0d:	0f 28 05 bc 2b 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252bbc]        # 0x7ffaf55578d0
    7ffaf5304d14:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf5304d19:	4c 8d 44 24 30       	lea    r8,[rsp+0x30]
    7ffaf5304d1e:	48 89 f9             	mov    rcx,rdi
    7ffaf5304d21:	48 89 f2             	mov    rdx,rsi
    7ffaf5304d24:	41 b9 01 00 00 00    	mov    r9d,0x1
    7ffaf5304d2a:	e8 81 0b 01 00       	call   0x7ffaf53158b0
    7ffaf5304d2f:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf5304d34:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf5304d39:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf5304d3e:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf5304d43:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf5304d48:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf5304d4d:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf5304d52:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf5304d57:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5304d5c:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf5304d61:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf5304d66:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf5304d6b:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf5304d70:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf5304d75:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf5304d7a:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf5304d7f:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf5304d84:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf5304d89:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf5304d8e:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf5304d93:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf5304d98:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf5304d9d:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf5304da2:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf5304da7:	e9 76 04 01 00       	jmp    0x7ffaf5315222
    7ffaf5304dac:	e8 7f 42 53 ff       	call   0x7ffaf4839030
    7ffaf5304db1:	83 fb 10             	cmp    ebx,0x10
    7ffaf5304db4:	0f 94 c1             	sete   cl
    7ffaf5304db7:	20 c1                	and    cl,al
    7ffaf5304db9:	e8 b2 bf 4b ff       	call   0x7ffaf47c0d70
    7ffaf5304dbe:	84 c0                	test   al,al
    7ffaf5304dc0:	0f 84 2f 01 00 00    	je     0x7ffaf5304ef5
    7ffaf5304dc6:	0f 28 05 43 2b 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252b43]        # 0x7ffaf5557910
    7ffaf5304dcd:	0f 29 44 24 50       	movaps XMMWORD PTR [rsp+0x50],xmm0
    7ffaf5304dd2:	0f 28 05 27 2b 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252b27]        # 0x7ffaf5557900
    7ffaf5304dd9:	0f 29 44 24 40       	movaps XMMWORD PTR [rsp+0x40],xmm0
    7ffaf5304dde:	0f 28 05 0b 2b 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252b0b]        # 0x7ffaf55578f0
    7ffaf5304de5:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf5304dea:	4c 8d 44 24 30       	lea    r8,[rsp+0x30]
    7ffaf5304def:	48 89 f9             	mov    rcx,rdi
    7ffaf5304df2:	48 89 f2             	mov    rdx,rsi
    7ffaf5304df5:	41 b9 02 00 00 00    	mov    r9d,0x2
    7ffaf5304dfb:	e8 30 0b 01 00       	call   0x7ffaf5315930
    7ffaf5304e00:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf5304e05:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf5304e0a:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf5304e0f:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf5304e14:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf5304e19:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf5304e1e:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf5304e23:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf5304e28:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5304e2d:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf5304e32:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf5304e37:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf5304e3c:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf5304e41:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf5304e46:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf5304e4b:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf5304e50:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf5304e55:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf5304e5a:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf5304e5f:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf5304e64:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf5304e69:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf5304e6e:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf5304e73:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf5304e78:	c6 44 24 48 00       	mov    BYTE PTR [rsp+0x48],0x0
    7ffaf5304e7d:	c6 44 24 49 00       	mov    BYTE PTR [rsp+0x49],0x0
    7ffaf5304e82:	c6 44 24 4a 00       	mov    BYTE PTR [rsp+0x4a],0x0
    7ffaf5304e87:	c6 44 24 4b 00       	mov    BYTE PTR [rsp+0x4b],0x0
    7ffaf5304e8c:	c6 44 24 4c 00       	mov    BYTE PTR [rsp+0x4c],0x0
    7ffaf5304e91:	c6 44 24 4d 00       	mov    BYTE PTR [rsp+0x4d],0x0
    7ffaf5304e96:	c6 44 24 4e 00       	mov    BYTE PTR [rsp+0x4e],0x0
    7ffaf5304e9b:	c6 44 24 4f 00       	mov    BYTE PTR [rsp+0x4f],0x0
    7ffaf5304ea0:	c6 44 24 50 00       	mov    BYTE PTR [rsp+0x50],0x0
    7ffaf5304ea5:	c6 44 24 51 00       	mov    BYTE PTR [rsp+0x51],0x0
    7ffaf5304eaa:	c6 44 24 52 00       	mov    BYTE PTR [rsp+0x52],0x0
    7ffaf5304eaf:	c6 44 24 53 00       	mov    BYTE PTR [rsp+0x53],0x0
    7ffaf5304eb4:	c6 44 24 54 00       	mov    BYTE PTR [rsp+0x54],0x0
    7ffaf5304eb9:	c6 44 24 55 00       	mov    BYTE PTR [rsp+0x55],0x0
    7ffaf5304ebe:	c6 44 24 56 00       	mov    BYTE PTR [rsp+0x56],0x0
    7ffaf5304ec3:	c6 44 24 57 00       	mov    BYTE PTR [rsp+0x57],0x0
    7ffaf5304ec8:	c6 44 24 58 00       	mov    BYTE PTR [rsp+0x58],0x0
    7ffaf5304ecd:	c6 44 24 59 00       	mov    BYTE PTR [rsp+0x59],0x0
    7ffaf5304ed2:	c6 44 24 5a 00       	mov    BYTE PTR [rsp+0x5a],0x0
    7ffaf5304ed7:	c6 44 24 5b 00       	mov    BYTE PTR [rsp+0x5b],0x0
    7ffaf5304edc:	c6 44 24 5c 00       	mov    BYTE PTR [rsp+0x5c],0x0
    7ffaf5304ee1:	c6 44 24 5d 00       	mov    BYTE PTR [rsp+0x5d],0x0
    7ffaf5304ee6:	c6 44 24 5e 00       	mov    BYTE PTR [rsp+0x5e],0x0
    7ffaf5304eeb:	c6 44 24 5f 00       	mov    BYTE PTR [rsp+0x5f],0x0
    7ffaf5304ef0:	e9 2d 03 01 00       	jmp    0x7ffaf5315222
    7ffaf5304ef5:	e8 86 21 53 ff       	call   0x7ffaf4837080
    7ffaf5304efa:	83 fb 11             	cmp    ebx,0x11
    7ffaf5304efd:	0f 94 c1             	sete   cl
    7ffaf5304f00:	20 c1                	and    cl,al
    7ffaf5304f02:	e8 a9 92 64 ff       	call   0x7ffaf494e1b0
    7ffaf5304f07:	84 c0                	test   al,al
    7ffaf5304f09:	0f 84 b2 00 00 00    	je     0x7ffaf5304fc1
    7ffaf5304f0f:	48 8b 05 1a 2a 25 00 	mov    rax,QWORD PTR [rip+0x252a1a]        # 0x7ffaf5557930
    7ffaf5304f16:	48 89 44 24 40       	mov    QWORD PTR [rsp+0x40],rax
    7ffaf5304f1b:	0f 28 05 fe 29 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2529fe]        # 0x7ffaf5557920
    7ffaf5304f22:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf5304f27:	c7 44 24 20 01 00 00 	mov    DWORD PTR [rsp+0x20],0x1
    7ffaf5304f2e:	00 
    7ffaf5304f2f:	4c 8d 4c 24 30       	lea    r9,[rsp+0x30]
    7ffaf5304f34:	b9 0e 00 00 00       	mov    ecx,0xe
    7ffaf5304f39:	48 89 fa             	mov    rdx,rdi
    7ffaf5304f3c:	49 89 f0             	mov    r8,rsi
    7ffaf5304f3f:	e8 fc 07 01 00       	call   0x7ffaf5315740
    7ffaf5304f44:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf5304f49:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf5304f4e:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf5304f53:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf5304f58:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf5304f5d:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf5304f62:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf5304f67:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf5304f6c:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5304f71:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf5304f76:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf5304f7b:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf5304f80:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf5304f85:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf5304f8a:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf5304f8f:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf5304f94:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf5304f99:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf5304f9e:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf5304fa3:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf5304fa8:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf5304fad:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf5304fb2:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf5304fb7:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf5304fbc:	e9 61 02 01 00       	jmp    0x7ffaf5315222
    7ffaf5304fc1:	e8 8a d9 52 ff       	call   0x7ffaf4832950
    7ffaf5304fc6:	83 fb 12             	cmp    ebx,0x12
    7ffaf5304fc9:	0f 94 c1             	sete   cl
    7ffaf5304fcc:	20 c1                	and    cl,al
    7ffaf5304fce:	e8 fd a7 52 ff       	call   0x7ffaf482f7d0
    7ffaf5304fd3:	84 c0                	test   al,al
    7ffaf5304fd5:	0f 84 af 00 00 00    	je     0x7ffaf530508a
    7ffaf5304fdb:	48 8b 05 6e 29 25 00 	mov    rax,QWORD PTR [rip+0x25296e]        # 0x7ffaf5557950
    7ffaf5304fe2:	48 89 44 24 40       	mov    QWORD PTR [rsp+0x40],rax
    7ffaf5304fe7:	0f 28 05 52 29 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252952]        # 0x7ffaf5557940
    7ffaf5304fee:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf5304ff3:	4c 8d 44 24 30       	lea    r8,[rsp+0x30]
    7ffaf5304ff8:	48 89 f9             	mov    rcx,rdi
    7ffaf5304ffb:	48 89 f2             	mov    rdx,rsi
    7ffaf5304ffe:	e8 ad 09 01 00       	call   0x7ffaf53159b0
    7ffaf5305003:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf5305008:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf530500d:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf5305012:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf5305017:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf530501c:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf5305021:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf5305026:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf530502b:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5305030:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf5305035:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf530503a:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf530503f:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf5305044:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf5305049:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf530504e:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf5305053:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf5305058:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf530505d:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf5305062:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf5305067:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf530506c:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf5305071:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf5305076:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf530507b:	e9 a2 01 01 00       	jmp    0x7ffaf5315222
    7ffaf5305080:	b9 01 00 00 00       	mov    ecx,0x1
    7ffaf5305085:	e8 c6 fd 04 00       	call   0x7ffaf5354e50
    7ffaf530508a:	e8 91 cf 52 ff       	call   0x7ffaf4832020
    7ffaf530508f:	83 fb 13             	cmp    ebx,0x13
    7ffaf5305092:	0f 94 c1             	sete   cl
    7ffaf5305095:	20 c1                	and    cl,al
    7ffaf5305097:	e8 64 d5 52 ff       	call   0x7ffaf4832600
    7ffaf530509c:	84 c0                	test   al,al
    7ffaf530509e:	0f 84 b2 00 00 00    	je     0x7ffaf5305156
    7ffaf53050a4:	48 8b 05 c5 28 25 00 	mov    rax,QWORD PTR [rip+0x2528c5]        # 0x7ffaf5557970
    7ffaf53050ab:	48 89 44 24 40       	mov    QWORD PTR [rsp+0x40],rax
    7ffaf53050b0:	0f 28 05 a9 28 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2528a9]        # 0x7ffaf5557960
    7ffaf53050b7:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf53050bc:	c7 44 24 20 01 00 00 	mov    DWORD PTR [rsp+0x20],0x1
    7ffaf53050c3:	00 
    7ffaf53050c4:	4c 8d 4c 24 30       	lea    r9,[rsp+0x30]
    7ffaf53050c9:	b9 08 00 00 00       	mov    ecx,0x8
    7ffaf53050ce:	48 89 fa             	mov    rdx,rdi
    7ffaf53050d1:	49 89 f0             	mov    r8,rsi
    7ffaf53050d4:	e8 47 09 01 00       	call   0x7ffaf5315a20
    7ffaf53050d9:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf53050de:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf53050e3:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf53050e8:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf53050ed:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf53050f2:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf53050f7:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf53050fc:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf5305101:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5305106:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf530510b:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf5305110:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf5305115:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf530511a:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf530511f:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf5305124:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf5305129:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf530512e:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf5305133:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf5305138:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf530513d:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf5305142:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf5305147:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf530514c:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf5305151:	e9 cc 00 01 00       	jmp    0x7ffaf5315222
    7ffaf5305156:	e8 05 1b 53 ff       	call   0x7ffaf4836c60
    7ffaf530515b:	83 fb 14             	cmp    ebx,0x14
    7ffaf530515e:	0f 94 c1             	sete   cl
    7ffaf5305161:	20 c1                	and    cl,al
    7ffaf5305163:	e8 88 d8 52 ff       	call   0x7ffaf48329f0
    7ffaf5305168:	84 c0                	test   al,al
    7ffaf530516a:	0f 84 7d 02 00 00    	je     0x7ffaf53053ed
    7ffaf5305170:	0f 28 05 59 28 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252859]        # 0x7ffaf55579d0
    7ffaf5305177:	0f 29 84 24 80 00 00 	movaps XMMWORD PTR [rsp+0x80],xmm0
    7ffaf530517e:	00 
    7ffaf530517f:	0f 28 05 3a 28 25 00 	movaps xmm0,XMMWORD PTR [rip+0x25283a]        # 0x7ffaf55579c0
    7ffaf5305186:	0f 29 44 24 70       	movaps XMMWORD PTR [rsp+0x70],xmm0
    7ffaf530518b:	0f 28 05 1e 28 25 00 	movaps xmm0,XMMWORD PTR [rip+0x25281e]        # 0x7ffaf55579b0
    7ffaf5305192:	0f 29 44 24 60       	movaps XMMWORD PTR [rsp+0x60],xmm0
    7ffaf5305197:	0f 28 05 02 28 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252802]        # 0x7ffaf55579a0
    7ffaf530519e:	0f 29 44 24 50       	movaps XMMWORD PTR [rsp+0x50],xmm0
    7ffaf53051a3:	0f 28 05 e6 27 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2527e6]        # 0x7ffaf5557990
    7ffaf53051aa:	0f 29 44 24 40       	movaps XMMWORD PTR [rsp+0x40],xmm0
    7ffaf53051af:	0f 28 05 ca 27 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2527ca]        # 0x7ffaf5557980
    7ffaf53051b6:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf53051bb:	c7 44 24 20 04 00 00 	mov    DWORD PTR [rsp+0x20],0x4
    7ffaf53051c2:	00 
    7ffaf53051c3:	4c 8d 4c 24 30       	lea    r9,[rsp+0x30]
    7ffaf53051c8:	b9 02 00 00 00       	mov    ecx,0x2
    7ffaf53051cd:	48 89 fa             	mov    rdx,rdi
    7ffaf53051d0:	49 89 f0             	mov    r8,rsi
    7ffaf53051d3:	e8 68 05 01 00       	call   0x7ffaf5315740
    7ffaf53051d8:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf53051dd:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf53051e2:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf53051e7:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf53051ec:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf53051f1:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf53051f6:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf53051fb:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf5305200:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5305205:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf530520a:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf530520f:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf5305214:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf5305219:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf530521e:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf5305223:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf5305228:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf530522d:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf5305232:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf5305237:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf530523c:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf5305241:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf5305246:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf530524b:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf5305250:	c6 44 24 48 00       	mov    BYTE PTR [rsp+0x48],0x0
    7ffaf5305255:	c6 44 24 49 00       	mov    BYTE PTR [rsp+0x49],0x0
    7ffaf530525a:	c6 44 24 4a 00       	mov    BYTE PTR [rsp+0x4a],0x0
    7ffaf530525f:	c6 44 24 4b 00       	mov    BYTE PTR [rsp+0x4b],0x0
    7ffaf5305264:	c6 44 24 4c 00       	mov    BYTE PTR [rsp+0x4c],0x0
    7ffaf5305269:	c6 44 24 4d 00       	mov    BYTE PTR [rsp+0x4d],0x0
    7ffaf530526e:	c6 44 24 4e 00       	mov    BYTE PTR [rsp+0x4e],0x0
    7ffaf5305273:	c6 44 24 4f 00       	mov    BYTE PTR [rsp+0x4f],0x0
    7ffaf5305278:	c6 44 24 50 00       	mov    BYTE PTR [rsp+0x50],0x0
    7ffaf530527d:	c6 44 24 51 00       	mov    BYTE PTR [rsp+0x51],0x0
    7ffaf5305282:	c6 44 24 52 00       	mov    BYTE PTR [rsp+0x52],0x0
    7ffaf5305287:	c6 44 24 53 00       	mov    BYTE PTR [rsp+0x53],0x0
    7ffaf530528c:	c6 44 24 54 00       	mov    BYTE PTR [rsp+0x54],0x0
    7ffaf5305291:	c6 44 24 55 00       	mov    BYTE PTR [rsp+0x55],0x0
    7ffaf5305296:	c6 44 24 56 00       	mov    BYTE PTR [rsp+0x56],0x0
    7ffaf530529b:	c6 44 24 57 00       	mov    BYTE PTR [rsp+0x57],0x0
    7ffaf53052a0:	c6 44 24 58 00       	mov    BYTE PTR [rsp+0x58],0x0
    7ffaf53052a5:	c6 44 24 59 00       	mov    BYTE PTR [rsp+0x59],0x0
    7ffaf53052aa:	c6 44 24 5a 00       	mov    BYTE PTR [rsp+0x5a],0x0
    7ffaf53052af:	c6 44 24 5b 00       	mov    BYTE PTR [rsp+0x5b],0x0
    7ffaf53052b4:	c6 44 24 5c 00       	mov    BYTE PTR [rsp+0x5c],0x0
    7ffaf53052b9:	c6 44 24 5d 00       	mov    BYTE PTR [rsp+0x5d],0x0
    7ffaf53052be:	c6 44 24 5e 00       	mov    BYTE PTR [rsp+0x5e],0x0
    7ffaf53052c3:	c6 44 24 5f 00       	mov    BYTE PTR [rsp+0x5f],0x0
    7ffaf53052c8:	c6 44 24 60 00       	mov    BYTE PTR [rsp+0x60],0x0
    7ffaf53052cd:	c6 44 24 61 00       	mov    BYTE PTR [rsp+0x61],0x0
    7ffaf53052d2:	c6 44 24 62 00       	mov    BYTE PTR [rsp+0x62],0x0
    7ffaf53052d7:	c6 44 24 63 00       	mov    BYTE PTR [rsp+0x63],0x0
    7ffaf53052dc:	c6 44 24 64 00       	mov    BYTE PTR [rsp+0x64],0x0
    7ffaf53052e1:	c6 44 24 65 00       	mov    BYTE PTR [rsp+0x65],0x0
    7ffaf53052e6:	c6 44 24 66 00       	mov    BYTE PTR [rsp+0x66],0x0
    7ffaf53052eb:	c6 44 24 67 00       	mov    BYTE PTR [rsp+0x67],0x0
    7ffaf53052f0:	c6 44 24 68 00       	mov    BYTE PTR [rsp+0x68],0x0
    7ffaf53052f5:	c6 44 24 69 00       	mov    BYTE PTR [rsp+0x69],0x0
    7ffaf53052fa:	c6 44 24 6a 00       	mov    BYTE PTR [rsp+0x6a],0x0
    7ffaf53052ff:	c6 44 24 6b 00       	mov    BYTE PTR [rsp+0x6b],0x0
    7ffaf5305304:	c6 44 24 6c 00       	mov    BYTE PTR [rsp+0x6c],0x0
    7ffaf5305309:	c6 44 24 6d 00       	mov    BYTE PTR [rsp+0x6d],0x0
    7ffaf530530e:	c6 44 24 6e 00       	mov    BYTE PTR [rsp+0x6e],0x0
    7ffaf5305313:	c6 44 24 6f 00       	mov    BYTE PTR [rsp+0x6f],0x0
    7ffaf5305318:	c6 44 24 70 00       	mov    BYTE PTR [rsp+0x70],0x0
    7ffaf530531d:	c6 44 24 71 00       	mov    BYTE PTR [rsp+0x71],0x0
    7ffaf5305322:	c6 44 24 72 00       	mov    BYTE PTR [rsp+0x72],0x0
    7ffaf5305327:	c6 44 24 73 00       	mov    BYTE PTR [rsp+0x73],0x0
    7ffaf530532c:	c6 44 24 74 00       	mov    BYTE PTR [rsp+0x74],0x0
    7ffaf5305331:	c6 44 24 75 00       	mov    BYTE PTR [rsp+0x75],0x0
    7ffaf5305336:	c6 44 24 76 00       	mov    BYTE PTR [rsp+0x76],0x0
    7ffaf530533b:	c6 44 24 77 00       	mov    BYTE PTR [rsp+0x77],0x0
    7ffaf5305340:	c6 44 24 78 00       	mov    BYTE PTR [rsp+0x78],0x0
    7ffaf5305345:	c6 44 24 79 00       	mov    BYTE PTR [rsp+0x79],0x0
    7ffaf530534a:	c6 44 24 7a 00       	mov    BYTE PTR [rsp+0x7a],0x0
    7ffaf530534f:	c6 44 24 7b 00       	mov    BYTE PTR [rsp+0x7b],0x0
    7ffaf5305354:	c6 44 24 7c 00       	mov    BYTE PTR [rsp+0x7c],0x0
    7ffaf5305359:	c6 44 24 7d 00       	mov    BYTE PTR [rsp+0x7d],0x0
    7ffaf530535e:	c6 44 24 7e 00       	mov    BYTE PTR [rsp+0x7e],0x0
    7ffaf5305363:	c6 44 24 7f 00       	mov    BYTE PTR [rsp+0x7f],0x0
    7ffaf5305368:	c6 84 24 80 00 00 00 	mov    BYTE PTR [rsp+0x80],0x0
    7ffaf530536f:	00 
    7ffaf5305370:	c6 84 24 81 00 00 00 	mov    BYTE PTR [rsp+0x81],0x0
    7ffaf5305377:	00 
    7ffaf5305378:	c6 84 24 82 00 00 00 	mov    BYTE PTR [rsp+0x82],0x0
    7ffaf530537f:	00 
    7ffaf5305380:	c6 84 24 83 00 00 00 	mov    BYTE PTR [rsp+0x83],0x0
    7ffaf5305387:	00 
    7ffaf5305388:	c6 84 24 84 00 00 00 	mov    BYTE PTR [rsp+0x84],0x0
    7ffaf530538f:	00 
    7ffaf5305390:	c6 84 24 85 00 00 00 	mov    BYTE PTR [rsp+0x85],0x0
    7ffaf5305397:	00 
    7ffaf5305398:	c6 84 24 86 00 00 00 	mov    BYTE PTR [rsp+0x86],0x0
    7ffaf530539f:	00 
    7ffaf53053a0:	c6 84 24 87 00 00 00 	mov    BYTE PTR [rsp+0x87],0x0
    7ffaf53053a7:	00 
    7ffaf53053a8:	c6 84 24 88 00 00 00 	mov    BYTE PTR [rsp+0x88],0x0
    7ffaf53053af:	00 
    7ffaf53053b0:	c6 84 24 89 00 00 00 	mov    BYTE PTR [rsp+0x89],0x0
    7ffaf53053b7:	00 
    7ffaf53053b8:	c6 84 24 8a 00 00 00 	mov    BYTE PTR [rsp+0x8a],0x0
    7ffaf53053bf:	00 
    7ffaf53053c0:	c6 84 24 8b 00 00 00 	mov    BYTE PTR [rsp+0x8b],0x0
    7ffaf53053c7:	00 
    7ffaf53053c8:	c6 84 24 8c 00 00 00 	mov    BYTE PTR [rsp+0x8c],0x0
    7ffaf53053cf:	00 
    7ffaf53053d0:	c6 84 24 8d 00 00 00 	mov    BYTE PTR [rsp+0x8d],0x0
    7ffaf53053d7:	00 
    7ffaf53053d8:	c6 84 24 8e 00 00 00 	mov    BYTE PTR [rsp+0x8e],0x0
    7ffaf53053df:	00 
    7ffaf53053e0:	c6 84 24 8f 00 00 00 	mov    BYTE PTR [rsp+0x8f],0x0
    7ffaf53053e7:	00 
    7ffaf53053e8:	e9 35 fe 00 00       	jmp    0x7ffaf5315222
    7ffaf53053ed:	e8 ce cb 52 ff       	call   0x7ffaf4831fc0
    7ffaf53053f2:	83 fb 15             	cmp    ebx,0x15
    7ffaf53053f5:	0f 94 c1             	sete   cl
    7ffaf53053f8:	20 c1                	and    cl,al
    7ffaf53053fa:	e8 e1 38 4d ff       	call   0x7ffaf47d8ce0
    7ffaf53053ff:	84 c0                	test   al,al
    7ffaf5305401:	0f 84 b9 01 00 00    	je     0x7ffaf53055c0
    7ffaf5305407:	48 8b 05 12 26 25 00 	mov    rax,QWORD PTR [rip+0x252612]        # 0x7ffaf5557a20
    7ffaf530540e:	48 89 44 24 70       	mov    QWORD PTR [rsp+0x70],rax
    7ffaf5305413:	0f 28 05 f6 25 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2525f6]        # 0x7ffaf5557a10
    7ffaf530541a:	0f 29 44 24 60       	movaps XMMWORD PTR [rsp+0x60],xmm0
    7ffaf530541f:	0f 28 05 da 25 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2525da]        # 0x7ffaf5557a00
    7ffaf5305426:	0f 29 44 24 50       	movaps XMMWORD PTR [rsp+0x50],xmm0
    7ffaf530542b:	0f 28 05 be 25 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2525be]        # 0x7ffaf55579f0
    7ffaf5305432:	0f 29 44 24 40       	movaps XMMWORD PTR [rsp+0x40],xmm0
    7ffaf5305437:	0f 28 05 a2 25 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2525a2]        # 0x7ffaf55579e0
    7ffaf530543e:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf5305443:	4c 8d 44 24 30       	lea    r8,[rsp+0x30]
    7ffaf5305448:	48 89 f9             	mov    rcx,rdi
    7ffaf530544b:	48 89 f2             	mov    rdx,rsi
    7ffaf530544e:	e8 3d 06 01 00       	call   0x7ffaf5315a90
    7ffaf5305453:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf5305458:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf530545d:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf5305462:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf5305467:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf530546c:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf5305471:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf5305476:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf530547b:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5305480:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf5305485:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf530548a:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf530548f:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf5305494:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf5305499:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf530549e:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf53054a3:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf53054a8:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf53054ad:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf53054b2:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf53054b7:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf53054bc:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf53054c1:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf53054c6:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf53054cb:	c6 44 24 48 00       	mov    BYTE PTR [rsp+0x48],0x0
    7ffaf53054d0:	c6 44 24 49 00       	mov    BYTE PTR [rsp+0x49],0x0
    7ffaf53054d5:	c6 44 24 4a 00       	mov    BYTE PTR [rsp+0x4a],0x0
    7ffaf53054da:	c6 44 24 4b 00       	mov    BYTE PTR [rsp+0x4b],0x0
    7ffaf53054df:	c6 44 24 4c 00       	mov    BYTE PTR [rsp+0x4c],0x0
    7ffaf53054e4:	c6 44 24 4d 00       	mov    BYTE PTR [rsp+0x4d],0x0
    7ffaf53054e9:	c6 44 24 4e 00       	mov    BYTE PTR [rsp+0x4e],0x0
    7ffaf53054ee:	c6 44 24 4f 00       	mov    BYTE PTR [rsp+0x4f],0x0
    7ffaf53054f3:	c6 44 24 50 00       	mov    BYTE PTR [rsp+0x50],0x0
    7ffaf53054f8:	c6 44 24 51 00       	mov    BYTE PTR [rsp+0x51],0x0
    7ffaf53054fd:	c6 44 24 52 00       	mov    BYTE PTR [rsp+0x52],0x0
    7ffaf5305502:	c6 44 24 53 00       	mov    BYTE PTR [rsp+0x53],0x0
    7ffaf5305507:	c6 44 24 54 00       	mov    BYTE PTR [rsp+0x54],0x0
    7ffaf530550c:	c6 44 24 55 00       	mov    BYTE PTR [rsp+0x55],0x0
    7ffaf5305511:	c6 44 24 56 00       	mov    BYTE PTR [rsp+0x56],0x0
    7ffaf5305516:	c6 44 24 57 00       	mov    BYTE PTR [rsp+0x57],0x0
    7ffaf530551b:	c6 44 24 58 00       	mov    BYTE PTR [rsp+0x58],0x0
    7ffaf5305520:	c6 44 24 59 00       	mov    BYTE PTR [rsp+0x59],0x0
    7ffaf5305525:	c6 44 24 5a 00       	mov    BYTE PTR [rsp+0x5a],0x0
    7ffaf530552a:	c6 44 24 5b 00       	mov    BYTE PTR [rsp+0x5b],0x0
    7ffaf530552f:	c6 44 24 5c 00       	mov    BYTE PTR [rsp+0x5c],0x0
    7ffaf5305534:	c6 44 24 5d 00       	mov    BYTE PTR [rsp+0x5d],0x0
    7ffaf5305539:	c6 44 24 5e 00       	mov    BYTE PTR [rsp+0x5e],0x0
    7ffaf530553e:	c6 44 24 5f 00       	mov    BYTE PTR [rsp+0x5f],0x0
    7ffaf5305543:	c6 44 24 60 00       	mov    BYTE PTR [rsp+0x60],0x0
    7ffaf5305548:	c6 44 24 61 00       	mov    BYTE PTR [rsp+0x61],0x0
    7ffaf530554d:	c6 44 24 62 00       	mov    BYTE PTR [rsp+0x62],0x0
    7ffaf5305552:	c6 44 24 63 00       	mov    BYTE PTR [rsp+0x63],0x0
    7ffaf5305557:	c6 44 24 64 00       	mov    BYTE PTR [rsp+0x64],0x0
    7ffaf530555c:	c6 44 24 65 00       	mov    BYTE PTR [rsp+0x65],0x0
    7ffaf5305561:	c6 44 24 66 00       	mov    BYTE PTR [rsp+0x66],0x0
    7ffaf5305566:	c6 44 24 67 00       	mov    BYTE PTR [rsp+0x67],0x0
    7ffaf530556b:	c6 44 24 68 00       	mov    BYTE PTR [rsp+0x68],0x0
    7ffaf5305570:	c6 44 24 69 00       	mov    BYTE PTR [rsp+0x69],0x0
    7ffaf5305575:	c6 44 24 6a 00       	mov    BYTE PTR [rsp+0x6a],0x0
    7ffaf530557a:	c6 44 24 6b 00       	mov    BYTE PTR [rsp+0x6b],0x0
    7ffaf530557f:	c6 44 24 6c 00       	mov    BYTE PTR [rsp+0x6c],0x0
    7ffaf5305584:	c6 44 24 6d 00       	mov    BYTE PTR [rsp+0x6d],0x0
    7ffaf5305589:	c6 44 24 6e 00       	mov    BYTE PTR [rsp+0x6e],0x0
    7ffaf530558e:	c6 44 24 6f 00       	mov    BYTE PTR [rsp+0x6f],0x0
    7ffaf5305593:	c6 44 24 70 00       	mov    BYTE PTR [rsp+0x70],0x0
    7ffaf5305598:	c6 44 24 71 00       	mov    BYTE PTR [rsp+0x71],0x0
    7ffaf530559d:	c6 44 24 72 00       	mov    BYTE PTR [rsp+0x72],0x0
    7ffaf53055a2:	c6 44 24 73 00       	mov    BYTE PTR [rsp+0x73],0x0
    7ffaf53055a7:	c6 44 24 74 00       	mov    BYTE PTR [rsp+0x74],0x0
    7ffaf53055ac:	c6 44 24 75 00       	mov    BYTE PTR [rsp+0x75],0x0
    7ffaf53055b1:	c6 44 24 76 00       	mov    BYTE PTR [rsp+0x76],0x0
    7ffaf53055b6:	c6 44 24 77 00       	mov    BYTE PTR [rsp+0x77],0x0
    7ffaf53055bb:	e9 62 fc 00 00       	jmp    0x7ffaf5315222
    7ffaf53055c0:	e8 6b 3a 53 ff       	call   0x7ffaf4839030
    7ffaf53055c5:	83 fb 16             	cmp    ebx,0x16
    7ffaf53055c8:	0f 94 c1             	sete   cl
    7ffaf53055cb:	20 c1                	and    cl,al
    7ffaf53055cd:	e8 4e d2 52 ff       	call   0x7ffaf4832820
    7ffaf53055d2:	84 c0                	test   al,al
    7ffaf53055d4:	0f 84 b2 00 00 00    	je     0x7ffaf530568c
    7ffaf53055da:	48 8b 05 5f 24 25 00 	mov    rax,QWORD PTR [rip+0x25245f]        # 0x7ffaf5557a40
    7ffaf53055e1:	48 89 44 24 40       	mov    QWORD PTR [rsp+0x40],rax
    7ffaf53055e6:	0f 28 05 43 24 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252443]        # 0x7ffaf5557a30
    7ffaf53055ed:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf53055f2:	c7 44 24 20 01 00 00 	mov    DWORD PTR [rsp+0x20],0x1
    7ffaf53055f9:	00 
    7ffaf53055fa:	4c 8d 4c 24 30       	lea    r9,[rsp+0x30]
    7ffaf53055ff:	b9 04 00 00 00       	mov    ecx,0x4
    7ffaf5305604:	48 89 fa             	mov    rdx,rdi
    7ffaf5305607:	49 89 f0             	mov    r8,rsi
    7ffaf530560a:	e8 31 01 01 00       	call   0x7ffaf5315740
    7ffaf530560f:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf5305614:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf5305619:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf530561e:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf5305623:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf5305628:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf530562d:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf5305632:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf5305637:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf530563c:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf5305641:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf5305646:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf530564b:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf5305650:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf5305655:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf530565a:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf530565f:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf5305664:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf5305669:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf530566e:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf5305673:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf5305678:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf530567d:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf5305682:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf5305687:	e9 96 fb 00 00       	jmp    0x7ffaf5315222
    7ffaf530568c:	e8 6f a2 52 ff       	call   0x7ffaf482f900
    7ffaf5305691:	83 fb 17             	cmp    ebx,0x17
    7ffaf5305694:	0f 94 c1             	sete   cl
    7ffaf5305697:	20 c1                	and    cl,al
    7ffaf5305699:	e8 92 7e 64 ff       	call   0x7ffaf494d530
    7ffaf530569e:	84 c0                	test   al,al
    7ffaf53056a0:	0f 84 36 01 00 00    	je     0x7ffaf53057dc
    7ffaf53056a6:	0f 28 05 c3 23 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2523c3]        # 0x7ffaf5557a70
    7ffaf53056ad:	0f 29 44 24 50       	movaps XMMWORD PTR [rsp+0x50],xmm0
    7ffaf53056b2:	0f 28 05 a7 23 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2523a7]        # 0x7ffaf5557a60
    7ffaf53056b9:	0f 29 44 24 40       	movaps XMMWORD PTR [rsp+0x40],xmm0
    7ffaf53056be:	0f 28 05 8b 23 25 00 	movaps xmm0,XMMWORD PTR [rip+0x25238b]        # 0x7ffaf5557a50
    7ffaf53056c5:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf53056ca:	c7 44 24 20 02 00 00 	mov    DWORD PTR [rsp+0x20],0x2
    7ffaf53056d1:	00 
    7ffaf53056d2:	4c 8d 4c 24 30       	lea    r9,[rsp+0x30]
    7ffaf53056d7:	b9 08 00 00 00       	mov    ecx,0x8
    7ffaf53056dc:	48 89 fa             	mov    rdx,rdi
    7ffaf53056df:	49 89 f0             	mov    r8,rsi
    7ffaf53056e2:	e8 89 ff 00 00       	call   0x7ffaf5315670
    7ffaf53056e7:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf53056ec:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf53056f1:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf53056f6:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf53056fb:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf5305700:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf5305705:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf530570a:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf530570f:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5305714:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf5305719:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf530571e:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf5305723:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf5305728:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf530572d:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf5305732:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf5305737:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf530573c:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf5305741:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf5305746:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf530574b:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf5305750:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf5305755:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf530575a:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf530575f:	c6 44 24 48 00       	mov    BYTE PTR [rsp+0x48],0x0
    7ffaf5305764:	c6 44 24 49 00       	mov    BYTE PTR [rsp+0x49],0x0
    7ffaf5305769:	c6 44 24 4a 00       	mov    BYTE PTR [rsp+0x4a],0x0
    7ffaf530576e:	c6 44 24 4b 00       	mov    BYTE PTR [rsp+0x4b],0x0
    7ffaf5305773:	c6 44 24 4c 00       	mov    BYTE PTR [rsp+0x4c],0x0
    7ffaf5305778:	c6 44 24 4d 00       	mov    BYTE PTR [rsp+0x4d],0x0
    7ffaf530577d:	c6 44 24 4e 00       	mov    BYTE PTR [rsp+0x4e],0x0
    7ffaf5305782:	c6 44 24 4f 00       	mov    BYTE PTR [rsp+0x4f],0x0
    7ffaf5305787:	c6 44 24 50 00       	mov    BYTE PTR [rsp+0x50],0x0
    7ffaf530578c:	c6 44 24 51 00       	mov    BYTE PTR [rsp+0x51],0x0
    7ffaf5305791:	c6 44 24 52 00       	mov    BYTE PTR [rsp+0x52],0x0
    7ffaf5305796:	c6 44 24 53 00       	mov    BYTE PTR [rsp+0x53],0x0
    7ffaf530579b:	c6 44 24 54 00       	mov    BYTE PTR [rsp+0x54],0x0
    7ffaf53057a0:	c6 44 24 55 00       	mov    BYTE PTR [rsp+0x55],0x0
    7ffaf53057a5:	c6 44 24 56 00       	mov    BYTE PTR [rsp+0x56],0x0
    7ffaf53057aa:	c6 44 24 57 00       	mov    BYTE PTR [rsp+0x57],0x0
    7ffaf53057af:	c6 44 24 58 00       	mov    BYTE PTR [rsp+0x58],0x0
    7ffaf53057b4:	c6 44 24 59 00       	mov    BYTE PTR [rsp+0x59],0x0
    7ffaf53057b9:	c6 44 24 5a 00       	mov    BYTE PTR [rsp+0x5a],0x0
    7ffaf53057be:	c6 44 24 5b 00       	mov    BYTE PTR [rsp+0x5b],0x0
    7ffaf53057c3:	c6 44 24 5c 00       	mov    BYTE PTR [rsp+0x5c],0x0
    7ffaf53057c8:	c6 44 24 5d 00       	mov    BYTE PTR [rsp+0x5d],0x0
    7ffaf53057cd:	c6 44 24 5e 00       	mov    BYTE PTR [rsp+0x5e],0x0
    7ffaf53057d2:	c6 44 24 5f 00       	mov    BYTE PTR [rsp+0x5f],0x0
    7ffaf53057d7:	e9 46 fa 00 00       	jmp    0x7ffaf5315222
    7ffaf53057dc:	e8 df e8 52 ff       	call   0x7ffaf48340c0
    7ffaf53057e1:	83 fb 18             	cmp    ebx,0x18
    7ffaf53057e4:	0f 94 c1             	sete   cl
    7ffaf53057e7:	20 c1                	and    cl,al
    7ffaf53057e9:	e8 32 05 64 ff       	call   0x7ffaf4945d20
    7ffaf53057ee:	84 c0                	test   al,al
    7ffaf53057f0:	0f 84 c3 01 00 00    	je     0x7ffaf53059b9
    7ffaf53057f6:	48 8b 05 c3 22 25 00 	mov    rax,QWORD PTR [rip+0x2522c3]        # 0x7ffaf5557ac0
    7ffaf53057fd:	48 89 44 24 70       	mov    QWORD PTR [rsp+0x70],rax
    7ffaf5305802:	0f 28 05 a7 22 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2522a7]        # 0x7ffaf5557ab0
    7ffaf5305809:	0f 29 44 24 60       	movaps XMMWORD PTR [rsp+0x60],xmm0
    7ffaf530580e:	0f 28 05 8b 22 25 00 	movaps xmm0,XMMWORD PTR [rip+0x25228b]        # 0x7ffaf5557aa0
    7ffaf5305815:	0f 29 44 24 50       	movaps XMMWORD PTR [rsp+0x50],xmm0
    7ffaf530581a:	0f 28 05 6f 22 25 00 	movaps xmm0,XMMWORD PTR [rip+0x25226f]        # 0x7ffaf5557a90
    7ffaf5305821:	0f 29 44 24 40       	movaps XMMWORD PTR [rsp+0x40],xmm0
    7ffaf5305826:	0f 28 05 53 22 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252253]        # 0x7ffaf5557a80
    7ffaf530582d:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf5305832:	c7 44 24 20 03 00 00 	mov    DWORD PTR [rsp+0x20],0x3
    7ffaf5305839:	00 
    7ffaf530583a:	4c 8d 4c 24 30       	lea    r9,[rsp+0x30]
    7ffaf530583f:	31 c9                	xor    ecx,ecx
    7ffaf5305841:	48 89 fa             	mov    rdx,rdi
    7ffaf5305844:	49 89 f0             	mov    r8,rsi
    7ffaf5305847:	e8 74 ff 00 00       	call   0x7ffaf53157c0
    7ffaf530584c:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf5305851:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf5305856:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf530585b:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf5305860:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf5305865:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf530586a:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf530586f:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf5305874:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5305879:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf530587e:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf5305883:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf5305888:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf530588d:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf5305892:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf5305897:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf530589c:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf53058a1:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf53058a6:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf53058ab:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf53058b0:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf53058b5:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf53058ba:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf53058bf:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf53058c4:	c6 44 24 48 00       	mov    BYTE PTR [rsp+0x48],0x0
    7ffaf53058c9:	c6 44 24 49 00       	mov    BYTE PTR [rsp+0x49],0x0
    7ffaf53058ce:	c6 44 24 4a 00       	mov    BYTE PTR [rsp+0x4a],0x0
    7ffaf53058d3:	c6 44 24 4b 00       	mov    BYTE PTR [rsp+0x4b],0x0
    7ffaf53058d8:	c6 44 24 4c 00       	mov    BYTE PTR [rsp+0x4c],0x0
    7ffaf53058dd:	c6 44 24 4d 00       	mov    BYTE PTR [rsp+0x4d],0x0
    7ffaf53058e2:	c6 44 24 4e 00       	mov    BYTE PTR [rsp+0x4e],0x0
    7ffaf53058e7:	c6 44 24 4f 00       	mov    BYTE PTR [rsp+0x4f],0x0
    7ffaf53058ec:	c6 44 24 50 00       	mov    BYTE PTR [rsp+0x50],0x0
    7ffaf53058f1:	c6 44 24 51 00       	mov    BYTE PTR [rsp+0x51],0x0
    7ffaf53058f6:	c6 44 24 52 00       	mov    BYTE PTR [rsp+0x52],0x0
    7ffaf53058fb:	c6 44 24 53 00       	mov    BYTE PTR [rsp+0x53],0x0
    7ffaf5305900:	c6 44 24 54 00       	mov    BYTE PTR [rsp+0x54],0x0
    7ffaf5305905:	c6 44 24 55 00       	mov    BYTE PTR [rsp+0x55],0x0
    7ffaf530590a:	c6 44 24 56 00       	mov    BYTE PTR [rsp+0x56],0x0
    7ffaf530590f:	c6 44 24 57 00       	mov    BYTE PTR [rsp+0x57],0x0
    7ffaf5305914:	c6 44 24 58 00       	mov    BYTE PTR [rsp+0x58],0x0
    7ffaf5305919:	c6 44 24 59 00       	mov    BYTE PTR [rsp+0x59],0x0
    7ffaf530591e:	c6 44 24 5a 00       	mov    BYTE PTR [rsp+0x5a],0x0
    7ffaf5305923:	c6 44 24 5b 00       	mov    BYTE PTR [rsp+0x5b],0x0
    7ffaf5305928:	c6 44 24 5c 00       	mov    BYTE PTR [rsp+0x5c],0x0
    7ffaf530592d:	c6 44 24 5d 00       	mov    BYTE PTR [rsp+0x5d],0x0
    7ffaf5305932:	c6 44 24 5e 00       	mov    BYTE PTR [rsp+0x5e],0x0
    7ffaf5305937:	c6 44 24 5f 00       	mov    BYTE PTR [rsp+0x5f],0x0
    7ffaf530593c:	c6 44 24 60 00       	mov    BYTE PTR [rsp+0x60],0x0
    7ffaf5305941:	c6 44 24 61 00       	mov    BYTE PTR [rsp+0x61],0x0
    7ffaf5305946:	c6 44 24 62 00       	mov    BYTE PTR [rsp+0x62],0x0
    7ffaf530594b:	c6 44 24 63 00       	mov    BYTE PTR [rsp+0x63],0x0
    7ffaf5305950:	c6 44 24 64 00       	mov    BYTE PTR [rsp+0x64],0x0
    7ffaf5305955:	c6 44 24 65 00       	mov    BYTE PTR [rsp+0x65],0x0
    7ffaf530595a:	c6 44 24 66 00       	mov    BYTE PTR [rsp+0x66],0x0
    7ffaf530595f:	c6 44 24 67 00       	mov    BYTE PTR [rsp+0x67],0x0
    7ffaf5305964:	c6 44 24 68 00       	mov    BYTE PTR [rsp+0x68],0x0
    7ffaf5305969:	c6 44 24 69 00       	mov    BYTE PTR [rsp+0x69],0x0
    7ffaf530596e:	c6 44 24 6a 00       	mov    BYTE PTR [rsp+0x6a],0x0
    7ffaf5305973:	c6 44 24 6b 00       	mov    BYTE PTR [rsp+0x6b],0x0
    7ffaf5305978:	c6 44 24 6c 00       	mov    BYTE PTR [rsp+0x6c],0x0
    7ffaf530597d:	c6 44 24 6d 00       	mov    BYTE PTR [rsp+0x6d],0x0
    7ffaf5305982:	c6 44 24 6e 00       	mov    BYTE PTR [rsp+0x6e],0x0
    7ffaf5305987:	c6 44 24 6f 00       	mov    BYTE PTR [rsp+0x6f],0x0
    7ffaf530598c:	c6 44 24 70 00       	mov    BYTE PTR [rsp+0x70],0x0
    7ffaf5305991:	c6 44 24 71 00       	mov    BYTE PTR [rsp+0x71],0x0
    7ffaf5305996:	c6 44 24 72 00       	mov    BYTE PTR [rsp+0x72],0x0
    7ffaf530599b:	c6 44 24 73 00       	mov    BYTE PTR [rsp+0x73],0x0
    7ffaf53059a0:	c6 44 24 74 00       	mov    BYTE PTR [rsp+0x74],0x0
    7ffaf53059a5:	c6 44 24 75 00       	mov    BYTE PTR [rsp+0x75],0x0
    7ffaf53059aa:	c6 44 24 76 00       	mov    BYTE PTR [rsp+0x76],0x0
    7ffaf53059af:	c6 44 24 77 00       	mov    BYTE PTR [rsp+0x77],0x0
    7ffaf53059b4:	e9 69 f8 00 00       	jmp    0x7ffaf5315222
    7ffaf53059b9:	e8 b2 92 4e ff       	call   0x7ffaf47eec70
    7ffaf53059be:	83 fb 19             	cmp    ebx,0x19
    7ffaf53059c1:	0f 94 c1             	sete   cl
    7ffaf53059c4:	20 c1                	and    cl,al
    7ffaf53059c6:	e8 b5 d3 52 ff       	call   0x7ffaf4832d80
    7ffaf53059cb:	84 c0                	test   al,al
    7ffaf53059cd:	0f 84 bf 01 00 00    	je     0x7ffaf5305b92
    7ffaf53059d3:	48 8b 05 36 21 25 00 	mov    rax,QWORD PTR [rip+0x252136]        # 0x7ffaf5557b10
    7ffaf53059da:	48 89 44 24 70       	mov    QWORD PTR [rsp+0x70],rax
    7ffaf53059df:	0f 28 05 1a 21 25 00 	movaps xmm0,XMMWORD PTR [rip+0x25211a]        # 0x7ffaf5557b00
    7ffaf53059e6:	0f 29 44 24 60       	movaps XMMWORD PTR [rsp+0x60],xmm0
    7ffaf53059eb:	0f 28 05 fe 20 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2520fe]        # 0x7ffaf5557af0
    7ffaf53059f2:	0f 29 44 24 50       	movaps XMMWORD PTR [rsp+0x50],xmm0
    7ffaf53059f7:	0f 28 05 e2 20 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2520e2]        # 0x7ffaf5557ae0
    7ffaf53059fe:	0f 29 44 24 40       	movaps XMMWORD PTR [rsp+0x40],xmm0
    7ffaf5305a03:	0f 28 05 c6 20 25 00 	movaps xmm0,XMMWORD PTR [rip+0x2520c6]        # 0x7ffaf5557ad0
    7ffaf5305a0a:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf5305a0f:	4c 8d 44 24 30       	lea    r8,[rsp+0x30]
    7ffaf5305a14:	48 89 f9             	mov    rcx,rdi
    7ffaf5305a17:	48 89 f2             	mov    rdx,rsi
    7ffaf5305a1a:	41 b9 03 00 00 00    	mov    r9d,0x3
    7ffaf5305a20:	e8 db 00 01 00       	call   0x7ffaf5315b00
    7ffaf5305a25:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf5305a2a:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf5305a2f:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf5305a34:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf5305a39:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf5305a3e:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf5305a43:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf5305a48:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf5305a4d:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5305a52:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf5305a57:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf5305a5c:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf5305a61:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf5305a66:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf5305a6b:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf5305a70:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf5305a75:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf5305a7a:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf5305a7f:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf5305a84:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf5305a89:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf5305a8e:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf5305a93:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf5305a98:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf5305a9d:	c6 44 24 48 00       	mov    BYTE PTR [rsp+0x48],0x0
    7ffaf5305aa2:	c6 44 24 49 00       	mov    BYTE PTR [rsp+0x49],0x0
    7ffaf5305aa7:	c6 44 24 4a 00       	mov    BYTE PTR [rsp+0x4a],0x0
    7ffaf5305aac:	c6 44 24 4b 00       	mov    BYTE PTR [rsp+0x4b],0x0
    7ffaf5305ab1:	c6 44 24 4c 00       	mov    BYTE PTR [rsp+0x4c],0x0
    7ffaf5305ab6:	c6 44 24 4d 00       	mov    BYTE PTR [rsp+0x4d],0x0
    7ffaf5305abb:	c6 44 24 4e 00       	mov    BYTE PTR [rsp+0x4e],0x0
    7ffaf5305ac0:	c6 44 24 4f 00       	mov    BYTE PTR [rsp+0x4f],0x0
    7ffaf5305ac5:	c6 44 24 50 00       	mov    BYTE PTR [rsp+0x50],0x0
    7ffaf5305aca:	c6 44 24 51 00       	mov    BYTE PTR [rsp+0x51],0x0
    7ffaf5305acf:	c6 44 24 52 00       	mov    BYTE PTR [rsp+0x52],0x0
    7ffaf5305ad4:	c6 44 24 53 00       	mov    BYTE PTR [rsp+0x53],0x0
    7ffaf5305ad9:	c6 44 24 54 00       	mov    BYTE PTR [rsp+0x54],0x0
    7ffaf5305ade:	c6 44 24 55 00       	mov    BYTE PTR [rsp+0x55],0x0
    7ffaf5305ae3:	c6 44 24 56 00       	mov    BYTE PTR [rsp+0x56],0x0
    7ffaf5305ae8:	c6 44 24 57 00       	mov    BYTE PTR [rsp+0x57],0x0
    7ffaf5305aed:	c6 44 24 58 00       	mov    BYTE PTR [rsp+0x58],0x0
    7ffaf5305af2:	c6 44 24 59 00       	mov    BYTE PTR [rsp+0x59],0x0
    7ffaf5305af7:	c6 44 24 5a 00       	mov    BYTE PTR [rsp+0x5a],0x0
    7ffaf5305afc:	c6 44 24 5b 00       	mov    BYTE PTR [rsp+0x5b],0x0
    7ffaf5305b01:	c6 44 24 5c 00       	mov    BYTE PTR [rsp+0x5c],0x0
    7ffaf5305b06:	c6 44 24 5d 00       	mov    BYTE PTR [rsp+0x5d],0x0
    7ffaf5305b0b:	c6 44 24 5e 00       	mov    BYTE PTR [rsp+0x5e],0x0
    7ffaf5305b10:	c6 44 24 5f 00       	mov    BYTE PTR [rsp+0x5f],0x0
    7ffaf5305b15:	c6 44 24 60 00       	mov    BYTE PTR [rsp+0x60],0x0
    7ffaf5305b1a:	c6 44 24 61 00       	mov    BYTE PTR [rsp+0x61],0x0
    7ffaf5305b1f:	c6 44 24 62 00       	mov    BYTE PTR [rsp+0x62],0x0
    7ffaf5305b24:	c6 44 24 63 00       	mov    BYTE PTR [rsp+0x63],0x0
    7ffaf5305b29:	c6 44 24 64 00       	mov    BYTE PTR [rsp+0x64],0x0
    7ffaf5305b2e:	c6 44 24 65 00       	mov    BYTE PTR [rsp+0x65],0x0
    7ffaf5305b33:	c6 44 24 66 00       	mov    BYTE PTR [rsp+0x66],0x0
    7ffaf5305b38:	c6 44 24 67 00       	mov    BYTE PTR [rsp+0x67],0x0
    7ffaf5305b3d:	c6 44 24 68 00       	mov    BYTE PTR [rsp+0x68],0x0
    7ffaf5305b42:	c6 44 24 69 00       	mov    BYTE PTR [rsp+0x69],0x0
    7ffaf5305b47:	c6 44 24 6a 00       	mov    BYTE PTR [rsp+0x6a],0x0
    7ffaf5305b4c:	c6 44 24 6b 00       	mov    BYTE PTR [rsp+0x6b],0x0
    7ffaf5305b51:	c6 44 24 6c 00       	mov    BYTE PTR [rsp+0x6c],0x0
    7ffaf5305b56:	c6 44 24 6d 00       	mov    BYTE PTR [rsp+0x6d],0x0
    7ffaf5305b5b:	c6 44 24 6e 00       	mov    BYTE PTR [rsp+0x6e],0x0
    7ffaf5305b60:	c6 44 24 6f 00       	mov    BYTE PTR [rsp+0x6f],0x0
    7ffaf5305b65:	c6 44 24 70 00       	mov    BYTE PTR [rsp+0x70],0x0
    7ffaf5305b6a:	c6 44 24 71 00       	mov    BYTE PTR [rsp+0x71],0x0
    7ffaf5305b6f:	c6 44 24 72 00       	mov    BYTE PTR [rsp+0x72],0x0
    7ffaf5305b74:	c6 44 24 73 00       	mov    BYTE PTR [rsp+0x73],0x0
    7ffaf5305b79:	c6 44 24 74 00       	mov    BYTE PTR [rsp+0x74],0x0
    7ffaf5305b7e:	c6 44 24 75 00       	mov    BYTE PTR [rsp+0x75],0x0
    7ffaf5305b83:	c6 44 24 76 00       	mov    BYTE PTR [rsp+0x76],0x0
    7ffaf5305b88:	c6 44 24 77 00       	mov    BYTE PTR [rsp+0x77],0x0
    7ffaf5305b8d:	e9 90 f6 00 00       	jmp    0x7ffaf5315222
    7ffaf5305b92:	e8 89 fc 52 ff       	call   0x7ffaf4835820
    7ffaf5305b97:	83 fb 1a             	cmp    ebx,0x1a
    7ffaf5305b9a:	0f 94 c1             	sete   cl
    7ffaf5305b9d:	20 c1                	and    cl,al
    7ffaf5305b9f:	e8 ec ac 4b ff       	call   0x7ffaf47c0890
    7ffaf5305ba4:	84 c0                	test   al,al
    7ffaf5305ba6:	0f 84 76 02 00 00    	je     0x7ffaf5305e22
    7ffaf5305bac:	0f 28 05 bd 1f 25 00 	movaps xmm0,XMMWORD PTR [rip+0x251fbd]        # 0x7ffaf5557b70
    7ffaf5305bb3:	0f 29 84 24 80 00 00 	movaps XMMWORD PTR [rsp+0x80],xmm0
    7ffaf5305bba:	00 
    7ffaf5305bbb:	0f 28 05 9e 1f 25 00 	movaps xmm0,XMMWORD PTR [rip+0x251f9e]        # 0x7ffaf5557b60
    7ffaf5305bc2:	0f 29 44 24 70       	movaps XMMWORD PTR [rsp+0x70],xmm0
    7ffaf5305bc7:	0f 28 05 82 1f 25 00 	movaps xmm0,XMMWORD PTR [rip+0x251f82]        # 0x7ffaf5557b50
    7ffaf5305bce:	0f 29 44 24 60       	movaps XMMWORD PTR [rsp+0x60],xmm0
    7ffaf5305bd3:	0f 28 05 66 1f 25 00 	movaps xmm0,XMMWORD PTR [rip+0x251f66]        # 0x7ffaf5557b40
    7ffaf5305bda:	0f 29 44 24 50       	movaps XMMWORD PTR [rsp+0x50],xmm0
    7ffaf5305bdf:	0f 28 05 4a 1f 25 00 	movaps xmm0,XMMWORD PTR [rip+0x251f4a]        # 0x7ffaf5557b30
    7ffaf5305be6:	0f 29 44 24 40       	movaps XMMWORD PTR [rsp+0x40],xmm0
    7ffaf5305beb:	0f 28 05 2e 1f 25 00 	movaps xmm0,XMMWORD PTR [rip+0x251f2e]        # 0x7ffaf5557b20
    7ffaf5305bf2:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf5305bf7:	4c 8d 44 24 30       	lea    r8,[rsp+0x30]
    7ffaf5305bfc:	48 89 f9             	mov    rcx,rdi
    7ffaf5305bff:	48 89 f2             	mov    rdx,rsi
    7ffaf5305c02:	41 b9 04 00 00 00    	mov    r9d,0x4
    7ffaf5305c08:	e8 73 ff 00 00       	call   0x7ffaf5315b80
    7ffaf5305c0d:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf5305c12:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf5305c17:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf5305c1c:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf5305c21:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf5305c26:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf5305c2b:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf5305c30:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf5305c35:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5305c3a:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf5305c3f:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf5305c44:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf5305c49:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf5305c4e:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf5305c53:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf5305c58:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf5305c5d:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf5305c62:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf5305c67:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf5305c6c:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf5305c71:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf5305c76:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf5305c7b:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf5305c80:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf5305c85:	c6 44 24 48 00       	mov    BYTE PTR [rsp+0x48],0x0
    7ffaf5305c8a:	c6 44 24 49 00       	mov    BYTE PTR [rsp+0x49],0x0
    7ffaf5305c8f:	c6 44 24 4a 00       	mov    BYTE PTR [rsp+0x4a],0x0
    7ffaf5305c94:	c6 44 24 4b 00       	mov    BYTE PTR [rsp+0x4b],0x0
    7ffaf5305c99:	c6 44 24 4c 00       	mov    BYTE PTR [rsp+0x4c],0x0
    7ffaf5305c9e:	c6 44 24 4d 00       	mov    BYTE PTR [rsp+0x4d],0x0
    7ffaf5305ca3:	c6 44 24 4e 00       	mov    BYTE PTR [rsp+0x4e],0x0
    7ffaf5305ca8:	c6 44 24 4f 00       	mov    BYTE PTR [rsp+0x4f],0x0
    7ffaf5305cad:	c6 44 24 50 00       	mov    BYTE PTR [rsp+0x50],0x0
    7ffaf5305cb2:	c6 44 24 51 00       	mov    BYTE PTR [rsp+0x51],0x0
    7ffaf5305cb7:	c6 44 24 52 00       	mov    BYTE PTR [rsp+0x52],0x0
    7ffaf5305cbc:	c6 44 24 53 00       	mov    BYTE PTR [rsp+0x53],0x0
    7ffaf5305cc1:	c6 44 24 54 00       	mov    BYTE PTR [rsp+0x54],0x0
    7ffaf5305cc6:	c6 44 24 55 00       	mov    BYTE PTR [rsp+0x55],0x0
    7ffaf5305ccb:	c6 44 24 56 00       	mov    BYTE PTR [rsp+0x56],0x0
    7ffaf5305cd0:	c6 44 24 57 00       	mov    BYTE PTR [rsp+0x57],0x0
    7ffaf5305cd5:	c6 44 24 58 00       	mov    BYTE PTR [rsp+0x58],0x0
    7ffaf5305cda:	c6 44 24 59 00       	mov    BYTE PTR [rsp+0x59],0x0
    7ffaf5305cdf:	c6 44 24 5a 00       	mov    BYTE PTR [rsp+0x5a],0x0
    7ffaf5305ce4:	c6 44 24 5b 00       	mov    BYTE PTR [rsp+0x5b],0x0
    7ffaf5305ce9:	c6 44 24 5c 00       	mov    BYTE PTR [rsp+0x5c],0x0
    7ffaf5305cee:	c6 44 24 5d 00       	mov    BYTE PTR [rsp+0x5d],0x0
    7ffaf5305cf3:	c6 44 24 5e 00       	mov    BYTE PTR [rsp+0x5e],0x0
    7ffaf5305cf8:	c6 44 24 5f 00       	mov    BYTE PTR [rsp+0x5f],0x0
    7ffaf5305cfd:	c6 44 24 60 00       	mov    BYTE PTR [rsp+0x60],0x0
    7ffaf5305d02:	c6 44 24 61 00       	mov    BYTE PTR [rsp+0x61],0x0
    7ffaf5305d07:	c6 44 24 62 00       	mov    BYTE PTR [rsp+0x62],0x0
    7ffaf5305d0c:	c6 44 24 63 00       	mov    BYTE PTR [rsp+0x63],0x0
    7ffaf5305d11:	c6 44 24 64 00       	mov    BYTE PTR [rsp+0x64],0x0
    7ffaf5305d16:	c6 44 24 65 00       	mov    BYTE PTR [rsp+0x65],0x0
    7ffaf5305d1b:	c6 44 24 66 00       	mov    BYTE PTR [rsp+0x66],0x0
    7ffaf5305d20:	c6 44 24 67 00       	mov    BYTE PTR [rsp+0x67],0x0
    7ffaf5305d25:	c6 44 24 68 00       	mov    BYTE PTR [rsp+0x68],0x0
    7ffaf5305d2a:	c6 44 24 69 00       	mov    BYTE PTR [rsp+0x69],0x0
    7ffaf5305d2f:	c6 44 24 6a 00       	mov    BYTE PTR [rsp+0x6a],0x0
    7ffaf5305d34:	c6 44 24 6b 00       	mov    BYTE PTR [rsp+0x6b],0x0
    7ffaf5305d39:	c6 44 24 6c 00       	mov    BYTE PTR [rsp+0x6c],0x0
    7ffaf5305d3e:	c6 44 24 6d 00       	mov    BYTE PTR [rsp+0x6d],0x0
    7ffaf5305d43:	c6 44 24 6e 00       	mov    BYTE PTR [rsp+0x6e],0x0
    7ffaf5305d48:	c6 44 24 6f 00       	mov    BYTE PTR [rsp+0x6f],0x0
    7ffaf5305d4d:	c6 44 24 70 00       	mov    BYTE PTR [rsp+0x70],0x0
    7ffaf5305d52:	c6 44 24 71 00       	mov    BYTE PTR [rsp+0x71],0x0
    7ffaf5305d57:	c6 44 24 72 00       	mov    BYTE PTR [rsp+0x72],0x0
    7ffaf5305d5c:	c6 44 24 73 00       	mov    BYTE PTR [rsp+0x73],0x0
    7ffaf5305d61:	c6 44 24 74 00       	mov    BYTE PTR [rsp+0x74],0x0
    7ffaf5305d66:	c6 44 24 75 00       	mov    BYTE PTR [rsp+0x75],0x0
    7ffaf5305d6b:	c6 44 24 76 00       	mov    BYTE PTR [rsp+0x76],0x0
    7ffaf5305d70:	c6 44 24 77 00       	mov    BYTE PTR [rsp+0x77],0x0
    7ffaf5305d75:	c6 44 24 78 00       	mov    BYTE PTR [rsp+0x78],0x0
    7ffaf5305d7a:	c6 44 24 79 00       	mov    BYTE PTR [rsp+0x79],0x0
    7ffaf5305d7f:	c6 44 24 7a 00       	mov    BYTE PTR [rsp+0x7a],0x0
    7ffaf5305d84:	c6 44 24 7b 00       	mov    BYTE PTR [rsp+0x7b],0x0
    7ffaf5305d89:	c6 44 24 7c 00       	mov    BYTE PTR [rsp+0x7c],0x0
    7ffaf5305d8e:	c6 44 24 7d 00       	mov    BYTE PTR [rsp+0x7d],0x0
    7ffaf5305d93:	c6 44 24 7e 00       	mov    BYTE PTR [rsp+0x7e],0x0
    7ffaf5305d98:	c6 44 24 7f 00       	mov    BYTE PTR [rsp+0x7f],0x0
    7ffaf5305d9d:	c6 84 24 80 00 00 00 	mov    BYTE PTR [rsp+0x80],0x0
    7ffaf5305da4:	00 
    7ffaf5305da5:	c6 84 24 81 00 00 00 	mov    BYTE PTR [rsp+0x81],0x0
    7ffaf5305dac:	00 
    7ffaf5305dad:	c6 84 24 82 00 00 00 	mov    BYTE PTR [rsp+0x82],0x0
    7ffaf5305db4:	00 
    7ffaf5305db5:	c6 84 24 83 00 00 00 	mov    BYTE PTR [rsp+0x83],0x0
    7ffaf5305dbc:	00 
    7ffaf5305dbd:	c6 84 24 84 00 00 00 	mov    BYTE PTR [rsp+0x84],0x0
    7ffaf5305dc4:	00 
    7ffaf5305dc5:	c6 84 24 85 00 00 00 	mov    BYTE PTR [rsp+0x85],0x0
    7ffaf5305dcc:	00 
    7ffaf5305dcd:	c6 84 24 86 00 00 00 	mov    BYTE PTR [rsp+0x86],0x0
    7ffaf5305dd4:	00 
    7ffaf5305dd5:	c6 84 24 87 00 00 00 	mov    BYTE PTR [rsp+0x87],0x0
    7ffaf5305ddc:	00 
    7ffaf5305ddd:	c6 84 24 88 00 00 00 	mov    BYTE PTR [rsp+0x88],0x0
    7ffaf5305de4:	00 
    7ffaf5305de5:	c6 84 24 89 00 00 00 	mov    BYTE PTR [rsp+0x89],0x0
    7ffaf5305dec:	00 
    7ffaf5305ded:	c6 84 24 8a 00 00 00 	mov    BYTE PTR [rsp+0x8a],0x0
    7ffaf5305df4:	00 
    7ffaf5305df5:	c6 84 24 8b 00 00 00 	mov    BYTE PTR [rsp+0x8b],0x0
    7ffaf5305dfc:	00 
    7ffaf5305dfd:	c6 84 24 8c 00 00 00 	mov    BYTE PTR [rsp+0x8c],0x0
    7ffaf5305e04:	00 
    7ffaf5305e05:	c6 84 24 8d 00 00 00 	mov    BYTE PTR [rsp+0x8d],0x0
    7ffaf5305e0c:	00 
    7ffaf5305e0d:	c6 84 24 8e 00 00 00 	mov    BYTE PTR [rsp+0x8e],0x0
    7ffaf5305e14:	00 
    7ffaf5305e15:	c6 84 24 8f 00 00 00 	mov    BYTE PTR [rsp+0x8f],0x0
    7ffaf5305e1c:	00 
    7ffaf5305e1d:	e9 00 f4 00 00       	jmp    0x7ffaf5315222
    7ffaf5305e22:	e8 f9 f9 52 ff       	call   0x7ffaf4835820
    7ffaf5305e27:	83 fb 1b             	cmp    ebx,0x1b
    7ffaf5305e2a:	0f 94 c1             	sete   cl
    7ffaf5305e2d:	20 c1                	and    cl,al
    7ffaf5305e2f:	e8 1c 21 53 ff       	call   0x7ffaf4837f50
    7ffaf5305e34:	84 c0                	test   al,al
    7ffaf5305e36:	74 73                	je     0x7ffaf5305eab
    7ffaf5305e38:	48 8d 15 41 1d 25 00 	lea    rdx,[rip+0x251d41]        # 0x7ffaf5557b80
    7ffaf5305e3f:	48 8d 5c 24 30       	lea    rbx,[rsp+0x30]
    7ffaf5305e44:	41 b8 98 04 00 00    	mov    r8d,0x498
    7ffaf5305e4a:	48 89 d9             	mov    rcx,rbx
    7ffaf5305e4d:	e8 5e c0 48 ff       	call   0x7ffaf4791eb0
    7ffaf5305e52:	c7 44 24 20 31 00 00 	mov    DWORD PTR [rsp+0x20],0x31
    7ffaf5305e59:	00 
    7ffaf5305e5a:	b9 08 00 00 00       	mov    ecx,0x8
    7ffaf5305e5f:	48 89 fa             	mov    rdx,rdi
    7ffaf5305e62:	49 89 f0             	mov    r8,rsi
    7ffaf5305e65:	49 89 d9             	mov    r9,rbx
    7ffaf5305e68:	e8 13 f7 00 00       	call   0x7ffaf5315580
    7ffaf5305e6d:	b8 07 00 00 00       	mov    eax,0x7
    7ffaf5305e72:	c6 44 04 29 00       	mov    BYTE PTR [rsp+rax*1+0x29],0x0
    7ffaf5305e77:	c6 44 04 2a 00       	mov    BYTE PTR [rsp+rax*1+0x2a],0x0
    7ffaf5305e7c:	c6 44 04 2b 00       	mov    BYTE PTR [rsp+rax*1+0x2b],0x0
    7ffaf5305e81:	c6 44 04 2c 00       	mov    BYTE PTR [rsp+rax*1+0x2c],0x0
    7ffaf5305e86:	c6 44 04 2d 00       	mov    BYTE PTR [rsp+rax*1+0x2d],0x0
    7ffaf5305e8b:	c6 44 04 2e 00       	mov    BYTE PTR [rsp+rax*1+0x2e],0x0
    7ffaf5305e90:	c6 44 04 2f 00       	mov    BYTE PTR [rsp+rax*1+0x2f],0x0
    7ffaf5305e95:	c6 44 04 30 00       	mov    BYTE PTR [rsp+rax*1+0x30],0x0
    7ffaf5305e9a:	48 83 c0 08          	add    rax,0x8
    7ffaf5305e9e:	48 3d 9f 04 00 00    	cmp    rax,0x49f
    7ffaf5305ea4:	75 cc                	jne    0x7ffaf5305e72
    7ffaf5305ea6:	e9 77 f3 00 00       	jmp    0x7ffaf5315222
    7ffaf5305eab:	e8 10 7b 63 ff       	call   0x7ffaf493d9c0
    7ffaf5305eb0:	83 fb 1c             	cmp    ebx,0x1c
    7ffaf5305eb3:	0f 94 c1             	sete   cl
    7ffaf5305eb6:	20 c1                	and    cl,al
    7ffaf5305eb8:	e8 83 8c 4e ff       	call   0x7ffaf47eeb40
    7ffaf5305ebd:	84 c0                	test   al,al
    7ffaf5305ebf:	0f 84 bf 01 00 00    	je     0x7ffaf5306084
    7ffaf5305ec5:	48 8b 05 94 21 25 00 	mov    rax,QWORD PTR [rip+0x252194]        # 0x7ffaf5558060
    7ffaf5305ecc:	48 89 44 24 70       	mov    QWORD PTR [rsp+0x70],rax
    7ffaf5305ed1:	0f 28 05 78 21 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252178]        # 0x7ffaf5558050
    7ffaf5305ed8:	0f 29 44 24 60       	movaps XMMWORD PTR [rsp+0x60],xmm0
    7ffaf5305edd:	0f 28 05 5c 21 25 00 	movaps xmm0,XMMWORD PTR [rip+0x25215c]        # 0x7ffaf5558040
    7ffaf5305ee4:	0f 29 44 24 50       	movaps XMMWORD PTR [rsp+0x50],xmm0
    7ffaf5305ee9:	0f 28 05 40 21 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252140]        # 0x7ffaf5558030
    7ffaf5305ef0:	0f 29 44 24 40       	movaps XMMWORD PTR [rsp+0x40],xmm0
    7ffaf5305ef5:	0f 28 05 24 21 25 00 	movaps xmm0,XMMWORD PTR [rip+0x252124]        # 0x7ffaf5558020
    7ffaf5305efc:	0f 29 44 24 30       	movaps XMMWORD PTR [rsp+0x30],xmm0
    7ffaf5305f01:	4c 8d 44 24 30       	lea    r8,[rsp+0x30]
    7ffaf5305f06:	48 89 f9             	mov    rcx,rdi
    7ffaf5305f09:	48 89 f2             	mov    rdx,rsi
    7ffaf5305f0c:	41 b9 03 00 00 00    	mov    r9d,0x3
    7ffaf5305f12:	e8 d9 fc 00 00       	call   0x7ffaf5315bf0
    7ffaf5305f17:	c6 44 24 30 00       	mov    BYTE PTR [rsp+0x30],0x0
    7ffaf5305f1c:	c6 44 24 31 00       	mov    BYTE PTR [rsp+0x31],0x0
    7ffaf5305f21:	c6 44 24 32 00       	mov    BYTE PTR [rsp+0x32],0x0
    7ffaf5305f26:	c6 44 24 33 00       	mov    BYTE PTR [rsp+0x33],0x0
    7ffaf5305f2b:	c6 44 24 34 00       	mov    BYTE PTR [rsp+0x34],0x0
    7ffaf5305f30:	c6 44 24 35 00       	mov    BYTE PTR [rsp+0x35],0x0
    7ffaf5305f35:	c6 44 24 36 00       	mov    BYTE PTR [rsp+0x36],0x0
    7ffaf5305f3a:	c6 44 24 37 00       	mov    BYTE PTR [rsp+0x37],0x0
    7ffaf5305f3f:	c6 44 24 38 00       	mov    BYTE PTR [rsp+0x38],0x0
    7ffaf5305f44:	c6 44 24 39 00       	mov    BYTE PTR [rsp+0x39],0x0
    7ffaf5305f49:	c6 44 24 3a 00       	mov    BYTE PTR [rsp+0x3a],0x0
    7ffaf5305f4e:	c6 44 24 3b 00       	mov    BYTE PTR [rsp+0x3b],0x0
    7ffaf5305f53:	c6 44 24 3c 00       	mov    BYTE PTR [rsp+0x3c],0x0
    7ffaf5305f58:	c6 44 24 3d 00       	mov    BYTE PTR [rsp+0x3d],0x0
    7ffaf5305f5d:	c6 44 24 3e 00       	mov    BYTE PTR [rsp+0x3e],0x0
    7ffaf5305f62:	c6 44 24 3f 00       	mov    BYTE PTR [rsp+0x3f],0x0
    7ffaf5305f67:	c6 44 24 40 00       	mov    BYTE PTR [rsp+0x40],0x0
    7ffaf5305f6c:	c6 44 24 41 00       	mov    BYTE PTR [rsp+0x41],0x0
    7ffaf5305f71:	c6 44 24 42 00       	mov    BYTE PTR [rsp+0x42],0x0
    7ffaf5305f76:	c6 44 24 43 00       	mov    BYTE PTR [rsp+0x43],0x0
    7ffaf5305f7b:	c6 44 24 44 00       	mov    BYTE PTR [rsp+0x44],0x0
    7ffaf5305f80:	c6 44 24 45 00       	mov    BYTE PTR [rsp+0x45],0x0
    7ffaf5305f85:	c6 44 24 46 00       	mov    BYTE PTR [rsp+0x46],0x0
    7ffaf5305f8a:	c6 44 24 47 00       	mov    BYTE PTR [rsp+0x47],0x0
    7ffaf5305f8f:	c6 44 24 48 00       	mov    BYTE PTR [rsp+0x48],0x0
    7ffaf5305f94:	c6 44 24 49 00       	mov    BYTE PTR [rsp+0x49],0x0
    7ffaf5305f99:	c6 44 24 4a 00       	mov    BYTE PTR [rsp+0x4a],0x0
    7ffaf5305f9e:	c6 44 24 4b 00       	mov    BYTE PTR [rsp+0x4b],0x0
    7ffaf5305fa3:	c6 44 24 4c 00       	mov    BYTE PTR [rsp+0x4c],0x0
    7ffaf5305fa8:	c6 44 24 4d 00       	mov    BYTE PTR [rsp+0x4d],0x0
    7ffaf5305fad:	c6 44 24 4e 00       	mov    BYTE PTR [rsp+0x4e],0x0
    7ffaf5305fb2:	c6 44 24 4f 00       	mov    BYTE PTR [rsp+0x4f],0x0
    7ffaf5305fb7:	c6 44 24 50 00       	mov    BYTE PTR [rsp+0x50],0x0
    7ffaf5305fbc:	c6 44 24 51 00       	mov    BYTE PTR [rsp+0x51],0x0
    7ffaf5305fc1:	c6 44 24 52 00       	mov    BYTE PTR [rsp+0x52],0x0
    7ffaf5305fc6:	c6 44 24 53 00       	mov    BYTE PTR [rsp+0x53],0x0
    7ffaf5305fcb:	c6 44 24 54 00       	mov    BYTE PTR [rsp+0x54],0x0
    7ffaf5305fd0:	c6 44 24 55 00       	mov    BYTE PTR [rsp+0x55],0x0
    7ffaf5305fd5:	c6 44 24 56 00       	mov    BYTE PTR [rsp+0x56],0x0
    7ffaf5305fda:	c6 44 24 57 00       	mov    BYTE PTR [rsp+0x57],0x0
    7ffaf5305fdf:	c6 44 24 58 00       	mov    BYTE PTR [rsp+0x58],0x0
    7ffaf5305fe4:	c6 44 24 59 00       	mov    BYTE PTR [rsp+0x59],0x0
    7ffaf5305fe9:	c6 44 24 5a 00       	mov    BYTE PTR [rsp+0x5a],0x0
    7ffaf5305fee:	c6 44 24 5b 00       	mov    BYTE PTR [rsp+0x5b],0x0
    7ffaf5305ff3:	c6 44 24 5c 00       	mov    BYTE PTR [rsp+0x5c],0x0
    7ffaf5305ff8:	c6 44 24 5d 00       	mov    BYTE PTR [rsp+0x5d],0x0
    7ffaf5305ffd:	c6                   	.byte 0xc6
    7ffaf5305ffe:	44                   	rex.R
    7ffaf5305fff:	24                   	.byte 0x24

; .text TLS callback

e.dll:     file format pei-x86-64


Disassembly of section .text:

00007ffaf47913a0 <.text+0x3a0>:
    7ffaf47913a0:	55                   	push   rbp
    7ffaf47913a1:	56                   	push   rsi
    7ffaf47913a2:	57                   	push   rdi
    7ffaf47913a3:	48 83 ec 20          	sub    rsp,0x20
    7ffaf47913a7:	48 8d 6c 24 20       	lea    rbp,[rsp+0x20]
    7ffaf47913ac:	48 8b 05 c5 3c bc 00 	mov    rax,QWORD PTR [rip+0xbc3cc5]        # 0x7ffaf5355078
    7ffaf47913b3:	83 38 02             	cmp    DWORD PTR [rax],0x2
    7ffaf47913b6:	74 06                	je     0x7ffaf47913be
    7ffaf47913b8:	c7 00 02 00 00 00    	mov    DWORD PTR [rax],0x2
    7ffaf47913be:	83 fa 01             	cmp    edx,0x1
    7ffaf47913c1:	74 42                	je     0x7ffaf4791405
    7ffaf47913c3:	83 fa 02             	cmp    edx,0x2
    7ffaf47913c6:	75 13                	jne    0x7ffaf47913db
    7ffaf47913c8:	48 8d 35 69 f9 dc 00 	lea    rsi,[rip+0xdcf969]        # 0x7ffaf5560d38
    7ffaf47913cf:	48 8d 3d 62 f9 dc 00 	lea    rdi,[rip+0xdcf962]        # 0x7ffaf5560d38
    7ffaf47913d6:	48 39 f7             	cmp    rdi,rsi
    7ffaf47913d9:	75 1e                	jne    0x7ffaf47913f9
    7ffaf47913db:	48 83 c4 20          	add    rsp,0x20
    7ffaf47913df:	5f                   	pop    rdi
    7ffaf47913e0:	5e                   	pop    rsi
    7ffaf47913e1:	5d                   	pop    rbp
    7ffaf47913e2:	c3                   	ret
    7ffaf47913e3:	66 2e 0f 1f 84 00 00 	cs nop WORD PTR [rax+rax*1+0x0]
    7ffaf47913ea:	00 00 00 
    7ffaf47913ed:	0f 1f 00             	nop    DWORD PTR [rax]
    7ffaf47913f0:	48 83 c7 08          	add    rdi,0x8
    7ffaf47913f4:	48 39 fe             	cmp    rsi,rdi
    7ffaf47913f7:	74 e2                	je     0x7ffaf47913db
    7ffaf47913f9:	48 8b 07             	mov    rax,QWORD PTR [rdi]
    7ffaf47913fc:	48 85 c0             	test   rax,rax
    7ffaf47913ff:	74 ef                	je     0x7ffaf47913f0
    7ffaf4791401:	ff d0                	call   rax
    7ffaf4791403:	eb eb                	jmp    0x7ffaf47913f0
    7ffaf4791405:	ba 01 00 00 00       	mov    edx,0x1
    7ffaf479140a:	48 83 c4 20          	add    rsp,0x20
    7ffaf479140e:	5f                   	pop    rdi
    7ffaf479140f:	5e                   	pop    rsi
    7ffaf4791410:	5d                   	pop    rbp
    7ffaf4791411:	e9 2a 0e 00 00       	jmp    0x7ffaf4792240
    7ffaf4791416:	66 2e 0f 1f 84 00 00 	cs nop WORD PTR [rax+rax*1+0x0]
    7ffaf479141d:	00 00 00 
    7ffaf4791420:	55                   	push   rbp
    7ffaf4791421:	48 89 e5             	mov    rbp,rsp
    7ffaf4791424:	31 c0                	xor    eax,eax
    7ffaf4791426:	5d                   	pop    rbp
    7ffaf4791427:	c3                   	ret
    7ffaf4791428:	0f 1f 84 00 00 00 00 	nop    DWORD PTR [rax+rax*1+0x0]
    7ffaf479142f:	00 
    7ffaf4791430:	55                   	push   rbp
    7ffaf4791431:	48 89 e5             	mov    rbp,rsp
    7ffaf4791434:	83 fa 03             	cmp    edx,0x3
    7ffaf4791437:	74 04                	je     0x7ffaf479143d
    7ffaf4791439:	85 d2                	test   edx,edx
    7ffaf479143b:	75 06                	jne    0x7ffaf4791443
    7ffaf479143d:	5d                   	pop    rbp
    7ffaf479143e:	e9 fd 0d 00 00       	jmp    0x7ffaf4792240
    7ffaf4791443:	90                   	nop
    7ffaf4791444:	5d                   	pop    rbp
    7ffaf4791445:	c3                   	ret
    7ffaf4791446:	cc                   	int3
    7ffaf4791447:	cc                   	int3
    7ffaf4791448:	cc                   	int3
    7ffaf4791449:	cc                   	int3
    7ffaf479144a:	cc                   	int3
    7ffaf479144b:	cc                   	int3
    7ffaf479144c:	cc                   	int3
    7ffaf479144d:	cc                   	int3
    7ffaf479144e:	cc                   	int3
    7ffaf479144f:	cc                   	int3
    7ffaf4791450:	55                   	push   rbp
    7ffaf4791451:	48 83 ec 20          	sub    rsp,0x20
    7ffaf4791455:	48 8d 6c 24 20       	lea    rbp,[rsp+0x20]
    7ffaf479145a:	48 8b 05 a7 3b de 00 	mov    rax,QWORD PTR [rip+0xde3ba7]        # 0x7ffaf5575008
    7ffaf4791461:	48 8b 00             	mov    rax,QWORD PTR [rax]
    7ffaf4791464:	48 85 c0             	test   rax,rax
    7ffaf4791467:	74 24                	je     0x7ffaf479148d
    7ffaf4791469:	0f 1f 80 00 00 00 00 	nop    DWORD PTR [rax+0x0]
    7ffaf4791470:	ff d0                	call   rax
    7ffaf4791472:	48 8b 05 8f 3b de 00 	mov    rax,QWORD PTR [rip+0xde3b8f]        # 0x7ffaf5575008
    7ffaf4791479:	48 8d 48 08          	lea    rcx,[rax+0x8]
    7ffaf479147d:	48                   	rex.W
    7ffaf479147e:	89                   	.byte 0x89
    7ffaf479147f:	0d                   	.byte 0xd
