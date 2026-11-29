
build_eh-lb525_hcpu\bootloader\bootloader.elf:     file format elf32-littlearm


Disassembly of section .text:

20020208 <deregister_tm_clones>:
20020208:	4803      	ldr	r0, [pc, #12]	@ (20020218 <deregister_tm_clones+0x10>)
2002020a:	4b04      	ldr	r3, [pc, #16]	@ (2002021c <deregister_tm_clones+0x14>)
2002020c:	4283      	cmp	r3, r0
2002020e:	d002      	beq.n	20020216 <deregister_tm_clones+0xe>
20020210:	4b03      	ldr	r3, [pc, #12]	@ (20020220 <deregister_tm_clones+0x18>)
20020212:	b103      	cbz	r3, 20020216 <deregister_tm_clones+0xe>
20020214:	4718      	bx	r3
20020216:	4770      	bx	lr
20020218:	20004a00 	.word	0x20004a00
2002021c:	20004a00 	.word	0x20004a00
20020220:	00000000 	.word	0x00000000

20020224 <register_tm_clones>:
20020224:	4b06      	ldr	r3, [pc, #24]	@ (20020240 <register_tm_clones+0x1c>)
20020226:	4907      	ldr	r1, [pc, #28]	@ (20020244 <register_tm_clones+0x20>)
20020228:	1ac9      	subs	r1, r1, r3
2002022a:	1089      	asrs	r1, r1, #2
2002022c:	bf48      	it	mi
2002022e:	3101      	addmi	r1, #1
20020230:	1049      	asrs	r1, r1, #1
20020232:	d003      	beq.n	2002023c <register_tm_clones+0x18>
20020234:	4b04      	ldr	r3, [pc, #16]	@ (20020248 <register_tm_clones+0x24>)
20020236:	b10b      	cbz	r3, 2002023c <register_tm_clones+0x18>
20020238:	4801      	ldr	r0, [pc, #4]	@ (20020240 <register_tm_clones+0x1c>)
2002023a:	4718      	bx	r3
2002023c:	4770      	bx	lr
2002023e:	bf00      	nop
20020240:	20004a00 	.word	0x20004a00
20020244:	20004a00 	.word	0x20004a00
20020248:	00000000 	.word	0x00000000

2002024c <__do_global_dtors_aux>:
2002024c:	b510      	push	{r4, lr}
2002024e:	4c06      	ldr	r4, [pc, #24]	@ (20020268 <__do_global_dtors_aux+0x1c>)
20020250:	7823      	ldrb	r3, [r4, #0]
20020252:	b943      	cbnz	r3, 20020266 <__do_global_dtors_aux+0x1a>
20020254:	f7ff ffd8 	bl	20020208 <deregister_tm_clones>
20020258:	4b04      	ldr	r3, [pc, #16]	@ (2002026c <__do_global_dtors_aux+0x20>)
2002025a:	b113      	cbz	r3, 20020262 <__do_global_dtors_aux+0x16>
2002025c:	4804      	ldr	r0, [pc, #16]	@ (20020270 <__do_global_dtors_aux+0x24>)
2002025e:	f3af 8000 	nop.w
20020262:	2301      	movs	r3, #1
20020264:	7023      	strb	r3, [r4, #0]
20020266:	bd10      	pop	{r4, pc}
20020268:	20004a00 	.word	0x20004a00
2002026c:	00000000 	.word	0x00000000
20020270:	2002c53c 	.word	0x2002c53c

20020274 <frame_dummy>:
20020274:	b508      	push	{r3, lr}
20020276:	4b05      	ldr	r3, [pc, #20]	@ (2002028c <frame_dummy+0x18>)
20020278:	b11b      	cbz	r3, 20020282 <frame_dummy+0xe>
2002027a:	4905      	ldr	r1, [pc, #20]	@ (20020290 <frame_dummy+0x1c>)
2002027c:	4805      	ldr	r0, [pc, #20]	@ (20020294 <frame_dummy+0x20>)
2002027e:	f3af 8000 	nop.w
20020282:	e8bd 4008 	ldmia.w	sp!, {r3, lr}
20020286:	f7ff bfcd 	b.w	20020224 <register_tm_clones>
2002028a:	bf00      	nop
2002028c:	00000000 	.word	0x00000000
20020290:	20004a04 	.word	0x20004a04
20020294:	2002c53c 	.word	0x2002c53c

20020298 <boot_uart_tx>:
20020298:	2300      	movs	r3, #0
2002029a:	b510      	push	{r4, lr}
2002029c:	4293      	cmp	r3, r2
2002029e:	db00      	blt.n	200202a2 <boot_uart_tx+0xa>
200202a0:	bd10      	pop	{r4, pc}
200202a2:	69c4      	ldr	r4, [r0, #28]
200202a4:	0624      	lsls	r4, r4, #24
200202a6:	d5fc      	bpl.n	200202a2 <boot_uart_tx+0xa>
200202a8:	5ccc      	ldrb	r4, [r1, r3]
200202aa:	3301      	adds	r3, #1
200202ac:	6284      	str	r4, [r0, #40]	@ 0x28
200202ae:	e7f5      	b.n	2002029c <boot_uart_tx+0x4>

200202b0 <boot_error>:
200202b0:	b507      	push	{r0, r1, r2, lr}
200202b2:	2201      	movs	r2, #1
200202b4:	f88d 0007 	strb.w	r0, [sp, #7]
200202b8:	f10d 0107 	add.w	r1, sp, #7
200202bc:	480e      	ldr	r0, [pc, #56]	@ (200202f8 <boot_error+0x48>)
200202be:	f7ff ffeb 	bl	20020298 <boot_uart_tx>
200202c2:	4b0e      	ldr	r3, [pc, #56]	@ (200202fc <boot_error+0x4c>)
200202c4:	f8d3 2088 	ldr.w	r2, [r3, #136]	@ 0x88
200202c8:	f002 0203 	and.w	r2, r2, #3
200202cc:	2a03      	cmp	r2, #3
200202ce:	f102 0101 	add.w	r1, r2, #1
200202d2:	d00f      	beq.n	200202f4 <boot_error+0x44>
200202d4:	f8d3 2088 	ldr.w	r2, [r3, #136]	@ 0x88
200202d8:	f022 0203 	bic.w	r2, r2, #3
200202dc:	f8c3 2088 	str.w	r2, [r3, #136]	@ 0x88
200202e0:	f8d3 2088 	ldr.w	r2, [r3, #136]	@ 0x88
200202e4:	430a      	orrs	r2, r1
200202e6:	f8c3 2088 	str.w	r2, [r3, #136]	@ 0x88
200202ea:	f00c f96f 	bl	2002c5cc <HAL_PMU_Reboot>
200202ee:	b003      	add	sp, #12
200202f0:	f85d fb04 	ldr.w	pc, [sp], #4
200202f4:	e7fe      	b.n	200202f4 <boot_error+0x44>
200202f6:	bf00      	nop
200202f8:	50084000 	.word	0x50084000
200202fc:	500ca000 	.word	0x500ca000

20020300 <HAL_MspInit>:
20020300:	2234      	movs	r2, #52	@ 0x34
20020302:	4b01      	ldr	r3, [pc, #4]	@ (20020308 <HAL_MspInit+0x8>)
20020304:	60da      	str	r2, [r3, #12]
20020306:	4770      	bx	lr
20020308:	50094000 	.word	0x50094000

2002030c <mpu_config>:
2002030c:	4770      	bx	lr

2002030e <cache_enable>:
2002030e:	4770      	bx	lr

20020310 <board_pinmux_mpi1_puya_base>:
20020310:	b510      	push	{r4, lr}
20020312:	2301      	movs	r3, #1
20020314:	2200      	movs	r2, #0
20020316:	2103      	movs	r1, #3
20020318:	2002      	movs	r0, #2
2002031a:	f004 fce1 	bl	20024ce0 <HAL_PIN_Set>
2002031e:	2301      	movs	r3, #1
20020320:	2200      	movs	r2, #0
20020322:	4619      	mov	r1, r3
20020324:	200a      	movs	r0, #10
20020326:	f004 fcdb 	bl	20024ce0 <HAL_PIN_Set>
2002032a:	2301      	movs	r3, #1
2002032c:	2210      	movs	r2, #16
2002032e:	2109      	movs	r1, #9
20020330:	2008      	movs	r0, #8
20020332:	f004 fcd5 	bl	20024ce0 <HAL_PIN_Set>
20020336:	2301      	movs	r3, #1
20020338:	2210      	movs	r2, #16
2002033a:	210a      	movs	r1, #10
2002033c:	2003      	movs	r0, #3
2002033e:	f004 fccf 	bl	20024ce0 <HAL_PIN_Set>
20020342:	e8bd 4010 	ldmia.w	sp!, {r4, lr}
20020346:	2301      	movs	r3, #1
20020348:	2200      	movs	r2, #0
2002034a:	210c      	movs	r1, #12
2002034c:	200b      	movs	r0, #11
2002034e:	f004 bcc7 	b.w	20024ce0 <HAL_PIN_Set>

20020352 <board_pinmux_mpi1_puya_ext>:
20020352:	b510      	push	{r4, lr}
20020354:	4604      	mov	r4, r0
20020356:	2101      	movs	r1, #1
20020358:	2005      	movs	r0, #5
2002035a:	f004 fe45 	bl	20024fe8 <HAL_PIN_Set_Analog>
2002035e:	2101      	movs	r1, #1
20020360:	2006      	movs	r0, #6
20020362:	f004 fe41 	bl	20024fe8 <HAL_PIN_Set_Analog>
20020366:	2101      	movs	r1, #1
20020368:	2007      	movs	r0, #7
2002036a:	f004 fe3d 	bl	20024fe8 <HAL_PIN_Set_Analog>
2002036e:	2101      	movs	r1, #1
20020370:	2009      	movs	r0, #9
20020372:	f004 fe39 	bl	20024fe8 <HAL_PIN_Set_Analog>
20020376:	2101      	movs	r1, #1
20020378:	200c      	movs	r0, #12
2002037a:	f004 fe35 	bl	20024fe8 <HAL_PIN_Set_Analog>
2002037e:	2101      	movs	r1, #1
20020380:	200d      	movs	r0, #13
20020382:	f004 fe31 	bl	20024fe8 <HAL_PIN_Set_Analog>
20020386:	2101      	movs	r1, #1
20020388:	b154      	cbz	r4, 200203a0 <board_pinmux_mpi1_puya_ext+0x4e>
2002038a:	4608      	mov	r0, r1
2002038c:	f004 fe2c 	bl	20024fe8 <HAL_PIN_Set_Analog>
20020390:	2301      	movs	r3, #1
20020392:	2230      	movs	r2, #48	@ 0x30
20020394:	210b      	movs	r1, #11
20020396:	2004      	movs	r0, #4
20020398:	e8bd 4010 	ldmia.w	sp!, {r4, lr}
2002039c:	f004 bca0 	b.w	20024ce0 <HAL_PIN_Set>
200203a0:	2004      	movs	r0, #4
200203a2:	f004 fe21 	bl	20024fe8 <HAL_PIN_Set_Analog>
200203a6:	2301      	movs	r3, #1
200203a8:	2230      	movs	r2, #48	@ 0x30
200203aa:	210b      	movs	r1, #11
200203ac:	4618      	mov	r0, r3
200203ae:	e7f3      	b.n	20020398 <board_pinmux_mpi1_puya_ext+0x46>

200203b0 <board_pinmux_mpi1_gd>:
200203b0:	b508      	push	{r3, lr}
200203b2:	2200      	movs	r2, #0
200203b4:	2301      	movs	r3, #1
200203b6:	2103      	movs	r1, #3
200203b8:	2005      	movs	r0, #5
200203ba:	f004 fc91 	bl	20024ce0 <HAL_PIN_Set>
200203be:	2301      	movs	r3, #1
200203c0:	2200      	movs	r2, #0
200203c2:	4619      	mov	r1, r3
200203c4:	200a      	movs	r0, #10
200203c6:	f004 fc8b 	bl	20024ce0 <HAL_PIN_Set>
200203ca:	2301      	movs	r3, #1
200203cc:	2210      	movs	r2, #16
200203ce:	2109      	movs	r1, #9
200203d0:	200c      	movs	r0, #12
200203d2:	f004 fc85 	bl	20024ce0 <HAL_PIN_Set>
200203d6:	2301      	movs	r3, #1
200203d8:	2210      	movs	r2, #16
200203da:	210a      	movs	r1, #10
200203dc:	2003      	movs	r0, #3
200203de:	f004 fc7f 	bl	20024ce0 <HAL_PIN_Set>
200203e2:	2301      	movs	r3, #1
200203e4:	2230      	movs	r2, #48	@ 0x30
200203e6:	210b      	movs	r1, #11
200203e8:	4618      	mov	r0, r3
200203ea:	f004 fc79 	bl	20024ce0 <HAL_PIN_Set>
200203ee:	2301      	movs	r3, #1
200203f0:	2230      	movs	r2, #48	@ 0x30
200203f2:	210c      	movs	r1, #12
200203f4:	2009      	movs	r0, #9
200203f6:	f004 fc73 	bl	20024ce0 <HAL_PIN_Set>
200203fa:	2101      	movs	r1, #1
200203fc:	2002      	movs	r0, #2
200203fe:	f004 fdf3 	bl	20024fe8 <HAL_PIN_Set_Analog>
20020402:	2101      	movs	r1, #1
20020404:	2004      	movs	r0, #4
20020406:	f004 fdef 	bl	20024fe8 <HAL_PIN_Set_Analog>
2002040a:	2101      	movs	r1, #1
2002040c:	2006      	movs	r0, #6
2002040e:	f004 fdeb 	bl	20024fe8 <HAL_PIN_Set_Analog>
20020412:	2101      	movs	r1, #1
20020414:	2007      	movs	r0, #7
20020416:	f004 fde7 	bl	20024fe8 <HAL_PIN_Set_Analog>
2002041a:	2101      	movs	r1, #1
2002041c:	2008      	movs	r0, #8
2002041e:	f004 fde3 	bl	20024fe8 <HAL_PIN_Set_Analog>
20020422:	2101      	movs	r1, #1
20020424:	200b      	movs	r0, #11
20020426:	f004 fddf 	bl	20024fe8 <HAL_PIN_Set_Analog>
2002042a:	e8bd 4008 	ldmia.w	sp!, {r3, lr}
2002042e:	2101      	movs	r1, #1
20020430:	200d      	movs	r0, #13
20020432:	f004 bdd9 	b.w	20024fe8 <HAL_PIN_Set_Analog>

20020436 <board_pinmux_mpi2>:
20020436:	b510      	push	{r4, lr}
20020438:	2301      	movs	r3, #1
2002043a:	2200      	movs	r2, #0
2002043c:	2119      	movs	r1, #25
2002043e:	201e      	movs	r0, #30
20020440:	f004 fc4e 	bl	20024ce0 <HAL_PIN_Set>
20020444:	2301      	movs	r3, #1
20020446:	2200      	movs	r2, #0
20020448:	211b      	movs	r1, #27
2002044a:	201a      	movs	r0, #26
2002044c:	f004 fc48 	bl	20024ce0 <HAL_PIN_Set>
20020450:	2301      	movs	r3, #1
20020452:	2210      	movs	r2, #16
20020454:	2121      	movs	r1, #33	@ 0x21
20020456:	201d      	movs	r0, #29
20020458:	f004 fc42 	bl	20024ce0 <HAL_PIN_Set>
2002045c:	2301      	movs	r3, #1
2002045e:	2210      	movs	r2, #16
20020460:	2122      	movs	r1, #34	@ 0x22
20020462:	201b      	movs	r0, #27
20020464:	f004 fc3c 	bl	20024ce0 <HAL_PIN_Set>
20020468:	2301      	movs	r3, #1
2002046a:	2230      	movs	r2, #48	@ 0x30
2002046c:	2123      	movs	r1, #35	@ 0x23
2002046e:	201c      	movs	r0, #28
20020470:	f004 fc36 	bl	20024ce0 <HAL_PIN_Set>
20020474:	e8bd 4010 	ldmia.w	sp!, {r4, lr}
20020478:	2301      	movs	r3, #1
2002047a:	2230      	movs	r2, #48	@ 0x30
2002047c:	2124      	movs	r1, #36	@ 0x24
2002047e:	201f      	movs	r0, #31
20020480:	f004 bc2e 	b.w	20024ce0 <HAL_PIN_Set>

20020484 <board_pinmux_sd>:
20020484:	b510      	push	{r4, lr}
20020486:	2301      	movs	r3, #1
20020488:	2230      	movs	r2, #48	@ 0x30
2002048a:	f44f 71da 	mov.w	r1, #436	@ 0x1b4
2002048e:	201d      	movs	r0, #29
20020490:	f004 fc26 	bl	20024ce0 <HAL_PIN_Set>
20020494:	2014      	movs	r0, #20
20020496:	f001 fea4 	bl	200221e2 <HAL_Delay_us>
2002049a:	2301      	movs	r3, #1
2002049c:	2200      	movs	r2, #0
2002049e:	f44f 71d9 	mov.w	r1, #434	@ 0x1b2
200204a2:	201c      	movs	r0, #28
200204a4:	f004 fc1c 	bl	20024ce0 <HAL_PIN_Set>
200204a8:	2301      	movs	r3, #1
200204aa:	2230      	movs	r2, #48	@ 0x30
200204ac:	f240 11b5 	movw	r1, #437	@ 0x1b5
200204b0:	201e      	movs	r0, #30
200204b2:	f004 fc15 	bl	20024ce0 <HAL_PIN_Set>
200204b6:	2301      	movs	r3, #1
200204b8:	2230      	movs	r2, #48	@ 0x30
200204ba:	f44f 71db 	mov.w	r1, #438	@ 0x1b6
200204be:	201f      	movs	r0, #31
200204c0:	f004 fc0e 	bl	20024ce0 <HAL_PIN_Set>
200204c4:	2301      	movs	r3, #1
200204c6:	2230      	movs	r2, #48	@ 0x30
200204c8:	f240 11b7 	movw	r1, #439	@ 0x1b7
200204cc:	201a      	movs	r0, #26
200204ce:	f004 fc07 	bl	20024ce0 <HAL_PIN_Set>
200204d2:	e8bd 4010 	ldmia.w	sp!, {r4, lr}
200204d6:	2301      	movs	r3, #1
200204d8:	2230      	movs	r2, #48	@ 0x30
200204da:	f44f 71dc 	mov.w	r1, #440	@ 0x1b8
200204de:	201b      	movs	r0, #27
200204e0:	f004 bbfe 	b.w	20024ce0 <HAL_PIN_Set>

200204e4 <board_boot_from>:
200204e4:	b510      	push	{r4, lr}
200204e6:	4b0f      	ldr	r3, [pc, #60]	@ (20020524 <board_boot_from+0x40>)
200204e8:	490f      	ldr	r1, [pc, #60]	@ (20020528 <board_boot_from+0x44>)
200204ea:	685b      	ldr	r3, [r3, #4]
200204ec:	680a      	ldr	r2, [r1, #0]
200204ee:	f3c3 2302 	ubfx	r3, r3, #8, #3
200204f2:	f022 0208 	bic.w	r2, r2, #8
200204f6:	2b07      	cmp	r3, #7
200204f8:	600a      	str	r2, [r1, #0]
200204fa:	d10c      	bne.n	20020516 <board_boot_from+0x32>
200204fc:	2400      	movs	r4, #0
200204fe:	3401      	adds	r4, #1
20020500:	2101      	movs	r1, #1
20020502:	4620      	mov	r0, r4
20020504:	f004 fd70 	bl	20024fe8 <HAL_PIN_Set_Analog>
20020508:	2c0d      	cmp	r4, #13
2002050a:	d1f8      	bne.n	200204fe <board_boot_from+0x1a>
2002050c:	2000      	movs	r0, #0
2002050e:	e8bd 4010 	ldmia.w	sp!, {r4, lr}
20020512:	f00c b81b 	b.w	2002c54c <HAL_Get_backup>
20020516:	b11b      	cbz	r3, 20020520 <board_boot_from+0x3c>
20020518:	2b01      	cmp	r3, #1
2002051a:	d1f7      	bne.n	2002050c <board_boot_from+0x28>
2002051c:	2002      	movs	r0, #2
2002051e:	bd10      	pop	{r4, pc}
20020520:	2001      	movs	r0, #1
20020522:	e7fc      	b.n	2002051e <board_boot_from+0x3a>
20020524:	5000b000 	.word	0x5000b000
20020528:	500ca000 	.word	0x500ca000

2002052c <board_flash_power_on>:
2002052c:	4770      	bx	lr

2002052e <board_pinmux_psram_func0>:
2002052e:	b508      	push	{r3, lr}
20020530:	2210      	movs	r2, #16
20020532:	2301      	movs	r3, #1
20020534:	2109      	movs	r1, #9
20020536:	2002      	movs	r0, #2
20020538:	f004 fbd2 	bl	20024ce0 <HAL_PIN_Set>
2002053c:	2301      	movs	r3, #1
2002053e:	2210      	movs	r2, #16
20020540:	210a      	movs	r1, #10
20020542:	2003      	movs	r0, #3
20020544:	f004 fbcc 	bl	20024ce0 <HAL_PIN_Set>
20020548:	2301      	movs	r3, #1
2002054a:	2210      	movs	r2, #16
2002054c:	210b      	movs	r1, #11
2002054e:	2004      	movs	r0, #4
20020550:	f004 fbc6 	bl	20024ce0 <HAL_PIN_Set>
20020554:	2301      	movs	r3, #1
20020556:	2210      	movs	r2, #16
20020558:	210c      	movs	r1, #12
2002055a:	2005      	movs	r0, #5
2002055c:	f004 fbc0 	bl	20024ce0 <HAL_PIN_Set>
20020560:	2301      	movs	r3, #1
20020562:	2210      	movs	r2, #16
20020564:	210d      	movs	r1, #13
20020566:	2006      	movs	r0, #6
20020568:	f004 fbba 	bl	20024ce0 <HAL_PIN_Set>
2002056c:	2301      	movs	r3, #1
2002056e:	2210      	movs	r2, #16
20020570:	210e      	movs	r1, #14
20020572:	2007      	movs	r0, #7
20020574:	f004 fbb4 	bl	20024ce0 <HAL_PIN_Set>
20020578:	2301      	movs	r3, #1
2002057a:	2210      	movs	r2, #16
2002057c:	210f      	movs	r1, #15
2002057e:	2008      	movs	r0, #8
20020580:	f004 fbae 	bl	20024ce0 <HAL_PIN_Set>
20020584:	2210      	movs	r2, #16
20020586:	2301      	movs	r3, #1
20020588:	4611      	mov	r1, r2
2002058a:	2009      	movs	r0, #9
2002058c:	f004 fba8 	bl	20024ce0 <HAL_PIN_Set>
20020590:	2301      	movs	r3, #1
20020592:	2210      	movs	r2, #16
20020594:	2106      	movs	r1, #6
20020596:	200a      	movs	r0, #10
20020598:	f004 fba2 	bl	20024ce0 <HAL_PIN_Set>
2002059c:	2301      	movs	r3, #1
2002059e:	2200      	movs	r2, #0
200205a0:	4619      	mov	r1, r3
200205a2:	200b      	movs	r0, #11
200205a4:	f004 fb9c 	bl	20024ce0 <HAL_PIN_Set>
200205a8:	2301      	movs	r3, #1
200205aa:	2200      	movs	r2, #0
200205ac:	2103      	movs	r1, #3
200205ae:	200c      	movs	r0, #12
200205b0:	f004 fb96 	bl	20024ce0 <HAL_PIN_Set>
200205b4:	2101      	movs	r1, #1
200205b6:	4608      	mov	r0, r1
200205b8:	f004 fd16 	bl	20024fe8 <HAL_PIN_Set_Analog>
200205bc:	e8bd 4008 	ldmia.w	sp!, {r3, lr}
200205c0:	2101      	movs	r1, #1
200205c2:	200d      	movs	r0, #13
200205c4:	f004 bd10 	b.w	20024fe8 <HAL_PIN_Set_Analog>

200205c8 <board_pinmux_psram_func1_2_4>:
200205c8:	b510      	push	{r4, lr}
200205ca:	2301      	movs	r3, #1
200205cc:	4604      	mov	r4, r0
200205ce:	2210      	movs	r2, #16
200205d0:	2109      	movs	r1, #9
200205d2:	2002      	movs	r0, #2
200205d4:	f004 fb84 	bl	20024ce0 <HAL_PIN_Set>
200205d8:	2301      	movs	r3, #1
200205da:	2210      	movs	r2, #16
200205dc:	210a      	movs	r1, #10
200205de:	2003      	movs	r0, #3
200205e0:	f004 fb7e 	bl	20024ce0 <HAL_PIN_Set>
200205e4:	2301      	movs	r3, #1
200205e6:	2210      	movs	r2, #16
200205e8:	210b      	movs	r1, #11
200205ea:	2004      	movs	r0, #4
200205ec:	f004 fb78 	bl	20024ce0 <HAL_PIN_Set>
200205f0:	2301      	movs	r3, #1
200205f2:	2210      	movs	r2, #16
200205f4:	210c      	movs	r1, #12
200205f6:	2005      	movs	r0, #5
200205f8:	f004 fb72 	bl	20024ce0 <HAL_PIN_Set>
200205fc:	2301      	movs	r3, #1
200205fe:	2210      	movs	r2, #16
20020600:	210d      	movs	r1, #13
20020602:	2009      	movs	r0, #9
20020604:	f004 fb6c 	bl	20024ce0 <HAL_PIN_Set>
20020608:	2301      	movs	r3, #1
2002060a:	2210      	movs	r2, #16
2002060c:	210e      	movs	r1, #14
2002060e:	200a      	movs	r0, #10
20020610:	f004 fb66 	bl	20024ce0 <HAL_PIN_Set>
20020614:	2301      	movs	r3, #1
20020616:	2210      	movs	r2, #16
20020618:	210f      	movs	r1, #15
2002061a:	200b      	movs	r0, #11
2002061c:	f004 fb60 	bl	20024ce0 <HAL_PIN_Set>
20020620:	2210      	movs	r2, #16
20020622:	2301      	movs	r3, #1
20020624:	4611      	mov	r1, r2
20020626:	200c      	movs	r0, #12
20020628:	f004 fb5a 	bl	20024ce0 <HAL_PIN_Set>
2002062c:	2301      	movs	r3, #1
2002062e:	2200      	movs	r2, #0
20020630:	4619      	mov	r1, r3
20020632:	2008      	movs	r0, #8
20020634:	f004 fb54 	bl	20024ce0 <HAL_PIN_Set>
20020638:	2301      	movs	r3, #1
2002063a:	2200      	movs	r2, #0
2002063c:	2103      	movs	r1, #3
2002063e:	2006      	movs	r0, #6
20020640:	f004 fb4e 	bl	20024ce0 <HAL_PIN_Set>
20020644:	2c02      	cmp	r4, #2
20020646:	d013      	beq.n	20020670 <board_pinmux_psram_func1_2_4+0xa8>
20020648:	2c04      	cmp	r4, #4
2002064a:	d025      	beq.n	20020698 <board_pinmux_psram_func1_2_4+0xd0>
2002064c:	2c01      	cmp	r4, #1
2002064e:	d12c      	bne.n	200206aa <board_pinmux_psram_func1_2_4+0xe2>
20020650:	2106      	movs	r1, #6
20020652:	4623      	mov	r3, r4
20020654:	2210      	movs	r2, #16
20020656:	200d      	movs	r0, #13
20020658:	f004 fb42 	bl	20024ce0 <HAL_PIN_Set>
2002065c:	4621      	mov	r1, r4
2002065e:	4620      	mov	r0, r4
20020660:	f004 fcc2 	bl	20024fe8 <HAL_PIN_Set_Analog>
20020664:	e8bd 4010 	ldmia.w	sp!, {r4, lr}
20020668:	2101      	movs	r1, #1
2002066a:	2007      	movs	r0, #7
2002066c:	f004 bcbc 	b.w	20024fe8 <HAL_PIN_Set_Analog>
20020670:	2301      	movs	r3, #1
20020672:	2210      	movs	r2, #16
20020674:	2104      	movs	r1, #4
20020676:	4618      	mov	r0, r3
20020678:	f004 fb32 	bl	20024ce0 <HAL_PIN_Set>
2002067c:	2301      	movs	r3, #1
2002067e:	2210      	movs	r2, #16
20020680:	2105      	movs	r1, #5
20020682:	200d      	movs	r0, #13
20020684:	f004 fb2c 	bl	20024ce0 <HAL_PIN_Set>
20020688:	4621      	mov	r1, r4
2002068a:	e8bd 4010 	ldmia.w	sp!, {r4, lr}
2002068e:	2301      	movs	r3, #1
20020690:	2200      	movs	r2, #0
20020692:	2007      	movs	r0, #7
20020694:	f004 bb24 	b.w	20024ce0 <HAL_PIN_Set>
20020698:	2106      	movs	r1, #6
2002069a:	2301      	movs	r3, #1
2002069c:	2200      	movs	r2, #0
2002069e:	200d      	movs	r0, #13
200206a0:	f004 fb1e 	bl	20024ce0 <HAL_PIN_Set>
200206a4:	2101      	movs	r1, #1
200206a6:	4608      	mov	r0, r1
200206a8:	e7da      	b.n	20020660 <board_pinmux_psram_func1_2_4+0x98>
200206aa:	bd10      	pop	{r4, pc}

200206ac <board_pinmux_psram_func3>:
200206ac:	b508      	push	{r3, lr}
200206ae:	2301      	movs	r3, #1
200206b0:	2200      	movs	r2, #0
200206b2:	4619      	mov	r1, r3
200206b4:	200a      	movs	r0, #10
200206b6:	f004 fb13 	bl	20024ce0 <HAL_PIN_Set>
200206ba:	2301      	movs	r3, #1
200206bc:	2200      	movs	r2, #0
200206be:	2103      	movs	r1, #3
200206c0:	2009      	movs	r0, #9
200206c2:	f004 fb0d 	bl	20024ce0 <HAL_PIN_Set>
200206c6:	2301      	movs	r3, #1
200206c8:	2210      	movs	r2, #16
200206ca:	2109      	movs	r1, #9
200206cc:	2006      	movs	r0, #6
200206ce:	f004 fb07 	bl	20024ce0 <HAL_PIN_Set>
200206d2:	2301      	movs	r3, #1
200206d4:	2210      	movs	r2, #16
200206d6:	210a      	movs	r1, #10
200206d8:	2008      	movs	r0, #8
200206da:	f004 fb01 	bl	20024ce0 <HAL_PIN_Set>
200206de:	2301      	movs	r3, #1
200206e0:	2230      	movs	r2, #48	@ 0x30
200206e2:	210b      	movs	r1, #11
200206e4:	2007      	movs	r0, #7
200206e6:	f004 fafb 	bl	20024ce0 <HAL_PIN_Set>
200206ea:	2301      	movs	r3, #1
200206ec:	2230      	movs	r2, #48	@ 0x30
200206ee:	210c      	movs	r1, #12
200206f0:	200b      	movs	r0, #11
200206f2:	f004 faf5 	bl	20024ce0 <HAL_PIN_Set>
200206f6:	2101      	movs	r1, #1
200206f8:	4608      	mov	r0, r1
200206fa:	f004 fc75 	bl	20024fe8 <HAL_PIN_Set_Analog>
200206fe:	2101      	movs	r1, #1
20020700:	2002      	movs	r0, #2
20020702:	f004 fc71 	bl	20024fe8 <HAL_PIN_Set_Analog>
20020706:	2101      	movs	r1, #1
20020708:	2003      	movs	r0, #3
2002070a:	f004 fc6d 	bl	20024fe8 <HAL_PIN_Set_Analog>
2002070e:	2101      	movs	r1, #1
20020710:	2004      	movs	r0, #4
20020712:	f004 fc69 	bl	20024fe8 <HAL_PIN_Set_Analog>
20020716:	2101      	movs	r1, #1
20020718:	2005      	movs	r0, #5
2002071a:	f004 fc65 	bl	20024fe8 <HAL_PIN_Set_Analog>
2002071e:	2101      	movs	r1, #1
20020720:	200c      	movs	r0, #12
20020722:	f004 fc61 	bl	20024fe8 <HAL_PIN_Set_Analog>
20020726:	e8bd 4008 	ldmia.w	sp!, {r3, lr}
2002072a:	2101      	movs	r1, #1
2002072c:	200d      	movs	r0, #13
2002072e:	f004 bc5b 	b.w	20024fe8 <HAL_PIN_Set_Analog>

20020732 <bootloader_switch_clock>:
20020732:	2102      	movs	r1, #2
20020734:	2004      	movs	r0, #4
20020736:	f004 bd7f 	b.w	20025238 <HAL_RCC_HCPU_ClockSelect>
	...

2002073c <boot_psram_init>:
2002073c:	e92d 41f0 	stmdb	sp!, {r4, r5, r6, r7, r8, lr}
20020740:	2400      	movs	r4, #0
20020742:	b08a      	sub	sp, #40	@ 0x28
20020744:	4605      	mov	r5, r0
20020746:	2240      	movs	r2, #64	@ 0x40
20020748:	4621      	mov	r1, r4
2002074a:	4863      	ldr	r0, [pc, #396]	@ (200208d8 <boot_psram_init+0x19c>)
2002074c:	f00a f9c2 	bl	2002aad4 <memset>
20020750:	4b62      	ldr	r3, [pc, #392]	@ (200208dc <boot_psram_init+0x1a0>)
20020752:	1ea8      	subs	r0, r5, #2
20020754:	9305      	str	r3, [sp, #20]
20020756:	f04f 5380 	mov.w	r3, #268435456	@ 0x10000000
2002075a:	9307      	str	r3, [sp, #28]
2002075c:	2303      	movs	r3, #3
2002075e:	9406      	str	r4, [sp, #24]
20020760:	9309      	str	r3, [sp, #36]	@ 0x24
20020762:	2804      	cmp	r0, #4
20020764:	d804      	bhi.n	20020770 <boot_psram_init+0x34>
20020766:	e8df f000 	tbb	[pc, r0]
2002076a:	6264      	.short	0x6264
2002076c:	5d04      	.short	0x5d04
2002076e:	60          	.byte	0x60
2002076f:	00          	.byte	0x00
20020770:	e7fe      	b.n	20020770 <boot_psram_init+0x34>
20020772:	2305      	movs	r3, #5
20020774:	9309      	str	r3, [sp, #36]	@ 0x24
20020776:	2304      	movs	r3, #4
20020778:	9d09      	ldr	r5, [sp, #36]	@ 0x24
2002077a:	9308      	str	r3, [sp, #32]
2002077c:	2d03      	cmp	r5, #3
2002077e:	d162      	bne.n	20020846 <boot_psram_init+0x10a>
20020780:	f001 fc3e 	bl	20022000 <BSP_GetFlash1DIV>
20020784:	a905      	add	r1, sp, #20
20020786:	4602      	mov	r2, r0
20020788:	4853      	ldr	r0, [pc, #332]	@ (200208d8 <boot_psram_init+0x19c>)
2002078a:	f004 f829 	bl	200247e0 <HAL_OPI_PSRAM_Init>
2002078e:	462a      	mov	r2, r5
20020790:	2108      	movs	r1, #8
20020792:	4851      	ldr	r0, [pc, #324]	@ (200208d8 <boot_psram_init+0x19c>)
20020794:	f003 ff16 	bl	200245c4 <HAL_MPI_MR_WRITE>
20020798:	484f      	ldr	r0, [pc, #316]	@ (200208d8 <boot_psram_init+0x19c>)
2002079a:	f003 fc33 	bl	20024004 <HAL_QSPI_GET_CLK>
2002079e:	4b50      	ldr	r3, [pc, #320]	@ (200208e0 <boot_psram_init+0x1a4>)
200207a0:	4298      	cmp	r0, r3
200207a2:	d948      	bls.n	20020836 <boot_psram_init+0xfa>
200207a4:	f103 63a4 	add.w	r3, r3, #85983232	@ 0x5200000
200207a8:	f503 4383 	add.w	r3, r3, #16768	@ 0x4180
200207ac:	4298      	cmp	r0, r3
200207ae:	d944      	bls.n	2002083a <boot_psram_init+0xfe>
200207b0:	f103 7337 	add.w	r3, r3, #47972352	@ 0x2dc0000
200207b4:	f503 43d8 	add.w	r3, r3, #27648	@ 0x6c00
200207b8:	4298      	cmp	r0, r3
200207ba:	d940      	bls.n	2002083e <boot_psram_init+0x102>
200207bc:	4b49      	ldr	r3, [pc, #292]	@ (200208e4 <boot_psram_init+0x1a8>)
200207be:	4298      	cmp	r0, r3
200207c0:	d93f      	bls.n	20020842 <boot_psram_init+0x106>
200207c2:	4b49      	ldr	r3, [pc, #292]	@ (200208e8 <boot_psram_init+0x1ac>)
200207c4:	4298      	cmp	r0, r3
200207c6:	bf98      	it	ls
200207c8:	2407      	movls	r4, #7
200207ca:	2600      	movs	r6, #0
200207cc:	2507      	movs	r5, #7
200207ce:	f04f 0803 	mov.w	r8, #3
200207d2:	0067      	lsls	r7, r4, #1
200207d4:	b2ff      	uxtb	r7, r7
200207d6:	1e7a      	subs	r2, r7, #1
200207d8:	4633      	mov	r3, r6
200207da:	b252      	sxtb	r2, r2
200207dc:	4629      	mov	r1, r5
200207de:	483e      	ldr	r0, [pc, #248]	@ (200208d8 <boot_psram_init+0x19c>)
200207e0:	e9cd 5502 	strd	r5, r5, [sp, #8]
200207e4:	e9cd 6800 	strd	r6, r8, [sp]
200207e8:	f002 fac4 	bl	20022d74 <HAL_FLASH_CFG_AHB_RCMD>
200207ec:	4631      	mov	r1, r6
200207ee:	483a      	ldr	r0, [pc, #232]	@ (200208d8 <boot_psram_init+0x19c>)
200207f0:	f002 fab5 	bl	20022d5e <HAL_FLASH_SET_AHB_RCMD>
200207f4:	1e62      	subs	r2, r4, #1
200207f6:	4633      	mov	r3, r6
200207f8:	b252      	sxtb	r2, r2
200207fa:	4629      	mov	r1, r5
200207fc:	4836      	ldr	r0, [pc, #216]	@ (200208d8 <boot_psram_init+0x19c>)
200207fe:	e9cd 5502 	strd	r5, r5, [sp, #8]
20020802:	e9cd 6800 	strd	r6, r8, [sp]
20020806:	f002 fade 	bl	20022dc6 <HAL_FLASH_CFG_AHB_WCMD>
2002080a:	2180      	movs	r1, #128	@ 0x80
2002080c:	4832      	ldr	r0, [pc, #200]	@ (200208d8 <boot_psram_init+0x19c>)
2002080e:	f002 face 	bl	20022dae <HAL_FLASH_SET_AHB_WCMD>
20020812:	4623      	mov	r3, r4
20020814:	463a      	mov	r2, r7
20020816:	2101      	movs	r1, #1
20020818:	482f      	ldr	r0, [pc, #188]	@ (200208d8 <boot_psram_init+0x19c>)
2002081a:	f003 fef7 	bl	2002460c <HAL_MPI_SET_FIXLAT>
2002081e:	b00a      	add	sp, #40	@ 0x28
20020820:	e8bd 81f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, pc}
20020824:	2302      	movs	r3, #2
20020826:	9309      	str	r3, [sp, #36]	@ 0x24
20020828:	e7a6      	b.n	20020778 <boot_psram_init+0x3c>
2002082a:	2306      	movs	r3, #6
2002082c:	9309      	str	r3, [sp, #36]	@ 0x24
2002082e:	2308      	movs	r3, #8
20020830:	e7a2      	b.n	20020778 <boot_psram_init+0x3c>
20020832:	2310      	movs	r3, #16
20020834:	e7a0      	b.n	20020778 <boot_psram_init+0x3c>
20020836:	462c      	mov	r4, r5
20020838:	e7c7      	b.n	200207ca <boot_psram_init+0x8e>
2002083a:	2404      	movs	r4, #4
2002083c:	e7c5      	b.n	200207ca <boot_psram_init+0x8e>
2002083e:	2405      	movs	r4, #5
20020840:	e7c3      	b.n	200207ca <boot_psram_init+0x8e>
20020842:	2406      	movs	r4, #6
20020844:	e7c1      	b.n	200207ca <boot_psram_init+0x8e>
20020846:	2d05      	cmp	r5, #5
20020848:	d10d      	bne.n	20020866 <boot_psram_init+0x12a>
2002084a:	f001 fbd9 	bl	20022000 <BSP_GetFlash1DIV>
2002084e:	a905      	add	r1, sp, #20
20020850:	4602      	mov	r2, r0
20020852:	4821      	ldr	r0, [pc, #132]	@ (200208d8 <boot_psram_init+0x19c>)
20020854:	f004 f850 	bl	200248f8 <HAL_LEGACY_PSRAM_Init>
20020858:	481f      	ldr	r0, [pc, #124]	@ (200208d8 <boot_psram_init+0x19c>)
2002085a:	f003 ff4a 	bl	200246f2 <HAL_LEGACY_CFG_READ>
2002085e:	481e      	ldr	r0, [pc, #120]	@ (200208d8 <boot_psram_init+0x19c>)
20020860:	f003 ff62 	bl	20024728 <HAL_LEGACY_CFG_WRITE>
20020864:	e7db      	b.n	2002081e <boot_psram_init+0xe2>
20020866:	2d06      	cmp	r5, #6
20020868:	d10d      	bne.n	20020886 <boot_psram_init+0x14a>
2002086a:	f001 fbc9 	bl	20022000 <BSP_GetFlash1DIV>
2002086e:	a905      	add	r1, sp, #20
20020870:	4602      	mov	r2, r0
20020872:	4819      	ldr	r0, [pc, #100]	@ (200208d8 <boot_psram_init+0x19c>)
20020874:	f004 f91c 	bl	20024ab0 <HAL_HYPER_PSRAM_Init>
20020878:	4817      	ldr	r0, [pc, #92]	@ (200208d8 <boot_psram_init+0x19c>)
2002087a:	f004 f94d 	bl	20024b18 <HAL_HYPER_CFG_READ>
2002087e:	4816      	ldr	r0, [pc, #88]	@ (200208d8 <boot_psram_init+0x19c>)
20020880:	f004 f95c 	bl	20024b3c <HAL_HYPER_CFG_WRITE>
20020884:	e7cb      	b.n	2002081e <boot_psram_init+0xe2>
20020886:	f001 fbbb 	bl	20022000 <BSP_GetFlash1DIV>
2002088a:	2500      	movs	r5, #0
2002088c:	2403      	movs	r4, #3
2002088e:	2701      	movs	r7, #1
20020890:	2602      	movs	r6, #2
20020892:	4602      	mov	r2, r0
20020894:	a905      	add	r1, sp, #20
20020896:	4810      	ldr	r0, [pc, #64]	@ (200208d8 <boot_psram_init+0x19c>)
20020898:	f003 fe3e 	bl	20024518 <HAL_SPI_PSRAM_Init>
2002089c:	462b      	mov	r3, r5
2002089e:	2206      	movs	r2, #6
200208a0:	4621      	mov	r1, r4
200208a2:	e9cd 4702 	strd	r4, r7, [sp, #8]
200208a6:	e9cd 5600 	strd	r5, r6, [sp]
200208aa:	480b      	ldr	r0, [pc, #44]	@ (200208d8 <boot_psram_init+0x19c>)
200208ac:	f002 fa62 	bl	20022d74 <HAL_FLASH_CFG_AHB_RCMD>
200208b0:	21eb      	movs	r1, #235	@ 0xeb
200208b2:	4809      	ldr	r0, [pc, #36]	@ (200208d8 <boot_psram_init+0x19c>)
200208b4:	f002 fa53 	bl	20022d5e <HAL_FLASH_SET_AHB_RCMD>
200208b8:	4621      	mov	r1, r4
200208ba:	462b      	mov	r3, r5
200208bc:	462a      	mov	r2, r5
200208be:	e9cd 4702 	strd	r4, r7, [sp, #8]
200208c2:	e9cd 5600 	strd	r5, r6, [sp]
200208c6:	4804      	ldr	r0, [pc, #16]	@ (200208d8 <boot_psram_init+0x19c>)
200208c8:	f002 fa7d 	bl	20022dc6 <HAL_FLASH_CFG_AHB_WCMD>
200208cc:	2138      	movs	r1, #56	@ 0x38
200208ce:	4802      	ldr	r0, [pc, #8]	@ (200208d8 <boot_psram_init+0x19c>)
200208d0:	f002 fa6d 	bl	20022dae <HAL_FLASH_SET_AHB_WCMD>
200208d4:	e7a3      	b.n	2002081e <boot_psram_init+0xe2>
200208d6:	bf00      	nop
200208d8:	20004a1c 	.word	0x20004a1c
200208dc:	50041000 	.word	0x50041000
200208e0:	07de2901 	.word	0x07de2901
200208e4:	13c9eb01 	.word	0x13c9eb01
200208e8:	17d78401 	.word	0x17d78401

200208ec <board_init_psram>:
200208ec:	b510      	push	{r4, lr}
200208ee:	4b15      	ldr	r3, [pc, #84]	@ (20020944 <board_init_psram+0x58>)
200208f0:	685c      	ldr	r4, [r3, #4]
200208f2:	f3c4 2402 	ubfx	r4, r4, #8, #3
200208f6:	1ea3      	subs	r3, r4, #2
200208f8:	2b04      	cmp	r3, #4
200208fa:	d821      	bhi.n	20020940 <board_init_psram+0x54>
200208fc:	e8df f003 	tbb	[pc, r3]
20020900:	03151b1d 	.word	0x03151b1d
20020904:	19          	.byte	0x19
20020905:	00          	.byte	0x00
20020906:	f7ff fed1 	bl	200206ac <board_pinmux_psram_func3>
2002090a:	2201      	movs	r2, #1
2002090c:	2000      	movs	r0, #0
2002090e:	4611      	mov	r1, r2
20020910:	f00b fe22 	bl	2002c558 <HAL_PMU_ConfigPeriLdo>
20020914:	2001      	movs	r0, #1
20020916:	f7ff ff0c 	bl	20020732 <bootloader_switch_clock>
2002091a:	2002      	movs	r0, #2
2002091c:	f001 fb7c 	bl	20022018 <BSP_SetFlash1DIV>
20020920:	4620      	mov	r0, r4
20020922:	e8bd 4010 	ldmia.w	sp!, {r4, lr}
20020926:	f7ff bf09 	b.w	2002073c <boot_psram_init>
2002092a:	2002      	movs	r0, #2
2002092c:	f7ff fe4c 	bl	200205c8 <board_pinmux_psram_func1_2_4>
20020930:	e7eb      	b.n	2002090a <board_init_psram+0x1e>
20020932:	2004      	movs	r0, #4
20020934:	e7fa      	b.n	2002092c <board_init_psram+0x40>
20020936:	2001      	movs	r0, #1
20020938:	e7f8      	b.n	2002092c <board_init_psram+0x40>
2002093a:	f7ff fdf8 	bl	2002052e <board_pinmux_psram_func0>
2002093e:	e7e4      	b.n	2002090a <board_init_psram+0x1e>
20020940:	bd10      	pop	{r4, pc}
20020942:	bf00      	nop
20020944:	5000b000 	.word	0x5000b000

20020948 <erase_nor>:
20020948:	4b15      	ldr	r3, [pc, #84]	@ (200209a0 <erase_nor+0x58>)
2002094a:	b570      	push	{r4, r5, r6, lr}
2002094c:	f103 0654 	add.w	r6, r3, #84	@ 0x54
20020950:	f1b0 5f90 	cmp.w	r0, #301989888	@ 0x12000000
20020954:	bf38      	it	cc
20020956:	461e      	movcc	r6, r3
20020958:	6933      	ldr	r3, [r6, #16]
2002095a:	460c      	mov	r4, r1
2002095c:	4283      	cmp	r3, r0
2002095e:	d901      	bls.n	20020964 <erase_nor+0x1c>
20020960:	2001      	movs	r0, #1
20020962:	bd70      	pop	{r4, r5, r6, pc}
20020964:	6972      	ldr	r2, [r6, #20]
20020966:	441a      	add	r2, r3
20020968:	4282      	cmp	r2, r0
2002096a:	d3f9      	bcc.n	20020960 <erase_nor+0x18>
2002096c:	1ac0      	subs	r0, r0, r3
2002096e:	f3c0 030b 	ubfx	r3, r0, #0, #12
20020972:	b97b      	cbnz	r3, 20020994 <erase_nor+0x4c>
20020974:	f3c1 030b 	ubfx	r3, r1, #0, #12
20020978:	b97b      	cbnz	r3, 2002099a <erase_nor+0x52>
2002097a:	1845      	adds	r5, r0, r1
2002097c:	1b29      	subs	r1, r5, r4
2002097e:	b90c      	cbnz	r4, 20020984 <erase_nor+0x3c>
20020980:	4620      	mov	r0, r4
20020982:	e7ee      	b.n	20020962 <erase_nor+0x1a>
20020984:	4630      	mov	r0, r6
20020986:	f003 faf2 	bl	20023f6e <HAL_QSPIEX_SECT_ERASE>
2002098a:	2800      	cmp	r0, #0
2002098c:	d1e8      	bne.n	20020960 <erase_nor+0x18>
2002098e:	f5a4 5480 	sub.w	r4, r4, #4096	@ 0x1000
20020992:	e7f3      	b.n	2002097c <erase_nor+0x34>
20020994:	f04f 30ff 	mov.w	r0, #4294967295
20020998:	e7e3      	b.n	20020962 <erase_nor+0x1a>
2002099a:	f06f 0001 	mvn.w	r0, #1
2002099e:	e7e0      	b.n	20020962 <erase_nor+0x1a>
200209a0:	20006f7c 	.word	0x20006f7c

200209a4 <write_nor>:
200209a4:	e92d 43f8 	stmdb	sp!, {r3, r4, r5, r6, r7, r8, r9, lr}
200209a8:	4b20      	ldr	r3, [pc, #128]	@ (20020a2c <write_nor+0x88>)
200209aa:	460f      	mov	r7, r1
200209ac:	f103 0854 	add.w	r8, r3, #84	@ 0x54
200209b0:	f1b0 5f90 	cmp.w	r0, #301989888	@ 0x12000000
200209b4:	bf38      	it	cc
200209b6:	4698      	movcc	r8, r3
200209b8:	f8d8 5010 	ldr.w	r5, [r8, #16]
200209bc:	4616      	mov	r6, r2
200209be:	4285      	cmp	r5, r0
200209c0:	d902      	bls.n	200209c8 <write_nor+0x24>
200209c2:	2000      	movs	r0, #0
200209c4:	e8bd 83f8 	ldmia.w	sp!, {r3, r4, r5, r6, r7, r8, r9, pc}
200209c8:	f8d8 2014 	ldr.w	r2, [r8, #20]
200209cc:	442a      	add	r2, r5
200209ce:	4282      	cmp	r2, r0
200209d0:	d3f7      	bcc.n	200209c2 <write_nor+0x1e>
200209d2:	1b45      	subs	r5, r0, r5
200209d4:	f015 04ff 	ands.w	r4, r5, #255	@ 0xff
200209d8:	d012      	beq.n	20020a00 <write_nor+0x5c>
200209da:	f5c4 7480 	rsb	r4, r4, #256	@ 0x100
200209de:	42b4      	cmp	r4, r6
200209e0:	bf28      	it	cs
200209e2:	4634      	movcs	r4, r6
200209e4:	460a      	mov	r2, r1
200209e6:	4623      	mov	r3, r4
200209e8:	4629      	mov	r1, r5
200209ea:	4640      	mov	r0, r8
200209ec:	f003 f9da 	bl	20023da4 <HAL_QSPIEX_WRITE_PAGE>
200209f0:	4284      	cmp	r4, r0
200209f2:	d1e6      	bne.n	200209c2 <write_nor+0x1e>
200209f4:	4425      	add	r5, r4
200209f6:	4427      	add	r7, r4
200209f8:	1b34      	subs	r4, r6, r4
200209fa:	b91c      	cbnz	r4, 20020a04 <write_nor+0x60>
200209fc:	4630      	mov	r0, r6
200209fe:	e7e1      	b.n	200209c4 <write_nor+0x20>
20020a00:	4634      	mov	r4, r6
20020a02:	e7fa      	b.n	200209fa <write_nor+0x56>
20020a04:	f5b4 7f80 	cmp.w	r4, #256	@ 0x100
20020a08:	46a1      	mov	r9, r4
20020a0a:	bf28      	it	cs
20020a0c:	f44f 7980 	movcs.w	r9, #256	@ 0x100
20020a10:	463a      	mov	r2, r7
20020a12:	464b      	mov	r3, r9
20020a14:	4629      	mov	r1, r5
20020a16:	4640      	mov	r0, r8
20020a18:	f003 f9c4 	bl	20023da4 <HAL_QSPIEX_WRITE_PAGE>
20020a1c:	4581      	cmp	r9, r0
20020a1e:	d1d0      	bne.n	200209c2 <write_nor+0x1e>
20020a20:	444d      	add	r5, r9
20020a22:	444f      	add	r7, r9
20020a24:	eba4 0409 	sub.w	r4, r4, r9
20020a28:	e7e7      	b.n	200209fa <write_nor+0x56>
20020a2a:	bf00      	nop
20020a2c:	20006f7c 	.word	0x20006f7c

20020a30 <read_nor>:
20020a30:	460b      	mov	r3, r1
20020a32:	b510      	push	{r4, lr}
20020a34:	4614      	mov	r4, r2
20020a36:	4601      	mov	r1, r0
20020a38:	4618      	mov	r0, r3
20020a3a:	f00a f865 	bl	2002ab08 <memcpy>
20020a3e:	4620      	mov	r0, r4
20020a40:	bd10      	pop	{r4, pc}
	...

20020a44 <read_nand>:
20020a44:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
20020a48:	2600      	movs	r6, #0
20020a4a:	460f      	mov	r7, r1
20020a4c:	4615      	mov	r5, r2
20020a4e:	46b0      	mov	r8, r6
20020a50:	4b19      	ldr	r3, [pc, #100]	@ (20020ab8 <read_nand+0x74>)
20020a52:	f8df a068 	ldr.w	sl, [pc, #104]	@ 20020abc <read_nand+0x78>
20020a56:	681b      	ldr	r3, [r3, #0]
20020a58:	f8df b064 	ldr.w	fp, [pc, #100]	@ 20020ac0 <read_nand+0x7c>
20020a5c:	691b      	ldr	r3, [r3, #16]
20020a5e:	4604      	mov	r4, r0
20020a60:	4283      	cmp	r3, r0
20020a62:	b085      	sub	sp, #20
20020a64:	bf98      	it	ls
20020a66:	1ac4      	subls	r4, r0, r3
20020a68:	b91d      	cbnz	r5, 20020a72 <read_nand+0x2e>
20020a6a:	4630      	mov	r0, r6
20020a6c:	b005      	add	sp, #20
20020a6e:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
20020a72:	f8da 1000 	ldr.w	r1, [sl]
20020a76:	f8db 0000 	ldr.w	r0, [fp]
20020a7a:	42a9      	cmp	r1, r5
20020a7c:	fbb0 fcf1 	udiv	ip, r0, r1
20020a80:	4689      	mov	r9, r1
20020a82:	f101 32ff 	add.w	r2, r1, #4294967295
20020a86:	bf28      	it	cs
20020a88:	46a9      	movcs	r9, r5
20020a8a:	fbb4 f1f1 	udiv	r1, r4, r1
20020a8e:	f10c 3cff 	add.w	ip, ip, #4294967295
20020a92:	fbb4 f0f0 	udiv	r0, r4, r0
20020a96:	e9cd 8801 	strd	r8, r8, [sp, #4]
20020a9a:	f8cd 9000 	str.w	r9, [sp]
20020a9e:	19bb      	adds	r3, r7, r6
20020aa0:	4022      	ands	r2, r4
20020aa2:	ea0c 0101 	and.w	r1, ip, r1
20020aa6:	f005 f81d 	bl	20025ae4 <bbm_read_page>
20020aaa:	4548      	cmp	r0, r9
20020aac:	d1dd      	bne.n	20020a6a <read_nand+0x26>
20020aae:	4406      	add	r6, r0
20020ab0:	1a2d      	subs	r5, r5, r0
20020ab2:	4404      	add	r4, r0
20020ab4:	e7d8      	b.n	20020a68 <read_nand+0x24>
20020ab6:	bf00      	nop
20020ab8:	20006d64 	.word	0x20006d64
20020abc:	20002c04 	.word	0x20002c04
20020ac0:	20002c00 	.word	0x20002c00

20020ac4 <read_sdnand>:
20020ac4:	e92d 41f0 	stmdb	sp!, {r4, r5, r6, r7, r8, lr}
20020ac8:	4616      	mov	r6, r2
20020aca:	4614      	mov	r4, r2
20020acc:	f100 451e 	add.w	r5, r0, #2650800128	@ 0x9e000000
20020ad0:	188f      	adds	r7, r1, r2
20020ad2:	f5b4 5f00 	cmp.w	r4, #8192	@ 0x2000
20020ad6:	eba7 0804 	sub.w	r8, r7, r4
20020ada:	d221      	bcs.n	20020b20 <read_sdnand+0x5c>
20020adc:	f424 77ff 	bic.w	r7, r4, #510	@ 0x1fe
20020ae0:	f027 0701 	bic.w	r7, r7, #1
20020ae4:	f5b7 6f80 	cmp.w	r7, #1024	@ 0x400
20020ae8:	d309      	bcc.n	20020afe <read_sdnand+0x3a>
20020aea:	463a      	mov	r2, r7
20020aec:	4641      	mov	r1, r8
20020aee:	4628      	mov	r0, r5
20020af0:	f001 f8fe 	bl	20021cf0 <sd_read_multi>
20020af4:	4287      	cmp	r7, r0
20020af6:	d11c      	bne.n	20020b32 <read_sdnand+0x6e>
20020af8:	1be4      	subs	r4, r4, r7
20020afa:	443d      	add	r5, r7
20020afc:	44b8      	add	r8, r7
20020afe:	b16c      	cbz	r4, 20020b1c <read_sdnand+0x58>
20020b00:	f44f 7200 	mov.w	r2, #512	@ 0x200
20020b04:	4628      	mov	r0, r5
20020b06:	490f      	ldr	r1, [pc, #60]	@ (20020b44 <read_sdnand+0x80>)
20020b08:	f001 f876 	bl	20021bf8 <sd_read_data>
20020b0c:	f5b0 7f00 	cmp.w	r0, #512	@ 0x200
20020b10:	d10f      	bne.n	20020b32 <read_sdnand+0x6e>
20020b12:	4622      	mov	r2, r4
20020b14:	4640      	mov	r0, r8
20020b16:	490b      	ldr	r1, [pc, #44]	@ (20020b44 <read_sdnand+0x80>)
20020b18:	f009 fff6 	bl	2002ab08 <memcpy>
20020b1c:	4630      	mov	r0, r6
20020b1e:	e009      	b.n	20020b34 <read_sdnand+0x70>
20020b20:	f44f 5200 	mov.w	r2, #8192	@ 0x2000
20020b24:	4641      	mov	r1, r8
20020b26:	4628      	mov	r0, r5
20020b28:	f001 f8e2 	bl	20021cf0 <sd_read_multi>
20020b2c:	f5b0 5f00 	cmp.w	r0, #8192	@ 0x2000
20020b30:	d002      	beq.n	20020b38 <read_sdnand+0x74>
20020b32:	2000      	movs	r0, #0
20020b34:	e8bd 81f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, pc}
20020b38:	f5a4 5400 	sub.w	r4, r4, #8192	@ 0x2000
20020b3c:	f505 5500 	add.w	r5, r5, #8192	@ 0x2000
20020b40:	e7c7      	b.n	20020ad2 <read_sdnand+0xe>
20020b42:	bf00      	nop
20020b44:	20006b60 	.word	0x20006b60

20020b48 <read_sdemmc>:
20020b48:	e92d 43f8 	stmdb	sp!, {r3, r4, r5, r6, r7, r8, r9, lr}
20020b4c:	f100 461e 	add.w	r6, r0, #2650800128	@ 0x9e000000
20020b50:	460d      	mov	r5, r1
20020b52:	4614      	mov	r4, r2
20020b54:	4617      	mov	r7, r2
20020b56:	46b0      	mov	r8, r6
20020b58:	eb02 0901 	add.w	r9, r2, r1
20020b5c:	f5b7 7f00 	cmp.w	r7, #512	@ 0x200
20020b60:	eba9 0107 	sub.w	r1, r9, r7
20020b64:	d218      	bcs.n	20020b98 <read_sdemmc+0x50>
20020b66:	f3c4 0708 	ubfx	r7, r4, #0, #9
20020b6a:	b197      	cbz	r7, 20020b92 <read_sdemmc+0x4a>
20020b6c:	f424 70ff 	bic.w	r0, r4, #510	@ 0x1fe
20020b70:	f020 0001 	bic.w	r0, r0, #1
20020b74:	f44f 7200 	mov.w	r2, #512	@ 0x200
20020b78:	490c      	ldr	r1, [pc, #48]	@ (20020bac <read_sdemmc+0x64>)
20020b7a:	4430      	add	r0, r6
20020b7c:	f000 fe56 	bl	2002182c <emmc_read_data>
20020b80:	f424 70ff 	bic.w	r0, r4, #510	@ 0x1fe
20020b84:	f020 0001 	bic.w	r0, r0, #1
20020b88:	463a      	mov	r2, r7
20020b8a:	4908      	ldr	r1, [pc, #32]	@ (20020bac <read_sdemmc+0x64>)
20020b8c:	4428      	add	r0, r5
20020b8e:	f009 ffbb 	bl	2002ab08 <memcpy>
20020b92:	4620      	mov	r0, r4
20020b94:	e8bd 83f8 	ldmia.w	sp!, {r3, r4, r5, r6, r7, r8, r9, pc}
20020b98:	4640      	mov	r0, r8
20020b9a:	f44f 7200 	mov.w	r2, #512	@ 0x200
20020b9e:	f000 fe45 	bl	2002182c <emmc_read_data>
20020ba2:	f5a7 7700 	sub.w	r7, r7, #512	@ 0x200
20020ba6:	f508 7800 	add.w	r8, r8, #512	@ 0x200
20020baa:	e7d7      	b.n	20020b5c <read_sdemmc+0x14>
20020bac:	20006b60 	.word	0x20006b60

20020bb0 <port_read_page>:
20020bb0:	e92d 47f0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, lr}
20020bb4:	4615      	mov	r5, r2
20020bb6:	460e      	mov	r6, r1
20020bb8:	492a      	ldr	r1, [pc, #168]	@ (20020c64 <port_read_page+0xb4>)
20020bba:	461a      	mov	r2, r3
20020bbc:	e9dd 3c08 	ldrd	r3, ip, [sp, #32]
20020bc0:	680f      	ldr	r7, [r1, #0]
20020bc2:	18e9      	adds	r1, r5, r3
20020bc4:	428f      	cmp	r7, r1
20020bc6:	f8dd e028 	ldr.w	lr, [sp, #40]	@ 0x28
20020bca:	d200      	bcs.n	20020bce <port_read_page+0x1e>
20020bcc:	e7fe      	b.n	20020bcc <port_read_page+0x1c>
20020bce:	4926      	ldr	r1, [pc, #152]	@ (20020c68 <port_read_page+0xb8>)
20020bd0:	f107 0980 	add.w	r9, r7, #128	@ 0x80
20020bd4:	f1b9 0f00 	cmp.w	r9, #0
20020bd8:	6809      	ldr	r1, [r1, #0]
20020bda:	dd17      	ble.n	20020c0c <port_read_page+0x5c>
20020bdc:	4c23      	ldr	r4, [pc, #140]	@ (20020c6c <port_read_page+0xbc>)
20020bde:	6e64      	ldr	r4, [r4, #100]	@ 0x64
20020be0:	f004 081f 	and.w	r8, r4, #31
20020be4:	44c8      	add	r8, r9
20020be6:	f024 041f 	bic.w	r4, r4, #31
20020bea:	f3bf 8f4f 	dsb	sy
20020bee:	f8df a084 	ldr.w	sl, [pc, #132]	@ 20020c74 <port_read_page+0xc4>
20020bf2:	44a0      	add	r8, r4
20020bf4:	f8ca 425c 	str.w	r4, [sl, #604]	@ 0x25c
20020bf8:	3420      	adds	r4, #32
20020bfa:	eba8 0904 	sub.w	r9, r8, r4
20020bfe:	f1b9 0f00 	cmp.w	r9, #0
20020c02:	dcf7      	bgt.n	20020bf4 <port_read_page+0x44>
20020c04:	f3bf 8f4f 	dsb	sy
20020c08:	f3bf 8f6f 	isb	sy
20020c0c:	07c4      	lsls	r4, r0, #31
20020c0e:	d51d      	bpl.n	20020c4c <port_read_page+0x9c>
20020c10:	4c16      	ldr	r4, [pc, #88]	@ (20020c6c <port_read_page+0xbc>)
20020c12:	f894 8083 	ldrb.w	r8, [r4, #131]	@ 0x83
20020c16:	f1b8 0f00 	cmp.w	r8, #0
20020c1a:	d017      	beq.n	20020c4c <port_read_page+0x9c>
20020c1c:	6e64      	ldr	r4, [r4, #100]	@ 0x64
20020c1e:	f504 5880 	add.w	r8, r4, #4096	@ 0x1000
20020c22:	f004 041f 	and.w	r4, r4, #31
20020c26:	f504 6408 	add.w	r4, r4, #2176	@ 0x880
20020c2a:	f028 081f 	bic.w	r8, r8, #31
20020c2e:	f3bf 8f4f 	dsb	sy
20020c32:	f8df 9040 	ldr.w	r9, [pc, #64]	@ 20020c74 <port_read_page+0xc4>
20020c36:	3c20      	subs	r4, #32
20020c38:	2c00      	cmp	r4, #0
20020c3a:	f8c9 825c 	str.w	r8, [r9, #604]	@ 0x25c
20020c3e:	f108 0820 	add.w	r8, r8, #32
20020c42:	dcf8      	bgt.n	20020c36 <port_read_page+0x86>
20020c44:	f3bf 8f4f 	dsb	sy
20020c48:	f3bf 8f6f 	isb	sy
20020c4c:	fb07 5506 	mla	r5, r7, r6, r5
20020c50:	e9cd ce08 	strd	ip, lr, [sp, #32]
20020c54:	fb01 5100 	mla	r1, r1, r0, r5
20020c58:	e8bd 47f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, lr}
20020c5c:	4804      	ldr	r0, [pc, #16]	@ (20020c70 <port_read_page+0xc0>)
20020c5e:	f002 bfbf 	b.w	20023be0 <HAL_NAND_READ_WITHOOB>
20020c62:	bf00      	nop
20020c64:	20002c04 	.word	0x20002c04
20020c68:	20002c00 	.word	0x20002c00
20020c6c:	20006f7c 	.word	0x20006f7c
20020c70:	20006fd0 	.word	0x20006fd0
20020c74:	e000ed00 	.word	0xe000ed00

20020c78 <bbm_get_bb>:
20020c78:	b410      	push	{r4}
20020c7a:	4b1e      	ldr	r3, [pc, #120]	@ (20020cf4 <bbm_get_bb+0x7c>)
20020c7c:	4601      	mov	r1, r0
20020c7e:	6818      	ldr	r0, [r3, #0]
20020c80:	3080      	adds	r0, #128	@ 0x80
20020c82:	2800      	cmp	r0, #0
20020c84:	dd14      	ble.n	20020cb0 <bbm_get_bb+0x38>
20020c86:	4b1c      	ldr	r3, [pc, #112]	@ (20020cf8 <bbm_get_bb+0x80>)
20020c88:	6e5b      	ldr	r3, [r3, #100]	@ 0x64
20020c8a:	f003 021f 	and.w	r2, r3, #31
20020c8e:	4402      	add	r2, r0
20020c90:	f023 031f 	bic.w	r3, r3, #31
20020c94:	f3bf 8f4f 	dsb	sy
20020c98:	4c18      	ldr	r4, [pc, #96]	@ (20020cfc <bbm_get_bb+0x84>)
20020c9a:	441a      	add	r2, r3
20020c9c:	f8c4 325c 	str.w	r3, [r4, #604]	@ 0x25c
20020ca0:	3320      	adds	r3, #32
20020ca2:	1ad0      	subs	r0, r2, r3
20020ca4:	2800      	cmp	r0, #0
20020ca6:	dcf9      	bgt.n	20020c9c <bbm_get_bb+0x24>
20020ca8:	f3bf 8f4f 	dsb	sy
20020cac:	f3bf 8f6f 	isb	sy
20020cb0:	07cb      	lsls	r3, r1, #31
20020cb2:	d51a      	bpl.n	20020cea <bbm_get_bb+0x72>
20020cb4:	4b10      	ldr	r3, [pc, #64]	@ (20020cf8 <bbm_get_bb+0x80>)
20020cb6:	f893 2083 	ldrb.w	r2, [r3, #131]	@ 0x83
20020cba:	b1b2      	cbz	r2, 20020cea <bbm_get_bb+0x72>
20020cbc:	6e5b      	ldr	r3, [r3, #100]	@ 0x64
20020cbe:	f503 5280 	add.w	r2, r3, #4096	@ 0x1000
20020cc2:	f003 031f 	and.w	r3, r3, #31
20020cc6:	f503 6308 	add.w	r3, r3, #2176	@ 0x880
20020cca:	f022 021f 	bic.w	r2, r2, #31
20020cce:	f3bf 8f4f 	dsb	sy
20020cd2:	480a      	ldr	r0, [pc, #40]	@ (20020cfc <bbm_get_bb+0x84>)
20020cd4:	3b20      	subs	r3, #32
20020cd6:	2b00      	cmp	r3, #0
20020cd8:	f8c0 225c 	str.w	r2, [r0, #604]	@ 0x25c
20020cdc:	f102 0220 	add.w	r2, r2, #32
20020ce0:	dcf8      	bgt.n	20020cd4 <bbm_get_bb+0x5c>
20020ce2:	f3bf 8f4f 	dsb	sy
20020ce6:	f3bf 8f6f 	isb	sy
20020cea:	4805      	ldr	r0, [pc, #20]	@ (20020d00 <bbm_get_bb+0x88>)
20020cec:	f85d 4b04 	ldr.w	r4, [sp], #4
20020cf0:	f003 b837 	b.w	20023d62 <HAL_NAND_GET_BADBLK>
20020cf4:	20002c04 	.word	0x20002c04
20020cf8:	20006f7c 	.word	0x20006f7c
20020cfc:	e000ed00 	.word	0xe000ed00
20020d00:	20006fd0 	.word	0x20006fd0

20020d04 <dfu_flash_init>:
20020d04:	e92d 47f0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, lr}
20020d08:	b08c      	sub	sp, #48	@ 0x30
20020d0a:	f001 fff3 	bl	20022cf4 <HAL_HPAON_EnableXT48>
20020d0e:	2101      	movs	r1, #1
20020d10:	2000      	movs	r0, #0
20020d12:	f004 fa91 	bl	20025238 <HAL_RCC_HCPU_ClockSelect>
20020d16:	2101      	movs	r1, #1
20020d18:	200c      	movs	r0, #12
20020d1a:	f004 fa8d 	bl	20025238 <HAL_RCC_HCPU_ClockSelect>
20020d1e:	2001      	movs	r0, #1
20020d20:	f004 f980 	bl	20025024 <HAL_PMU_EnableDLL>
20020d24:	4fa3      	ldr	r7, [pc, #652]	@ (20020fb4 <dfu_flash_init+0x2b0>)
20020d26:	2090      	movs	r0, #144	@ 0x90
20020d28:	f004 fc07 	bl	2002553a <HAL_RCC_HCPU_ConfigHCLK>
20020d2c:	2000      	movs	r0, #0
20020d2e:	f001 fa58 	bl	200221e2 <HAL_Delay_us>
20020d32:	683b      	ldr	r3, [r7, #0]
20020d34:	4ca0      	ldr	r4, [pc, #640]	@ (20020fb8 <dfu_flash_init+0x2b4>)
20020d36:	3b01      	subs	r3, #1
20020d38:	2b05      	cmp	r3, #5
20020d3a:	f200 812a 	bhi.w	20020f92 <dfu_flash_init+0x28e>
20020d3e:	e8df f013 	tbh	[pc, r3, lsl #1]
20020d42:	0006      	.short	0x0006
20020d44:	007d0006 	.word	0x007d0006
20020d48:	0105007d 	.word	0x0105007d
20020d4c:	0119      	.short	0x0119
20020d4e:	489b      	ldr	r0, [pc, #620]	@ (20020fbc <dfu_flash_init+0x2b8>)
20020d50:	f004 fa42 	bl	200251d8 <HAL_RCC_HCPU_EnableDLL2>
20020d54:	4e9a      	ldr	r6, [pc, #616]	@ (20020fc0 <dfu_flash_init+0x2bc>)
20020d56:	2006      	movs	r0, #6
20020d58:	f001 f95e 	bl	20022018 <BSP_SetFlash1DIV>
20020d5c:	ad02      	add	r5, sp, #8
20020d5e:	2102      	movs	r1, #2
20020d60:	2004      	movs	r0, #4
20020d62:	f004 fa69 	bl	20025238 <HAL_RCC_HCPU_ClockSelect>
20020d66:	ce0f      	ldmia	r6!, {r0, r1, r2, r3}
20020d68:	c50f      	stmia	r5!, {r0, r1, r2, r3}
20020d6a:	6833      	ldr	r3, [r6, #0]
20020d6c:	2210      	movs	r2, #16
20020d6e:	602b      	str	r3, [r5, #0]
20020d70:	2100      	movs	r1, #0
20020d72:	a808      	add	r0, sp, #32
20020d74:	f009 feae 	bl	2002aad4 <memset>
20020d78:	4b92      	ldr	r3, [pc, #584]	@ (20020fc4 <dfu_flash_init+0x2c0>)
20020d7a:	4d93      	ldr	r5, [pc, #588]	@ (20020fc8 <dfu_flash_init+0x2c4>)
20020d7c:	9307      	str	r3, [sp, #28]
20020d7e:	2332      	movs	r3, #50	@ 0x32
20020d80:	f88d 3024 	strb.w	r3, [sp, #36]	@ 0x24
20020d84:	2301      	movs	r3, #1
20020d86:	f885 3045 	strb.w	r3, [r5, #69]	@ 0x45
20020d8a:	2300      	movs	r3, #0
20020d8c:	9303      	str	r3, [sp, #12]
20020d8e:	683b      	ldr	r3, [r7, #0]
20020d90:	2b01      	cmp	r3, #1
20020d92:	d14e      	bne.n	20020e32 <dfu_flash_init+0x12e>
20020d94:	f7ff fabc 	bl	20020310 <board_pinmux_mpi1_puya_base>
20020d98:	f001 f932 	bl	20022000 <BSP_GetFlash1DIV>
20020d9c:	4a8b      	ldr	r2, [pc, #556]	@ (20020fcc <dfu_flash_init+0x2c8>)
20020d9e:	9000      	str	r0, [sp, #0]
20020da0:	ab07      	add	r3, sp, #28
20020da2:	4889      	ldr	r0, [pc, #548]	@ (20020fc8 <dfu_flash_init+0x2c4>)
20020da4:	a902      	add	r1, sp, #8
20020da6:	f003 f9b3 	bl	20024110 <HAL_FLASH_Init>
20020daa:	683e      	ldr	r6, [r7, #0]
20020dac:	2e01      	cmp	r6, #1
20020dae:	d10d      	bne.n	20020dcc <dfu_flash_init+0xc8>
20020db0:	6c28      	ldr	r0, [r5, #64]	@ 0x40
20020db2:	4b87      	ldr	r3, [pc, #540]	@ (20020fd0 <dfu_flash_init+0x2cc>)
20020db4:	1ac3      	subs	r3, r0, r3
20020db6:	4258      	negs	r0, r3
20020db8:	4158      	adcs	r0, r3
20020dba:	f7ff faca 	bl	20020352 <board_pinmux_mpi1_puya_ext>
20020dbe:	4631      	mov	r1, r6
20020dc0:	4881      	ldr	r0, [pc, #516]	@ (20020fc8 <dfu_flash_init+0x2c4>)
20020dc2:	f002 fc02 	bl	200235ca <HAL_FLASH_SET_QUAL_SPI>
20020dc6:	2302      	movs	r3, #2
20020dc8:	f885 3028 	strb.w	r3, [r5, #40]	@ 0x28
20020dcc:	4b81      	ldr	r3, [pc, #516]	@ (20020fd4 <dfu_flash_init+0x2d0>)
20020dce:	4a82      	ldr	r2, [pc, #520]	@ (20020fd8 <dfu_flash_init+0x2d4>)
20020dd0:	6023      	str	r3, [r4, #0]
20020dd2:	4b82      	ldr	r3, [pc, #520]	@ (20020fdc <dfu_flash_init+0x2d8>)
20020dd4:	601a      	str	r2, [r3, #0]
20020dd6:	4b82      	ldr	r3, [pc, #520]	@ (20020fe0 <dfu_flash_init+0x2dc>)
20020dd8:	4a82      	ldr	r2, [pc, #520]	@ (20020fe4 <dfu_flash_init+0x2e0>)
20020dda:	601a      	str	r2, [r3, #0]
20020ddc:	4b82      	ldr	r3, [pc, #520]	@ (20020fe8 <dfu_flash_init+0x2e4>)
20020dde:	6caa      	ldr	r2, [r5, #72]	@ 0x48
20020de0:	601a      	str	r2, [r3, #0]
20020de2:	4b82      	ldr	r3, [pc, #520]	@ (20020fec <dfu_flash_init+0x2e8>)
20020de4:	601d      	str	r5, [r3, #0]
20020de6:	2505      	movs	r5, #5
20020de8:	f8df 8204 	ldr.w	r8, [pc, #516]	@ 20020ff0 <dfu_flash_init+0x2ec>
20020dec:	4e7e      	ldr	r6, [pc, #504]	@ (20020fe8 <dfu_flash_init+0x2e4>)
20020dee:	f8df 9238 	ldr.w	r9, [pc, #568]	@ 20021028 <dfu_flash_init+0x324>
20020df2:	6823      	ldr	r3, [r4, #0]
20020df4:	f642 4210 	movw	r2, #11280	@ 0x2c10
20020df8:	497d      	ldr	r1, [pc, #500]	@ (20020ff0 <dfu_flash_init+0x2ec>)
20020dfa:	6830      	ldr	r0, [r6, #0]
20020dfc:	4798      	blx	r3
20020dfe:	f8d8 3000 	ldr.w	r3, [r8]
20020e02:	454b      	cmp	r3, r9
20020e04:	f040 80c9 	bne.w	20020f9a <dfu_flash_init+0x296>
20020e08:	683b      	ldr	r3, [r7, #0]
20020e0a:	2b04      	cmp	r3, #4
20020e0c:	f040 808e 	bne.w	20020f2c <dfu_flash_init+0x228>
20020e10:	f8d8 30a4 	ldr.w	r3, [r8, #164]	@ 0xa4
20020e14:	1e5a      	subs	r2, r3, #1
20020e16:	3203      	adds	r2, #3
20020e18:	f200 8088 	bhi.w	20020f2c <dfu_flash_init+0x228>
20020e1c:	4a75      	ldr	r2, [pc, #468]	@ (20020ff4 <dfu_flash_init+0x2f0>)
20020e1e:	4974      	ldr	r1, [pc, #464]	@ (20020ff0 <dfu_flash_init+0x2ec>)
20020e20:	6013      	str	r3, [r2, #0]
20020e22:	f642 4210 	movw	r2, #11280	@ 0x2c10
20020e26:	6823      	ldr	r3, [r4, #0]
20020e28:	6830      	ldr	r0, [r6, #0]
20020e2a:	b00c      	add	sp, #48	@ 0x30
20020e2c:	e8bd 47f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, lr}
20020e30:	4718      	bx	r3
20020e32:	f7ff fabd 	bl	200203b0 <board_pinmux_mpi1_gd>
20020e36:	2302      	movs	r3, #2
20020e38:	9303      	str	r3, [sp, #12]
20020e3a:	e7ad      	b.n	20020d98 <dfu_flash_init+0x94>
20020e3c:	485f      	ldr	r0, [pc, #380]	@ (20020fbc <dfu_flash_init+0x2b8>)
20020e3e:	f004 f9cb 	bl	200251d8 <HAL_RCC_HCPU_EnableDLL2>
20020e42:	4e6d      	ldr	r6, [pc, #436]	@ (20020ff8 <dfu_flash_init+0x2f4>)
20020e44:	2006      	movs	r0, #6
20020e46:	f001 f8ed 	bl	20022024 <BSP_SetFlash2DIV>
20020e4a:	ad02      	add	r5, sp, #8
20020e4c:	2102      	movs	r1, #2
20020e4e:	2006      	movs	r0, #6
20020e50:	f004 f9f2 	bl	20025238 <HAL_RCC_HCPU_ClockSelect>
20020e54:	ce0f      	ldmia	r6!, {r0, r1, r2, r3}
20020e56:	c50f      	stmia	r5!, {r0, r1, r2, r3}
20020e58:	f8d7 8000 	ldr.w	r8, [r7]
20020e5c:	6833      	ldr	r3, [r6, #0]
20020e5e:	f1b8 0a03 	subs.w	sl, r8, #3
20020e62:	602b      	str	r3, [r5, #0]
20020e64:	f04f 0210 	mov.w	r2, #16
20020e68:	f04f 0100 	mov.w	r1, #0
20020e6c:	a808      	add	r0, sp, #32
20020e6e:	bf18      	it	ne
20020e70:	f04f 0a01 	movne.w	sl, #1
20020e74:	f009 fe2e 	bl	2002aad4 <memset>
20020e78:	4b60      	ldr	r3, [pc, #384]	@ (20020ffc <dfu_flash_init+0x2f8>)
20020e7a:	2601      	movs	r6, #1
20020e7c:	9307      	str	r3, [sp, #28]
20020e7e:	2333      	movs	r3, #51	@ 0x33
20020e80:	960a      	str	r6, [sp, #40]	@ 0x28
20020e82:	f88d 3024 	strb.w	r3, [sp, #36]	@ 0x24
20020e86:	f7ff fad6 	bl	20020436 <board_pinmux_mpi2>
20020e8a:	2302      	movs	r3, #2
20020e8c:	f1b8 0f03 	cmp.w	r8, #3
20020e90:	4d4d      	ldr	r5, [pc, #308]	@ (20020fc8 <dfu_flash_init+0x2c4>)
20020e92:	9303      	str	r3, [sp, #12]
20020e94:	d04d      	beq.n	20020f32 <dfu_flash_init+0x22e>
20020e96:	4b5a      	ldr	r3, [pc, #360]	@ (20021000 <dfu_flash_init+0x2fc>)
20020e98:	9606      	str	r6, [sp, #24]
20020e9a:	6023      	str	r3, [r4, #0]
20020e9c:	9b04      	ldr	r3, [sp, #16]
20020e9e:	f103 43a0 	add.w	r3, r3, #1342177280	@ 0x50000000
20020ea2:	9304      	str	r3, [sp, #16]
20020ea4:	4b57      	ldr	r3, [pc, #348]	@ (20021004 <dfu_flash_init+0x300>)
20020ea6:	672b      	str	r3, [r5, #112]	@ 0x70
20020ea8:	f04f 0901 	mov.w	r9, #1
20020eac:	2000      	movs	r0, #0
20020eae:	f001 f998 	bl	200221e2 <HAL_Delay_us>
20020eb2:	f885 9099 	strb.w	r9, [r5, #153]	@ 0x99
20020eb6:	f885 a098 	strb.w	sl, [r5, #152]	@ 0x98
20020eba:	f001 f8a7 	bl	2002200c <BSP_GetFlash2DIV>
20020ebe:	4a52      	ldr	r2, [pc, #328]	@ (20021008 <dfu_flash_init+0x304>)
20020ec0:	9000      	str	r0, [sp, #0]
20020ec2:	ab07      	add	r3, sp, #28
20020ec4:	4851      	ldr	r0, [pc, #324]	@ (2002100c <dfu_flash_init+0x308>)
20020ec6:	a902      	add	r1, sp, #8
20020ec8:	f003 f922 	bl	20024110 <HAL_FLASH_Init>
20020ecc:	4e4f      	ldr	r6, [pc, #316]	@ (2002100c <dfu_flash_init+0x308>)
20020ece:	bb98      	cbnz	r0, 20020f38 <dfu_flash_init+0x234>
20020ed0:	f1b8 0f03 	cmp.w	r8, #3
20020ed4:	d033      	beq.n	20020f3e <dfu_flash_init+0x23a>
20020ed6:	4630      	mov	r0, r6
20020ed8:	f002 fe77 	bl	20023bca <HAL_NAND_PAGE_SIZE>
20020edc:	f8df a114 	ldr.w	sl, [pc, #276]	@ 20020ff4 <dfu_flash_init+0x2f0>
20020ee0:	f8df 8148 	ldr.w	r8, [pc, #328]	@ 2002102c <dfu_flash_init+0x328>
20020ee4:	f8ca 0000 	str.w	r0, [sl]
20020ee8:	4630      	mov	r0, r6
20020eea:	f002 ff2e 	bl	20023d4a <HAL_NAND_BLOCK_SIZE>
20020eee:	4649      	mov	r1, r9
20020ef0:	f8c8 0000 	str.w	r0, [r8]
20020ef4:	4630      	mov	r0, r6
20020ef6:	f885 9082 	strb.w	r9, [r5, #130]	@ 0x82
20020efa:	f002 fd26 	bl	2002394a <HAL_NAND_CONF_ECC>
20020efe:	f8da 0000 	ldr.w	r0, [sl]
20020f02:	f005 f8d5 	bl	200260b0 <bbm_set_page_size>
20020f06:	f8d8 0000 	ldr.w	r0, [r8]
20020f0a:	f005 f8d7 	bl	200260bc <bbm_set_blk_size>
20020f0e:	4940      	ldr	r1, [pc, #256]	@ (20021010 <dfu_flash_init+0x30c>)
20020f10:	f8d5 00a0 	ldr.w	r0, [r5, #160]	@ 0xa0
20020f14:	f004 ff6e 	bl	20025df4 <sif_bbm_init>
20020f18:	4b33      	ldr	r3, [pc, #204]	@ (20020fe8 <dfu_flash_init+0x2e4>)
20020f1a:	f8d5 209c 	ldr.w	r2, [r5, #156]	@ 0x9c
20020f1e:	601a      	str	r2, [r3, #0]
20020f20:	4b32      	ldr	r3, [pc, #200]	@ (20020fec <dfu_flash_init+0x2e8>)
20020f22:	601e      	str	r6, [r3, #0]
20020f24:	6823      	ldr	r3, [r4, #0]
20020f26:	2b00      	cmp	r3, #0
20020f28:	f47f af5d 	bne.w	20020de6 <dfu_flash_init+0xe2>
20020f2c:	b00c      	add	sp, #48	@ 0x30
20020f2e:	e8bd 87f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, pc}
20020f32:	4b28      	ldr	r3, [pc, #160]	@ (20020fd4 <dfu_flash_init+0x2d0>)
20020f34:	6023      	str	r3, [r4, #0]
20020f36:	e7b7      	b.n	20020ea8 <dfu_flash_init+0x1a4>
20020f38:	f1b8 0f03 	cmp.w	r8, #3
20020f3c:	d1ec      	bne.n	20020f18 <dfu_flash_init+0x214>
20020f3e:	4b27      	ldr	r3, [pc, #156]	@ (20020fdc <dfu_flash_init+0x2d8>)
20020f40:	4a25      	ldr	r2, [pc, #148]	@ (20020fd8 <dfu_flash_init+0x2d4>)
20020f42:	601a      	str	r2, [r3, #0]
20020f44:	4b26      	ldr	r3, [pc, #152]	@ (20020fe0 <dfu_flash_init+0x2dc>)
20020f46:	4a27      	ldr	r2, [pc, #156]	@ (20020fe4 <dfu_flash_init+0x2e0>)
20020f48:	601a      	str	r2, [r3, #0]
20020f4a:	e7e5      	b.n	20020f18 <dfu_flash_init+0x214>
20020f4c:	481b      	ldr	r0, [pc, #108]	@ (20020fbc <dfu_flash_init+0x2b8>)
20020f4e:	f004 f943 	bl	200251d8 <HAL_RCC_HCPU_EnableDLL2>
20020f52:	f7ff fa97 	bl	20020484 <board_pinmux_sd>
20020f56:	f000 fd53 	bl	20021a00 <sdmmc1_sdnand>
20020f5a:	2801      	cmp	r0, #1
20020f5c:	d001      	beq.n	20020f62 <dfu_flash_init+0x25e>
20020f5e:	f7ff f9a7 	bl	200202b0 <boot_error>
20020f62:	4b2c      	ldr	r3, [pc, #176]	@ (20021014 <dfu_flash_init+0x310>)
20020f64:	4a2c      	ldr	r2, [pc, #176]	@ (20021018 <dfu_flash_init+0x314>)
20020f66:	6023      	str	r3, [r4, #0]
20020f68:	4b1f      	ldr	r3, [pc, #124]	@ (20020fe8 <dfu_flash_init+0x2e4>)
20020f6a:	601a      	str	r2, [r3, #0]
20020f6c:	2200      	movs	r2, #0
20020f6e:	4b1f      	ldr	r3, [pc, #124]	@ (20020fec <dfu_flash_init+0x2e8>)
20020f70:	601a      	str	r2, [r3, #0]
20020f72:	e738      	b.n	20020de6 <dfu_flash_init+0xe2>
20020f74:	4811      	ldr	r0, [pc, #68]	@ (20020fbc <dfu_flash_init+0x2b8>)
20020f76:	f004 f92f 	bl	200251d8 <HAL_RCC_HCPU_EnableDLL2>
20020f7a:	f7ff fa83 	bl	20020484 <board_pinmux_sd>
20020f7e:	f000 fb2f 	bl	200215e0 <sdio_emmc_init>
20020f82:	4b26      	ldr	r3, [pc, #152]	@ (2002101c <dfu_flash_init+0x318>)
20020f84:	6018      	str	r0, [r3, #0]
20020f86:	b110      	cbz	r0, 20020f8e <dfu_flash_init+0x28a>
20020f88:	b2c0      	uxtb	r0, r0
20020f8a:	f7ff f991 	bl	200202b0 <boot_error>
20020f8e:	4b24      	ldr	r3, [pc, #144]	@ (20021020 <dfu_flash_init+0x31c>)
20020f90:	e7e8      	b.n	20020f64 <dfu_flash_init+0x260>
20020f92:	2053      	movs	r0, #83	@ 0x53
20020f94:	f7ff f98c 	bl	200202b0 <boot_error>
20020f98:	e7c4      	b.n	20020f24 <dfu_flash_init+0x220>
20020f9a:	4822      	ldr	r0, [pc, #136]	@ (20021024 <dfu_flash_init+0x320>)
20020f9c:	f001 f921 	bl	200221e2 <HAL_Delay_us>
20020fa0:	3d01      	subs	r5, #1
20020fa2:	f47f af26 	bne.w	20020df2 <dfu_flash_init+0xee>
20020fa6:	2043      	movs	r0, #67	@ 0x43
20020fa8:	b00c      	add	sp, #48	@ 0x30
20020faa:	e8bd 47f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, lr}
20020fae:	f7ff b97f 	b.w	200202b0 <boot_error>
20020fb2:	bf00      	nop
20020fb4:	20009fd0 	.word	0x20009fd0
20020fb8:	20006d70 	.word	0x20006d70
20020fbc:	112a8800 	.word	0x112a8800
20020fc0:	2002abd8 	.word	0x2002abd8
20020fc4:	50081008 	.word	0x50081008
20020fc8:	20006f7c 	.word	0x20006f7c
20020fcc:	20006d74 	.word	0x20006d74
20020fd0:	00176085 	.word	0x00176085
20020fd4:	20020a31 	.word	0x20020a31
20020fd8:	200209a5 	.word	0x200209a5
20020fdc:	20006d6c 	.word	0x20006d6c
20020fe0:	20006d68 	.word	0x20006d68
20020fe4:	20020949 	.word	0x20020949
20020fe8:	20006d60 	.word	0x20006d60
20020fec:	20006d64 	.word	0x20006d64
20020ff0:	200073c0 	.word	0x200073c0
20020ff4:	20002c04 	.word	0x20002c04
20020ff8:	2002abec 	.word	0x2002abec
20020ffc:	5008101c 	.word	0x5008101c
20021000:	20020a45 	.word	0x20020a45
20021004:	20005ae0 	.word	0x20005ae0
20021008:	20006ddc 	.word	0x20006ddc
2002100c:	20006fd0 	.word	0x20006fd0
20021010:	20004a60 	.word	0x20004a60
20021014:	20020ac5 	.word	0x20020ac5
20021018:	62001000 	.word	0x62001000
2002101c:	20004a5c 	.word	0x20004a5c
20021020:	20020b49 	.word	0x20020b49
20021024:	000f4240 	.word	0x000f4240
20021028:	53454346 	.word	0x53454346
2002102c:	20002c00 	.word	0x20002c00

20021030 <sifli_hw_efuse_read_bank>:
20021030:	2803      	cmp	r0, #3
20021032:	b508      	push	{r3, lr}
20021034:	d80c      	bhi.n	20021050 <sifli_hw_efuse_read_bank+0x20>
20021036:	0200      	lsls	r0, r0, #8
20021038:	2220      	movs	r2, #32
2002103a:	4907      	ldr	r1, [pc, #28]	@ (20021058 <sifli_hw_efuse_read_bank+0x28>)
2002103c:	f400 407f 	and.w	r0, r0, #65280	@ 0xff00
20021040:	f001 fdd2 	bl	20022be8 <HAL_EFUSE_Read>
20021044:	2800      	cmp	r0, #0
20021046:	bf0c      	ite	eq
20021048:	f06f 0001 	mvneq.w	r0, #1
2002104c:	2000      	movne	r0, #0
2002104e:	bd08      	pop	{r3, pc}
20021050:	f04f 30ff 	mov.w	r0, #4294967295
20021054:	e7fb      	b.n	2002104e <sifli_hw_efuse_read_bank+0x1e>
20021056:	bf00      	nop
20021058:	20007340 	.word	0x20007340

2002105c <sifli_hw_efuse_read>:
2002105c:	b513      	push	{r0, r1, r4, lr}
2002105e:	3801      	subs	r0, #1
20021060:	460c      	mov	r4, r1
20021062:	2803      	cmp	r0, #3
20021064:	d81e      	bhi.n	200210a4 <sifli_hw_efuse_read+0x48>
20021066:	e8df f000 	tbb	[pc, r0]
2002106a:	0c02      	.short	0x0c02
2002106c:	1009      	.short	0x1009
2002106e:	2210      	movs	r2, #16
20021070:	2000      	movs	r0, #0
20021072:	b002      	add	sp, #8
20021074:	e8bd 4010 	ldmia.w	sp!, {r4, lr}
20021078:	f001 bdb6 	b.w	20022be8 <HAL_EFUSE_Read>
2002107c:	2208      	movs	r2, #8
2002107e:	2080      	movs	r0, #128	@ 0x80
20021080:	e7f7      	b.n	20021072 <sifli_hw_efuse_read+0x16>
20021082:	2220      	movs	r2, #32
20021084:	f44f 7040 	mov.w	r0, #768	@ 0x300
20021088:	e7f3      	b.n	20021072 <sifli_hw_efuse_read+0x16>
2002108a:	2204      	movs	r2, #4
2002108c:	20c0      	movs	r0, #192	@ 0xc0
2002108e:	eb0d 0102 	add.w	r1, sp, r2
20021092:	f001 fda9 	bl	20022be8 <HAL_EFUSE_Read>
20021096:	2804      	cmp	r0, #4
20021098:	d104      	bne.n	200210a4 <sifli_hw_efuse_read+0x48>
2002109a:	2001      	movs	r0, #1
2002109c:	9b01      	ldr	r3, [sp, #4]
2002109e:	7023      	strb	r3, [r4, #0]
200210a0:	b002      	add	sp, #8
200210a2:	bd10      	pop	{r4, pc}
200210a4:	2000      	movs	r0, #0
200210a6:	e7fb      	b.n	200210a0 <sifli_hw_efuse_read+0x44>

200210a8 <sifli_hw_init_xip_key>:
200210a8:	b538      	push	{r3, r4, r5, lr}
200210aa:	4605      	mov	r5, r0
200210ac:	4c0f      	ldr	r4, [pc, #60]	@ (200210ec <sifli_hw_init_xip_key+0x44>)
200210ae:	2210      	movs	r2, #16
200210b0:	68e3      	ldr	r3, [r4, #12]
200210b2:	490f      	ldr	r1, [pc, #60]	@ (200210f0 <sifli_hw_init_xip_key+0x48>)
200210b4:	f043 0301 	orr.w	r3, r3, #1
200210b8:	60e3      	str	r3, [r4, #12]
200210ba:	2001      	movs	r0, #1
200210bc:	f7ff ffce 	bl	2002105c <sifli_hw_efuse_read>
200210c0:	2220      	movs	r2, #32
200210c2:	2100      	movs	r1, #0
200210c4:	480b      	ldr	r0, [pc, #44]	@ (200210f4 <sifli_hw_init_xip_key+0x4c>)
200210c6:	f009 fd05 	bl	2002aad4 <memset>
200210ca:	2302      	movs	r3, #2
200210cc:	2120      	movs	r1, #32
200210ce:	4a08      	ldr	r2, [pc, #32]	@ (200210f0 <sifli_hw_init_xip_key+0x48>)
200210d0:	2000      	movs	r0, #0
200210d2:	f001 f8ff 	bl	200222d4 <HAL_AES_init>
200210d6:	2320      	movs	r3, #32
200210d8:	4629      	mov	r1, r5
200210da:	2000      	movs	r0, #0
200210dc:	4a05      	ldr	r2, [pc, #20]	@ (200210f4 <sifli_hw_init_xip_key+0x4c>)
200210de:	f001 f93f 	bl	20022360 <HAL_AES_run>
200210e2:	68e3      	ldr	r3, [r4, #12]
200210e4:	f023 0301 	bic.w	r3, r3, #1
200210e8:	60e3      	str	r3, [r4, #12]
200210ea:	bd38      	pop	{r3, r4, r5, pc}
200210ec:	5000b000 	.word	0x5000b000
200210f0:	20007370 	.word	0x20007370
200210f4:	20007320 	.word	0x20007320

200210f8 <sifli_hw_dec_key>:
200210f8:	b538      	push	{r3, r4, r5, lr}
200210fa:	4604      	mov	r4, r0
200210fc:	460d      	mov	r5, r1
200210fe:	2210      	movs	r2, #16
20021100:	4908      	ldr	r1, [pc, #32]	@ (20021124 <sifli_hw_dec_key+0x2c>)
20021102:	2001      	movs	r0, #1
20021104:	f7ff ffaa 	bl	2002105c <sifli_hw_efuse_read>
20021108:	2302      	movs	r3, #2
2002110a:	2120      	movs	r1, #32
2002110c:	4a05      	ldr	r2, [pc, #20]	@ (20021124 <sifli_hw_dec_key+0x2c>)
2002110e:	2000      	movs	r0, #0
20021110:	f001 f8e0 	bl	200222d4 <HAL_AES_init>
20021114:	2320      	movs	r3, #32
20021116:	462a      	mov	r2, r5
20021118:	4621      	mov	r1, r4
2002111a:	2000      	movs	r0, #0
2002111c:	f001 f920 	bl	20022360 <HAL_AES_run>
20021120:	2000      	movs	r0, #0
20021122:	bd38      	pop	{r3, r4, r5, pc}
20021124:	20007370 	.word	0x20007370

20021128 <dfu_get_counter>:
20021128:	b538      	push	{r3, r4, r5, lr}
2002112a:	4d0a      	ldr	r5, [pc, #40]	@ (20021154 <dfu_get_counter+0x2c>)
2002112c:	4604      	mov	r4, r0
2002112e:	2208      	movs	r2, #8
20021130:	4629      	mov	r1, r5
20021132:	2003      	movs	r0, #3
20021134:	f7ff ff92 	bl	2002105c <sifli_hw_efuse_read>
20021138:	2300      	movs	r3, #0
2002113a:	e9c5 3302 	strd	r3, r3, [r5, #8]
2002113e:	230f      	movs	r3, #15
20021140:	0924      	lsrs	r4, r4, #4
20021142:	b12c      	cbz	r4, 20021150 <dfu_get_counter+0x28>
20021144:	54ec      	strb	r4, [r5, r3]
20021146:	3b01      	subs	r3, #1
20021148:	2b0b      	cmp	r3, #11
2002114a:	ea4f 2414 	mov.w	r4, r4, lsr #8
2002114e:	d1f8      	bne.n	20021142 <dfu_get_counter+0x1a>
20021150:	4800      	ldr	r0, [pc, #0]	@ (20021154 <dfu_get_counter+0x2c>)
20021152:	bd38      	pop	{r3, r4, r5, pc}
20021154:	20007360 	.word	0x20007360

20021158 <sifli_hw_dec>:
20021158:	e92d 47f0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, lr}
2002115c:	4680      	mov	r8, r0
2002115e:	4689      	mov	r9, r1
20021160:	4692      	mov	sl, r2
20021162:	2100      	movs	r1, #0
20021164:	f44f 7200 	mov.w	r2, #512	@ 0x200
20021168:	4814      	ldr	r0, [pc, #80]	@ (200211bc <sifli_hw_dec+0x64>)
2002116a:	461e      	mov	r6, r3
2002116c:	9f08      	ldr	r7, [sp, #32]
2002116e:	2400      	movs	r4, #0
20021170:	f009 fcb0 	bl	2002aad4 <memset>
20021174:	42a6      	cmp	r6, r4
20021176:	d802      	bhi.n	2002117e <sifli_hw_dec+0x26>
20021178:	4620      	mov	r0, r4
2002117a:	e8bd 87f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, pc}
2002117e:	1b35      	subs	r5, r6, r4
20021180:	f5b5 7f00 	cmp.w	r5, #512	@ 0x200
20021184:	bf28      	it	cs
20021186:	f44f 7500 	movcs.w	r5, #512	@ 0x200
2002118a:	eb09 0104 	add.w	r1, r9, r4
2002118e:	462a      	mov	r2, r5
20021190:	480a      	ldr	r0, [pc, #40]	@ (200211bc <sifli_hw_dec+0x64>)
20021192:	f009 fcb9 	bl	2002ab08 <memcpy>
20021196:	19e0      	adds	r0, r4, r7
20021198:	f7ff ffc6 	bl	20021128 <dfu_get_counter>
2002119c:	2301      	movs	r3, #1
2002119e:	4602      	mov	r2, r0
200211a0:	2120      	movs	r1, #32
200211a2:	4640      	mov	r0, r8
200211a4:	f001 f896 	bl	200222d4 <HAL_AES_init>
200211a8:	eb0a 0204 	add.w	r2, sl, r4
200211ac:	462b      	mov	r3, r5
200211ae:	2000      	movs	r0, #0
200211b0:	4902      	ldr	r1, [pc, #8]	@ (200211bc <sifli_hw_dec+0x64>)
200211b2:	f001 f8d5 	bl	20022360 <HAL_AES_run>
200211b6:	442c      	add	r4, r5
200211b8:	e7dc      	b.n	20021174 <sifli_hw_dec+0x1c>
200211ba:	bf00      	nop
200211bc:	20007120 	.word	0x20007120

200211c0 <update_sec_flash>:
200211c0:	b510      	push	{r4, lr}
200211c2:	4604      	mov	r4, r0
200211c4:	4b16      	ldr	r3, [pc, #88]	@ (20021220 <update_sec_flash+0x60>)
200211c6:	f44f 5140 	mov.w	r1, #12288	@ 0x3000
200211ca:	681b      	ldr	r3, [r3, #0]
200211cc:	f04f 5090 	mov.w	r0, #301989888	@ 0x12000000
200211d0:	4798      	blx	r3
200211d2:	4b14      	ldr	r3, [pc, #80]	@ (20021224 <update_sec_flash+0x64>)
200211d4:	f642 4210 	movw	r2, #11280	@ 0x2c10
200211d8:	4621      	mov	r1, r4
200211da:	681b      	ldr	r3, [r3, #0]
200211dc:	f04f 5090 	mov.w	r0, #301989888	@ 0x12000000
200211e0:	4798      	blx	r3
200211e2:	f3bf 8f4f 	dsb	sy
200211e6:	f04f 5390 	mov.w	r3, #301989888	@ 0x12000000
200211ea:	4a0f      	ldr	r2, [pc, #60]	@ (20021228 <update_sec_flash+0x68>)
200211ec:	490f      	ldr	r1, [pc, #60]	@ (2002122c <update_sec_flash+0x6c>)
200211ee:	f8c2 325c 	str.w	r3, [r2, #604]	@ 0x25c
200211f2:	3320      	adds	r3, #32
200211f4:	428b      	cmp	r3, r1
200211f6:	d1fa      	bne.n	200211ee <update_sec_flash+0x2e>
200211f8:	f3bf 8f4f 	dsb	sy
200211fc:	f3bf 8f6f 	isb	sy
20021200:	f3bf 8f4f 	dsb	sy
20021204:	f04f 5390 	mov.w	r3, #301989888	@ 0x12000000
20021208:	4908      	ldr	r1, [pc, #32]	@ (2002122c <update_sec_flash+0x6c>)
2002120a:	f8c2 3258 	str.w	r3, [r2, #600]	@ 0x258
2002120e:	3320      	adds	r3, #32
20021210:	428b      	cmp	r3, r1
20021212:	d1fa      	bne.n	2002120a <update_sec_flash+0x4a>
20021214:	f3bf 8f4f 	dsb	sy
20021218:	f3bf 8f6f 	isb	sy
2002121c:	bd10      	pop	{r4, pc}
2002121e:	bf00      	nop
20021220:	20006d68 	.word	0x20006d68
20021224:	20006d6c 	.word	0x20006d6c
20021228:	e000ed00 	.word	0xe000ed00
2002122c:	12003000 	.word	0x12003000

20021230 <boot_ram>:
20021230:	4b05      	ldr	r3, [pc, #20]	@ (20021248 <boot_ram+0x18>)
20021232:	b082      	sub	sp, #8
20021234:	6b9b      	ldr	r3, [r3, #56]	@ 0x38
20021236:	9301      	str	r3, [sp, #4]
20021238:	9b01      	ldr	r3, [sp, #4]
2002123a:	b113      	cbz	r3, 20021242 <boot_ram+0x12>
2002123c:	9b01      	ldr	r3, [sp, #4]
2002123e:	b002      	add	sp, #8
20021240:	4718      	bx	r3
20021242:	b002      	add	sp, #8
20021244:	4770      	bx	lr
20021246:	bf00      	nop
20021248:	500c0000 	.word	0x500c0000

2002124c <is_addr_in_nor>:
2002124c:	4b09      	ldr	r3, [pc, #36]	@ (20021274 <is_addr_in_nor+0x28>)
2002124e:	4602      	mov	r2, r0
20021250:	681b      	ldr	r3, [r3, #0]
20021252:	b163      	cbz	r3, 2002126e <is_addr_in_nor+0x22>
20021254:	f893 002b 	ldrb.w	r0, [r3, #43]	@ 0x2b
20021258:	b948      	cbnz	r0, 2002126e <is_addr_in_nor+0x22>
2002125a:	6919      	ldr	r1, [r3, #16]
2002125c:	4291      	cmp	r1, r2
2002125e:	d807      	bhi.n	20021270 <is_addr_in_nor+0x24>
20021260:	695b      	ldr	r3, [r3, #20]
20021262:	4419      	add	r1, r3
20021264:	4291      	cmp	r1, r2
20021266:	bf94      	ite	ls
20021268:	2000      	movls	r0, #0
2002126a:	2001      	movhi	r0, #1
2002126c:	4770      	bx	lr
2002126e:	2000      	movs	r0, #0
20021270:	4770      	bx	lr
20021272:	bf00      	nop
20021274:	20006d64 	.word	0x20006d64

20021278 <dfu_boot_img_in_flash>:
20021278:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
2002127c:	4f5e      	ldr	r7, [pc, #376]	@ (200213f8 <dfu_boot_img_in_flash+0x180>)
2002127e:	1e84      	subs	r4, r0, #2
20021280:	eb07 1300 	add.w	r3, r7, r0, lsl #4
20021284:	eb07 2040 	add.w	r0, r7, r0, lsl #9
20021288:	f8d3 8004 	ldr.w	r8, [r3, #4]
2002128c:	68dd      	ldr	r5, [r3, #12]
2002128e:	f8b0 3c06 	ldrh.w	r3, [r0, #3078]	@ 0xc06
20021292:	b085      	sub	sp, #20
20021294:	07db      	lsls	r3, r3, #31
20021296:	f140 8095 	bpl.w	200213c4 <dfu_boot_img_in_flash+0x14c>
2002129a:	f44f 7193 	mov.w	r1, #294	@ 0x126
2002129e:	f507 7082 	add.w	r0, r7, #260	@ 0x104
200212a2:	f000 fe46 	bl	20021f32 <sifli_sigkey_pub_verify>
200212a6:	b110      	cbz	r0, 200212ae <dfu_boot_img_in_flash+0x36>
200212a8:	2001      	movs	r0, #1
200212aa:	f000 fe8f 	bl	20021fcc <sifli_secboot_exception>
200212ae:	2c07      	cmp	r4, #7
200212b0:	f300 8093 	bgt.w	200213da <dfu_boot_img_in_flash+0x162>
200212b4:	2003      	movs	r0, #3
200212b6:	f7ff febb 	bl	20021030 <sifli_hw_efuse_read_bank>
200212ba:	4262      	negs	r2, r4
200212bc:	f002 0203 	and.w	r2, r2, #3
200212c0:	f004 0303 	and.w	r3, r4, #3
200212c4:	bf58      	it	pl
200212c6:	4253      	negpl	r3, r2
200212c8:	2b02      	cmp	r3, #2
200212ca:	f200 8086 	bhi.w	200213da <dfu_boot_img_in_flash+0x162>
200212ce:	4628      	mov	r0, r5
200212d0:	f7ff ffbc 	bl	2002124c <is_addr_in_nor>
200212d4:	f241 0308 	movw	r3, #4104	@ 0x1008
200212d8:	4682      	mov	sl, r0
200212da:	ea4f 2944 	mov.w	r9, r4, lsl #9
200212de:	f8df c12c 	ldr.w	ip, [pc, #300]	@ 2002140c <dfu_boot_img_in_flash+0x194>
200212e2:	eb07 0609 	add.w	r6, r7, r9
200212e6:	441e      	add	r6, r3
200212e8:	ce0f      	ldmia	r6!, {r0, r1, r2, r3}
200212ea:	e8ac 000f 	stmia.w	ip!, {r0, r1, r2, r3}
200212ee:	e896 000f 	ldmia.w	r6, {r0, r1, r2, r3}
200212f2:	e88c 000f 	stmia.w	ip, {r0, r1, r2, r3}
200212f6:	f1ba 0f00 	cmp.w	sl, #0
200212fa:	d04b      	beq.n	20021394 <dfu_boot_img_in_flash+0x11c>
200212fc:	f104 0608 	add.w	r6, r4, #8
20021300:	f1ac 0010 	sub.w	r0, ip, #16
20021304:	0276      	lsls	r6, r6, #9
20021306:	f7ff fecf 	bl	200210a8 <sifli_hw_init_xip_key>
2002130a:	59ba      	ldr	r2, [r7, r6]
2002130c:	f8df a0f0 	ldr.w	sl, [pc, #240]	@ 20021400 <dfu_boot_img_in_flash+0x188>
20021310:	442a      	add	r2, r5
20021312:	2000      	movs	r0, #0
20021314:	f8da b000 	ldr.w	fp, [sl]
20021318:	9203      	str	r2, [sp, #12]
2002131a:	f7ff ff05 	bl	20021128 <dfu_get_counter>
2002131e:	4629      	mov	r1, r5
20021320:	4603      	mov	r3, r0
20021322:	9a03      	ldr	r2, [sp, #12]
20021324:	4658      	mov	r0, fp
20021326:	f002 fabe 	bl	200238a6 <HAL_FLASH_NONCE_CFG>
2002132a:	4629      	mov	r1, r5
2002132c:	f8da 0000 	ldr.w	r0, [sl]
20021330:	59ba      	ldr	r2, [r7, r6]
20021332:	eba8 0305 	sub.w	r3, r8, r5
20021336:	f002 faa5 	bl	20023884 <HAL_FLASH_ALIAS_CFG>
2002133a:	2101      	movs	r1, #1
2002133c:	f8da 0000 	ldr.w	r0, [sl]
20021340:	f002 fac9 	bl	200238d6 <HAL_FLASH_AES_CFG>
20021344:	f104 0308 	add.w	r3, r4, #8
20021348:	f509 5081 	add.w	r0, r9, #4128	@ 0x1020
2002134c:	025b      	lsls	r3, r3, #9
2002134e:	3008      	adds	r0, #8
20021350:	462a      	mov	r2, r5
20021352:	58fb      	ldr	r3, [r7, r3]
20021354:	4929      	ldr	r1, [pc, #164]	@ (200213fc <dfu_boot_img_in_flash+0x184>)
20021356:	4438      	add	r0, r7
20021358:	f000 fe03 	bl	20021f62 <sifli_img_sig_hash_verify>
2002135c:	b110      	cbz	r0, 20021364 <dfu_boot_img_in_flash+0xec>
2002135e:	2002      	movs	r0, #2
20021360:	f000 fe34 	bl	20021fcc <sifli_secboot_exception>
20021364:	f8d5 d000 	ldr.w	sp, [r5]
20021368:	f8d5 f004 	ldr.w	pc, [r5, #4]
2002136c:	4628      	mov	r0, r5
2002136e:	f7ff ff6d 	bl	2002124c <is_addr_in_nor>
20021372:	2800      	cmp	r0, #0
20021374:	d034      	beq.n	200213e0 <dfu_boot_img_in_flash+0x168>
20021376:	4822      	ldr	r0, [pc, #136]	@ (20021400 <dfu_boot_img_in_flash+0x188>)
20021378:	3408      	adds	r4, #8
2002137a:	0264      	lsls	r4, r4, #9
2002137c:	4629      	mov	r1, r5
2002137e:	593a      	ldr	r2, [r7, r4]
20021380:	6800      	ldr	r0, [r0, #0]
20021382:	eba8 0305 	sub.w	r3, r8, r5
20021386:	f002 fa7d 	bl	20023884 <HAL_FLASH_ALIAS_CFG>
2002138a:	f8d5 d000 	ldr.w	sp, [r5]
2002138e:	f8d5 f004 	ldr.w	pc, [r5, #4]
20021392:	e022      	b.n	200213da <dfu_boot_img_in_flash+0x162>
20021394:	f1ac 0010 	sub.w	r0, ip, #16
20021398:	2220      	movs	r2, #32
2002139a:	491a      	ldr	r1, [pc, #104]	@ (20021404 <dfu_boot_img_in_flash+0x18c>)
2002139c:	f7ff feac 	bl	200210f8 <sifli_hw_dec_key>
200213a0:	f104 0608 	add.w	r6, r4, #8
200213a4:	4b18      	ldr	r3, [pc, #96]	@ (20021408 <dfu_boot_img_in_flash+0x190>)
200213a6:	0276      	lsls	r6, r6, #9
200213a8:	4629      	mov	r1, r5
200213aa:	59ba      	ldr	r2, [r7, r6]
200213ac:	4640      	mov	r0, r8
200213ae:	681b      	ldr	r3, [r3, #0]
200213b0:	4798      	blx	r3
200213b2:	f8cd a000 	str.w	sl, [sp]
200213b6:	462a      	mov	r2, r5
200213b8:	4629      	mov	r1, r5
200213ba:	59bb      	ldr	r3, [r7, r6]
200213bc:	4811      	ldr	r0, [pc, #68]	@ (20021404 <dfu_boot_img_in_flash+0x18c>)
200213be:	f7ff fecb 	bl	20021158 <sifli_hw_dec>
200213c2:	e7bf      	b.n	20021344 <dfu_boot_img_in_flash+0xcc>
200213c4:	2c07      	cmp	r4, #7
200213c6:	dc08      	bgt.n	200213da <dfu_boot_img_in_flash+0x162>
200213c8:	4262      	negs	r2, r4
200213ca:	f002 0203 	and.w	r2, r2, #3
200213ce:	f004 0303 	and.w	r3, r4, #3
200213d2:	bf58      	it	pl
200213d4:	4253      	negpl	r3, r2
200213d6:	2b02      	cmp	r3, #2
200213d8:	d9c8      	bls.n	2002136c <dfu_boot_img_in_flash+0xf4>
200213da:	b005      	add	sp, #20
200213dc:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
200213e0:	45a8      	cmp	r8, r5
200213e2:	d0d2      	beq.n	2002138a <dfu_boot_img_in_flash+0x112>
200213e4:	4b08      	ldr	r3, [pc, #32]	@ (20021408 <dfu_boot_img_in_flash+0x190>)
200213e6:	3408      	adds	r4, #8
200213e8:	0264      	lsls	r4, r4, #9
200213ea:	4629      	mov	r1, r5
200213ec:	4640      	mov	r0, r8
200213ee:	681b      	ldr	r3, [r3, #0]
200213f0:	593a      	ldr	r2, [r7, r4]
200213f2:	4798      	blx	r3
200213f4:	e7c9      	b.n	2002138a <dfu_boot_img_in_flash+0x112>
200213f6:	bf00      	nop
200213f8:	200073c0 	.word	0x200073c0
200213fc:	200074c4 	.word	0x200074c4
20021400:	20006d64 	.word	0x20006d64
20021404:	20007380 	.word	0x20007380
20021408:	20006d70 	.word	0x20006d70
2002140c:	200073a0 	.word	0x200073a0

20021410 <boot_images_help>:
20021410:	e92d 4ff8 	stmdb	sp!, {r3, r4, r5, r6, r7, r8, r9, sl, fp, lr}
20021414:	4c42      	ldr	r4, [pc, #264]	@ (20021520 <boot_images_help+0x110>)
20021416:	4b43      	ldr	r3, [pc, #268]	@ (20021524 <boot_images_help+0x114>)
20021418:	6822      	ldr	r2, [r4, #0]
2002141a:	429a      	cmp	r2, r3
2002141c:	d17d      	bne.n	2002151a <boot_images_help+0x10a>
2002141e:	2008      	movs	r0, #8
20021420:	f00b f894 	bl	2002c54c <HAL_Get_backup>
20021424:	4607      	mov	r7, r0
20021426:	2005      	movs	r0, #5
20021428:	f00b f890 	bl	2002c54c <HAL_Get_backup>
2002142c:	4d3e      	ldr	r5, [pc, #248]	@ (20021528 <boot_images_help+0x118>)
2002142e:	493f      	ldr	r1, [pc, #252]	@ (2002152c <boot_images_help+0x11c>)
20021430:	f8d5 b000 	ldr.w	fp, [r5]
20021434:	f8df 80fc 	ldr.w	r8, [pc, #252]	@ 20021534 <boot_images_help+0x124>
20021438:	4b3d      	ldr	r3, [pc, #244]	@ (20021530 <boot_images_help+0x120>)
2002143a:	4606      	mov	r6, r0
2002143c:	f642 4210 	movw	r2, #11280	@ 0x2c10
20021440:	4658      	mov	r0, fp
20021442:	681b      	ldr	r3, [r3, #0]
20021444:	f8c8 1000 	str.w	r1, [r8]
20021448:	f504 5400 	add.w	r4, r4, #8192	@ 0x2000
2002144c:	4798      	blx	r3
2002144e:	f8d4 9c08 	ldr.w	r9, [r4, #3080]	@ 0xc08
20021452:	f50b 5aa0 	add.w	sl, fp, #5120	@ 0x1400
20021456:	45d1      	cmp	r9, sl
20021458:	d13d      	bne.n	200214d6 <boot_images_help+0xc6>
2002145a:	b2fb      	uxtb	r3, r7
2002145c:	2b04      	cmp	r3, #4
2002145e:	d014      	beq.n	2002148a <boot_images_help+0x7a>
20021460:	2b06      	cmp	r3, #6
20021462:	d028      	beq.n	200214b6 <boot_images_help+0xa6>
20021464:	2b01      	cmp	r3, #1
20021466:	d131      	bne.n	200214cc <boot_images_help+0xbc>
20021468:	f8d4 3c08 	ldr.w	r3, [r4, #3080]	@ 0xc08
2002146c:	1c5a      	adds	r2, r3, #1
2002146e:	d054      	beq.n	2002151a <boot_images_help+0x10a>
20021470:	682c      	ldr	r4, [r5, #0]
20021472:	1b1c      	subs	r4, r3, r4
20021474:	f5a4 5480 	sub.w	r4, r4, #4096	@ 0x1000
20021478:	0a64      	lsrs	r4, r4, #9
2002147a:	3402      	adds	r4, #2
2002147c:	f7ff fa36 	bl	200208ec <board_init_psram>
20021480:	4620      	mov	r0, r4
20021482:	e8bd 4ff8 	ldmia.w	sp!, {r3, r4, r5, r6, r7, r8, r9, sl, fp, lr}
20021486:	f7ff bef7 	b.w	20021278 <dfu_boot_img_in_flash>
2002148a:	2008      	movs	r0, #8
2002148c:	f50b 57e0 	add.w	r7, fp, #7168	@ 0x1c00
20021490:	2106      	movs	r1, #6
20021492:	f8c4 7c08 	str.w	r7, [r4, #3080]	@ 0xc08
20021496:	f00b f853 	bl	2002c540 <HAL_Set_backup>
2002149a:	f8d8 0000 	ldr.w	r0, [r8]
2002149e:	f500 5300 	add.w	r3, r0, #8192	@ 0x2000
200214a2:	f8c3 7c08 	str.w	r7, [r3, #3080]	@ 0xc08
200214a6:	b11e      	cbz	r6, 200214b0 <boot_images_help+0xa0>
200214a8:	f500 5380 	add.w	r3, r0, #4096	@ 0x1000
200214ac:	f8c3 6c00 	str.w	r6, [r3, #3072]	@ 0xc00
200214b0:	f7ff fe86 	bl	200211c0 <update_sec_flash>
200214b4:	e7d8      	b.n	20021468 <boot_images_help+0x58>
200214b6:	2101      	movs	r1, #1
200214b8:	2008      	movs	r0, #8
200214ba:	f00b f841 	bl	2002c540 <HAL_Set_backup>
200214be:	f8d8 0000 	ldr.w	r0, [r8]
200214c2:	f500 5300 	add.w	r3, r0, #8192	@ 0x2000
200214c6:	f8c3 9c08 	str.w	r9, [r3, #3080]	@ 0xc08
200214ca:	e7f1      	b.n	200214b0 <boot_images_help+0xa0>
200214cc:	2101      	movs	r1, #1
200214ce:	2008      	movs	r0, #8
200214d0:	f00b f836 	bl	2002c540 <HAL_Set_backup>
200214d4:	e7c8      	b.n	20021468 <boot_images_help+0x58>
200214d6:	f50b 52e0 	add.w	r2, fp, #7168	@ 0x1c00
200214da:	4591      	cmp	r9, r2
200214dc:	d1c4      	bne.n	20021468 <boot_images_help+0x58>
200214de:	b2fb      	uxtb	r3, r7
200214e0:	2b03      	cmp	r3, #3
200214e2:	d005      	beq.n	200214f0 <boot_images_help+0xe0>
200214e4:	2b05      	cmp	r3, #5
200214e6:	d016      	beq.n	20021516 <boot_images_help+0x106>
200214e8:	2b02      	cmp	r3, #2
200214ea:	d0bd      	beq.n	20021468 <boot_images_help+0x58>
200214ec:	2102      	movs	r1, #2
200214ee:	e7ee      	b.n	200214ce <boot_images_help+0xbe>
200214f0:	2008      	movs	r0, #8
200214f2:	2105      	movs	r1, #5
200214f4:	f8c4 ac08 	str.w	sl, [r4, #3080]	@ 0xc08
200214f8:	f00b f822 	bl	2002c540 <HAL_Set_backup>
200214fc:	f8d8 0000 	ldr.w	r0, [r8]
20021500:	f500 5300 	add.w	r3, r0, #8192	@ 0x2000
20021504:	f8c3 ac08 	str.w	sl, [r3, #3080]	@ 0xc08
20021508:	2e00      	cmp	r6, #0
2002150a:	d0d1      	beq.n	200214b0 <boot_images_help+0xa0>
2002150c:	f500 5380 	add.w	r3, r0, #4096	@ 0x1000
20021510:	f8c3 6400 	str.w	r6, [r3, #1024]	@ 0x400
20021514:	e7cc      	b.n	200214b0 <boot_images_help+0xa0>
20021516:	2102      	movs	r1, #2
20021518:	e7ce      	b.n	200214b8 <boot_images_help+0xa8>
2002151a:	e8bd 8ff8 	ldmia.w	sp!, {r3, r4, r5, r6, r7, r8, r9, sl, fp, pc}
2002151e:	bf00      	nop
20021520:	200073c0 	.word	0x200073c0
20021524:	53454346 	.word	0x53454346
20021528:	20006d60 	.word	0x20006d60
2002152c:	20009fd8 	.word	0x20009fd8
20021530:	20006d70 	.word	0x20006d70
20021534:	20009fd4 	.word	0x20009fd4

20021538 <hw_preinit0>:
20021538:	b508      	push	{r3, lr}
2002153a:	4b0e      	ldr	r3, [pc, #56]	@ (20021574 <hw_preinit0+0x3c>)
2002153c:	685b      	ldr	r3, [r3, #4]
2002153e:	b2db      	uxtb	r3, r3
20021540:	2b06      	cmp	r3, #6
20021542:	d80a      	bhi.n	2002155a <hw_preinit0+0x22>
20021544:	4a0c      	ldr	r2, [pc, #48]	@ (20021578 <hw_preinit0+0x40>)
20021546:	6a93      	ldr	r3, [r2, #40]	@ 0x28
20021548:	f023 037f 	bic.w	r3, r3, #127	@ 0x7f
2002154c:	f043 0306 	orr.w	r3, r3, #6
20021550:	6293      	str	r3, [r2, #40]	@ 0x28
20021552:	6853      	ldr	r3, [r2, #4]
20021554:	f043 0380 	orr.w	r3, r3, #128	@ 0x80
20021558:	6053      	str	r3, [r2, #4]
2002155a:	2000      	movs	r0, #0
2002155c:	f000 fe41 	bl	200221e2 <HAL_Delay_us>
20021560:	4b06      	ldr	r3, [pc, #24]	@ (2002157c <hw_preinit0+0x44>)
20021562:	4a07      	ldr	r2, [pc, #28]	@ (20021580 <hw_preinit0+0x48>)
20021564:	2000      	movs	r0, #0
20021566:	605a      	str	r2, [r3, #4]
20021568:	f7ff fd62 	bl	20021030 <sifli_hw_efuse_read_bank>
2002156c:	e8bd 4008 	ldmia.w	sp!, {r3, lr}
20021570:	f7ff be5e 	b.w	20021230 <boot_ram>
20021574:	5000b000 	.word	0x5000b000
20021578:	500ca000 	.word	0x500ca000
2002157c:	5000c000 	.word	0x5000c000
20021580:	0002d08f 	.word	0x0002d08f

20021584 <entry>:
20021584:	4c14      	ldr	r4, [pc, #80]	@ (200215d8 <entry+0x54>)
20021586:	b508      	push	{r3, lr}
20021588:	2000      	movs	r0, #0
2002158a:	f000 fe2a 	bl	200221e2 <HAL_Delay_us>
2002158e:	6863      	ldr	r3, [r4, #4]
20021590:	4d12      	ldr	r5, [pc, #72]	@ (200215dc <entry+0x58>)
20021592:	b2db      	uxtb	r3, r3
20021594:	2b06      	cmp	r3, #6
20021596:	d90f      	bls.n	200215b8 <entry+0x34>
20021598:	f7fe ffc8 	bl	2002052c <board_flash_power_on>
2002159c:	f7fe feb0 	bl	20020300 <HAL_MspInit>
200215a0:	f7fe ffa0 	bl	200204e4 <board_boot_from>
200215a4:	6028      	str	r0, [r5, #0]
200215a6:	68e3      	ldr	r3, [r4, #12]
200215a8:	f023 0301 	bic.w	r3, r3, #1
200215ac:	60e3      	str	r3, [r4, #12]
200215ae:	f7ff fba9 	bl	20020d04 <dfu_flash_init>
200215b2:	f7ff ff2d 	bl	20021410 <boot_images_help>
200215b6:	e7fe      	b.n	200215b6 <entry+0x32>
200215b8:	f7fe ff94 	bl	200204e4 <board_boot_from>
200215bc:	6028      	str	r0, [r5, #0]
200215be:	f7fe ffb5 	bl	2002052c <board_flash_power_on>
200215c2:	f7fe fe9d 	bl	20020300 <HAL_MspInit>
200215c6:	68e3      	ldr	r3, [r4, #12]
200215c8:	f023 0301 	bic.w	r3, r3, #1
200215cc:	60e3      	str	r3, [r4, #12]
200215ce:	f7ff fb99 	bl	20020d04 <dfu_flash_init>
200215d2:	f7ff ff1d 	bl	20021410 <boot_images_help>
200215d6:	e7ee      	b.n	200215b6 <entry+0x32>
200215d8:	5000b000 	.word	0x5000b000
200215dc:	20009fd0 	.word	0x20009fd0

200215e0 <sdio_emmc_init>:
200215e0:	b570      	push	{r4, r5, r6, lr}
200215e2:	b08c      	sub	sp, #48	@ 0x30
200215e4:	f000 f968 	bl	200218b8 <sd1_init>
200215e8:	4c8d      	ldr	r4, [pc, #564]	@ (20021820 <sdio_emmc_init+0x240>)
200215ea:	4b8e      	ldr	r3, [pc, #568]	@ (20021824 <sdio_emmc_init+0x244>)
200215ec:	2500      	movs	r5, #0
200215ee:	6323      	str	r3, [r4, #48]	@ 0x30
200215f0:	6b23      	ldr	r3, [r4, #48]	@ 0x30
200215f2:	f44f 70fa 	mov.w	r0, #500	@ 0x1f4
200215f6:	f043 0302 	orr.w	r3, r3, #2
200215fa:	6323      	str	r3, [r4, #48]	@ 0x30
200215fc:	f04f 7300 	mov.w	r3, #33554432	@ 0x2000000
20021600:	62e5      	str	r5, [r4, #44]	@ 0x2c
20021602:	6223      	str	r3, [r4, #32]
20021604:	f000 fded 	bl	200221e2 <HAL_Delay_us>
20021608:	4629      	mov	r1, r5
2002160a:	4628      	mov	r0, r5
2002160c:	f000 f986 	bl	2002191c <sd1_send_cmd>
20021610:	2301      	movs	r3, #1
20021612:	65e3      	str	r3, [r4, #92]	@ 0x5c
20021614:	6de3      	ldr	r3, [r4, #92]	@ 0x5c
20021616:	079d      	lsls	r5, r3, #30
20021618:	d5fc      	bpl.n	20021614 <sdio_emmc_init+0x34>
2002161a:	6be3      	ldr	r3, [r4, #60]	@ 0x3c
2002161c:	f043 0320 	orr.w	r3, r3, #32
20021620:	63e3      	str	r3, [r4, #60]	@ 0x3c
20021622:	4981      	ldr	r1, [pc, #516]	@ (20021828 <sdio_emmc_init+0x248>)
20021624:	2001      	movs	r0, #1
20021626:	ad07      	add	r5, sp, #28
20021628:	f000 f978 	bl	2002191c <sd1_send_cmd>
2002162c:	ab06      	add	r3, sp, #24
2002162e:	aa05      	add	r2, sp, #20
20021630:	a904      	add	r1, sp, #16
20021632:	f10d 000f 	add.w	r0, sp, #15
20021636:	9500      	str	r5, [sp, #0]
20021638:	f000 f9ae 	bl	20021998 <sd1_get_rsp>
2002163c:	2014      	movs	r0, #20
2002163e:	f000 fdd0 	bl	200221e2 <HAL_Delay_us>
20021642:	9b04      	ldr	r3, [sp, #16]
20021644:	2b00      	cmp	r3, #0
20021646:	daec      	bge.n	20021622 <sdio_emmc_init+0x42>
20021648:	2014      	movs	r0, #20
2002164a:	f000 fdca 	bl	200221e2 <HAL_Delay_us>
2002164e:	2100      	movs	r1, #0
20021650:	2002      	movs	r0, #2
20021652:	f000 f963 	bl	2002191c <sd1_send_cmd>
20021656:	2801      	cmp	r0, #1
20021658:	f000 8081 	beq.w	2002175e <sdio_emmc_init+0x17e>
2002165c:	2802      	cmp	r0, #2
2002165e:	d07e      	beq.n	2002175e <sdio_emmc_init+0x17e>
20021660:	ab08      	add	r3, sp, #32
20021662:	aa0a      	add	r2, sp, #40	@ 0x28
20021664:	a90b      	add	r1, sp, #44	@ 0x2c
20021666:	9300      	str	r3, [sp, #0]
20021668:	f10d 000f 	add.w	r0, sp, #15
2002166c:	ab09      	add	r3, sp, #36	@ 0x24
2002166e:	f000 f993 	bl	20021998 <sd1_get_rsp>
20021672:	2014      	movs	r0, #20
20021674:	f000 fdb5 	bl	200221e2 <HAL_Delay_us>
20021678:	f44f 3180 	mov.w	r1, #65536	@ 0x10000
2002167c:	2003      	movs	r0, #3
2002167e:	f000 f94d 	bl	2002191c <sd1_send_cmd>
20021682:	2801      	cmp	r0, #1
20021684:	f000 80ab 	beq.w	200217de <sdio_emmc_init+0x1fe>
20021688:	2802      	cmp	r0, #2
2002168a:	f000 80aa 	beq.w	200217e2 <sdio_emmc_init+0x202>
2002168e:	ab06      	add	r3, sp, #24
20021690:	9500      	str	r5, [sp, #0]
20021692:	aa05      	add	r2, sp, #20
20021694:	a904      	add	r1, sp, #16
20021696:	f10d 000f 	add.w	r0, sp, #15
2002169a:	f000 f97d 	bl	20021998 <sd1_get_rsp>
2002169e:	f89d 300f 	ldrb.w	r3, [sp, #15]
200216a2:	2b03      	cmp	r3, #3
200216a4:	f040 809f 	bne.w	200217e6 <sdio_emmc_init+0x206>
200216a8:	4c5d      	ldr	r4, [pc, #372]	@ (20021820 <sdio_emmc_init+0x240>)
200216aa:	2014      	movs	r0, #20
200216ac:	6be3      	ldr	r3, [r4, #60]	@ 0x3c
200216ae:	f023 0320 	bic.w	r3, r3, #32
200216b2:	63e3      	str	r3, [r4, #60]	@ 0x3c
200216b4:	f000 fd95 	bl	200221e2 <HAL_Delay_us>
200216b8:	f44f 3180 	mov.w	r1, #65536	@ 0x10000
200216bc:	2009      	movs	r0, #9
200216be:	f000 f92d 	bl	2002191c <sd1_send_cmd>
200216c2:	2801      	cmp	r0, #1
200216c4:	f000 8091 	beq.w	200217ea <sdio_emmc_init+0x20a>
200216c8:	2802      	cmp	r0, #2
200216ca:	f000 8090 	beq.w	200217ee <sdio_emmc_init+0x20e>
200216ce:	aa05      	add	r2, sp, #20
200216d0:	a904      	add	r1, sp, #16
200216d2:	ab06      	add	r3, sp, #24
200216d4:	f10d 000f 	add.w	r0, sp, #15
200216d8:	9500      	str	r5, [sp, #0]
200216da:	f000 f95d 	bl	20021998 <sd1_get_rsp>
200216de:	f44f 53b8 	mov.w	r3, #5888	@ 0x1700
200216e2:	6323      	str	r3, [r4, #48]	@ 0x30
200216e4:	6b23      	ldr	r3, [r4, #48]	@ 0x30
200216e6:	2014      	movs	r0, #20
200216e8:	f043 0302 	orr.w	r3, r3, #2
200216ec:	6323      	str	r3, [r4, #48]	@ 0x30
200216ee:	f04f 7300 	mov.w	r3, #33554432	@ 0x2000000
200216f2:	6223      	str	r3, [r4, #32]
200216f4:	2302      	movs	r3, #2
200216f6:	63e3      	str	r3, [r4, #60]	@ 0x3c
200216f8:	f000 fd73 	bl	200221e2 <HAL_Delay_us>
200216fc:	f44f 3180 	mov.w	r1, #65536	@ 0x10000
20021700:	2007      	movs	r0, #7
20021702:	f000 f90b 	bl	2002191c <sd1_send_cmd>
20021706:	2801      	cmp	r0, #1
20021708:	d073      	beq.n	200217f2 <sdio_emmc_init+0x212>
2002170a:	2802      	cmp	r0, #2
2002170c:	d073      	beq.n	200217f6 <sdio_emmc_init+0x216>
2002170e:	ab06      	add	r3, sp, #24
20021710:	9500      	str	r5, [sp, #0]
20021712:	aa05      	add	r2, sp, #20
20021714:	a904      	add	r1, sp, #16
20021716:	f10d 000f 	add.w	r0, sp, #15
2002171a:	f000 f93d 	bl	20021998 <sd1_get_rsp>
2002171e:	f89d 300f 	ldrb.w	r3, [sp, #15]
20021722:	2b07      	cmp	r3, #7
20021724:	d169      	bne.n	200217fa <sdio_emmc_init+0x21a>
20021726:	f04f 33ff 	mov.w	r3, #4294967295
2002172a:	2101      	movs	r1, #1
2002172c:	2000      	movs	r0, #0
2002172e:	6023      	str	r3, [r4, #0]
20021730:	f000 f942 	bl	200219b8 <sd1_read>
20021734:	2100      	movs	r1, #0
20021736:	2008      	movs	r0, #8
20021738:	f000 f8f0 	bl	2002191c <sd1_send_cmd>
2002173c:	2801      	cmp	r0, #1
2002173e:	d05e      	beq.n	200217fe <sdio_emmc_init+0x21e>
20021740:	2802      	cmp	r0, #2
20021742:	d05e      	beq.n	20021802 <sdio_emmc_init+0x222>
20021744:	ab06      	add	r3, sp, #24
20021746:	9500      	str	r5, [sp, #0]
20021748:	aa05      	add	r2, sp, #20
2002174a:	a904      	add	r1, sp, #16
2002174c:	f10d 000f 	add.w	r0, sp, #15
20021750:	f000 f922 	bl	20021998 <sd1_get_rsp>
20021754:	f89d 300f 	ldrb.w	r3, [sp, #15]
20021758:	2b08      	cmp	r3, #8
2002175a:	d002      	beq.n	20021762 <sdio_emmc_init+0x182>
2002175c:	200d      	movs	r0, #13
2002175e:	b00c      	add	sp, #48	@ 0x30
20021760:	bd70      	pop	{r4, r5, r6, pc}
20021762:	2320      	movs	r3, #32
20021764:	62e3      	str	r3, [r4, #44]	@ 0x2c
20021766:	f000 f937 	bl	200219d8 <sd1_wait_read>
2002176a:	6823      	ldr	r3, [r4, #0]
2002176c:	0618      	lsls	r0, r3, #24
2002176e:	d4f5      	bmi.n	2002175c <sdio_emmc_init+0x17c>
20021770:	6823      	ldr	r3, [r4, #0]
20021772:	0659      	lsls	r1, r3, #25
20021774:	d447      	bmi.n	20021806 <sdio_emmc_init+0x226>
20021776:	2680      	movs	r6, #128	@ 0x80
20021778:	3e01      	subs	r6, #1
2002177a:	f8d4 3200 	ldr.w	r3, [r4, #512]	@ 0x200
2002177e:	d1fb      	bne.n	20021778 <sdio_emmc_init+0x198>
20021780:	2101      	movs	r1, #1
20021782:	4630      	mov	r0, r6
20021784:	f000 f918 	bl	200219b8 <sd1_read>
20021788:	2014      	movs	r0, #20
2002178a:	f000 fd2a 	bl	200221e2 <HAL_Delay_us>
2002178e:	f04f 33ff 	mov.w	r3, #4294967295
20021792:	4631      	mov	r1, r6
20021794:	2011      	movs	r0, #17
20021796:	6023      	str	r3, [r4, #0]
20021798:	f000 f8c0 	bl	2002191c <sd1_send_cmd>
2002179c:	2801      	cmp	r0, #1
2002179e:	d034      	beq.n	2002180a <sdio_emmc_init+0x22a>
200217a0:	2802      	cmp	r0, #2
200217a2:	d034      	beq.n	2002180e <sdio_emmc_init+0x22e>
200217a4:	ab06      	add	r3, sp, #24
200217a6:	9500      	str	r5, [sp, #0]
200217a8:	aa05      	add	r2, sp, #20
200217aa:	a904      	add	r1, sp, #16
200217ac:	f10d 000f 	add.w	r0, sp, #15
200217b0:	f000 f8f2 	bl	20021998 <sd1_get_rsp>
200217b4:	f89d 300f 	ldrb.w	r3, [sp, #15]
200217b8:	2b11      	cmp	r3, #17
200217ba:	d12a      	bne.n	20021812 <sdio_emmc_init+0x232>
200217bc:	2320      	movs	r3, #32
200217be:	62e3      	str	r3, [r4, #44]	@ 0x2c
200217c0:	f000 f90a 	bl	200219d8 <sd1_wait_read>
200217c4:	6823      	ldr	r3, [r4, #0]
200217c6:	061a      	lsls	r2, r3, #24
200217c8:	d425      	bmi.n	20021816 <sdio_emmc_init+0x236>
200217ca:	6823      	ldr	r3, [r4, #0]
200217cc:	065b      	lsls	r3, r3, #25
200217ce:	d424      	bmi.n	2002181a <sdio_emmc_init+0x23a>
200217d0:	2080      	movs	r0, #128	@ 0x80
200217d2:	4b13      	ldr	r3, [pc, #76]	@ (20021820 <sdio_emmc_init+0x240>)
200217d4:	3801      	subs	r0, #1
200217d6:	f8d3 2200 	ldr.w	r2, [r3, #512]	@ 0x200
200217da:	d1fb      	bne.n	200217d4 <sdio_emmc_init+0x1f4>
200217dc:	e7bf      	b.n	2002175e <sdio_emmc_init+0x17e>
200217de:	2003      	movs	r0, #3
200217e0:	e7bd      	b.n	2002175e <sdio_emmc_init+0x17e>
200217e2:	2004      	movs	r0, #4
200217e4:	e7bb      	b.n	2002175e <sdio_emmc_init+0x17e>
200217e6:	2005      	movs	r0, #5
200217e8:	e7b9      	b.n	2002175e <sdio_emmc_init+0x17e>
200217ea:	2006      	movs	r0, #6
200217ec:	e7b7      	b.n	2002175e <sdio_emmc_init+0x17e>
200217ee:	2007      	movs	r0, #7
200217f0:	e7b5      	b.n	2002175e <sdio_emmc_init+0x17e>
200217f2:	2008      	movs	r0, #8
200217f4:	e7b3      	b.n	2002175e <sdio_emmc_init+0x17e>
200217f6:	2009      	movs	r0, #9
200217f8:	e7b1      	b.n	2002175e <sdio_emmc_init+0x17e>
200217fa:	200a      	movs	r0, #10
200217fc:	e7af      	b.n	2002175e <sdio_emmc_init+0x17e>
200217fe:	200b      	movs	r0, #11
20021800:	e7ad      	b.n	2002175e <sdio_emmc_init+0x17e>
20021802:	200c      	movs	r0, #12
20021804:	e7ab      	b.n	2002175e <sdio_emmc_init+0x17e>
20021806:	200e      	movs	r0, #14
20021808:	e7a9      	b.n	2002175e <sdio_emmc_init+0x17e>
2002180a:	2011      	movs	r0, #17
2002180c:	e7a7      	b.n	2002175e <sdio_emmc_init+0x17e>
2002180e:	2012      	movs	r0, #18
20021810:	e7a5      	b.n	2002175e <sdio_emmc_init+0x17e>
20021812:	2013      	movs	r0, #19
20021814:	e7a3      	b.n	2002175e <sdio_emmc_init+0x17e>
20021816:	2014      	movs	r0, #20
20021818:	e7a1      	b.n	2002175e <sdio_emmc_init+0x17e>
2002181a:	2015      	movs	r0, #21
2002181c:	e79f      	b.n	2002175e <sdio_emmc_init+0x17e>
2002181e:	bf00      	nop
20021820:	50045000 	.word	0x50045000
20021824:	00016700 	.word	0x00016700
20021828:	40000080 	.word	0x40000080

2002182c <emmc_read_data>:
2002182c:	e92d 41f0 	stmdb	sp!, {r4, r5, r6, r7, r8, lr}
20021830:	4607      	mov	r7, r0
20021832:	f04f 38ff 	mov.w	r8, #4294967295
20021836:	b088      	sub	sp, #32
20021838:	2000      	movs	r0, #0
2002183a:	460d      	mov	r5, r1
2002183c:	4e1d      	ldr	r6, [pc, #116]	@ (200218b4 <emmc_read_data+0x88>)
2002183e:	2101      	movs	r1, #1
20021840:	4614      	mov	r4, r2
20021842:	f000 f8b9 	bl	200219b8 <sd1_read>
20021846:	2014      	movs	r0, #20
20021848:	f000 fccb 	bl	200221e2 <HAL_Delay_us>
2002184c:	2011      	movs	r0, #17
2002184e:	f8c6 8000 	str.w	r8, [r6]
20021852:	0a79      	lsrs	r1, r7, #9
20021854:	f000 f862 	bl	2002191c <sd1_send_cmd>
20021858:	4440      	add	r0, r8
2002185a:	b2c0      	uxtb	r0, r0
2002185c:	2801      	cmp	r0, #1
2002185e:	d803      	bhi.n	20021868 <emmc_read_data+0x3c>
20021860:	2000      	movs	r0, #0
20021862:	b008      	add	sp, #32
20021864:	e8bd 81f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, pc}
20021868:	ab07      	add	r3, sp, #28
2002186a:	9300      	str	r3, [sp, #0]
2002186c:	aa05      	add	r2, sp, #20
2002186e:	ab06      	add	r3, sp, #24
20021870:	a904      	add	r1, sp, #16
20021872:	f10d 000f 	add.w	r0, sp, #15
20021876:	f000 f88f 	bl	20021998 <sd1_get_rsp>
2002187a:	f89d 300f 	ldrb.w	r3, [sp, #15]
2002187e:	2b11      	cmp	r3, #17
20021880:	d1ee      	bne.n	20021860 <emmc_read_data+0x34>
20021882:	2320      	movs	r3, #32
20021884:	f8c6 8000 	str.w	r8, [r6]
20021888:	62f3      	str	r3, [r6, #44]	@ 0x2c
2002188a:	f000 f8a5 	bl	200219d8 <sd1_wait_read>
2002188e:	6833      	ldr	r3, [r6, #0]
20021890:	061a      	lsls	r2, r3, #24
20021892:	d4e5      	bmi.n	20021860 <emmc_read_data+0x34>
20021894:	6833      	ldr	r3, [r6, #0]
20021896:	065b      	lsls	r3, r3, #25
20021898:	d4e2      	bmi.n	20021860 <emmc_read_data+0x34>
2002189a:	f024 0303 	bic.w	r3, r4, #3
2002189e:	442b      	add	r3, r5
200218a0:	429d      	cmp	r5, r3
200218a2:	d101      	bne.n	200218a8 <emmc_read_data+0x7c>
200218a4:	4620      	mov	r0, r4
200218a6:	e7dc      	b.n	20021862 <emmc_read_data+0x36>
200218a8:	f8d6 2200 	ldr.w	r2, [r6, #512]	@ 0x200
200218ac:	f845 2b04 	str.w	r2, [r5], #4
200218b0:	e7f6      	b.n	200218a0 <emmc_read_data+0x74>
200218b2:	bf00      	nop
200218b4:	50045000 	.word	0x50045000

200218b8 <sd1_init>:
200218b8:	b510      	push	{r4, lr}
200218ba:	f04f 44a0 	mov.w	r4, #1342177280	@ 0x50000000
200218be:	68e3      	ldr	r3, [r4, #12]
200218c0:	2064      	movs	r0, #100	@ 0x64
200218c2:	f023 0310 	bic.w	r3, r3, #16
200218c6:	60e3      	str	r3, [r4, #12]
200218c8:	f000 fc8b 	bl	200221e2 <HAL_Delay_us>
200218cc:	68e3      	ldr	r3, [r4, #12]
200218ce:	4a07      	ldr	r2, [pc, #28]	@ (200218ec <sd1_init+0x34>)
200218d0:	f043 0310 	orr.w	r3, r3, #16
200218d4:	60e3      	str	r3, [r4, #12]
200218d6:	6913      	ldr	r3, [r2, #16]
200218d8:	f043 0302 	orr.w	r3, r3, #2
200218dc:	6113      	str	r3, [r2, #16]
200218de:	f44f 7280 	mov.w	r2, #256	@ 0x100
200218e2:	4b03      	ldr	r3, [pc, #12]	@ (200218f0 <sd1_init+0x38>)
200218e4:	631a      	str	r2, [r3, #48]	@ 0x30
200218e6:	2200      	movs	r2, #0
200218e8:	63da      	str	r2, [r3, #60]	@ 0x3c
200218ea:	bd10      	pop	{r4, pc}
200218ec:	5000b000 	.word	0x5000b000
200218f0:	50045000 	.word	0x50045000

200218f4 <sd1_wait_cmd>:
200218f4:	4b08      	ldr	r3, [pc, #32]	@ (20021918 <sd1_wait_cmd+0x24>)
200218f6:	681a      	ldr	r2, [r3, #0]
200218f8:	f012 0f0a 	tst.w	r2, #10
200218fc:	d0fb      	beq.n	200218f6 <sd1_wait_cmd+0x2>
200218fe:	2202      	movs	r2, #2
20021900:	601a      	str	r2, [r3, #0]
20021902:	681a      	ldr	r2, [r3, #0]
20021904:	0712      	lsls	r2, r2, #28
20021906:	bf5f      	itttt	pl
20021908:	6818      	ldrpl	r0, [r3, #0]
2002190a:	f3c0 0080 	ubfxpl	r0, r0, #2, #1
2002190e:	0040      	lslpl	r0, r0, #1
20021910:	b2c0      	uxtbpl	r0, r0
20021912:	bf48      	it	mi
20021914:	2001      	movmi	r0, #1
20021916:	4770      	bx	lr
20021918:	50045000 	.word	0x50045000

2002191c <sd1_send_cmd>:
2002191c:	4b0e      	ldr	r3, [pc, #56]	@ (20021958 <sd1_send_cmd+0x3c>)
2002191e:	280f      	cmp	r0, #15
20021920:	6099      	str	r1, [r3, #8]
20021922:	ea4f 4380 	mov.w	r3, r0, lsl #18
20021926:	d813      	bhi.n	20021950 <sd1_send_cmd+0x34>
20021928:	2201      	movs	r2, #1
2002192a:	f248 0111 	movw	r1, #32785	@ 0x8011
2002192e:	4082      	lsls	r2, r0
20021930:	420a      	tst	r2, r1
20021932:	d105      	bne.n	20021940 <sd1_send_cmd+0x24>
20021934:	f240 6104 	movw	r1, #1540	@ 0x604
20021938:	420a      	tst	r2, r1
2002193a:	d009      	beq.n	20021950 <sd1_send_cmd+0x34>
2002193c:	f443 3340 	orr.w	r3, r3, #196608	@ 0x30000
20021940:	4a05      	ldr	r2, [pc, #20]	@ (20021958 <sd1_send_cmd+0x3c>)
20021942:	f443 7380 	orr.w	r3, r3, #256	@ 0x100
20021946:	f043 0301 	orr.w	r3, r3, #1
2002194a:	6053      	str	r3, [r2, #4]
2002194c:	f7ff bfd2 	b.w	200218f4 <sd1_wait_cmd>
20021950:	f443 3380 	orr.w	r3, r3, #65536	@ 0x10000
20021954:	e7f4      	b.n	20021940 <sd1_send_cmd+0x24>
20021956:	bf00      	nop
20021958:	50045000 	.word	0x50045000

2002195c <sd1_send_acmd>:
2002195c:	b5f8      	push	{r3, r4, r5, r6, r7, lr}
2002195e:	4605      	mov	r5, r0
20021960:	460f      	mov	r7, r1
20021962:	2037      	movs	r0, #55	@ 0x37
20021964:	0411      	lsls	r1, r2, #16
20021966:	f7ff ffd9 	bl	2002191c <sd1_send_cmd>
2002196a:	4604      	mov	r4, r0
2002196c:	b968      	cbnz	r0, 2002198a <sd1_send_acmd+0x2e>
2002196e:	4b08      	ldr	r3, [pc, #32]	@ (20021990 <sd1_send_acmd+0x34>)
20021970:	4e08      	ldr	r6, [pc, #32]	@ (20021994 <sd1_send_acmd+0x38>)
20021972:	ea43 4385 	orr.w	r3, r3, r5, lsl #18
20021976:	60b7      	str	r7, [r6, #8]
20021978:	6073      	str	r3, [r6, #4]
2002197a:	f7ff ffbb 	bl	200218f4 <sd1_wait_cmd>
2002197e:	2802      	cmp	r0, #2
20021980:	d104      	bne.n	2002198c <sd1_send_acmd+0x30>
20021982:	2d29      	cmp	r5, #41	@ 0x29
20021984:	d102      	bne.n	2002198c <sd1_send_acmd+0x30>
20021986:	2304      	movs	r3, #4
20021988:	6033      	str	r3, [r6, #0]
2002198a:	4620      	mov	r0, r4
2002198c:	bdf8      	pop	{r3, r4, r5, r6, r7, pc}
2002198e:	bf00      	nop
20021990:	00010101 	.word	0x00010101
20021994:	50045000 	.word	0x50045000

20021998 <sd1_get_rsp>:
20021998:	b530      	push	{r4, r5, lr}
2002199a:	4c06      	ldr	r4, [pc, #24]	@ (200219b4 <sd1_get_rsp+0x1c>)
2002199c:	68e5      	ldr	r5, [r4, #12]
2002199e:	7005      	strb	r5, [r0, #0]
200219a0:	6920      	ldr	r0, [r4, #16]
200219a2:	6008      	str	r0, [r1, #0]
200219a4:	6961      	ldr	r1, [r4, #20]
200219a6:	6011      	str	r1, [r2, #0]
200219a8:	69a2      	ldr	r2, [r4, #24]
200219aa:	601a      	str	r2, [r3, #0]
200219ac:	69e2      	ldr	r2, [r4, #28]
200219ae:	9b03      	ldr	r3, [sp, #12]
200219b0:	601a      	str	r2, [r3, #0]
200219b2:	bd30      	pop	{r4, r5, pc}
200219b4:	50045000 	.word	0x50045000

200219b8 <sd1_read>:
200219b8:	f04f 33ff 	mov.w	r3, #4294967295
200219bc:	4a04      	ldr	r2, [pc, #16]	@ (200219d0 <sd1_read+0x18>)
200219be:	eb03 2341 	add.w	r3, r3, r1, lsl #9
200219c2:	6293      	str	r3, [r2, #40]	@ 0x28
200219c4:	4b03      	ldr	r3, [pc, #12]	@ (200219d4 <sd1_read+0x1c>)
200219c6:	ea43 23c0 	orr.w	r3, r3, r0, lsl #11
200219ca:	6253      	str	r3, [r2, #36]	@ 0x24
200219cc:	4770      	bx	lr
200219ce:	bf00      	nop
200219d0:	50045000 	.word	0x50045000
200219d4:	01ff0301 	.word	0x01ff0301

200219d8 <sd1_wait_read>:
200219d8:	4b08      	ldr	r3, [pc, #32]	@ (200219fc <sd1_wait_read+0x24>)
200219da:	681a      	ldr	r2, [r3, #0]
200219dc:	f012 0fe0 	tst.w	r2, #224	@ 0xe0
200219e0:	d0fb      	beq.n	200219da <sd1_wait_read+0x2>
200219e2:	2220      	movs	r2, #32
200219e4:	601a      	str	r2, [r3, #0]
200219e6:	681a      	ldr	r2, [r3, #0]
200219e8:	0612      	lsls	r2, r2, #24
200219ea:	bf5f      	itttt	pl
200219ec:	6818      	ldrpl	r0, [r3, #0]
200219ee:	f3c0 1080 	ubfxpl	r0, r0, #6, #1
200219f2:	0040      	lslpl	r0, r0, #1
200219f4:	b2c0      	uxtbpl	r0, r0
200219f6:	bf48      	it	mi
200219f8:	2001      	movmi	r0, #1
200219fa:	4770      	bx	lr
200219fc:	50045000 	.word	0x50045000

20021a00 <sdmmc1_sdnand>:
20021a00:	b5f0      	push	{r4, r5, r6, r7, lr}
20021a02:	b08d      	sub	sp, #52	@ 0x34
20021a04:	f7ff ff58 	bl	200218b8 <sd1_init>
20021a08:	4c76      	ldr	r4, [pc, #472]	@ (20021be4 <sdmmc1_sdnand+0x1e4>)
20021a0a:	4b77      	ldr	r3, [pc, #476]	@ (20021be8 <sdmmc1_sdnand+0x1e8>)
20021a0c:	2500      	movs	r5, #0
20021a0e:	6323      	str	r3, [r4, #48]	@ 0x30
20021a10:	6b23      	ldr	r3, [r4, #48]	@ 0x30
20021a12:	f44f 70fa 	mov.w	r0, #500	@ 0x1f4
20021a16:	f043 0302 	orr.w	r3, r3, #2
20021a1a:	6323      	str	r3, [r4, #48]	@ 0x30
20021a1c:	f44f 1380 	mov.w	r3, #1048576	@ 0x100000
20021a20:	62e5      	str	r5, [r4, #44]	@ 0x2c
20021a22:	6223      	str	r3, [r4, #32]
20021a24:	f000 fbdd 	bl	200221e2 <HAL_Delay_us>
20021a28:	4629      	mov	r1, r5
20021a2a:	4628      	mov	r0, r5
20021a2c:	f7ff ff76 	bl	2002191c <sd1_send_cmd>
20021a30:	2301      	movs	r3, #1
20021a32:	65e3      	str	r3, [r4, #92]	@ 0x5c
20021a34:	6de3      	ldr	r3, [r4, #92]	@ 0x5c
20021a36:	079b      	lsls	r3, r3, #30
20021a38:	d5fc      	bpl.n	20021a34 <sdmmc1_sdnand+0x34>
20021a3a:	2014      	movs	r0, #20
20021a3c:	f000 fbd1 	bl	200221e2 <HAL_Delay_us>
20021a40:	f44f 71d5 	mov.w	r1, #426	@ 0x1aa
20021a44:	2008      	movs	r0, #8
20021a46:	f7ff ff69 	bl	2002191c <sd1_send_cmd>
20021a4a:	3801      	subs	r0, #1
20021a4c:	b2c0      	uxtb	r0, r0
20021a4e:	2801      	cmp	r0, #1
20021a50:	d802      	bhi.n	20021a58 <sdmmc1_sdnand+0x58>
20021a52:	2038      	movs	r0, #56	@ 0x38
20021a54:	b00d      	add	sp, #52	@ 0x34
20021a56:	bdf0      	pop	{r4, r5, r6, r7, pc}
20021a58:	ac07      	add	r4, sp, #28
20021a5a:	ab06      	add	r3, sp, #24
20021a5c:	9400      	str	r4, [sp, #0]
20021a5e:	aa05      	add	r2, sp, #20
20021a60:	a904      	add	r1, sp, #16
20021a62:	f10d 000f 	add.w	r0, sp, #15
20021a66:	f7ff ff97 	bl	20021998 <sd1_get_rsp>
20021a6a:	f89d 300f 	ldrb.w	r3, [sp, #15]
20021a6e:	2b08      	cmp	r3, #8
20021a70:	d1ef      	bne.n	20021a52 <sdmmc1_sdnand+0x52>
20021a72:	9b04      	ldr	r3, [sp, #16]
20021a74:	f5b3 7fd5 	cmp.w	r3, #426	@ 0x1aa
20021a78:	d1eb      	bne.n	20021a52 <sdmmc1_sdnand+0x52>
20021a7a:	2014      	movs	r0, #20
20021a7c:	f000 fbb1 	bl	200221e2 <HAL_Delay_us>
20021a80:	2200      	movs	r2, #0
20021a82:	2029      	movs	r0, #41	@ 0x29
20021a84:	4959      	ldr	r1, [pc, #356]	@ (20021bec <sdmmc1_sdnand+0x1ec>)
20021a86:	f7ff ff69 	bl	2002195c <sd1_send_acmd>
20021a8a:	2801      	cmp	r0, #1
20021a8c:	f000 80a2 	beq.w	20021bd4 <sdmmc1_sdnand+0x1d4>
20021a90:	ab06      	add	r3, sp, #24
20021a92:	9400      	str	r4, [sp, #0]
20021a94:	aa05      	add	r2, sp, #20
20021a96:	a904      	add	r1, sp, #16
20021a98:	f10d 000f 	add.w	r0, sp, #15
20021a9c:	f7ff ff7c 	bl	20021998 <sd1_get_rsp>
20021aa0:	9b04      	ldr	r3, [sp, #16]
20021aa2:	2b00      	cmp	r3, #0
20021aa4:	db03      	blt.n	20021aae <sdmmc1_sdnand+0xae>
20021aa6:	2002      	movs	r0, #2
20021aa8:	f000 fb9b 	bl	200221e2 <HAL_Delay_us>
20021aac:	e7e5      	b.n	20021a7a <sdmmc1_sdnand+0x7a>
20021aae:	2014      	movs	r0, #20
20021ab0:	f000 fb97 	bl	200221e2 <HAL_Delay_us>
20021ab4:	2100      	movs	r1, #0
20021ab6:	2002      	movs	r0, #2
20021ab8:	f7ff ff30 	bl	2002191c <sd1_send_cmd>
20021abc:	3801      	subs	r0, #1
20021abe:	b2c0      	uxtb	r0, r0
20021ac0:	2801      	cmp	r0, #1
20021ac2:	f240 8089 	bls.w	20021bd8 <sdmmc1_sdnand+0x1d8>
20021ac6:	ab08      	add	r3, sp, #32
20021ac8:	aa0a      	add	r2, sp, #40	@ 0x28
20021aca:	a90b      	add	r1, sp, #44	@ 0x2c
20021acc:	9300      	str	r3, [sp, #0]
20021ace:	f10d 000f 	add.w	r0, sp, #15
20021ad2:	ab09      	add	r3, sp, #36	@ 0x24
20021ad4:	f7ff ff60 	bl	20021998 <sd1_get_rsp>
20021ad8:	2014      	movs	r0, #20
20021ada:	f000 fb82 	bl	200221e2 <HAL_Delay_us>
20021ade:	2100      	movs	r1, #0
20021ae0:	2003      	movs	r0, #3
20021ae2:	f7ff ff1b 	bl	2002191c <sd1_send_cmd>
20021ae6:	3801      	subs	r0, #1
20021ae8:	b2c0      	uxtb	r0, r0
20021aea:	2801      	cmp	r0, #1
20021aec:	d801      	bhi.n	20021af2 <sdmmc1_sdnand+0xf2>
20021aee:	2033      	movs	r0, #51	@ 0x33
20021af0:	e7b0      	b.n	20021a54 <sdmmc1_sdnand+0x54>
20021af2:	ab06      	add	r3, sp, #24
20021af4:	9400      	str	r4, [sp, #0]
20021af6:	aa05      	add	r2, sp, #20
20021af8:	a904      	add	r1, sp, #16
20021afa:	f10d 000f 	add.w	r0, sp, #15
20021afe:	f7ff ff4b 	bl	20021998 <sd1_get_rsp>
20021b02:	f89d 300f 	ldrb.w	r3, [sp, #15]
20021b06:	2b03      	cmp	r3, #3
20021b08:	d1f1      	bne.n	20021aee <sdmmc1_sdnand+0xee>
20021b0a:	9d04      	ldr	r5, [sp, #16]
20021b0c:	2014      	movs	r0, #20
20021b0e:	0c2e      	lsrs	r6, r5, #16
20021b10:	0436      	lsls	r6, r6, #16
20021b12:	f000 fb66 	bl	200221e2 <HAL_Delay_us>
20021b16:	4631      	mov	r1, r6
20021b18:	2009      	movs	r0, #9
20021b1a:	f7ff feff 	bl	2002191c <sd1_send_cmd>
20021b1e:	3801      	subs	r0, #1
20021b20:	b2c0      	uxtb	r0, r0
20021b22:	2801      	cmp	r0, #1
20021b24:	d95a      	bls.n	20021bdc <sdmmc1_sdnand+0x1dc>
20021b26:	ab06      	add	r3, sp, #24
20021b28:	aa05      	add	r2, sp, #20
20021b2a:	a904      	add	r1, sp, #16
20021b2c:	f10d 000f 	add.w	r0, sp, #15
20021b30:	9400      	str	r4, [sp, #0]
20021b32:	f7ff ff31 	bl	20021998 <sd1_get_rsp>
20021b36:	e9dd 2004 	ldrd	r2, r0, [sp, #16]
20021b3a:	9f06      	ldr	r7, [sp, #24]
20021b3c:	9907      	ldr	r1, [sp, #28]
20021b3e:	0e3b      	lsrs	r3, r7, #24
20021b40:	ea43 2301 	orr.w	r3, r3, r1, lsl #8
20021b44:	0e01      	lsrs	r1, r0, #24
20021b46:	ea41 2107 	orr.w	r1, r1, r7, lsl #8
20021b4a:	9105      	str	r1, [sp, #20]
20021b4c:	0e11      	lsrs	r1, r2, #24
20021b4e:	9304      	str	r3, [sp, #16]
20021b50:	ea41 2100 	orr.w	r1, r1, r0, lsl #8
20021b54:	0212      	lsls	r2, r2, #8
20021b56:	0f9b      	lsrs	r3, r3, #30
20021b58:	9106      	str	r1, [sp, #24]
20021b5a:	9207      	str	r2, [sp, #28]
20021b5c:	d01d      	beq.n	20021b9a <sdmmc1_sdnand+0x19a>
20021b5e:	2b01      	cmp	r3, #1
20021b60:	d13e      	bne.n	20021be0 <sdmmc1_sdnand+0x1e0>
20021b62:	2300      	movs	r3, #0
20021b64:	4a22      	ldr	r2, [pc, #136]	@ (20021bf0 <sdmmc1_sdnand+0x1f0>)
20021b66:	2014      	movs	r0, #20
20021b68:	7013      	strb	r3, [r2, #0]
20021b6a:	f44f 7200 	mov.w	r2, #512	@ 0x200
20021b6e:	4b1d      	ldr	r3, [pc, #116]	@ (20021be4 <sdmmc1_sdnand+0x1e4>)
20021b70:	631a      	str	r2, [r3, #48]	@ 0x30
20021b72:	6b1a      	ldr	r2, [r3, #48]	@ 0x30
20021b74:	f042 0202 	orr.w	r2, r2, #2
20021b78:	631a      	str	r2, [r3, #48]	@ 0x30
20021b7a:	4a1e      	ldr	r2, [pc, #120]	@ (20021bf4 <sdmmc1_sdnand+0x1f4>)
20021b7c:	621a      	str	r2, [r3, #32]
20021b7e:	2200      	movs	r2, #0
20021b80:	63da      	str	r2, [r3, #60]	@ 0x3c
20021b82:	f000 fb2e 	bl	200221e2 <HAL_Delay_us>
20021b86:	4631      	mov	r1, r6
20021b88:	2007      	movs	r0, #7
20021b8a:	f7ff fec7 	bl	2002191c <sd1_send_cmd>
20021b8e:	3801      	subs	r0, #1
20021b90:	b2c0      	uxtb	r0, r0
20021b92:	2801      	cmp	r0, #1
20021b94:	d803      	bhi.n	20021b9e <sdmmc1_sdnand+0x19e>
20021b96:	2037      	movs	r0, #55	@ 0x37
20021b98:	e75c      	b.n	20021a54 <sdmmc1_sdnand+0x54>
20021b9a:	2301      	movs	r3, #1
20021b9c:	e7e2      	b.n	20021b64 <sdmmc1_sdnand+0x164>
20021b9e:	ab06      	add	r3, sp, #24
20021ba0:	9400      	str	r4, [sp, #0]
20021ba2:	aa05      	add	r2, sp, #20
20021ba4:	a904      	add	r1, sp, #16
20021ba6:	f10d 000f 	add.w	r0, sp, #15
20021baa:	f7ff fef5 	bl	20021998 <sd1_get_rsp>
20021bae:	f89d 300f 	ldrb.w	r3, [sp, #15]
20021bb2:	2b07      	cmp	r3, #7
20021bb4:	d1ef      	bne.n	20021b96 <sdmmc1_sdnand+0x196>
20021bb6:	2014      	movs	r0, #20
20021bb8:	f000 fb13 	bl	200221e2 <HAL_Delay_us>
20021bbc:	2102      	movs	r1, #2
20021bbe:	2006      	movs	r0, #6
20021bc0:	0c2a      	lsrs	r2, r5, #16
20021bc2:	f7ff fecb 	bl	2002195c <sd1_send_acmd>
20021bc6:	3801      	subs	r0, #1
20021bc8:	b2c0      	uxtb	r0, r0
20021bca:	2801      	cmp	r0, #1
20021bcc:	bf8c      	ite	hi
20021bce:	2001      	movhi	r0, #1
20021bd0:	2036      	movls	r0, #54	@ 0x36
20021bd2:	e73f      	b.n	20021a54 <sdmmc1_sdnand+0x54>
20021bd4:	2034      	movs	r0, #52	@ 0x34
20021bd6:	e73d      	b.n	20021a54 <sdmmc1_sdnand+0x54>
20021bd8:	2032      	movs	r0, #50	@ 0x32
20021bda:	e73b      	b.n	20021a54 <sdmmc1_sdnand+0x54>
20021bdc:	2039      	movs	r0, #57	@ 0x39
20021bde:	e739      	b.n	20021a54 <sdmmc1_sdnand+0x54>
20021be0:	2054      	movs	r0, #84	@ 0x54
20021be2:	e737      	b.n	20021a54 <sdmmc1_sdnand+0x54>
20021be4:	50045000 	.word	0x50045000
20021be8:	00016700 	.word	0x00016700
20021bec:	40ff8000 	.word	0x40ff8000
20021bf0:	20002c08 	.word	0x20002c08
20021bf4:	00249f00 	.word	0x00249f00

20021bf8 <sd_read_data>:
20021bf8:	b570      	push	{r4, r5, r6, lr}
20021bfa:	f1b1 4fc0 	cmp.w	r1, #1610612736	@ 0x60000000
20021bfe:	4605      	mov	r5, r0
20021c00:	4614      	mov	r4, r2
20021c02:	b088      	sub	sp, #32
20021c04:	d314      	bcc.n	20021c30 <sd_read_data+0x38>
20021c06:	2a00      	cmp	r2, #0
20021c08:	dd12      	ble.n	20021c30 <sd_read_data+0x38>
20021c0a:	f001 021f 	and.w	r2, r1, #31
20021c0e:	4422      	add	r2, r4
20021c10:	f021 031f 	bic.w	r3, r1, #31
20021c14:	f3bf 8f4f 	dsb	sy
20021c18:	4e30      	ldr	r6, [pc, #192]	@ (20021cdc <sd_read_data+0xe4>)
20021c1a:	441a      	add	r2, r3
20021c1c:	f8c6 325c 	str.w	r3, [r6, #604]	@ 0x25c
20021c20:	3320      	adds	r3, #32
20021c22:	1ad0      	subs	r0, r2, r3
20021c24:	2800      	cmp	r0, #0
20021c26:	dcf9      	bgt.n	20021c1c <sd_read_data+0x24>
20021c28:	f3bf 8f4f 	dsb	sy
20021c2c:	f3bf 8f6f 	isb	sy
20021c30:	2200      	movs	r2, #0
20021c32:	4b2b      	ldr	r3, [pc, #172]	@ (20021ce0 <sd_read_data+0xe8>)
20021c34:	631a      	str	r2, [r3, #48]	@ 0x30
20021c36:	4a2b      	ldr	r2, [pc, #172]	@ (20021ce4 <sd_read_data+0xec>)
20021c38:	639a      	str	r2, [r3, #56]	@ 0x38
20021c3a:	2280      	movs	r2, #128	@ 0x80
20021c3c:	63d9      	str	r1, [r3, #60]	@ 0x3c
20021c3e:	635a      	str	r2, [r3, #52]	@ 0x34
20021c40:	f8d3 20a8 	ldr.w	r2, [r3, #168]	@ 0xa8
20021c44:	2101      	movs	r1, #1
20021c46:	f422 127c 	bic.w	r2, r2, #4128768	@ 0x3f0000
20021c4a:	f442 1264 	orr.w	r2, r2, #3735552	@ 0x390000
20021c4e:	f8c3 20a8 	str.w	r2, [r3, #168]	@ 0xa8
20021c52:	f44f 6228 	mov.w	r2, #2688	@ 0xa80
20021c56:	631a      	str	r2, [r3, #48]	@ 0x30
20021c58:	6b1a      	ldr	r2, [r3, #48]	@ 0x30
20021c5a:	4608      	mov	r0, r1
20021c5c:	f022 0220 	bic.w	r2, r2, #32
20021c60:	631a      	str	r2, [r3, #48]	@ 0x30
20021c62:	6b1a      	ldr	r2, [r3, #48]	@ 0x30
20021c64:	f042 0201 	orr.w	r2, r2, #1
20021c68:	631a      	str	r2, [r3, #48]	@ 0x30
20021c6a:	f7ff fea5 	bl	200219b8 <sd1_read>
20021c6e:	2014      	movs	r0, #20
20021c70:	f000 fab7 	bl	200221e2 <HAL_Delay_us>
20021c74:	4b1c      	ldr	r3, [pc, #112]	@ (20021ce8 <sd_read_data+0xf0>)
20021c76:	781b      	ldrb	r3, [r3, #0]
20021c78:	b903      	cbnz	r3, 20021c7c <sd_read_data+0x84>
20021c7a:	0a6d      	lsrs	r5, r5, #9
20021c7c:	4629      	mov	r1, r5
20021c7e:	2011      	movs	r0, #17
20021c80:	f7ff fe4c 	bl	2002191c <sd1_send_cmd>
20021c84:	3801      	subs	r0, #1
20021c86:	b2c0      	uxtb	r0, r0
20021c88:	2801      	cmp	r0, #1
20021c8a:	d802      	bhi.n	20021c92 <sd_read_data+0x9a>
20021c8c:	2000      	movs	r0, #0
20021c8e:	b008      	add	sp, #32
20021c90:	bd70      	pop	{r4, r5, r6, pc}
20021c92:	ab07      	add	r3, sp, #28
20021c94:	9300      	str	r3, [sp, #0]
20021c96:	aa05      	add	r2, sp, #20
20021c98:	ab06      	add	r3, sp, #24
20021c9a:	a904      	add	r1, sp, #16
20021c9c:	f10d 000f 	add.w	r0, sp, #15
20021ca0:	f7ff fe7a 	bl	20021998 <sd1_get_rsp>
20021ca4:	f89d 300f 	ldrb.w	r3, [sp, #15]
20021ca8:	2b11      	cmp	r3, #17
20021caa:	d1ef      	bne.n	20021c8c <sd_read_data+0x94>
20021cac:	f04f 33ff 	mov.w	r3, #4294967295
20021cb0:	4d0e      	ldr	r5, [pc, #56]	@ (20021cec <sd_read_data+0xf4>)
20021cb2:	602b      	str	r3, [r5, #0]
20021cb4:	2320      	movs	r3, #32
20021cb6:	62eb      	str	r3, [r5, #44]	@ 0x2c
20021cb8:	f7ff fe8e 	bl	200219d8 <sd1_wait_read>
20021cbc:	682b      	ldr	r3, [r5, #0]
20021cbe:	061a      	lsls	r2, r3, #24
20021cc0:	d4e4      	bmi.n	20021c8c <sd_read_data+0x94>
20021cc2:	682b      	ldr	r3, [r5, #0]
20021cc4:	065b      	lsls	r3, r3, #25
20021cc6:	d4e1      	bmi.n	20021c8c <sd_read_data+0x94>
20021cc8:	4b05      	ldr	r3, [pc, #20]	@ (20021ce0 <sd_read_data+0xe8>)
20021cca:	6b5a      	ldr	r2, [r3, #52]	@ 0x34
20021ccc:	2a00      	cmp	r2, #0
20021cce:	d1fc      	bne.n	20021cca <sd_read_data+0xd2>
20021cd0:	6b1a      	ldr	r2, [r3, #48]	@ 0x30
20021cd2:	4620      	mov	r0, r4
20021cd4:	f022 0201 	bic.w	r2, r2, #1
20021cd8:	631a      	str	r2, [r3, #48]	@ 0x30
20021cda:	e7d8      	b.n	20021c8e <sd_read_data+0x96>
20021cdc:	e000ed00 	.word	0xe000ed00
20021ce0:	50081000 	.word	0x50081000
20021ce4:	50045200 	.word	0x50045200
20021ce8:	20002c08 	.word	0x20002c08
20021cec:	50045000 	.word	0x50045000

20021cf0 <sd_read_multi>:
20021cf0:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
20021cf4:	4680      	mov	r8, r0
20021cf6:	460e      	mov	r6, r1
20021cf8:	4615      	mov	r5, r2
20021cfa:	b089      	sub	sp, #36	@ 0x24
20021cfc:	2a00      	cmp	r2, #0
20021cfe:	d059      	beq.n	20021db4 <sd_read_multi+0xc4>
20021d00:	f3c2 0308 	ubfx	r3, r2, #0, #9
20021d04:	2b00      	cmp	r3, #0
20021d06:	d155      	bne.n	20021db4 <sd_read_multi+0xc4>
20021d08:	4691      	mov	r9, r2
20021d0a:	4c4d      	ldr	r4, [pc, #308]	@ (20021e40 <sd_read_multi+0x150>)
20021d0c:	f8df b140 	ldr.w	fp, [pc, #320]	@ 20021e50 <sd_read_multi+0x160>
20021d10:	f8d4 30a8 	ldr.w	r3, [r4, #168]	@ 0xa8
20021d14:	f423 137c 	bic.w	r3, r3, #4128768	@ 0x3f0000
20021d18:	f443 1364 	orr.w	r3, r3, #3735552	@ 0x390000
20021d1c:	f8c4 30a8 	str.w	r3, [r4, #168]	@ 0xa8
20021d20:	f5b9 3f00 	cmp.w	r9, #131072	@ 0x20000
20021d24:	bf2c      	ite	cs
20021d26:	21ff      	movcs	r1, #255	@ 0xff
20021d28:	ea4f 2159 	movcc.w	r1, r9, lsr #9
20021d2c:	f1b6 4fc0 	cmp.w	r6, #1610612736	@ 0x60000000
20021d30:	ea4f 2741 	mov.w	r7, r1, lsl #9
20021d34:	d312      	bcc.n	20021d5c <sd_read_multi+0x6c>
20021d36:	b18f      	cbz	r7, 20021d5c <sd_read_multi+0x6c>
20021d38:	f006 021f 	and.w	r2, r6, #31
20021d3c:	443a      	add	r2, r7
20021d3e:	f026 031f 	bic.w	r3, r6, #31
20021d42:	f3bf 8f4f 	dsb	sy
20021d46:	441a      	add	r2, r3
20021d48:	f8cb 325c 	str.w	r3, [fp, #604]	@ 0x25c
20021d4c:	3320      	adds	r3, #32
20021d4e:	1ad0      	subs	r0, r2, r3
20021d50:	2800      	cmp	r0, #0
20021d52:	dcf9      	bgt.n	20021d48 <sd_read_multi+0x58>
20021d54:	f3bf 8f4f 	dsb	sy
20021d58:	f3bf 8f6f 	isb	sy
20021d5c:	6b23      	ldr	r3, [r4, #48]	@ 0x30
20021d5e:	f04f 32ff 	mov.w	r2, #4294967295
20021d62:	f023 0301 	bic.w	r3, r3, #1
20021d66:	6323      	str	r3, [r4, #48]	@ 0x30
20021d68:	4b36      	ldr	r3, [pc, #216]	@ (20021e44 <sd_read_multi+0x154>)
20021d6a:	2001      	movs	r0, #1
20021d6c:	63a3      	str	r3, [r4, #56]	@ 0x38
20021d6e:	08bb      	lsrs	r3, r7, #2
20021d70:	63e6      	str	r6, [r4, #60]	@ 0x3c
20021d72:	6363      	str	r3, [r4, #52]	@ 0x34
20021d74:	f44f 6328 	mov.w	r3, #2688	@ 0xa80
20021d78:	6323      	str	r3, [r4, #48]	@ 0x30
20021d7a:	6b23      	ldr	r3, [r4, #48]	@ 0x30
20021d7c:	b2c9      	uxtb	r1, r1
20021d7e:	f023 0320 	bic.w	r3, r3, #32
20021d82:	6323      	str	r3, [r4, #48]	@ 0x30
20021d84:	4b30      	ldr	r3, [pc, #192]	@ (20021e48 <sd_read_multi+0x158>)
20021d86:	601a      	str	r2, [r3, #0]
20021d88:	f7ff fe16 	bl	200219b8 <sd1_read>
20021d8c:	6b23      	ldr	r3, [r4, #48]	@ 0x30
20021d8e:	f043 0301 	orr.w	r3, r3, #1
20021d92:	6323      	str	r3, [r4, #48]	@ 0x30
20021d94:	4b2d      	ldr	r3, [pc, #180]	@ (20021e4c <sd_read_multi+0x15c>)
20021d96:	781b      	ldrb	r3, [r3, #0]
20021d98:	b983      	cbnz	r3, 20021dbc <sd_read_multi+0xcc>
20021d9a:	ea4f 2158 	mov.w	r1, r8, lsr #9
20021d9e:	2012      	movs	r0, #18
20021da0:	f7ff fdbc 	bl	2002191c <sd1_send_cmd>
20021da4:	3801      	subs	r0, #1
20021da6:	2801      	cmp	r0, #1
20021da8:	d80a      	bhi.n	20021dc0 <sd_read_multi+0xd0>
20021daa:	4a25      	ldr	r2, [pc, #148]	@ (20021e40 <sd_read_multi+0x150>)
20021dac:	6b13      	ldr	r3, [r2, #48]	@ 0x30
20021dae:	f023 0301 	bic.w	r3, r3, #1
20021db2:	6313      	str	r3, [r2, #48]	@ 0x30
20021db4:	2000      	movs	r0, #0
20021db6:	b009      	add	sp, #36	@ 0x24
20021db8:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
20021dbc:	4641      	mov	r1, r8
20021dbe:	e7ee      	b.n	20021d9e <sd_read_multi+0xae>
20021dc0:	ab07      	add	r3, sp, #28
20021dc2:	9300      	str	r3, [sp, #0]
20021dc4:	aa05      	add	r2, sp, #20
20021dc6:	ab06      	add	r3, sp, #24
20021dc8:	a904      	add	r1, sp, #16
20021dca:	f10d 000f 	add.w	r0, sp, #15
20021dce:	f7ff fde3 	bl	20021998 <sd1_get_rsp>
20021dd2:	f89d 300f 	ldrb.w	r3, [sp, #15]
20021dd6:	2b12      	cmp	r3, #18
20021dd8:	d1e7      	bne.n	20021daa <sd_read_multi+0xba>
20021dda:	2220      	movs	r2, #32
20021ddc:	f8df a068 	ldr.w	sl, [pc, #104]	@ 20021e48 <sd_read_multi+0x158>
20021de0:	f8ca 202c 	str.w	r2, [sl, #44]	@ 0x2c
20021de4:	f7ff fdf8 	bl	200219d8 <sd1_wait_read>
20021de8:	f8da 3000 	ldr.w	r3, [sl]
20021dec:	f013 0fc0 	tst.w	r3, #192	@ 0xc0
20021df0:	d008      	beq.n	20021e04 <sd_read_multi+0x114>
20021df2:	6b23      	ldr	r3, [r4, #48]	@ 0x30
20021df4:	2100      	movs	r1, #0
20021df6:	f023 0301 	bic.w	r3, r3, #1
20021dfa:	6323      	str	r3, [r4, #48]	@ 0x30
20021dfc:	200c      	movs	r0, #12
20021dfe:	f7ff fd8d 	bl	2002191c <sd1_send_cmd>
20021e02:	e7d7      	b.n	20021db4 <sd_read_multi+0xc4>
20021e04:	6b61      	ldr	r1, [r4, #52]	@ 0x34
20021e06:	2900      	cmp	r1, #0
20021e08:	d1fc      	bne.n	20021e04 <sd_read_multi+0x114>
20021e0a:	6b23      	ldr	r3, [r4, #48]	@ 0x30
20021e0c:	200c      	movs	r0, #12
20021e0e:	f023 0301 	bic.w	r3, r3, #1
20021e12:	6323      	str	r3, [r4, #48]	@ 0x30
20021e14:	f7ff fd82 	bl	2002191c <sd1_send_cmd>
20021e18:	3801      	subs	r0, #1
20021e1a:	2801      	cmp	r0, #1
20021e1c:	d9ca      	bls.n	20021db4 <sd_read_multi+0xc4>
20021e1e:	ab07      	add	r3, sp, #28
20021e20:	9300      	str	r3, [sp, #0]
20021e22:	aa05      	add	r2, sp, #20
20021e24:	ab06      	add	r3, sp, #24
20021e26:	a904      	add	r1, sp, #16
20021e28:	f10d 000f 	add.w	r0, sp, #15
20021e2c:	f7ff fdb4 	bl	20021998 <sd1_get_rsp>
20021e30:	ebb9 0907 	subs.w	r9, r9, r7
20021e34:	443e      	add	r6, r7
20021e36:	44b8      	add	r8, r7
20021e38:	f47f af72 	bne.w	20021d20 <sd_read_multi+0x30>
20021e3c:	4628      	mov	r0, r5
20021e3e:	e7ba      	b.n	20021db6 <sd_read_multi+0xc6>
20021e40:	50081000 	.word	0x50081000
20021e44:	50045200 	.word	0x50045200
20021e48:	50045000 	.word	0x50045000
20021e4c:	20002c08 	.word	0x20002c08
20021e50:	e000ed00 	.word	0xe000ed00

20021e54 <sifli_hash_calculate>:
20021e54:	e92d 47f0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, lr}
20021e58:	460c      	mov	r4, r1
20021e5a:	4615      	mov	r5, r2
20021e5c:	4699      	mov	r9, r3
20021e5e:	4680      	mov	r8, r0
20021e60:	2800      	cmp	r0, #0
20021e62:	d03f      	beq.n	20021ee4 <sifli_hash_calculate+0x90>
20021e64:	2900      	cmp	r1, #0
20021e66:	d03d      	beq.n	20021ee4 <sifli_hash_calculate+0x90>
20021e68:	2a00      	cmp	r2, #0
20021e6a:	d03b      	beq.n	20021ee4 <sifli_hash_calculate+0x90>
20021e6c:	2b03      	cmp	r3, #3
20021e6e:	d839      	bhi.n	20021ee4 <sifli_hash_calculate+0x90>
20021e70:	f000 facc 	bl	2002240c <HAL_HASH_reset>
20021e74:	2200      	movs	r2, #0
20021e76:	4649      	mov	r1, r9
20021e78:	4610      	mov	r0, r2
20021e7a:	f000 facf 	bl	2002241c <HAL_HASH_init>
20021e7e:	f5b4 7f80 	cmp.w	r4, #256	@ 0x100
20021e82:	d929      	bls.n	20021ed8 <sifli_hash_calculate+0x84>
20021e84:	2600      	movs	r6, #0
20021e86:	4637      	mov	r7, r6
20021e88:	f506 7680 	add.w	r6, r6, #256	@ 0x100
20021e8c:	42a6      	cmp	r6, r4
20021e8e:	bf34      	ite	cc
20021e90:	f04f 0a00 	movcc.w	sl, #0
20021e94:	f04f 0a01 	movcs.w	sl, #1
20021e98:	b14f      	cbz	r7, 20021eae <sifli_hash_calculate+0x5a>
20021e9a:	f000 fab7 	bl	2002240c <HAL_HASH_reset>
20021e9e:	42a6      	cmp	r6, r4
20021ea0:	bf2c      	ite	cs
20021ea2:	463a      	movcs	r2, r7
20021ea4:	2200      	movcc	r2, #0
20021ea6:	4649      	mov	r1, r9
20021ea8:	4628      	mov	r0, r5
20021eaa:	f000 fab7 	bl	2002241c <HAL_HASH_init>
20021eae:	42a6      	cmp	r6, r4
20021eb0:	bf34      	ite	cc
20021eb2:	f44f 7180 	movcc.w	r1, #256	@ 0x100
20021eb6:	1be1      	subcs	r1, r4, r7
20021eb8:	4652      	mov	r2, sl
20021eba:	eb08 0007 	add.w	r0, r8, r7
20021ebe:	f000 fa87 	bl	200223d0 <HAL_HASH_run>
20021ec2:	4628      	mov	r0, r5
20021ec4:	f000 fad8 	bl	20022478 <HAL_HASH_result>
20021ec8:	42a6      	cmp	r6, r4
20021eca:	d3dc      	bcc.n	20021e86 <sifli_hash_calculate+0x32>
20021ecc:	4628      	mov	r0, r5
20021ece:	f000 fad3 	bl	20022478 <HAL_HASH_result>
20021ed2:	2000      	movs	r0, #0
20021ed4:	e8bd 87f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, pc}
20021ed8:	2201      	movs	r2, #1
20021eda:	4621      	mov	r1, r4
20021edc:	4640      	mov	r0, r8
20021ede:	f000 fa77 	bl	200223d0 <HAL_HASH_run>
20021ee2:	e7f3      	b.n	20021ecc <sifli_hash_calculate+0x78>
20021ee4:	f04f 30ff 	mov.w	r0, #4294967295
20021ee8:	e7f4      	b.n	20021ed4 <sifli_hash_calculate+0x80>

20021eea <sifli_hash_verify>:
20021eea:	b5f0      	push	{r4, r5, r6, r7, lr}
20021eec:	4605      	mov	r5, r0
20021eee:	b089      	sub	sp, #36	@ 0x24
20021ef0:	460f      	mov	r7, r1
20021ef2:	4614      	mov	r4, r2
20021ef4:	2100      	movs	r1, #0
20021ef6:	2220      	movs	r2, #32
20021ef8:	4668      	mov	r0, sp
20021efa:	461e      	mov	r6, r3
20021efc:	f008 fdea 	bl	2002aad4 <memset>
20021f00:	b91d      	cbnz	r5, 20021f0a <sifli_hash_verify+0x20>
20021f02:	f04f 30ff 	mov.w	r0, #4294967295
20021f06:	b009      	add	sp, #36	@ 0x24
20021f08:	bdf0      	pop	{r4, r5, r6, r7, pc}
20021f0a:	2c00      	cmp	r4, #0
20021f0c:	d0f9      	beq.n	20021f02 <sifli_hash_verify+0x18>
20021f0e:	2302      	movs	r3, #2
20021f10:	466a      	mov	r2, sp
20021f12:	4639      	mov	r1, r7
20021f14:	4628      	mov	r0, r5
20021f16:	f7ff ff9d 	bl	20021e54 <sifli_hash_calculate>
20021f1a:	2800      	cmp	r0, #0
20021f1c:	d1f1      	bne.n	20021f02 <sifli_hash_verify+0x18>
20021f1e:	4632      	mov	r2, r6
20021f20:	4621      	mov	r1, r4
20021f22:	4668      	mov	r0, sp
20021f24:	f008 fdc6 	bl	2002aab4 <memcmp>
20021f28:	3800      	subs	r0, #0
20021f2a:	bf18      	it	ne
20021f2c:	2001      	movne	r0, #1
20021f2e:	4240      	negs	r0, r0
20021f30:	e7e9      	b.n	20021f06 <sifli_hash_verify+0x1c>

20021f32 <sifli_sigkey_pub_verify>:
20021f32:	2300      	movs	r3, #0
20021f34:	b537      	push	{r0, r1, r2, r4, r5, lr}
20021f36:	4604      	mov	r4, r0
20021f38:	460d      	mov	r5, r1
20021f3a:	2208      	movs	r2, #8
20021f3c:	4669      	mov	r1, sp
20021f3e:	2003      	movs	r0, #3
20021f40:	e9cd 3300 	strd	r3, r3, [sp]
20021f44:	f7ff f88a 	bl	2002105c <sifli_hw_efuse_read>
20021f48:	2808      	cmp	r0, #8
20021f4a:	4603      	mov	r3, r0
20021f4c:	d106      	bne.n	20021f5c <sifli_sigkey_pub_verify+0x2a>
20021f4e:	466a      	mov	r2, sp
20021f50:	4629      	mov	r1, r5
20021f52:	4620      	mov	r0, r4
20021f54:	f7ff ffc9 	bl	20021eea <sifli_hash_verify>
20021f58:	b003      	add	sp, #12
20021f5a:	bd30      	pop	{r4, r5, pc}
20021f5c:	f04f 30ff 	mov.w	r0, #4294967295
20021f60:	e7fa      	b.n	20021f58 <sifli_sigkey_pub_verify+0x26>

20021f62 <sifli_img_sig_hash_verify>:
20021f62:	b5f0      	push	{r4, r5, r6, r7, lr}
20021f64:	461f      	mov	r7, r3
20021f66:	4616      	mov	r6, r2
20021f68:	b08d      	sub	sp, #52	@ 0x34
20021f6a:	2220      	movs	r2, #32
20021f6c:	4604      	mov	r4, r0
20021f6e:	460d      	mov	r5, r1
20021f70:	a804      	add	r0, sp, #16
20021f72:	2100      	movs	r1, #0
20021f74:	f008 fdae 	bl	2002aad4 <memset>
20021f78:	2302      	movs	r3, #2
20021f7a:	4639      	mov	r1, r7
20021f7c:	4630      	mov	r0, r6
20021f7e:	aa04      	add	r2, sp, #16
20021f80:	f7ff ff68 	bl	20021e54 <sifli_hash_calculate>
20021f84:	b118      	cbz	r0, 20021f8e <sifli_img_sig_hash_verify+0x2c>
20021f86:	f04f 30ff 	mov.w	r0, #4294967295
20021f8a:	b00d      	add	sp, #52	@ 0x34
20021f8c:	bdf0      	pop	{r4, r5, r6, r7, pc}
20021f8e:	a802      	add	r0, sp, #8
20021f90:	f007 fb14 	bl	200295bc <mbedtls_pk_init>
20021f94:	4629      	mov	r1, r5
20021f96:	f44f 7293 	mov.w	r2, #294	@ 0x126
20021f9a:	a802      	add	r0, sp, #8
20021f9c:	f007 fc1a 	bl	200297d4 <mbedtls_pk_parse_public_key>
20021fa0:	4601      	mov	r1, r0
20021fa2:	2800      	cmp	r0, #0
20021fa4:	d1ef      	bne.n	20021f86 <sifli_img_sig_hash_verify+0x24>
20021fa6:	2206      	movs	r2, #6
20021fa8:	9803      	ldr	r0, [sp, #12]
20021faa:	f007 fcba 	bl	20029922 <mbedtls_rsa_set_padding>
20021fae:	f44f 7380 	mov.w	r3, #256	@ 0x100
20021fb2:	2106      	movs	r1, #6
20021fb4:	e9cd 4300 	strd	r4, r3, [sp]
20021fb8:	aa04      	add	r2, sp, #16
20021fba:	2320      	movs	r3, #32
20021fbc:	a802      	add	r0, sp, #8
20021fbe:	f007 fb31 	bl	20029624 <mbedtls_pk_verify>
20021fc2:	3800      	subs	r0, #0
20021fc4:	bf18      	it	ne
20021fc6:	2001      	movne	r0, #1
20021fc8:	4240      	negs	r0, r0
20021fca:	e7de      	b.n	20021f8a <sifli_img_sig_hash_verify+0x28>

20021fcc <sifli_secboot_exception>:
20021fcc:	2801      	cmp	r0, #1
20021fce:	b508      	push	{r3, lr}
20021fd0:	d004      	beq.n	20021fdc <sifli_secboot_exception+0x10>
20021fd2:	2802      	cmp	r0, #2
20021fd4:	d009      	beq.n	20021fea <sifli_secboot_exception+0x1e>
20021fd6:	2213      	movs	r2, #19
20021fd8:	4905      	ldr	r1, [pc, #20]	@ (20021ff0 <sifli_secboot_exception+0x24>)
20021fda:	e001      	b.n	20021fe0 <sifli_secboot_exception+0x14>
20021fdc:	2217      	movs	r2, #23
20021fde:	4905      	ldr	r1, [pc, #20]	@ (20021ff4 <sifli_secboot_exception+0x28>)
20021fe0:	4805      	ldr	r0, [pc, #20]	@ (20021ff8 <sifli_secboot_exception+0x2c>)
20021fe2:	f7fe f959 	bl	20020298 <boot_uart_tx>
20021fe6:	e7fe      	b.n	20021fe6 <sifli_secboot_exception+0x1a>
20021fe8:	bd08      	pop	{r3, pc}
20021fea:	2219      	movs	r2, #25
20021fec:	4903      	ldr	r1, [pc, #12]	@ (20021ffc <sifli_secboot_exception+0x30>)
20021fee:	e7f7      	b.n	20021fe0 <sifli_secboot_exception+0x14>
20021ff0:	2002ac32 	.word	0x2002ac32
20021ff4:	2002ac00 	.word	0x2002ac00
20021ff8:	50084000 	.word	0x50084000
20021ffc:	2002ac18 	.word	0x2002ac18

20022000 <BSP_GetFlash1DIV>:
20022000:	4b01      	ldr	r3, [pc, #4]	@ (20022008 <BSP_GetFlash1DIV+0x8>)
20022002:	8818      	ldrh	r0, [r3, #0]
20022004:	4770      	bx	lr
20022006:	bf00      	nop
20022008:	20002c0c 	.word	0x20002c0c

2002200c <BSP_GetFlash2DIV>:
2002200c:	4b01      	ldr	r3, [pc, #4]	@ (20022014 <BSP_GetFlash2DIV+0x8>)
2002200e:	8818      	ldrh	r0, [r3, #0]
20022010:	4770      	bx	lr
20022012:	bf00      	nop
20022014:	20002c0a 	.word	0x20002c0a

20022018 <BSP_SetFlash1DIV>:
20022018:	4b01      	ldr	r3, [pc, #4]	@ (20022020 <BSP_SetFlash1DIV+0x8>)
2002201a:	8018      	strh	r0, [r3, #0]
2002201c:	4770      	bx	lr
2002201e:	bf00      	nop
20022020:	20002c0c 	.word	0x20002c0c

20022024 <BSP_SetFlash2DIV>:
20022024:	4b01      	ldr	r3, [pc, #4]	@ (2002202c <BSP_SetFlash2DIV+0x8>)
20022026:	8018      	strh	r0, [r3, #0]
20022028:	4770      	bx	lr
2002202a:	bf00      	nop
2002202c:	20002c0a 	.word	0x20002c0a

20022030 <boot_images>:
20022030:	4770      	bx	lr

20022032 <SystemPowerOnModeInit>:
20022032:	4770      	bx	lr

20022034 <SystemInit>:
20022034:	b508      	push	{r3, lr}
20022036:	4a10      	ldr	r2, [pc, #64]	@ (20022078 <SystemInit+0x44>)
20022038:	4b10      	ldr	r3, [pc, #64]	@ (2002207c <SystemInit+0x48>)
2002203a:	609a      	str	r2, [r3, #8]
2002203c:	f8d3 2088 	ldr.w	r2, [r3, #136]	@ 0x88
20022040:	f042 023f 	orr.w	r2, r2, #63	@ 0x3f
20022044:	f8c3 2088 	str.w	r2, [r3, #136]	@ 0x88
20022048:	f8d3 2088 	ldr.w	r2, [r3, #136]	@ 0x88
2002204c:	f442 0270 	orr.w	r2, r2, #15728640	@ 0xf00000
20022050:	f8c3 2088 	str.w	r2, [r3, #136]	@ 0x88
20022054:	f7ff fa70 	bl	20021538 <hw_preinit0>
20022058:	f7fe f958 	bl	2002030c <mpu_config>
2002205c:	4b08      	ldr	r3, [pc, #32]	@ (20022080 <SystemInit+0x4c>)
2002205e:	681b      	ldr	r3, [r3, #0]
20022060:	07db      	lsls	r3, r3, #31
20022062:	d401      	bmi.n	20022068 <SystemInit+0x34>
20022064:	f7ff ffe4 	bl	20022030 <boot_images>
20022068:	f7fe f951 	bl	2002030e <cache_enable>
2002206c:	f7ff ffe1 	bl	20022032 <SystemPowerOnModeInit>
20022070:	4b04      	ldr	r3, [pc, #16]	@ (20022084 <SystemInit+0x50>)
20022072:	4a05      	ldr	r2, [pc, #20]	@ (20022088 <SystemInit+0x54>)
20022074:	601a      	str	r2, [r3, #0]
20022076:	bd08      	pop	{r3, pc}
20022078:	20020000 	.word	0x20020000
2002207c:	e000ed00 	.word	0xe000ed00
20022080:	5000b000 	.word	0x5000b000
20022084:	20002c10 	.word	0x20002c10
20022088:	017d7840 	.word	0x017d7840

2002208c <pmu_ldo_inc>:
2002208c:	b510      	push	{r4, lr}
2002208e:	4b08      	ldr	r3, [pc, #32]	@ (200220b0 <pmu_ldo_inc+0x24>)
20022090:	f8d3 4094 	ldr.w	r4, [r3, #148]	@ 0x94
20022094:	4420      	add	r0, r4
20022096:	280e      	cmp	r0, #14
20022098:	bf38      	it	cc
2002209a:	200e      	movcc	r0, #14
2002209c:	280f      	cmp	r0, #15
2002209e:	bf28      	it	cs
200220a0:	200f      	movcs	r0, #15
200220a2:	f8c3 0094 	str.w	r0, [r3, #148]	@ 0x94
200220a6:	2014      	movs	r0, #20
200220a8:	f000 f89b 	bl	200221e2 <HAL_Delay_us>
200220ac:	4620      	mov	r0, r4
200220ae:	bd10      	pop	{r4, pc}
200220b0:	500ca000 	.word	0x500ca000

200220b4 <pmu_ldo_recover>:
200220b4:	4b01      	ldr	r3, [pc, #4]	@ (200220bc <pmu_ldo_recover+0x8>)
200220b6:	f8c3 0094 	str.w	r0, [r3, #148]	@ 0x94
200220ba:	4770      	bx	lr
200220bc:	500ca000 	.word	0x500ca000

200220c0 <Reset_Handler>:
200220c0:	f8df d048 	ldr.w	sp, [pc, #72]	@ 2002210c <AES_IRQHandler+0x2>
200220c4:	4812      	ldr	r0, [pc, #72]	@ (20022110 <AES_IRQHandler+0x6>)
200220c6:	f380 880a 	msr	MSPLIM, r0
200220ca:	f7ff ffb3 	bl	20022034 <SystemInit>
200220ce:	4c11      	ldr	r4, [pc, #68]	@ (20022114 <AES_IRQHandler+0xa>)
200220d0:	4d11      	ldr	r5, [pc, #68]	@ (20022118 <AES_IRQHandler+0xe>)
200220d2:	42ac      	cmp	r4, r5
200220d4:	da09      	bge.n	200220ea <Reset_Handler+0x2a>
200220d6:	6821      	ldr	r1, [r4, #0]
200220d8:	6862      	ldr	r2, [r4, #4]
200220da:	68a3      	ldr	r3, [r4, #8]
200220dc:	3b04      	subs	r3, #4
200220de:	bfa2      	ittt	ge
200220e0:	58c8      	ldrge	r0, [r1, r3]
200220e2:	50d0      	strge	r0, [r2, r3]
200220e4:	e7fa      	bge.n	200220dc <Reset_Handler+0x1c>
200220e6:	340c      	adds	r4, #12
200220e8:	e7f3      	b.n	200220d2 <Reset_Handler+0x12>
200220ea:	4b0c      	ldr	r3, [pc, #48]	@ (2002211c <AES_IRQHandler+0x12>)
200220ec:	4c0c      	ldr	r4, [pc, #48]	@ (20022120 <AES_IRQHandler+0x16>)
200220ee:	42a3      	cmp	r3, r4
200220f0:	da08      	bge.n	20022104 <Reset_Handler+0x44>
200220f2:	6819      	ldr	r1, [r3, #0]
200220f4:	685a      	ldr	r2, [r3, #4]
200220f6:	2000      	movs	r0, #0
200220f8:	3a04      	subs	r2, #4
200220fa:	bfa4      	itt	ge
200220fc:	5088      	strge	r0, [r1, r2]
200220fe:	e7fb      	bge.n	200220f8 <Reset_Handler+0x38>
20022100:	3308      	adds	r3, #8
20022102:	e7f4      	b.n	200220ee <Reset_Handler+0x2e>
20022104:	f7ff fa3e 	bl	20021584 <entry>

20022108 <HardFault_Handler>:
20022108:	e7fe      	b.n	20022108 <HardFault_Handler>

2002210a <AES_IRQHandler>:
2002210a:	e7fe      	b.n	2002210a <AES_IRQHandler>
2002210c:	20002000 	.word	0x20002000
20022110:	20000000 	.word	0x20000000
20022114:	2002c69c 	.word	0x2002c69c
20022118:	2002c6a8 	.word	0x2002c6a8
2002211c:	2002c6a8 	.word	0x2002c6a8
20022120:	2002c6b0 	.word	0x2002c6b0

20022124 <__aeabi_unwind_cpp_pr0>:
20022124:	2000      	movs	r0, #0
20022126:	4770      	bx	lr

20022128 <HAL_GetTick>:
20022128:	4b01      	ldr	r3, [pc, #4]	@ (20022130 <HAL_GetTick+0x8>)
2002212a:	6818      	ldr	r0, [r3, #0]
2002212c:	4770      	bx	lr
2002212e:	bf00      	nop
20022130:	2000cbec 	.word	0x2000cbec

20022134 <HAL_Delay_us_>:
20022134:	b538      	push	{r3, r4, r5, lr}
20022136:	4604      	mov	r4, r0
20022138:	4d16      	ldr	r5, [pc, #88]	@ (20022194 <HAL_Delay_us_+0x60>)
2002213a:	b128      	cbz	r0, 20022148 <HAL_Delay_us_+0x14>
2002213c:	682b      	ldr	r3, [r5, #0]
2002213e:	b11b      	cbz	r3, 20022148 <HAL_Delay_us_+0x14>
20022140:	f1b4 7f80 	cmp.w	r4, #16777216	@ 0x1000000
20022144:	d90a      	bls.n	2002215c <HAL_Delay_us_+0x28>
20022146:	e7fe      	b.n	20022146 <HAL_Delay_us_+0x12>
20022148:	2000      	movs	r0, #0
2002214a:	f003 f859 	bl	20025200 <HAL_RCC_GetHCLKFreq>
2002214e:	4b12      	ldr	r3, [pc, #72]	@ (20022198 <HAL_Delay_us_+0x64>)
20022150:	fbb0 f0f3 	udiv	r0, r0, r3
20022154:	6028      	str	r0, [r5, #0]
20022156:	2c00      	cmp	r4, #0
20022158:	d1f2      	bne.n	20022140 <HAL_Delay_us_+0xc>
2002215a:	bd38      	pop	{r3, r4, r5, pc}
2002215c:	4a0f      	ldr	r2, [pc, #60]	@ (2002219c <HAL_Delay_us_+0x68>)
2002215e:	6813      	ldr	r3, [r2, #0]
20022160:	f013 0301 	ands.w	r3, r3, #1
20022164:	d10d      	bne.n	20022182 <HAL_Delay_us_+0x4e>
20022166:	480e      	ldr	r0, [pc, #56]	@ (200221a0 <HAL_Delay_us_+0x6c>)
20022168:	f8d0 10fc 	ldr.w	r1, [r0, #252]	@ 0xfc
2002216c:	f041 7180 	orr.w	r1, r1, #16777216	@ 0x1000000
20022170:	f8c0 10fc 	str.w	r1, [r0, #252]	@ 0xfc
20022174:	6053      	str	r3, [r2, #4]
20022176:	6813      	ldr	r3, [r2, #0]
20022178:	f443 3300 	orr.w	r3, r3, #131072	@ 0x20000
2002217c:	f043 0301 	orr.w	r3, r3, #1
20022180:	6013      	str	r3, [r2, #0]
20022182:	682b      	ldr	r3, [r5, #0]
20022184:	4a05      	ldr	r2, [pc, #20]	@ (2002219c <HAL_Delay_us_+0x68>)
20022186:	435c      	muls	r4, r3
20022188:	6851      	ldr	r1, [r2, #4]
2002218a:	6853      	ldr	r3, [r2, #4]
2002218c:	1a5b      	subs	r3, r3, r1
2002218e:	429c      	cmp	r4, r3
20022190:	d8fb      	bhi.n	2002218a <HAL_Delay_us_+0x56>
20022192:	e7e2      	b.n	2002215a <HAL_Delay_us_+0x26>
20022194:	2000cbe8 	.word	0x2000cbe8
20022198:	000f4240 	.word	0x000f4240
2002219c:	e0001000 	.word	0xe0001000
200221a0:	e000ed00 	.word	0xe000ed00

200221a4 <HAL_Delay_us2_>:
200221a4:	b537      	push	{r0, r1, r2, r4, r5, lr}
200221a6:	9001      	str	r0, [sp, #4]
200221a8:	f04f 20e0 	mov.w	r0, #3758153728	@ 0xe000e000
200221ac:	f44f 727a 	mov.w	r2, #1000	@ 0x3e8
200221b0:	6944      	ldr	r4, [r0, #20]
200221b2:	9b01      	ldr	r3, [sp, #4]
200221b4:	4363      	muls	r3, r4
200221b6:	fbb3 f3f2 	udiv	r3, r3, r2
200221ba:	9301      	str	r3, [sp, #4]
200221bc:	2300      	movs	r3, #0
200221be:	6981      	ldr	r1, [r0, #24]
200221c0:	6982      	ldr	r2, [r0, #24]
200221c2:	428a      	cmp	r2, r1
200221c4:	d0fc      	beq.n	200221c0 <HAL_Delay_us2_+0x1c>
200221c6:	bf25      	ittet	cs
200221c8:	1aa5      	subcs	r5, r4, r2
200221ca:	195b      	addcs	r3, r3, r5
200221cc:	185b      	addcc	r3, r3, r1
200221ce:	185b      	addcs	r3, r3, r1
200221d0:	9901      	ldr	r1, [sp, #4]
200221d2:	bf38      	it	cc
200221d4:	1a9b      	subcc	r3, r3, r2
200221d6:	4299      	cmp	r1, r3
200221d8:	d801      	bhi.n	200221de <HAL_Delay_us2_+0x3a>
200221da:	b003      	add	sp, #12
200221dc:	bd30      	pop	{r4, r5, pc}
200221de:	4611      	mov	r1, r2
200221e0:	e7ee      	b.n	200221c0 <HAL_Delay_us2_+0x1c>

200221e2 <HAL_Delay_us>:
200221e2:	4603      	mov	r3, r0
200221e4:	b570      	push	{r4, r5, r6, lr}
200221e6:	b1b8      	cbz	r0, 20022218 <HAL_Delay_us+0x36>
200221e8:	f242 7510 	movw	r5, #10000	@ 0x2710
200221ec:	f04f 26e0 	mov.w	r6, #3758153728	@ 0xe000e000
200221f0:	42ab      	cmp	r3, r5
200221f2:	bf84      	itt	hi
200221f4:	f5a3 541c 	subhi.w	r4, r3, #9984	@ 0x2700
200221f8:	f242 7310 	movwhi	r3, #10000	@ 0x2710
200221fc:	6932      	ldr	r2, [r6, #16]
200221fe:	bf98      	it	ls
20022200:	2400      	movls	r4, #0
20022202:	4618      	mov	r0, r3
20022204:	bf88      	it	hi
20022206:	3c10      	subhi	r4, #16
20022208:	07d3      	lsls	r3, r2, #31
2002220a:	d508      	bpl.n	2002221e <HAL_Delay_us+0x3c>
2002220c:	f7ff ffca 	bl	200221a4 <HAL_Delay_us2_>
20022210:	4623      	mov	r3, r4
20022212:	2c00      	cmp	r4, #0
20022214:	d1ec      	bne.n	200221f0 <HAL_Delay_us+0xe>
20022216:	e001      	b.n	2002221c <HAL_Delay_us+0x3a>
20022218:	f7ff ff8c 	bl	20022134 <HAL_Delay_us_>
2002221c:	bd70      	pop	{r4, r5, r6, pc}
2002221e:	f7ff ff89 	bl	20022134 <HAL_Delay_us_>
20022222:	e7f5      	b.n	20022210 <HAL_Delay_us+0x2e>

20022224 <WDT_IRQHandler>:
20022224:	4770      	bx	lr

20022226 <DBG_Trigger_IRQHandler>:
20022226:	4770      	bx	lr

20022228 <NMI_Handler>:
20022228:	b508      	push	{r3, lr}
2002222a:	4b05      	ldr	r3, [pc, #20]	@ (20022240 <NMI_Handler+0x18>)
2002222c:	6a1b      	ldr	r3, [r3, #32]
2002222e:	005b      	lsls	r3, r3, #1
20022230:	d502      	bpl.n	20022238 <NMI_Handler+0x10>
20022232:	f7ff fff8 	bl	20022226 <DBG_Trigger_IRQHandler>
20022236:	bd08      	pop	{r3, pc}
20022238:	f7ff fff4 	bl	20022224 <WDT_IRQHandler>
2002223c:	e7fb      	b.n	20022236 <NMI_Handler+0xe>
2002223e:	bf00      	nop
20022240:	5000b000 	.word	0x5000b000

20022244 <HAL_AES_run_help>:
20022244:	b510      	push	{r4, lr}
20022246:	f101 4470 	add.w	r4, r1, #4026531840	@ 0xf0000000
2002224a:	f1b4 5f80 	cmp.w	r4, #268435456	@ 0x10000000
2002224e:	4c0e      	ldr	r4, [pc, #56]	@ (20022288 <HAL_AES_run_help+0x44>)
20022250:	bf38      	it	cc
20022252:	f101 41a0 	addcc.w	r1, r1, #1342177280	@ 0x50000000
20022256:	6161      	str	r1, [r4, #20]
20022258:	f102 4170 	add.w	r1, r2, #4026531840	@ 0xf0000000
2002225c:	f1b1 5f80 	cmp.w	r1, #268435456	@ 0x10000000
20022260:	f103 030f 	add.w	r3, r3, #15
20022264:	ea4f 1323 	mov.w	r3, r3, asr #4
20022268:	bf38      	it	cc
2002226a:	f102 42a0 	addcc.w	r2, r2, #1342177280	@ 0x50000000
2002226e:	61a2      	str	r2, [r4, #24]
20022270:	61e3      	str	r3, [r4, #28]
20022272:	6923      	ldr	r3, [r4, #16]
20022274:	b108      	cbz	r0, 2002227a <HAL_AES_run_help+0x36>
20022276:	ea43 13c0 	orr.w	r3, r3, r0, lsl #7
2002227a:	4a03      	ldr	r2, [pc, #12]	@ (20022288 <HAL_AES_run_help+0x44>)
2002227c:	6123      	str	r3, [r4, #16]
2002227e:	6813      	ldr	r3, [r2, #0]
20022280:	f043 0301 	orr.w	r3, r3, #1
20022284:	6013      	str	r3, [r2, #0]
20022286:	bd10      	pop	{r4, pc}
20022288:	5000d000 	.word	0x5000d000

2002228c <HAL_HASH_run_help.isra.0>:
2002228c:	f100 4370 	add.w	r3, r0, #4026531840	@ 0xf0000000
20022290:	b510      	push	{r4, lr}
20022292:	f1b3 5f80 	cmp.w	r3, #268435456	@ 0x10000000
20022296:	4c09      	ldr	r4, [pc, #36]	@ (200222bc <HAL_HASH_run_help.isra.0+0x30>)
20022298:	bf38      	it	cc
2002229a:	f100 40a0 	addcc.w	r0, r0, #1342177280	@ 0x50000000
2002229e:	6560      	str	r0, [r4, #84]	@ 0x54
200222a0:	65a1      	str	r1, [r4, #88]	@ 0x58
200222a2:	b11a      	cbz	r2, 200222ac <HAL_HASH_run_help.isra.0+0x20>
200222a4:	6d23      	ldr	r3, [r4, #80]	@ 0x50
200222a6:	f043 0308 	orr.w	r3, r3, #8
200222aa:	6523      	str	r3, [r4, #80]	@ 0x50
200222ac:	6d21      	ldr	r1, [r4, #80]	@ 0x50
200222ae:	4804      	ldr	r0, [pc, #16]	@ (200222c0 <HAL_HASH_run_help.isra.0+0x34>)
200222b0:	f000 fcf2 	bl	20022c98 <HAL_DBG_printf>
200222b4:	2304      	movs	r3, #4
200222b6:	6023      	str	r3, [r4, #0]
200222b8:	bd10      	pop	{r4, pc}
200222ba:	bf00      	nop
200222bc:	5000d000 	.word	0x5000d000
200222c0:	2002ac46 	.word	0x2002ac46

200222c4 <HAL_AES_reset>:
200222c4:	2202      	movs	r2, #2
200222c6:	2000      	movs	r0, #0
200222c8:	4b01      	ldr	r3, [pc, #4]	@ (200222d0 <HAL_AES_reset+0xc>)
200222ca:	601a      	str	r2, [r3, #0]
200222cc:	6018      	str	r0, [r3, #0]
200222ce:	4770      	bx	lr
200222d0:	5000d000 	.word	0x5000d000

200222d4 <HAL_AES_init>:
200222d4:	b5f8      	push	{r3, r4, r5, r6, r7, lr}
200222d6:	4604      	mov	r4, r0
200222d8:	200c      	movs	r0, #12
200222da:	461e      	mov	r6, r3
200222dc:	460d      	mov	r5, r1
200222de:	4617      	mov	r7, r2
200222e0:	f003 f90c 	bl	200254fc <HAL_RCC_EnableModule>
200222e4:	4b1c      	ldr	r3, [pc, #112]	@ (20022358 <HAL_AES_init+0x84>)
200222e6:	685b      	ldr	r3, [r3, #4]
200222e8:	07db      	lsls	r3, r3, #31
200222ea:	d501      	bpl.n	200222f0 <HAL_AES_init+0x1c>
200222ec:	f7ff ffea 	bl	200222c4 <HAL_AES_reset>
200222f0:	fab4 f184 	clz	r1, r4
200222f4:	2d18      	cmp	r5, #24
200222f6:	ea4f 1151 	mov.w	r1, r1, lsr #5
200222fa:	ea4f 1141 	mov.w	r1, r1, lsl #5
200222fe:	d01b      	beq.n	20022338 <HAL_AES_init+0x64>
20022300:	2d20      	cmp	r5, #32
20022302:	d01b      	beq.n	2002233c <HAL_AES_init+0x68>
20022304:	2d10      	cmp	r5, #16
20022306:	d124      	bne.n	20022352 <HAL_AES_init+0x7e>
20022308:	2300      	movs	r3, #0
2002230a:	b164      	cbz	r4, 20022326 <HAL_AES_init+0x52>
2002230c:	4620      	mov	r0, r4
2002230e:	4a13      	ldr	r2, [pc, #76]	@ (2002235c <HAL_AES_init+0x88>)
20022310:	f025 0503 	bic.w	r5, r5, #3
20022314:	4425      	add	r5, r4
20022316:	1b12      	subs	r2, r2, r4
20022318:	1814      	adds	r4, r2, r0
2002231a:	f850 cb04 	ldr.w	ip, [r0], #4
2002231e:	4285      	cmp	r5, r0
20022320:	f8c4 c000 	str.w	ip, [r4]
20022324:	d1f8      	bne.n	20022318 <HAL_AES_init+0x44>
20022326:	4331      	orrs	r1, r6
20022328:	ea41 01c3 	orr.w	r1, r1, r3, lsl #3
2002232c:	4b0a      	ldr	r3, [pc, #40]	@ (20022358 <HAL_AES_init+0x84>)
2002232e:	6119      	str	r1, [r3, #16]
20022330:	b106      	cbz	r6, 20022334 <HAL_AES_init+0x60>
20022332:	b92f      	cbnz	r7, 20022340 <HAL_AES_init+0x6c>
20022334:	2000      	movs	r0, #0
20022336:	bdf8      	pop	{r3, r4, r5, r6, r7, pc}
20022338:	2301      	movs	r3, #1
2002233a:	e7e6      	b.n	2002230a <HAL_AES_init+0x36>
2002233c:	2302      	movs	r3, #2
2002233e:	e7e4      	b.n	2002230a <HAL_AES_init+0x36>
20022340:	683a      	ldr	r2, [r7, #0]
20022342:	621a      	str	r2, [r3, #32]
20022344:	687a      	ldr	r2, [r7, #4]
20022346:	625a      	str	r2, [r3, #36]	@ 0x24
20022348:	68ba      	ldr	r2, [r7, #8]
2002234a:	629a      	str	r2, [r3, #40]	@ 0x28
2002234c:	68fa      	ldr	r2, [r7, #12]
2002234e:	62da      	str	r2, [r3, #44]	@ 0x2c
20022350:	e7f0      	b.n	20022334 <HAL_AES_init+0x60>
20022352:	f04f 30ff 	mov.w	r0, #4294967295
20022356:	e7ee      	b.n	20022336 <HAL_AES_init+0x62>
20022358:	5000d000 	.word	0x5000d000
2002235c:	5000d030 	.word	0x5000d030

20022360 <HAL_AES_run>:
20022360:	b5f8      	push	{r3, r4, r5, r6, r7, lr}
20022362:	2708      	movs	r7, #8
20022364:	4e17      	ldr	r6, [pc, #92]	@ (200223c4 <HAL_AES_run+0x64>)
20022366:	4614      	mov	r4, r2
20022368:	461d      	mov	r5, r3
2002236a:	f8c6 7088 	str.w	r7, [r6, #136]	@ 0x88
2002236e:	f3bf 8f4f 	dsb	sy
20022372:	f3bf 8f6f 	isb	sy
20022376:	2700      	movs	r7, #0
20022378:	4e13      	ldr	r6, [pc, #76]	@ (200223c8 <HAL_AES_run+0x68>)
2002237a:	60f7      	str	r7, [r6, #12]
2002237c:	f7ff ff62 	bl	20022244 <HAL_AES_run_help>
20022380:	6873      	ldr	r3, [r6, #4]
20022382:	07db      	lsls	r3, r3, #31
20022384:	d4fc      	bmi.n	20022380 <HAL_AES_run+0x20>
20022386:	68b0      	ldr	r0, [r6, #8]
20022388:	f000 0006 	and.w	r0, r0, #6
2002238c:	3800      	subs	r0, #0
2002238e:	bf18      	it	ne
20022390:	2001      	movne	r0, #1
20022392:	f1b4 4fc0 	cmp.w	r4, #1610612736	@ 0x60000000
20022396:	d314      	bcc.n	200223c2 <HAL_AES_run+0x62>
20022398:	2d00      	cmp	r5, #0
2002239a:	dd12      	ble.n	200223c2 <HAL_AES_run+0x62>
2002239c:	f004 031f 	and.w	r3, r4, #31
200223a0:	442b      	add	r3, r5
200223a2:	f024 021f 	bic.w	r2, r4, #31
200223a6:	f3bf 8f4f 	dsb	sy
200223aa:	4c08      	ldr	r4, [pc, #32]	@ (200223cc <HAL_AES_run+0x6c>)
200223ac:	4413      	add	r3, r2
200223ae:	f8c4 225c 	str.w	r2, [r4, #604]	@ 0x25c
200223b2:	3220      	adds	r2, #32
200223b4:	1a99      	subs	r1, r3, r2
200223b6:	2900      	cmp	r1, #0
200223b8:	dcf9      	bgt.n	200223ae <HAL_AES_run+0x4e>
200223ba:	f3bf 8f4f 	dsb	sy
200223be:	f3bf 8f6f 	isb	sy
200223c2:	bdf8      	pop	{r3, r4, r5, r6, r7, pc}
200223c4:	e000e100 	.word	0xe000e100
200223c8:	5000d000 	.word	0x5000d000
200223cc:	e000ed00 	.word	0xe000ed00

200223d0 <HAL_HASH_run>:
200223d0:	b510      	push	{r4, lr}
200223d2:	2408      	movs	r4, #8
200223d4:	4b0b      	ldr	r3, [pc, #44]	@ (20022404 <HAL_HASH_run+0x34>)
200223d6:	f8c3 4088 	str.w	r4, [r3, #136]	@ 0x88
200223da:	f3bf 8f4f 	dsb	sy
200223de:	f3bf 8f6f 	isb	sy
200223e2:	f7ff ff53 	bl	2002228c <HAL_HASH_run_help.isra.0>
200223e6:	4b08      	ldr	r3, [pc, #32]	@ (20022408 <HAL_HASH_run+0x38>)
200223e8:	685a      	ldr	r2, [r3, #4]
200223ea:	0752      	lsls	r2, r2, #29
200223ec:	d4fc      	bmi.n	200223e8 <HAL_HASH_run+0x18>
200223ee:	689a      	ldr	r2, [r3, #8]
200223f0:	f002 0238 	and.w	r2, r2, #56	@ 0x38
200223f4:	609a      	str	r2, [r3, #8]
200223f6:	6898      	ldr	r0, [r3, #8]
200223f8:	f000 0030 	and.w	r0, r0, #48	@ 0x30
200223fc:	3800      	subs	r0, #0
200223fe:	bf18      	it	ne
20022400:	2001      	movne	r0, #1
20022402:	bd10      	pop	{r4, pc}
20022404:	e000e100 	.word	0xe000e100
20022408:	5000d000 	.word	0x5000d000

2002240c <HAL_HASH_reset>:
2002240c:	2208      	movs	r2, #8
2002240e:	2000      	movs	r0, #0
20022410:	4b01      	ldr	r3, [pc, #4]	@ (20022418 <HAL_HASH_reset+0xc>)
20022412:	601a      	str	r2, [r3, #0]
20022414:	6018      	str	r0, [r3, #0]
20022416:	4770      	bx	lr
20022418:	5000d000 	.word	0x5000d000

2002241c <HAL_HASH_init>:
2002241c:	0693      	lsls	r3, r2, #26
2002241e:	b570      	push	{r4, r5, r6, lr}
20022420:	4606      	mov	r6, r0
20022422:	460c      	mov	r4, r1
20022424:	4615      	mov	r5, r2
20022426:	d11c      	bne.n	20022462 <HAL_HASH_init+0x46>
20022428:	2903      	cmp	r1, #3
2002242a:	d81a      	bhi.n	20022462 <HAL_HASH_init+0x46>
2002242c:	f7ff ffee 	bl	2002240c <HAL_HASH_reset>
20022430:	b13e      	cbz	r6, 20022442 <HAL_HASH_init+0x26>
20022432:	4b0d      	ldr	r3, [pc, #52]	@ (20022468 <HAL_HASH_init+0x4c>)
20022434:	480d      	ldr	r0, [pc, #52]	@ (2002246c <HAL_HASH_init+0x50>)
20022436:	5c5a      	ldrb	r2, [r3, r1]
20022438:	4631      	mov	r1, r6
2002243a:	f008 fb65 	bl	2002ab08 <memcpy>
2002243e:	f044 0420 	orr.w	r4, r4, #32
20022442:	4b0b      	ldr	r3, [pc, #44]	@ (20022470 <HAL_HASH_init+0x54>)
20022444:	f044 0180 	orr.w	r1, r4, #128	@ 0x80
20022448:	6519      	str	r1, [r3, #80]	@ 0x50
2002244a:	b11d      	cbz	r5, 20022454 <HAL_HASH_init+0x38>
2002244c:	f8c3 509c 	str.w	r5, [r3, #156]	@ 0x9c
20022450:	f444 71c0 	orr.w	r1, r4, #384	@ 0x180
20022454:	4807      	ldr	r0, [pc, #28]	@ (20022474 <HAL_HASH_init+0x58>)
20022456:	462a      	mov	r2, r5
20022458:	6519      	str	r1, [r3, #80]	@ 0x50
2002245a:	f000 fc1d 	bl	20022c98 <HAL_DBG_printf>
2002245e:	2000      	movs	r0, #0
20022460:	bd70      	pop	{r4, r5, r6, pc}
20022462:	f04f 30ff 	mov.w	r0, #4294967295
20022466:	e7fb      	b.n	20022460 <HAL_HASH_init+0x44>
20022468:	2002badc 	.word	0x2002badc
2002246c:	5000d05c 	.word	0x5000d05c
20022470:	5000d000 	.word	0x5000d000
20022474:	2002ac59 	.word	0x2002ac59

20022478 <HAL_HASH_result>:
20022478:	b510      	push	{r4, lr}
2002247a:	4c08      	ldr	r4, [pc, #32]	@ (2002249c <HAL_HASH_result+0x24>)
2002247c:	4a08      	ldr	r2, [pc, #32]	@ (200224a0 <HAL_HASH_result+0x28>)
2002247e:	6d23      	ldr	r3, [r4, #80]	@ 0x50
20022480:	f104 017c 	add.w	r1, r4, #124	@ 0x7c
20022484:	f003 0307 	and.w	r3, r3, #7
20022488:	5cd2      	ldrb	r2, [r2, r3]
2002248a:	f008 fb3d 	bl	2002ab08 <memcpy>
2002248e:	f8d4 10a4 	ldr.w	r1, [r4, #164]	@ 0xa4
20022492:	4804      	ldr	r0, [pc, #16]	@ (200224a4 <HAL_HASH_result+0x2c>)
20022494:	e8bd 4010 	ldmia.w	sp!, {r4, lr}
20022498:	f000 bbfe 	b.w	20022c98 <HAL_DBG_printf>
2002249c:	5000d000 	.word	0x5000d000
200224a0:	2002badc 	.word	0x2002badc
200224a4:	2002ac8d 	.word	0x2002ac8d

200224a8 <HAL_NVIC_EnableIRQ>:
200224a8:	2800      	cmp	r0, #0
200224aa:	da00      	bge.n	200224ae <HAL_NVIC_EnableIRQ+0x6>
200224ac:	e7fe      	b.n	200224ac <HAL_NVIC_EnableIRQ+0x4>
200224ae:	2301      	movs	r3, #1
200224b0:	0941      	lsrs	r1, r0, #5
200224b2:	4a03      	ldr	r2, [pc, #12]	@ (200224c0 <HAL_NVIC_EnableIRQ+0x18>)
200224b4:	f000 001f 	and.w	r0, r0, #31
200224b8:	4083      	lsls	r3, r0
200224ba:	f842 3021 	str.w	r3, [r2, r1, lsl #2]
200224be:	4770      	bx	lr
200224c0:	e000e100 	.word	0xe000e100

200224c4 <HAL_NVIC_DisableIRQ>:
200224c4:	2800      	cmp	r0, #0
200224c6:	da00      	bge.n	200224ca <HAL_NVIC_DisableIRQ+0x6>
200224c8:	e7fe      	b.n	200224c8 <HAL_NVIC_DisableIRQ+0x4>
200224ca:	2201      	movs	r2, #1
200224cc:	4906      	ldr	r1, [pc, #24]	@ (200224e8 <HAL_NVIC_DisableIRQ+0x24>)
200224ce:	0943      	lsrs	r3, r0, #5
200224d0:	f000 001f 	and.w	r0, r0, #31
200224d4:	4082      	lsls	r2, r0
200224d6:	3320      	adds	r3, #32
200224d8:	f841 2023 	str.w	r2, [r1, r3, lsl #2]
200224dc:	f3bf 8f4f 	dsb	sy
200224e0:	f3bf 8f6f 	isb	sy
200224e4:	4770      	bx	lr
200224e6:	bf00      	nop
200224e8:	e000e100 	.word	0xe000e100

200224ec <DMA_Init>:
200224ec:	2302      	movs	r3, #2
200224ee:	b530      	push	{r4, r5, lr}
200224f0:	6a42      	ldr	r2, [r0, #36]	@ 0x24
200224f2:	f880 302d 	strb.w	r3, [r0, #45]	@ 0x2d
200224f6:	6803      	ldr	r3, [r0, #0]
200224f8:	611a      	str	r2, [r3, #16]
200224fa:	6804      	ldr	r4, [r0, #0]
200224fc:	6883      	ldr	r3, [r0, #8]
200224fe:	6821      	ldr	r1, [r4, #0]
20022500:	f5b3 4f80 	cmp.w	r3, #16384	@ 0x4000
20022504:	f36f 110e 	bfc	r1, #4, #11
20022508:	d043      	beq.n	20022592 <DMA_Init+0xa6>
2002250a:	6a02      	ldr	r2, [r0, #32]
2002250c:	2a00      	cmp	r2, #0
2002250e:	d042      	beq.n	20022596 <DMA_Init+0xaa>
20022510:	f5b2 5f80 	cmp.w	r2, #4096	@ 0x1000
20022514:	bf14      	ite	ne
20022516:	f44f 5240 	movne.w	r2, #12288	@ 0x3000
2002251a:	f44f 5200 	moveq.w	r2, #8192	@ 0x2000
2002251e:	68c5      	ldr	r5, [r0, #12]
20022520:	432b      	orrs	r3, r5
20022522:	6905      	ldr	r5, [r0, #16]
20022524:	432b      	orrs	r3, r5
20022526:	6945      	ldr	r5, [r0, #20]
20022528:	432b      	orrs	r3, r5
2002252a:	6985      	ldr	r5, [r0, #24]
2002252c:	432b      	orrs	r3, r5
2002252e:	69c5      	ldr	r5, [r0, #28]
20022530:	432b      	orrs	r3, r5
20022532:	430b      	orrs	r3, r1
20022534:	4313      	orrs	r3, r2
20022536:	6023      	str	r3, [r4, #0]
20022538:	6883      	ldr	r3, [r0, #8]
2002253a:	f5b3 4f80 	cmp.w	r3, #16384	@ 0x4000
2002253e:	d01f      	beq.n	20022580 <DMA_Init+0x94>
20022540:	6cc3      	ldr	r3, [r0, #76]	@ 0x4c
20022542:	f3c3 0387 	ubfx	r3, r3, #2, #8
20022546:	f3ef 8110 	mrs	r1, PRIMASK
2002254a:	2201      	movs	r2, #1
2002254c:	f382 8810 	msr	PRIMASK, r2
20022550:	075c      	lsls	r4, r3, #29
20022552:	6c82      	ldr	r2, [r0, #72]	@ 0x48
20022554:	d422      	bmi.n	2002259c <DMA_Init+0xb0>
20022556:	253f      	movs	r5, #63	@ 0x3f
20022558:	f003 0307 	and.w	r3, r3, #7
2002255c:	f8d2 40a8 	ldr.w	r4, [r2, #168]	@ 0xa8
20022560:	00db      	lsls	r3, r3, #3
20022562:	409d      	lsls	r5, r3
20022564:	ea24 0405 	bic.w	r4, r4, r5
20022568:	f8c2 40a8 	str.w	r4, [r2, #168]	@ 0xa8
2002256c:	6c84      	ldr	r4, [r0, #72]	@ 0x48
2002256e:	6842      	ldr	r2, [r0, #4]
20022570:	f8d4 50a8 	ldr.w	r5, [r4, #168]	@ 0xa8
20022574:	409a      	lsls	r2, r3
20022576:	432a      	orrs	r2, r5
20022578:	f8c4 20a8 	str.w	r2, [r4, #168]	@ 0xa8
2002257c:	f381 8810 	msr	PRIMASK, r1
20022580:	6982      	ldr	r2, [r0, #24]
20022582:	f5b2 6f80 	cmp.w	r2, #1024	@ 0x400
20022586:	d01d      	beq.n	200225c4 <DMA_Init+0xd8>
20022588:	f5b2 6f00 	cmp.w	r2, #2048	@ 0x800
2002258c:	d024      	beq.n	200225d8 <DMA_Init+0xec>
2002258e:	b1d2      	cbz	r2, 200225c6 <DMA_Init+0xda>
20022590:	e7fe      	b.n	20022590 <DMA_Init+0xa4>
20022592:	2200      	movs	r2, #0
20022594:	e7c3      	b.n	2002251e <DMA_Init+0x32>
20022596:	f44f 5280 	mov.w	r2, #4096	@ 0x1000
2002259a:	e7c0      	b.n	2002251e <DMA_Init+0x32>
2002259c:	253f      	movs	r5, #63	@ 0x3f
2002259e:	f003 0303 	and.w	r3, r3, #3
200225a2:	f8d2 40ac 	ldr.w	r4, [r2, #172]	@ 0xac
200225a6:	00db      	lsls	r3, r3, #3
200225a8:	409d      	lsls	r5, r3
200225aa:	ea24 0405 	bic.w	r4, r4, r5
200225ae:	f8c2 40ac 	str.w	r4, [r2, #172]	@ 0xac
200225b2:	6c84      	ldr	r4, [r0, #72]	@ 0x48
200225b4:	6842      	ldr	r2, [r0, #4]
200225b6:	f8d4 50ac 	ldr.w	r5, [r4, #172]	@ 0xac
200225ba:	409a      	lsls	r2, r3
200225bc:	432a      	orrs	r2, r5
200225be:	f8c4 20ac 	str.w	r2, [r4, #172]	@ 0xac
200225c2:	e7db      	b.n	2002257c <DMA_Init+0x90>
200225c4:	2201      	movs	r2, #1
200225c6:	6943      	ldr	r3, [r0, #20]
200225c8:	f5b3 7f80 	cmp.w	r3, #256	@ 0x100
200225cc:	d006      	beq.n	200225dc <DMA_Init+0xf0>
200225ce:	f5b3 7f00 	cmp.w	r3, #512	@ 0x200
200225d2:	d02b      	beq.n	2002262c <DMA_Init+0x140>
200225d4:	b11b      	cbz	r3, 200225de <DMA_Init+0xf2>
200225d6:	e7fe      	b.n	200225d6 <DMA_Init+0xea>
200225d8:	2202      	movs	r2, #2
200225da:	e7f4      	b.n	200225c6 <DMA_Init+0xda>
200225dc:	2301      	movs	r3, #1
200225de:	6901      	ldr	r1, [r0, #16]
200225e0:	f1a1 0480 	sub.w	r4, r1, #128	@ 0x80
200225e4:	4261      	negs	r1, r4
200225e6:	4161      	adcs	r1, r4
200225e8:	68c4      	ldr	r4, [r0, #12]
200225ea:	f1a4 0540 	sub.w	r5, r4, #64	@ 0x40
200225ee:	426c      	negs	r4, r5
200225f0:	416c      	adcs	r4, r5
200225f2:	6885      	ldr	r5, [r0, #8]
200225f4:	2d10      	cmp	r5, #16
200225f6:	bf1f      	itttt	ne
200225f8:	f880 1065 	strbne.w	r1, [r0, #101]	@ 0x65
200225fc:	4619      	movne	r1, r3
200225fe:	4613      	movne	r3, r2
20022600:	460a      	movne	r2, r1
20022602:	f880 3067 	strb.w	r3, [r0, #103]	@ 0x67
20022606:	f880 2066 	strb.w	r2, [r0, #102]	@ 0x66
2002260a:	f04f 0300 	mov.w	r3, #0
2002260e:	f04f 0201 	mov.w	r2, #1
20022612:	6443      	str	r3, [r0, #68]	@ 0x44
20022614:	bf06      	itte	eq
20022616:	f880 4065 	strbeq.w	r4, [r0, #101]	@ 0x65
2002261a:	f880 1064 	strbeq.w	r1, [r0, #100]	@ 0x64
2002261e:	f880 4064 	strbne.w	r4, [r0, #100]	@ 0x64
20022622:	f880 202d 	strb.w	r2, [r0, #45]	@ 0x2d
20022626:	f880 302c 	strb.w	r3, [r0, #44]	@ 0x2c
2002262a:	bd30      	pop	{r4, r5, pc}
2002262c:	2302      	movs	r3, #2
2002262e:	e7d6      	b.n	200225de <DMA_Init+0xf2>

20022630 <DMA_IsChannelOwner>:
20022630:	b510      	push	{r4, lr}
20022632:	4911      	ldr	r1, [pc, #68]	@ (20022678 <DMA_IsChannelOwner+0x48>)
20022634:	6c83      	ldr	r3, [r0, #72]	@ 0x48
20022636:	4602      	mov	r2, r0
20022638:	428b      	cmp	r3, r1
2002263a:	d003      	beq.n	20022644 <DMA_IsChannelOwner+0x14>
2002263c:	490f      	ldr	r1, [pc, #60]	@ (2002267c <DMA_IsChannelOwner+0x4c>)
2002263e:	428b      	cmp	r3, r1
20022640:	d007      	beq.n	20022652 <DMA_IsChannelOwner+0x22>
20022642:	e7fe      	b.n	20022642 <DMA_IsChannelOwner+0x12>
20022644:	4b0e      	ldr	r3, [pc, #56]	@ (20022680 <DMA_IsChannelOwner+0x50>)
20022646:	6cd0      	ldr	r0, [r2, #76]	@ 0x4c
20022648:	281f      	cmp	r0, #31
2002264a:	ea4f 0190 	mov.w	r1, r0, lsr #2
2002264e:	d902      	bls.n	20022656 <DMA_IsChannelOwner+0x26>
20022650:	e7fe      	b.n	20022650 <DMA_IsChannelOwner+0x20>
20022652:	4b0c      	ldr	r3, [pc, #48]	@ (20022684 <DMA_IsChannelOwner+0x54>)
20022654:	e7f7      	b.n	20022646 <DMA_IsChannelOwner+0x16>
20022656:	f3ef 8410 	mrs	r4, PRIMASK
2002265a:	2001      	movs	r0, #1
2002265c:	f380 8810 	msr	PRIMASK, r0
20022660:	eb03 00c1 	add.w	r0, r3, r1, lsl #3
20022664:	7900      	ldrb	r0, [r0, #4]
20022666:	b120      	cbz	r0, 20022672 <DMA_IsChannelOwner+0x42>
20022668:	f853 0031 	ldr.w	r0, [r3, r1, lsl #3]
2002266c:	1a83      	subs	r3, r0, r2
2002266e:	4258      	negs	r0, r3
20022670:	4158      	adcs	r0, r3
20022672:	f384 8810 	msr	PRIMASK, r4
20022676:	bd10      	pop	{r4, pc}
20022678:	50081000 	.word	0x50081000
2002267c:	40001000 	.word	0x40001000
20022680:	2000cc30 	.word	0x2000cc30
20022684:	2000cbf0 	.word	0x2000cbf0

20022688 <DMA_AllocChannel>:
20022688:	b5f8      	push	{r3, r4, r5, r6, r7, lr}
2002268a:	4b31      	ldr	r3, [pc, #196]	@ (20022750 <DMA_AllocChannel+0xc8>)
2002268c:	6802      	ldr	r2, [r0, #0]
2002268e:	4413      	add	r3, r2
20022690:	2ba0      	cmp	r3, #160	@ 0xa0
20022692:	d904      	bls.n	2002269e <DMA_AllocChannel+0x16>
20022694:	4b2f      	ldr	r3, [pc, #188]	@ (20022754 <DMA_AllocChannel+0xcc>)
20022696:	4413      	add	r3, r2
20022698:	2ba0      	cmp	r3, #160	@ 0xa0
2002269a:	d90f      	bls.n	200226bc <DMA_AllocChannel+0x34>
2002269c:	e7fe      	b.n	2002269c <DMA_AllocChannel+0x14>
2002269e:	2532      	movs	r5, #50	@ 0x32
200226a0:	f8df c0bc 	ldr.w	ip, [pc, #188]	@ 20022760 <DMA_AllocChannel+0xd8>
200226a4:	4b2c      	ldr	r3, [pc, #176]	@ (20022758 <DMA_AllocChannel+0xd0>)
200226a6:	f3ef 8610 	mrs	r6, PRIMASK
200226aa:	2701      	movs	r7, #1
200226ac:	f387 8810 	msr	PRIMASK, r7
200226b0:	6cc2      	ldr	r2, [r0, #76]	@ 0x4c
200226b2:	2a1f      	cmp	r2, #31
200226b4:	ea4f 0492 	mov.w	r4, r2, lsr #2
200226b8:	d905      	bls.n	200226c6 <DMA_AllocChannel+0x3e>
200226ba:	e7fe      	b.n	200226ba <DMA_AllocChannel+0x32>
200226bc:	2502      	movs	r5, #2
200226be:	f8df c0a4 	ldr.w	ip, [pc, #164]	@ 20022764 <DMA_AllocChannel+0xdc>
200226c2:	4b26      	ldr	r3, [pc, #152]	@ (2002275c <DMA_AllocChannel+0xd4>)
200226c4:	e7ef      	b.n	200226a6 <DMA_AllocChannel+0x1e>
200226c6:	eb03 02c4 	add.w	r2, r3, r4, lsl #3
200226ca:	f892 e004 	ldrb.w	lr, [r2, #4]
200226ce:	f1be 0f00 	cmp.w	lr, #0
200226d2:	d033      	beq.n	2002273c <DMA_AllocChannel+0xb4>
200226d4:	f853 2034 	ldr.w	r2, [r3, r4, lsl #3]
200226d8:	4282      	cmp	r2, r0
200226da:	d103      	bne.n	200226e4 <DMA_AllocChannel+0x5c>
200226dc:	f386 8810 	msr	PRIMASK, r6
200226e0:	2002      	movs	r0, #2
200226e2:	bdf8      	pop	{r3, r4, r5, r6, r7, pc}
200226e4:	2200      	movs	r2, #0
200226e6:	791c      	ldrb	r4, [r3, #4]
200226e8:	bb14      	cbnz	r4, 20022730 <DMA_AllocChannel+0xa8>
200226ea:	2401      	movs	r4, #1
200226ec:	711c      	strb	r4, [r3, #4]
200226ee:	b119      	cbz	r1, 200226f8 <DMA_AllocChannel+0x70>
200226f0:	6819      	ldr	r1, [r3, #0]
200226f2:	1a09      	subs	r1, r1, r0
200226f4:	bf18      	it	ne
200226f6:	2101      	movne	r1, #1
200226f8:	6018      	str	r0, [r3, #0]
200226fa:	2314      	movs	r3, #20
200226fc:	fb03 c302 	mla	r3, r3, r2, ip
20022700:	4415      	add	r5, r2
20022702:	0092      	lsls	r2, r2, #2
20022704:	b26c      	sxtb	r4, r5
20022706:	6003      	str	r3, [r0, #0]
20022708:	64c2      	str	r2, [r0, #76]	@ 0x4c
2002270a:	f386 8810 	msr	PRIMASK, r6
2002270e:	b109      	cbz	r1, 20022714 <DMA_AllocChannel+0x8c>
20022710:	f7ff feec 	bl	200224ec <DMA_Init>
20022714:	6a83      	ldr	r3, [r0, #40]	@ 0x28
20022716:	f104 4260 	add.w	r2, r4, #3758096384	@ 0xe0000000
2002271a:	015b      	lsls	r3, r3, #5
2002271c:	b2db      	uxtb	r3, r3
2002271e:	f502 4261 	add.w	r2, r2, #57600	@ 0xe100
20022722:	4620      	mov	r0, r4
20022724:	f882 3300 	strb.w	r3, [r2, #768]	@ 0x300
20022728:	f7ff febe 	bl	200224a8 <HAL_NVIC_EnableIRQ>
2002272c:	2000      	movs	r0, #0
2002272e:	e7d8      	b.n	200226e2 <DMA_AllocChannel+0x5a>
20022730:	3201      	adds	r2, #1
20022732:	2a08      	cmp	r2, #8
20022734:	f103 0308 	add.w	r3, r3, #8
20022738:	d1d5      	bne.n	200226e6 <DMA_AllocChannel+0x5e>
2002273a:	e7cf      	b.n	200226dc <DMA_AllocChannel+0x54>
2002273c:	7117      	strb	r7, [r2, #4]
2002273e:	b119      	cbz	r1, 20022748 <DMA_AllocChannel+0xc0>
20022740:	6811      	ldr	r1, [r2, #0]
20022742:	1a09      	subs	r1, r1, r0
20022744:	bf18      	it	ne
20022746:	2101      	movne	r1, #1
20022748:	442c      	add	r4, r5
2002274a:	6010      	str	r0, [r2, #0]
2002274c:	b264      	sxtb	r4, r4
2002274e:	e7dc      	b.n	2002270a <DMA_AllocChannel+0x82>
20022750:	aff7eff8 	.word	0xaff7eff8
20022754:	bfffeff8 	.word	0xbfffeff8
20022758:	2000cc30 	.word	0x2000cc30
2002275c:	2000cbf0 	.word	0x2000cbf0
20022760:	50081008 	.word	0x50081008
20022764:	40001008 	.word	0x40001008

20022768 <DMA_FreeChannel.isra.0>:
20022768:	b538      	push	{r3, r4, r5, lr}
2002276a:	4a13      	ldr	r2, [pc, #76]	@ (200227b8 <DMA_FreeChannel.isra.0+0x50>)
2002276c:	6c83      	ldr	r3, [r0, #72]	@ 0x48
2002276e:	4293      	cmp	r3, r2
20022770:	d003      	beq.n	2002277a <DMA_FreeChannel.isra.0+0x12>
20022772:	4a12      	ldr	r2, [pc, #72]	@ (200227bc <DMA_FreeChannel.isra.0+0x54>)
20022774:	4293      	cmp	r3, r2
20022776:	d008      	beq.n	2002278a <DMA_FreeChannel.isra.0+0x22>
20022778:	e7fe      	b.n	20022778 <DMA_FreeChannel.isra.0+0x10>
2002277a:	2132      	movs	r1, #50	@ 0x32
2002277c:	4a10      	ldr	r2, [pc, #64]	@ (200227c0 <DMA_FreeChannel.isra.0+0x58>)
2002277e:	6cc4      	ldr	r4, [r0, #76]	@ 0x4c
20022780:	2c1f      	cmp	r4, #31
20022782:	ea4f 0394 	mov.w	r3, r4, lsr #2
20022786:	d903      	bls.n	20022790 <DMA_FreeChannel.isra.0+0x28>
20022788:	e7fe      	b.n	20022788 <DMA_FreeChannel.isra.0+0x20>
2002278a:	2102      	movs	r1, #2
2002278c:	4a0d      	ldr	r2, [pc, #52]	@ (200227c4 <DMA_FreeChannel.isra.0+0x5c>)
2002278e:	e7f6      	b.n	2002277e <DMA_FreeChannel.isra.0+0x16>
20022790:	f3ef 8410 	mrs	r4, PRIMASK
20022794:	2501      	movs	r5, #1
20022796:	f385 8810 	msr	PRIMASK, r5
2002279a:	eb02 05c3 	add.w	r5, r2, r3, lsl #3
2002279e:	f852 2033 	ldr.w	r2, [r2, r3, lsl #3]
200227a2:	4290      	cmp	r0, r2
200227a4:	d105      	bne.n	200227b2 <DMA_FreeChannel.isra.0+0x4a>
200227a6:	1858      	adds	r0, r3, r1
200227a8:	b240      	sxtb	r0, r0
200227aa:	f7ff fe8b 	bl	200224c4 <HAL_NVIC_DisableIRQ>
200227ae:	2300      	movs	r3, #0
200227b0:	712b      	strb	r3, [r5, #4]
200227b2:	f384 8810 	msr	PRIMASK, r4
200227b6:	bd38      	pop	{r3, r4, r5, pc}
200227b8:	50081000 	.word	0x50081000
200227bc:	40001000 	.word	0x40001000
200227c0:	2000cc30 	.word	0x2000cc30
200227c4:	2000cbf0 	.word	0x2000cbf0

200227c8 <HAL_DMA_Init>:
200227c8:	b538      	push	{r3, r4, r5, lr}
200227ca:	4604      	mov	r4, r0
200227cc:	2800      	cmp	r0, #0
200227ce:	d052      	beq.n	20022876 <HAL_DMA_Init+0xae>
200227d0:	6883      	ldr	r3, [r0, #8]
200227d2:	f033 0210 	bics.w	r2, r3, #16
200227d6:	d003      	beq.n	200227e0 <HAL_DMA_Init+0x18>
200227d8:	f5b3 4f80 	cmp.w	r3, #16384	@ 0x4000
200227dc:	d000      	beq.n	200227e0 <HAL_DMA_Init+0x18>
200227de:	e7fe      	b.n	200227de <HAL_DMA_Init+0x16>
200227e0:	68e3      	ldr	r3, [r4, #12]
200227e2:	f033 0340 	bics.w	r3, r3, #64	@ 0x40
200227e6:	d000      	beq.n	200227ea <HAL_DMA_Init+0x22>
200227e8:	e7fe      	b.n	200227e8 <HAL_DMA_Init+0x20>
200227ea:	6923      	ldr	r3, [r4, #16]
200227ec:	f033 0380 	bics.w	r3, r3, #128	@ 0x80
200227f0:	d000      	beq.n	200227f4 <HAL_DMA_Init+0x2c>
200227f2:	e7fe      	b.n	200227f2 <HAL_DMA_Init+0x2a>
200227f4:	6963      	ldr	r3, [r4, #20]
200227f6:	f433 7280 	bics.w	r2, r3, #256	@ 0x100
200227fa:	d003      	beq.n	20022804 <HAL_DMA_Init+0x3c>
200227fc:	f5b3 7f00 	cmp.w	r3, #512	@ 0x200
20022800:	d000      	beq.n	20022804 <HAL_DMA_Init+0x3c>
20022802:	e7fe      	b.n	20022802 <HAL_DMA_Init+0x3a>
20022804:	69a3      	ldr	r3, [r4, #24]
20022806:	f433 6280 	bics.w	r2, r3, #1024	@ 0x400
2002280a:	d003      	beq.n	20022814 <HAL_DMA_Init+0x4c>
2002280c:	f5b3 6f00 	cmp.w	r3, #2048	@ 0x800
20022810:	d000      	beq.n	20022814 <HAL_DMA_Init+0x4c>
20022812:	e7fe      	b.n	20022812 <HAL_DMA_Init+0x4a>
20022814:	69e3      	ldr	r3, [r4, #28]
20022816:	f033 0320 	bics.w	r3, r3, #32
2002281a:	d000      	beq.n	2002281e <HAL_DMA_Init+0x56>
2002281c:	e7fe      	b.n	2002281c <HAL_DMA_Init+0x54>
2002281e:	6a23      	ldr	r3, [r4, #32]
20022820:	f433 5340 	bics.w	r3, r3, #12288	@ 0x3000
20022824:	d000      	beq.n	20022828 <HAL_DMA_Init+0x60>
20022826:	e7fe      	b.n	20022826 <HAL_DMA_Init+0x5e>
20022828:	6863      	ldr	r3, [r4, #4]
2002282a:	2b39      	cmp	r3, #57	@ 0x39
2002282c:	d900      	bls.n	20022830 <HAL_DMA_Init+0x68>
2002282e:	e7fe      	b.n	2002282e <HAL_DMA_Init+0x66>
20022830:	6822      	ldr	r2, [r4, #0]
20022832:	4b13      	ldr	r3, [pc, #76]	@ (20022880 <HAL_DMA_Init+0xb8>)
20022834:	4413      	add	r3, r2
20022836:	2b8c      	cmp	r3, #140	@ 0x8c
20022838:	d813      	bhi.n	20022862 <HAL_DMA_Init+0x9a>
2002283a:	2214      	movs	r2, #20
2002283c:	fbb3 f3f2 	udiv	r3, r3, r2
20022840:	4a10      	ldr	r2, [pc, #64]	@ (20022884 <HAL_DMA_Init+0xbc>)
20022842:	009b      	lsls	r3, r3, #2
20022844:	2100      	movs	r1, #0
20022846:	4620      	mov	r0, r4
20022848:	e9c4 2312 	strd	r2, r3, [r4, #72]	@ 0x48
2002284c:	f7ff ff1c 	bl	20022688 <DMA_AllocChannel>
20022850:	4605      	mov	r5, r0
20022852:	b990      	cbnz	r0, 2002287a <HAL_DMA_Init+0xb2>
20022854:	4620      	mov	r0, r4
20022856:	f7ff fe49 	bl	200224ec <DMA_Init>
2002285a:	f7ff ff85 	bl	20022768 <DMA_FreeChannel.isra.0>
2002285e:	4628      	mov	r0, r5
20022860:	bd38      	pop	{r3, r4, r5, pc}
20022862:	4b09      	ldr	r3, [pc, #36]	@ (20022888 <HAL_DMA_Init+0xc0>)
20022864:	4413      	add	r3, r2
20022866:	2b8c      	cmp	r3, #140	@ 0x8c
20022868:	d805      	bhi.n	20022876 <HAL_DMA_Init+0xae>
2002286a:	2214      	movs	r2, #20
2002286c:	fbb3 f3f2 	udiv	r3, r3, r2
20022870:	4a06      	ldr	r2, [pc, #24]	@ (2002288c <HAL_DMA_Init+0xc4>)
20022872:	009b      	lsls	r3, r3, #2
20022874:	e7e6      	b.n	20022844 <HAL_DMA_Init+0x7c>
20022876:	2501      	movs	r5, #1
20022878:	e7f1      	b.n	2002285e <HAL_DMA_Init+0x96>
2002287a:	2502      	movs	r5, #2
2002287c:	e7ef      	b.n	2002285e <HAL_DMA_Init+0x96>
2002287e:	bf00      	nop
20022880:	aff7eff8 	.word	0xaff7eff8
20022884:	50081000 	.word	0x50081000
20022888:	bfffeff8 	.word	0xbfffeff8
2002288c:	40001000 	.word	0x40001000

20022890 <HAL_DMA_DeInit>:
20022890:	b570      	push	{r4, r5, r6, lr}
20022892:	4604      	mov	r4, r0
20022894:	2800      	cmp	r0, #0
20022896:	d060      	beq.n	2002295a <HAL_DMA_DeInit+0xca>
20022898:	6802      	ldr	r2, [r0, #0]
2002289a:	4b31      	ldr	r3, [pc, #196]	@ (20022960 <HAL_DMA_DeInit+0xd0>)
2002289c:	4413      	add	r3, r2
2002289e:	2b8c      	cmp	r3, #140	@ 0x8c
200228a0:	d813      	bhi.n	200228ca <HAL_DMA_DeInit+0x3a>
200228a2:	2214      	movs	r2, #20
200228a4:	fbb3 f3f2 	udiv	r3, r3, r2
200228a8:	009b      	lsls	r3, r3, #2
200228aa:	64c3      	str	r3, [r0, #76]	@ 0x4c
200228ac:	4b2d      	ldr	r3, [pc, #180]	@ (20022964 <HAL_DMA_DeInit+0xd4>)
200228ae:	64a3      	str	r3, [r4, #72]	@ 0x48
200228b0:	f3ef 8510 	mrs	r5, PRIMASK
200228b4:	2601      	movs	r6, #1
200228b6:	f386 8810 	msr	PRIMASK, r6
200228ba:	4620      	mov	r0, r4
200228bc:	f7ff feb8 	bl	20022630 <DMA_IsChannelOwner>
200228c0:	b970      	cbnz	r0, 200228e0 <HAL_DMA_DeInit+0x50>
200228c2:	f385 8810 	msr	PRIMASK, r5
200228c6:	2000      	movs	r0, #0
200228c8:	bd70      	pop	{r4, r5, r6, pc}
200228ca:	4b27      	ldr	r3, [pc, #156]	@ (20022968 <HAL_DMA_DeInit+0xd8>)
200228cc:	4413      	add	r3, r2
200228ce:	2b8c      	cmp	r3, #140	@ 0x8c
200228d0:	d8ee      	bhi.n	200228b0 <HAL_DMA_DeInit+0x20>
200228d2:	2214      	movs	r2, #20
200228d4:	fbb3 f3f2 	udiv	r3, r3, r2
200228d8:	009b      	lsls	r3, r3, #2
200228da:	64c3      	str	r3, [r0, #76]	@ 0x4c
200228dc:	4b23      	ldr	r3, [pc, #140]	@ (2002296c <HAL_DMA_DeInit+0xdc>)
200228de:	e7e6      	b.n	200228ae <HAL_DMA_DeInit+0x1e>
200228e0:	6822      	ldr	r2, [r4, #0]
200228e2:	6813      	ldr	r3, [r2, #0]
200228e4:	f023 0301 	bic.w	r3, r3, #1
200228e8:	6013      	str	r3, [r2, #0]
200228ea:	2200      	movs	r2, #0
200228ec:	6823      	ldr	r3, [r4, #0]
200228ee:	601a      	str	r2, [r3, #0]
200228f0:	e9d4 2312 	ldrd	r2, r3, [r4, #72]	@ 0x48
200228f4:	f003 031c 	and.w	r3, r3, #28
200228f8:	409e      	lsls	r6, r3
200228fa:	6056      	str	r6, [r2, #4]
200228fc:	6ce3      	ldr	r3, [r4, #76]	@ 0x4c
200228fe:	6ca1      	ldr	r1, [r4, #72]	@ 0x48
20022900:	2b0f      	cmp	r3, #15
20022902:	ea4f 0293 	mov.w	r2, r3, lsr #2
20022906:	d81b      	bhi.n	20022940 <HAL_DMA_DeInit+0xb0>
20022908:	203f      	movs	r0, #63	@ 0x3f
2002290a:	005b      	lsls	r3, r3, #1
2002290c:	f8d1 20a8 	ldr.w	r2, [r1, #168]	@ 0xa8
20022910:	f003 0338 	and.w	r3, r3, #56	@ 0x38
20022914:	fa00 f303 	lsl.w	r3, r0, r3
20022918:	ea22 0303 	bic.w	r3, r2, r3
2002291c:	f8c1 30a8 	str.w	r3, [r1, #168]	@ 0xa8
20022920:	4620      	mov	r0, r4
20022922:	f7ff ff21 	bl	20022768 <DMA_FreeChannel.isra.0>
20022926:	f385 8810 	msr	PRIMASK, r5
2002292a:	2300      	movs	r3, #0
2002292c:	6463      	str	r3, [r4, #68]	@ 0x44
2002292e:	e9c4 330d 	strd	r3, r3, [r4, #52]	@ 0x34
20022932:	e9c4 330f 	strd	r3, r3, [r4, #60]	@ 0x3c
20022936:	f884 302d 	strb.w	r3, [r4, #45]	@ 0x2d
2002293a:	f884 302c 	strb.w	r3, [r4, #44]	@ 0x2c
2002293e:	e7c2      	b.n	200228c6 <HAL_DMA_DeInit+0x36>
20022940:	f002 0303 	and.w	r3, r2, #3
20022944:	223f      	movs	r2, #63	@ 0x3f
20022946:	f8d1 00ac 	ldr.w	r0, [r1, #172]	@ 0xac
2002294a:	00db      	lsls	r3, r3, #3
2002294c:	fa02 f303 	lsl.w	r3, r2, r3
20022950:	ea20 0303 	bic.w	r3, r0, r3
20022954:	f8c1 30ac 	str.w	r3, [r1, #172]	@ 0xac
20022958:	e7e2      	b.n	20022920 <HAL_DMA_DeInit+0x90>
2002295a:	2001      	movs	r0, #1
2002295c:	e7b4      	b.n	200228c8 <HAL_DMA_DeInit+0x38>
2002295e:	bf00      	nop
20022960:	aff7eff8 	.word	0xaff7eff8
20022964:	50081000 	.word	0x50081000
20022968:	bfffeff8 	.word	0xbfffeff8
2002296c:	40001000 	.word	0x40001000

20022970 <HAL_DMA_PollForTransfer>:
20022970:	e92d 4ff8 	stmdb	sp!, {r3, r4, r5, r6, r7, r8, r9, sl, fp, lr}
20022974:	f890 302d 	ldrb.w	r3, [r0, #45]	@ 0x2d
20022978:	4617      	mov	r7, r2
2002297a:	2b02      	cmp	r3, #2
2002297c:	4604      	mov	r4, r0
2002297e:	4688      	mov	r8, r1
20022980:	b2da      	uxtb	r2, r3
20022982:	d005      	beq.n	20022990 <HAL_DMA_PollForTransfer+0x20>
20022984:	2304      	movs	r3, #4
20022986:	6443      	str	r3, [r0, #68]	@ 0x44
20022988:	2300      	movs	r3, #0
2002298a:	f884 302c 	strb.w	r3, [r4, #44]	@ 0x2c
2002298e:	e006      	b.n	2002299e <HAL_DMA_PollForTransfer+0x2e>
20022990:	6803      	ldr	r3, [r0, #0]
20022992:	681b      	ldr	r3, [r3, #0]
20022994:	0699      	lsls	r1, r3, #26
20022996:	d505      	bpl.n	200229a4 <HAL_DMA_PollForTransfer+0x34>
20022998:	f44f 7380 	mov.w	r3, #256	@ 0x100
2002299c:	6443      	str	r3, [r0, #68]	@ 0x44
2002299e:	2001      	movs	r0, #1
200229a0:	e8bd 8ff8 	ldmia.w	sp!, {r3, r4, r5, r6, r7, r8, r9, sl, fp, pc}
200229a4:	6cc5      	ldr	r5, [r0, #76]	@ 0x4c
200229a6:	f005 051c 	and.w	r5, r5, #28
200229aa:	f1b8 0f00 	cmp.w	r8, #0
200229ae:	d123      	bne.n	200229f8 <HAL_DMA_PollForTransfer+0x88>
200229b0:	fa02 f505 	lsl.w	r5, r2, r5
200229b4:	f7ff fbb8 	bl	20022128 <HAL_GetTick>
200229b8:	f04f 0a08 	mov.w	sl, #8
200229bc:	4681      	mov	r9, r0
200229be:	e9d4 6312 	ldrd	r6, r3, [r4, #72]	@ 0x48
200229c2:	f003 031c 	and.w	r3, r3, #28
200229c6:	fa0a f103 	lsl.w	r1, sl, r3
200229ca:	6832      	ldr	r2, [r6, #0]
200229cc:	ea12 0b05 	ands.w	fp, r2, r5
200229d0:	d016      	beq.n	20022a00 <HAL_DMA_PollForTransfer+0x90>
200229d2:	f1b8 0f00 	cmp.w	r8, #0
200229d6:	d136      	bne.n	20022a46 <HAL_DMA_PollForTransfer+0xd6>
200229d8:	2202      	movs	r2, #2
200229da:	fa02 f303 	lsl.w	r3, r2, r3
200229de:	6073      	str	r3, [r6, #4]
200229e0:	6d23      	ldr	r3, [r4, #80]	@ 0x50
200229e2:	b92b      	cbnz	r3, 200229f0 <HAL_DMA_PollForTransfer+0x80>
200229e4:	4620      	mov	r0, r4
200229e6:	f7ff febf 	bl	20022768 <DMA_FreeChannel.isra.0>
200229ea:	2301      	movs	r3, #1
200229ec:	f884 302d 	strb.w	r3, [r4, #45]	@ 0x2d
200229f0:	2000      	movs	r0, #0
200229f2:	f884 002c 	strb.w	r0, [r4, #44]	@ 0x2c
200229f6:	e7d3      	b.n	200229a0 <HAL_DMA_PollForTransfer+0x30>
200229f8:	2304      	movs	r3, #4
200229fa:	fa03 f505 	lsl.w	r5, r3, r5
200229fe:	e7d9      	b.n	200229b4 <HAL_DMA_PollForTransfer+0x44>
20022a00:	6832      	ldr	r2, [r6, #0]
20022a02:	4211      	tst	r1, r2
20022a04:	d00c      	beq.n	20022a20 <HAL_DMA_PollForTransfer+0xb0>
20022a06:	2501      	movs	r5, #1
20022a08:	fa05 f303 	lsl.w	r3, r5, r3
20022a0c:	6073      	str	r3, [r6, #4]
20022a0e:	4620      	mov	r0, r4
20022a10:	6465      	str	r5, [r4, #68]	@ 0x44
20022a12:	f7ff fea9 	bl	20022768 <DMA_FreeChannel.isra.0>
20022a16:	f884 502d 	strb.w	r5, [r4, #45]	@ 0x2d
20022a1a:	f884 b02c 	strb.w	fp, [r4, #44]	@ 0x2c
20022a1e:	e7be      	b.n	2002299e <HAL_DMA_PollForTransfer+0x2e>
20022a20:	1c7a      	adds	r2, r7, #1
20022a22:	d0d2      	beq.n	200229ca <HAL_DMA_PollForTransfer+0x5a>
20022a24:	f7ff fb80 	bl	20022128 <HAL_GetTick>
20022a28:	eba0 0009 	sub.w	r0, r0, r9
20022a2c:	42b8      	cmp	r0, r7
20022a2e:	d801      	bhi.n	20022a34 <HAL_DMA_PollForTransfer+0xc4>
20022a30:	2f00      	cmp	r7, #0
20022a32:	d1c4      	bne.n	200229be <HAL_DMA_PollForTransfer+0x4e>
20022a34:	2320      	movs	r3, #32
20022a36:	4620      	mov	r0, r4
20022a38:	6463      	str	r3, [r4, #68]	@ 0x44
20022a3a:	f7ff fe95 	bl	20022768 <DMA_FreeChannel.isra.0>
20022a3e:	2301      	movs	r3, #1
20022a40:	f884 302d 	strb.w	r3, [r4, #45]	@ 0x2d
20022a44:	e7a0      	b.n	20022988 <HAL_DMA_PollForTransfer+0x18>
20022a46:	2204      	movs	r2, #4
20022a48:	fa02 f303 	lsl.w	r3, r2, r3
20022a4c:	6073      	str	r3, [r6, #4]
20022a4e:	e7cf      	b.n	200229f0 <HAL_DMA_PollForTransfer+0x80>

20022a50 <DMA_Remap>:
20022a50:	b530      	push	{r4, r5, lr}
20022a52:	4b15      	ldr	r3, [pc, #84]	@ (20022aa8 <DMA_Remap+0x58>)
20022a54:	6c84      	ldr	r4, [r0, #72]	@ 0x48
20022a56:	429c      	cmp	r4, r3
20022a58:	d11b      	bne.n	20022a92 <DMA_Remap+0x42>
20022a5a:	6883      	ldr	r3, [r0, #8]
20022a5c:	2b10      	cmp	r3, #16
20022a5e:	d002      	beq.n	20022a66 <DMA_Remap+0x16>
20022a60:	f5b3 4f80 	cmp.w	r3, #16384	@ 0x4000
20022a64:	d108      	bne.n	20022a78 <DMA_Remap+0x28>
20022a66:	680b      	ldr	r3, [r1, #0]
20022a68:	4c10      	ldr	r4, [pc, #64]	@ (20022aac <DMA_Remap+0x5c>)
20022a6a:	f103 4560 	add.w	r5, r3, #3758096384	@ 0xe0000000
20022a6e:	42a5      	cmp	r5, r4
20022a70:	bf98      	it	ls
20022a72:	f103 6320 	addls.w	r3, r3, #167772160	@ 0xa000000
20022a76:	600b      	str	r3, [r1, #0]
20022a78:	6883      	ldr	r3, [r0, #8]
20022a7a:	f433 4380 	bics.w	r3, r3, #16384	@ 0x4000
20022a7e:	d108      	bne.n	20022a92 <DMA_Remap+0x42>
20022a80:	6813      	ldr	r3, [r2, #0]
20022a82:	480a      	ldr	r0, [pc, #40]	@ (20022aac <DMA_Remap+0x5c>)
20022a84:	f103 4460 	add.w	r4, r3, #3758096384	@ 0xe0000000
20022a88:	4284      	cmp	r4, r0
20022a8a:	bf98      	it	ls
20022a8c:	f103 6320 	addls.w	r3, r3, #167772160	@ 0xa000000
20022a90:	6013      	str	r3, [r2, #0]
20022a92:	680b      	ldr	r3, [r1, #0]
20022a94:	f103 4270 	add.w	r2, r3, #4026531840	@ 0xf0000000
20022a98:	f1b2 5f80 	cmp.w	r2, #268435456	@ 0x10000000
20022a9c:	bf3c      	itt	cc
20022a9e:	f103 43a0 	addcc.w	r3, r3, #1342177280	@ 0x50000000
20022aa2:	600b      	strcc	r3, [r1, #0]
20022aa4:	bd30      	pop	{r4, r5, pc}
20022aa6:	bf00      	nop
20022aa8:	40001000 	.word	0x40001000
20022aac:	0007fffe 	.word	0x0007fffe

20022ab0 <DMA_Start>:
20022ab0:	e92d 41f3 	stmdb	sp!, {r0, r1, r4, r5, r6, r7, r8, lr}
20022ab4:	f64f 75ff 	movw	r5, #65535	@ 0xffff
20022ab8:	6d03      	ldr	r3, [r0, #80]	@ 0x50
20022aba:	6802      	ldr	r2, [r0, #0]
20022abc:	429d      	cmp	r5, r3
20022abe:	bf28      	it	cs
20022ac0:	461d      	movcs	r5, r3
20022ac2:	1b5b      	subs	r3, r3, r5
20022ac4:	6503      	str	r3, [r0, #80]	@ 0x50
20022ac6:	6585      	str	r5, [r0, #88]	@ 0x58
20022ac8:	6813      	ldr	r3, [r2, #0]
20022aca:	f890 7066 	ldrb.w	r7, [r0, #102]	@ 0x66
20022ace:	f023 0301 	bic.w	r3, r3, #1
20022ad2:	f890 8067 	ldrb.w	r8, [r0, #103]	@ 0x67
20022ad6:	6013      	str	r3, [r2, #0]
20022ad8:	e9d0 2317 	ldrd	r2, r3, [r0, #92]	@ 0x5c
20022adc:	460e      	mov	r6, r1
20022ade:	e9cd 2300 	strd	r2, r3, [sp]
20022ae2:	e9d0 2312 	ldrd	r2, r3, [r0, #72]	@ 0x48
20022ae6:	f003 011c 	and.w	r1, r3, #28
20022aea:	2301      	movs	r3, #1
20022aec:	4604      	mov	r4, r0
20022aee:	408b      	lsls	r3, r1
20022af0:	6053      	str	r3, [r2, #4]
20022af2:	6803      	ldr	r3, [r0, #0]
20022af4:	4669      	mov	r1, sp
20022af6:	605d      	str	r5, [r3, #4]
20022af8:	aa01      	add	r2, sp, #4
20022afa:	f7ff ffa9 	bl	20022a50 <DMA_Remap>
20022afe:	e9dd 0300 	ldrd	r0, r3, [sp]
20022b02:	68a1      	ldr	r1, [r4, #8]
20022b04:	6822      	ldr	r2, [r4, #0]
20022b06:	2910      	cmp	r1, #16
20022b08:	bf0b      	itete	eq
20022b0a:	6093      	streq	r3, [r2, #8]
20022b0c:	6090      	strne	r0, [r2, #8]
20022b0e:	6823      	ldreq	r3, [r4, #0]
20022b10:	6822      	ldrne	r2, [r4, #0]
20022b12:	bf0c      	ite	eq
20022b14:	60d8      	streq	r0, [r3, #12]
20022b16:	60d3      	strne	r3, [r2, #12]
20022b18:	f894 3064 	ldrb.w	r3, [r4, #100]	@ 0x64
20022b1c:	b123      	cbz	r3, 20022b28 <DMA_Start+0x78>
20022b1e:	6de3      	ldr	r3, [r4, #92]	@ 0x5c
20022b20:	fa05 f707 	lsl.w	r7, r5, r7
20022b24:	443b      	add	r3, r7
20022b26:	65e3      	str	r3, [r4, #92]	@ 0x5c
20022b28:	f894 3065 	ldrb.w	r3, [r4, #101]	@ 0x65
20022b2c:	b123      	cbz	r3, 20022b38 <DMA_Start+0x88>
20022b2e:	6e23      	ldr	r3, [r4, #96]	@ 0x60
20022b30:	fa05 f508 	lsl.w	r5, r5, r8
20022b34:	442b      	add	r3, r5
20022b36:	6623      	str	r3, [r4, #96]	@ 0x60
20022b38:	b136      	cbz	r6, 20022b48 <DMA_Start+0x98>
20022b3a:	6ba2      	ldr	r2, [r4, #56]	@ 0x38
20022b3c:	6823      	ldr	r3, [r4, #0]
20022b3e:	b15a      	cbz	r2, 20022b58 <DMA_Start+0xa8>
20022b40:	681a      	ldr	r2, [r3, #0]
20022b42:	f042 020e 	orr.w	r2, r2, #14
20022b46:	601a      	str	r2, [r3, #0]
20022b48:	6822      	ldr	r2, [r4, #0]
20022b4a:	6813      	ldr	r3, [r2, #0]
20022b4c:	f043 0301 	orr.w	r3, r3, #1
20022b50:	6013      	str	r3, [r2, #0]
20022b52:	b002      	add	sp, #8
20022b54:	e8bd 81f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, pc}
20022b58:	681a      	ldr	r2, [r3, #0]
20022b5a:	f022 0204 	bic.w	r2, r2, #4
20022b5e:	601a      	str	r2, [r3, #0]
20022b60:	6822      	ldr	r2, [r4, #0]
20022b62:	6813      	ldr	r3, [r2, #0]
20022b64:	f043 030a 	orr.w	r3, r3, #10
20022b68:	6013      	str	r3, [r2, #0]
20022b6a:	e7ed      	b.n	20022b48 <DMA_Start+0x98>

20022b6c <HAL_DMA_Start>:
20022b6c:	b5f8      	push	{r3, r4, r5, r6, r7, lr}
20022b6e:	461d      	mov	r5, r3
20022b70:	69c3      	ldr	r3, [r0, #28]
20022b72:	4604      	mov	r4, r0
20022b74:	2b20      	cmp	r3, #32
20022b76:	460f      	mov	r7, r1
20022b78:	4616      	mov	r6, r2
20022b7a:	d105      	bne.n	20022b88 <HAL_DMA_Start+0x1c>
20022b7c:	f64f 73fd 	movw	r3, #65533	@ 0xfffd
20022b80:	1e6a      	subs	r2, r5, #1
20022b82:	429a      	cmp	r2, r3
20022b84:	d900      	bls.n	20022b88 <HAL_DMA_Start+0x1c>
20022b86:	e7fe      	b.n	20022b86 <HAL_DMA_Start+0x1a>
20022b88:	f894 302c 	ldrb.w	r3, [r4, #44]	@ 0x2c
20022b8c:	2b01      	cmp	r3, #1
20022b8e:	d00e      	beq.n	20022bae <HAL_DMA_Start+0x42>
20022b90:	2301      	movs	r3, #1
20022b92:	f884 302c 	strb.w	r3, [r4, #44]	@ 0x2c
20022b96:	f894 302d 	ldrb.w	r3, [r4, #45]	@ 0x2d
20022b9a:	2b01      	cmp	r3, #1
20022b9c:	b2d9      	uxtb	r1, r3
20022b9e:	d103      	bne.n	20022ba8 <HAL_DMA_Start+0x3c>
20022ba0:	4620      	mov	r0, r4
20022ba2:	f7ff fd71 	bl	20022688 <DMA_AllocChannel>
20022ba6:	b120      	cbz	r0, 20022bb2 <HAL_DMA_Start+0x46>
20022ba8:	2300      	movs	r3, #0
20022baa:	f884 302c 	strb.w	r3, [r4, #44]	@ 0x2c
20022bae:	2002      	movs	r0, #2
20022bb0:	bdf8      	pop	{r3, r4, r5, r6, r7, pc}
20022bb2:	2302      	movs	r3, #2
20022bb4:	e9c4 5514 	strd	r5, r5, [r4, #80]	@ 0x50
20022bb8:	e9c4 7617 	strd	r7, r6, [r4, #92]	@ 0x5c
20022bbc:	f884 302d 	strb.w	r3, [r4, #45]	@ 0x2d
20022bc0:	6460      	str	r0, [r4, #68]	@ 0x44
20022bc2:	6d20      	ldr	r0, [r4, #80]	@ 0x50
20022bc4:	2800      	cmp	r0, #0
20022bc6:	d0f3      	beq.n	20022bb0 <HAL_DMA_Start+0x44>
20022bc8:	2100      	movs	r1, #0
20022bca:	4620      	mov	r0, r4
20022bcc:	f7ff ff70 	bl	20022ab0 <DMA_Start>
20022bd0:	6d23      	ldr	r3, [r4, #80]	@ 0x50
20022bd2:	2b00      	cmp	r3, #0
20022bd4:	d0f5      	beq.n	20022bc2 <HAL_DMA_Start+0x56>
20022bd6:	f44f 727a 	mov.w	r2, #1000	@ 0x3e8
20022bda:	2100      	movs	r1, #0
20022bdc:	4620      	mov	r0, r4
20022bde:	f7ff fec7 	bl	20022970 <HAL_DMA_PollForTransfer>
20022be2:	2800      	cmp	r0, #0
20022be4:	d0ed      	beq.n	20022bc2 <HAL_DMA_Start+0x56>
20022be6:	e7e3      	b.n	20022bb0 <HAL_DMA_Start+0x44>

20022be8 <HAL_EFUSE_Read>:
20022be8:	2a20      	cmp	r2, #32
20022bea:	e92d 43f8 	stmdb	sp!, {r3, r4, r5, r6, r7, r8, r9, lr}
20022bee:	4607      	mov	r7, r0
20022bf0:	460c      	mov	r4, r1
20022bf2:	4690      	mov	r8, r2
20022bf4:	dc25      	bgt.n	20022c42 <HAL_EFUSE_Read+0x5a>
20022bf6:	f3c0 09c4 	ubfx	r9, r0, #3, #5
20022bfa:	eb09 0302 	add.w	r3, r9, r2
20022bfe:	2b20      	cmp	r3, #32
20022c00:	dc1f      	bgt.n	20022c42 <HAL_EFUSE_Read+0x5a>
20022c02:	f012 0f03 	tst.w	r2, #3
20022c06:	d11c      	bne.n	20022c42 <HAL_EFUSE_Read+0x5a>
20022c08:	f010 051f 	ands.w	r5, r0, #31
20022c0c:	d119      	bne.n	20022c42 <HAL_EFUSE_Read+0x5a>
20022c0e:	2003      	movs	r0, #3
20022c10:	f7ff fa3c 	bl	2002208c <pmu_ldo_inc>
20022c14:	4629      	mov	r1, r5
20022c16:	4e1d      	ldr	r6, [pc, #116]	@ (20022c8c <HAL_EFUSE_Read+0xa4>)
20022c18:	0a3f      	lsrs	r7, r7, #8
20022c1a:	00bb      	lsls	r3, r7, #2
20022c1c:	6033      	str	r3, [r6, #0]
20022c1e:	6833      	ldr	r3, [r6, #0]
20022c20:	4a1b      	ldr	r2, [pc, #108]	@ (20022c90 <HAL_EFUSE_Read+0xa8>)
20022c22:	f043 0301 	orr.w	r3, r3, #1
20022c26:	6033      	str	r3, [r6, #0]
20022c28:	68b3      	ldr	r3, [r6, #8]
20022c2a:	07db      	lsls	r3, r3, #31
20022c2c:	d401      	bmi.n	20022c32 <HAL_EFUSE_Read+0x4a>
20022c2e:	4291      	cmp	r1, r2
20022c30:	d10c      	bne.n	20022c4c <HAL_EFUSE_Read+0x64>
20022c32:	68b3      	ldr	r3, [r6, #8]
20022c34:	4291      	cmp	r1, r2
20022c36:	f043 0301 	orr.w	r3, r3, #1
20022c3a:	60b3      	str	r3, [r6, #8]
20022c3c:	d108      	bne.n	20022c50 <HAL_EFUSE_Read+0x68>
20022c3e:	f7ff fa39 	bl	200220b4 <pmu_ldo_recover>
20022c42:	f04f 0800 	mov.w	r8, #0
20022c46:	4640      	mov	r0, r8
20022c48:	e8bd 83f8 	ldmia.w	sp!, {r3, r4, r5, r6, r7, r8, r9, pc}
20022c4c:	3101      	adds	r1, #1
20022c4e:	e7eb      	b.n	20022c28 <HAL_EFUSE_Read+0x40>
20022c50:	4a10      	ldr	r2, [pc, #64]	@ (20022c94 <HAL_EFUSE_Read+0xac>)
20022c52:	f009 031c 	and.w	r3, r9, #28
20022c56:	eb03 1347 	add.w	r3, r3, r7, lsl #5
20022c5a:	f028 0103 	bic.w	r1, r8, #3
20022c5e:	441a      	add	r2, r3
20022c60:	4421      	add	r1, r4
20022c62:	428c      	cmp	r4, r1
20022c64:	d102      	bne.n	20022c6c <HAL_EFUSE_Read+0x84>
20022c66:	f7ff fa25 	bl	200220b4 <pmu_ldo_recover>
20022c6a:	e7ec      	b.n	20022c46 <HAL_EFUSE_Read+0x5e>
20022c6c:	f852 3b04 	ldr.w	r3, [r2], #4
20022c70:	3404      	adds	r4, #4
20022c72:	0a1d      	lsrs	r5, r3, #8
20022c74:	f804 3c04 	strb.w	r3, [r4, #-4]
20022c78:	f804 5c03 	strb.w	r5, [r4, #-3]
20022c7c:	0c1d      	lsrs	r5, r3, #16
20022c7e:	0e1b      	lsrs	r3, r3, #24
20022c80:	f804 5c02 	strb.w	r5, [r4, #-2]
20022c84:	f804 3c01 	strb.w	r3, [r4, #-1]
20022c88:	e7eb      	b.n	20022c62 <HAL_EFUSE_Read+0x7a>
20022c8a:	bf00      	nop
20022c8c:	5000c000 	.word	0x5000c000
20022c90:	00bb8000 	.word	0x00bb8000
20022c94:	5000c030 	.word	0x5000c030

20022c98 <HAL_DBG_printf>:
20022c98:	b40f      	push	{r0, r1, r2, r3}
20022c9a:	b004      	add	sp, #16
20022c9c:	4770      	bx	lr
	...

20022ca0 <HAL_HPAON_WakeCore>:
20022ca0:	2802      	cmp	r0, #2
20022ca2:	b510      	push	{r4, lr}
20022ca4:	d120      	bne.n	20022ce8 <HAL_HPAON_WakeCore+0x48>
20022ca6:	4c11      	ldr	r4, [pc, #68]	@ (20022cec <HAL_HPAON_WakeCore+0x4c>)
20022ca8:	20e6      	movs	r0, #230	@ 0xe6
20022caa:	6ae3      	ldr	r3, [r4, #44]	@ 0x2c
20022cac:	f043 0301 	orr.w	r3, r3, #1
20022cb0:	62e3      	str	r3, [r4, #44]	@ 0x2c
20022cb2:	f7ff fa96 	bl	200221e2 <HAL_Delay_us>
20022cb6:	6ae3      	ldr	r3, [r4, #44]	@ 0x2c
20022cb8:	069a      	lsls	r2, r3, #26
20022cba:	d5fc      	bpl.n	20022cb6 <HAL_HPAON_WakeCore+0x16>
20022cbc:	201e      	movs	r0, #30
20022cbe:	f7ff fa90 	bl	200221e2 <HAL_Delay_us>
20022cc2:	6ae3      	ldr	r3, [r4, #44]	@ 0x2c
20022cc4:	069b      	lsls	r3, r3, #26
20022cc6:	d5fc      	bpl.n	20022cc2 <HAL_HPAON_WakeCore+0x22>
20022cc8:	f3ef 8110 	mrs	r1, PRIMASK
20022ccc:	2301      	movs	r3, #1
20022cce:	f383 8810 	msr	PRIMASK, r3
20022cd2:	4a07      	ldr	r2, [pc, #28]	@ (20022cf0 <HAL_HPAON_WakeCore+0x50>)
20022cd4:	7813      	ldrb	r3, [r2, #0]
20022cd6:	2b13      	cmp	r3, #19
20022cd8:	d900      	bls.n	20022cdc <HAL_HPAON_WakeCore+0x3c>
20022cda:	e7fe      	b.n	20022cda <HAL_HPAON_WakeCore+0x3a>
20022cdc:	3301      	adds	r3, #1
20022cde:	7013      	strb	r3, [r2, #0]
20022ce0:	f381 8810 	msr	PRIMASK, r1
20022ce4:	2000      	movs	r0, #0
20022ce6:	bd10      	pop	{r4, pc}
20022ce8:	2001      	movs	r0, #1
20022cea:	e7fc      	b.n	20022ce6 <HAL_HPAON_WakeCore+0x46>
20022cec:	500c0000 	.word	0x500c0000
20022cf0:	2000cc70 	.word	0x2000cc70

20022cf4 <HAL_HPAON_EnableXT48>:
20022cf4:	4b04      	ldr	r3, [pc, #16]	@ (20022d08 <HAL_HPAON_EnableXT48+0x14>)
20022cf6:	691a      	ldr	r2, [r3, #16]
20022cf8:	f042 0202 	orr.w	r2, r2, #2
20022cfc:	611a      	str	r2, [r3, #16]
20022cfe:	691a      	ldr	r2, [r3, #16]
20022d00:	2a00      	cmp	r2, #0
20022d02:	dafc      	bge.n	20022cfe <HAL_HPAON_EnableXT48+0xa>
20022d04:	4770      	bx	lr
20022d06:	bf00      	nop
20022d08:	500c0000 	.word	0x500c0000

20022d0c <HAL_HPAON_DisableXT48>:
20022d0c:	4a02      	ldr	r2, [pc, #8]	@ (20022d18 <HAL_HPAON_DisableXT48+0xc>)
20022d0e:	6913      	ldr	r3, [r2, #16]
20022d10:	f023 0302 	bic.w	r3, r3, #2
20022d14:	6113      	str	r3, [r2, #16]
20022d16:	4770      	bx	lr
20022d18:	500c0000 	.word	0x500c0000

20022d1c <HAL_QSPI_Init>:
20022d1c:	b510      	push	{r4, lr}
20022d1e:	b1e0      	cbz	r0, 20022d5a <HAL_QSPI_Init+0x3e>
20022d20:	b1d9      	cbz	r1, 20022d5a <HAL_QSPI_Init+0x3e>
20022d22:	2300      	movs	r3, #0
20022d24:	2201      	movs	r2, #1
20022d26:	6043      	str	r3, [r0, #4]
20022d28:	f880 202a 	strb.w	r2, [r0, #42]	@ 0x2a
20022d2c:	680c      	ldr	r4, [r1, #0]
20022d2e:	6004      	str	r4, [r0, #0]
20022d30:	684a      	ldr	r2, [r1, #4]
20022d32:	f880 2028 	strb.w	r2, [r0, #40]	@ 0x28
20022d36:	688a      	ldr	r2, [r1, #8]
20022d38:	6102      	str	r2, [r0, #16]
20022d3a:	68ca      	ldr	r2, [r1, #12]
20022d3c:	0512      	lsls	r2, r2, #20
20022d3e:	6142      	str	r2, [r0, #20]
20022d40:	22ff      	movs	r2, #255	@ 0xff
20022d42:	f8c4 2084 	str.w	r2, [r4, #132]	@ 0x84
20022d46:	f04f 2450 	mov.w	r4, #1342197760	@ 0x50005000
20022d4a:	6801      	ldr	r1, [r0, #0]
20022d4c:	678c      	str	r4, [r1, #120]	@ 0x78
20022d4e:	6801      	ldr	r1, [r0, #0]
20022d50:	620a      	str	r2, [r1, #32]
20022d52:	6801      	ldr	r1, [r0, #0]
20022d54:	4618      	mov	r0, r3
20022d56:	644a      	str	r2, [r1, #68]	@ 0x44
20022d58:	bd10      	pop	{r4, pc}
20022d5a:	2001      	movs	r0, #1
20022d5c:	e7fc      	b.n	20022d58 <HAL_QSPI_Init+0x3c>

20022d5e <HAL_FLASH_SET_AHB_RCMD>:
20022d5e:	b138      	cbz	r0, 20022d70 <HAL_FLASH_SET_AHB_RCMD+0x12>
20022d60:	6802      	ldr	r2, [r0, #0]
20022d62:	2000      	movs	r0, #0
20022d64:	6c13      	ldr	r3, [r2, #64]	@ 0x40
20022d66:	f023 03ff 	bic.w	r3, r3, #255	@ 0xff
20022d6a:	4319      	orrs	r1, r3
20022d6c:	6411      	str	r1, [r2, #64]	@ 0x40
20022d6e:	4770      	bx	lr
20022d70:	2001      	movs	r0, #1
20022d72:	4770      	bx	lr

20022d74 <HAL_FLASH_CFG_AHB_RCMD>:
20022d74:	b570      	push	{r4, r5, r6, lr}
20022d76:	b1c8      	cbz	r0, 20022dac <HAL_FLASH_CFG_AHB_RCMD+0x38>
20022d78:	6805      	ldr	r5, [r0, #0]
20022d7a:	f99d 6018 	ldrsb.w	r6, [sp, #24]
20022d7e:	f99d 001c 	ldrsb.w	r0, [sp, #28]
20022d82:	6cac      	ldr	r4, [r5, #72]	@ 0x48
20022d84:	ea40 00c6 	orr.w	r0, r0, r6, lsl #3
20022d88:	ea40 23c3 	orr.w	r3, r0, r3, lsl #11
20022d8c:	f99d 0010 	ldrsb.w	r0, [sp, #16]
20022d90:	f36f 0414 	bfc	r4, #0, #21
20022d94:	ea43 2300 	orr.w	r3, r3, r0, lsl #8
20022d98:	f99d 0014 	ldrsb.w	r0, [sp, #20]
20022d9c:	ea43 1380 	orr.w	r3, r3, r0, lsl #6
20022da0:	ea43 3242 	orr.w	r2, r3, r2, lsl #13
20022da4:	ea42 4181 	orr.w	r1, r2, r1, lsl #18
20022da8:	4321      	orrs	r1, r4
20022daa:	64a9      	str	r1, [r5, #72]	@ 0x48
20022dac:	bd70      	pop	{r4, r5, r6, pc}

20022dae <HAL_FLASH_SET_AHB_WCMD>:
20022dae:	b140      	cbz	r0, 20022dc2 <HAL_FLASH_SET_AHB_WCMD+0x14>
20022db0:	6802      	ldr	r2, [r0, #0]
20022db2:	2000      	movs	r0, #0
20022db4:	6c13      	ldr	r3, [r2, #64]	@ 0x40
20022db6:	f423 437f 	bic.w	r3, r3, #65280	@ 0xff00
20022dba:	ea43 2101 	orr.w	r1, r3, r1, lsl #8
20022dbe:	6411      	str	r1, [r2, #64]	@ 0x40
20022dc0:	4770      	bx	lr
20022dc2:	2001      	movs	r0, #1
20022dc4:	4770      	bx	lr

20022dc6 <HAL_FLASH_CFG_AHB_WCMD>:
20022dc6:	b570      	push	{r4, r5, r6, lr}
20022dc8:	b1c8      	cbz	r0, 20022dfe <HAL_FLASH_CFG_AHB_WCMD+0x38>
20022dca:	6805      	ldr	r5, [r0, #0]
20022dcc:	f99d 6018 	ldrsb.w	r6, [sp, #24]
20022dd0:	f99d 001c 	ldrsb.w	r0, [sp, #28]
20022dd4:	6d2c      	ldr	r4, [r5, #80]	@ 0x50
20022dd6:	ea40 00c6 	orr.w	r0, r0, r6, lsl #3
20022dda:	ea40 23c3 	orr.w	r3, r0, r3, lsl #11
20022dde:	f99d 0010 	ldrsb.w	r0, [sp, #16]
20022de2:	f36f 0414 	bfc	r4, #0, #21
20022de6:	ea43 2300 	orr.w	r3, r3, r0, lsl #8
20022dea:	f99d 0014 	ldrsb.w	r0, [sp, #20]
20022dee:	ea43 1380 	orr.w	r3, r3, r0, lsl #6
20022df2:	ea43 3242 	orr.w	r2, r3, r2, lsl #13
20022df6:	ea42 4181 	orr.w	r1, r2, r1, lsl #18
20022dfa:	4321      	orrs	r1, r4
20022dfc:	6529      	str	r1, [r5, #80]	@ 0x50
20022dfe:	bd70      	pop	{r4, r5, r6, pc}

20022e00 <HAL_FLASH_WRITE_WORD>:
20022e00:	b118      	cbz	r0, 20022e0a <HAL_FLASH_WRITE_WORD+0xa>
20022e02:	6803      	ldr	r3, [r0, #0]
20022e04:	2000      	movs	r0, #0
20022e06:	6059      	str	r1, [r3, #4]
20022e08:	4770      	bx	lr
20022e0a:	2001      	movs	r0, #1
20022e0c:	4770      	bx	lr

20022e0e <HAL_FLASH_WRITE_DLEN>:
20022e0e:	b130      	cbz	r0, 20022e1e <HAL_FLASH_WRITE_DLEN+0x10>
20022e10:	6803      	ldr	r3, [r0, #0]
20022e12:	3901      	subs	r1, #1
20022e14:	f3c1 0113 	ubfx	r1, r1, #0, #20
20022e18:	2000      	movs	r0, #0
20022e1a:	6259      	str	r1, [r3, #36]	@ 0x24
20022e1c:	4770      	bx	lr
20022e1e:	2001      	movs	r0, #1
20022e20:	4770      	bx	lr

20022e22 <HAL_FLASH_WRITE_DLEN2>:
20022e22:	b130      	cbz	r0, 20022e32 <HAL_FLASH_WRITE_DLEN2+0x10>
20022e24:	6803      	ldr	r3, [r0, #0]
20022e26:	3901      	subs	r1, #1
20022e28:	f3c1 0113 	ubfx	r1, r1, #0, #20
20022e2c:	2000      	movs	r0, #0
20022e2e:	6399      	str	r1, [r3, #56]	@ 0x38
20022e30:	4770      	bx	lr
20022e32:	2001      	movs	r0, #1
20022e34:	4770      	bx	lr

20022e36 <HAL_FLASH_WRITE_ABYTE>:
20022e36:	b108      	cbz	r0, 20022e3c <HAL_FLASH_WRITE_ABYTE+0x6>
20022e38:	6803      	ldr	r3, [r0, #0]
20022e3a:	6219      	str	r1, [r3, #32]
20022e3c:	4770      	bx	lr

20022e3e <HAL_FLASH_IS_CMD_DONE>:
20022e3e:	b118      	cbz	r0, 20022e48 <HAL_FLASH_IS_CMD_DONE+0xa>
20022e40:	6803      	ldr	r3, [r0, #0]
20022e42:	6918      	ldr	r0, [r3, #16]
20022e44:	f000 0001 	and.w	r0, r0, #1
20022e48:	4770      	bx	lr

20022e4a <HAL_FLASH_CLR_CMD_DONE>:
20022e4a:	b120      	cbz	r0, 20022e56 <HAL_FLASH_CLR_CMD_DONE+0xc>
20022e4c:	6802      	ldr	r2, [r0, #0]
20022e4e:	6953      	ldr	r3, [r2, #20]
20022e50:	f043 0301 	orr.w	r3, r3, #1
20022e54:	6153      	str	r3, [r2, #20]
20022e56:	4770      	bx	lr

20022e58 <HAL_FLASH_SET_CMD>:
20022e58:	b538      	push	{r3, r4, r5, lr}
20022e5a:	460d      	mov	r5, r1
20022e5c:	4604      	mov	r4, r0
20022e5e:	b1a8      	cbz	r0, 20022e8c <HAL_FLASH_SET_CMD+0x34>
20022e60:	6803      	ldr	r3, [r0, #0]
20022e62:	61da      	str	r2, [r3, #28]
20022e64:	6b43      	ldr	r3, [r0, #52]	@ 0x34
20022e66:	b10b      	cbz	r3, 20022e6c <HAL_FLASH_SET_CMD+0x14>
20022e68:	2001      	movs	r0, #1
20022e6a:	4798      	blx	r3
20022e6c:	6823      	ldr	r3, [r4, #0]
20022e6e:	619d      	str	r5, [r3, #24]
20022e70:	4620      	mov	r0, r4
20022e72:	f7ff ffe4 	bl	20022e3e <HAL_FLASH_IS_CMD_DONE>
20022e76:	2800      	cmp	r0, #0
20022e78:	d0fa      	beq.n	20022e70 <HAL_FLASH_SET_CMD+0x18>
20022e7a:	4620      	mov	r0, r4
20022e7c:	f7ff ffe5 	bl	20022e4a <HAL_FLASH_CLR_CMD_DONE>
20022e80:	6b63      	ldr	r3, [r4, #52]	@ 0x34
20022e82:	b10b      	cbz	r3, 20022e88 <HAL_FLASH_SET_CMD+0x30>
20022e84:	2000      	movs	r0, #0
20022e86:	4798      	blx	r3
20022e88:	2000      	movs	r0, #0
20022e8a:	bd38      	pop	{r3, r4, r5, pc}
20022e8c:	2001      	movs	r0, #1
20022e8e:	e7fc      	b.n	20022e8a <HAL_FLASH_SET_CMD+0x32>

20022e90 <HAL_FLASH_CLR_STATUS>:
20022e90:	b118      	cbz	r0, 20022e9a <HAL_FLASH_CLR_STATUS+0xa>
20022e92:	6802      	ldr	r2, [r0, #0]
20022e94:	6953      	ldr	r3, [r2, #20]
20022e96:	4319      	orrs	r1, r3
20022e98:	6151      	str	r1, [r2, #20]
20022e9a:	4770      	bx	lr

20022e9c <HAL_FLASH_STATUS_MATCH>:
20022e9c:	b118      	cbz	r0, 20022ea6 <HAL_FLASH_STATUS_MATCH+0xa>
20022e9e:	6803      	ldr	r3, [r0, #0]
20022ea0:	6918      	ldr	r0, [r3, #16]
20022ea2:	f3c0 00c0 	ubfx	r0, r0, #3, #1
20022ea6:	4770      	bx	lr

20022ea8 <HAL_FLASH_IS_PROG_DONE>:
20022ea8:	b128      	cbz	r0, 20022eb6 <HAL_FLASH_IS_PROG_DONE+0xe>
20022eaa:	6803      	ldr	r3, [r0, #0]
20022eac:	6858      	ldr	r0, [r3, #4]
20022eae:	43c0      	mvns	r0, r0
20022eb0:	f000 0001 	and.w	r0, r0, #1
20022eb4:	4770      	bx	lr
20022eb6:	2001      	movs	r0, #1
20022eb8:	4770      	bx	lr

20022eba <HAL_FLASH_READ32>:
20022eba:	b108      	cbz	r0, 20022ec0 <HAL_FLASH_READ32+0x6>
20022ebc:	6803      	ldr	r3, [r0, #0]
20022ebe:	6858      	ldr	r0, [r3, #4]
20022ec0:	4770      	bx	lr

20022ec2 <HAL_FLASH_SET_TXSLOT>:
20022ec2:	b120      	cbz	r0, 20022ece <HAL_FLASH_SET_TXSLOT+0xc>
20022ec4:	6802      	ldr	r2, [r0, #0]
20022ec6:	6d53      	ldr	r3, [r2, #84]	@ 0x54
20022ec8:	f361 238e 	bfi	r3, r1, #10, #5
20022ecc:	6553      	str	r3, [r2, #84]	@ 0x54
20022ece:	4770      	bx	lr

20022ed0 <HAL_FLASH_SET_CLK_rom>:
20022ed0:	b108      	cbz	r0, 20022ed6 <HAL_FLASH_SET_CLK_rom+0x6>
20022ed2:	6803      	ldr	r3, [r0, #0]
20022ed4:	60d9      	str	r1, [r3, #12]
20022ed6:	4770      	bx	lr

20022ed8 <HAL_FLASH_GET_DIV>:
20022ed8:	b110      	cbz	r0, 20022ee0 <HAL_FLASH_GET_DIV+0x8>
20022eda:	6803      	ldr	r3, [r0, #0]
20022edc:	68d8      	ldr	r0, [r3, #12]
20022ede:	b2c0      	uxtb	r0, r0
20022ee0:	4770      	bx	lr

20022ee2 <HAL_FLASH_MANUAL_CMD>:
20022ee2:	b570      	push	{r4, r5, r6, lr}
20022ee4:	b1e8      	cbz	r0, 20022f22 <HAL_FLASH_MANUAL_CMD+0x40>
20022ee6:	6805      	ldr	r5, [r0, #0]
20022ee8:	f99d 601c 	ldrsb.w	r6, [sp, #28]
20022eec:	f99d 0020 	ldrsb.w	r0, [sp, #32]
20022ef0:	6aac      	ldr	r4, [r5, #40]	@ 0x28
20022ef2:	ea40 00c6 	orr.w	r0, r0, r6, lsl #3
20022ef6:	f99d 6010 	ldrsb.w	r6, [sp, #16]
20022efa:	f36f 0415 	bfc	r4, #0, #22
20022efe:	ea40 20c6 	orr.w	r0, r0, r6, lsl #11
20022f02:	f99d 6014 	ldrsb.w	r6, [sp, #20]
20022f06:	ea40 2006 	orr.w	r0, r0, r6, lsl #8
20022f0a:	f99d 6018 	ldrsb.w	r6, [sp, #24]
20022f0e:	ea40 1086 	orr.w	r0, r0, r6, lsl #6
20022f12:	ea40 3343 	orr.w	r3, r0, r3, lsl #13
20022f16:	ea43 4282 	orr.w	r2, r3, r2, lsl #18
20022f1a:	ea42 5141 	orr.w	r1, r2, r1, lsl #21
20022f1e:	4321      	orrs	r1, r4
20022f20:	62a9      	str	r1, [r5, #40]	@ 0x28
20022f22:	bd70      	pop	{r4, r5, r6, pc}

20022f24 <HAL_FLASH_MANUAL_CMD2>:
20022f24:	b570      	push	{r4, r5, r6, lr}
20022f26:	b1e8      	cbz	r0, 20022f64 <HAL_FLASH_MANUAL_CMD2+0x40>
20022f28:	6805      	ldr	r5, [r0, #0]
20022f2a:	f99d 601c 	ldrsb.w	r6, [sp, #28]
20022f2e:	f99d 0020 	ldrsb.w	r0, [sp, #32]
20022f32:	6bec      	ldr	r4, [r5, #60]	@ 0x3c
20022f34:	ea40 00c6 	orr.w	r0, r0, r6, lsl #3
20022f38:	f99d 6010 	ldrsb.w	r6, [sp, #16]
20022f3c:	f36f 0415 	bfc	r4, #0, #22
20022f40:	ea40 20c6 	orr.w	r0, r0, r6, lsl #11
20022f44:	f99d 6014 	ldrsb.w	r6, [sp, #20]
20022f48:	ea40 2006 	orr.w	r0, r0, r6, lsl #8
20022f4c:	f99d 6018 	ldrsb.w	r6, [sp, #24]
20022f50:	ea40 1086 	orr.w	r0, r0, r6, lsl #6
20022f54:	ea40 3343 	orr.w	r3, r0, r3, lsl #13
20022f58:	ea43 4282 	orr.w	r2, r3, r2, lsl #18
20022f5c:	ea42 5141 	orr.w	r1, r2, r1, lsl #21
20022f60:	4321      	orrs	r1, r4
20022f62:	63e9      	str	r1, [r5, #60]	@ 0x3c
20022f64:	bd70      	pop	{r4, r5, r6, pc}
	...

20022f68 <HAL_FLASH_SET_ALIAS_RANGE>:
20022f68:	b510      	push	{r4, lr}
20022f6a:	b158      	cbz	r0, 20022f84 <HAL_FLASH_SET_ALIAS_RANGE+0x1c>
20022f6c:	4b06      	ldr	r3, [pc, #24]	@ (20022f88 <HAL_FLASH_SET_ALIAS_RANGE+0x20>)
20022f6e:	6804      	ldr	r4, [r0, #0]
20022f70:	f202 32ff 	addw	r2, r2, #1023	@ 0x3ff
20022f74:	440a      	add	r2, r1
20022f76:	4019      	ands	r1, r3
20022f78:	66e1      	str	r1, [r4, #108]	@ 0x6c
20022f7a:	401a      	ands	r2, r3
20022f7c:	6803      	ldr	r3, [r0, #0]
20022f7e:	2000      	movs	r0, #0
20022f80:	671a      	str	r2, [r3, #112]	@ 0x70
20022f82:	bd10      	pop	{r4, pc}
20022f84:	2001      	movs	r0, #1
20022f86:	e7fc      	b.n	20022f82 <HAL_FLASH_SET_ALIAS_RANGE+0x1a>
20022f88:	fffffc00 	.word	0xfffffc00

20022f8c <HAL_FLASH_SET_ALIAS_OFFSET>:
20022f8c:	b128      	cbz	r0, 20022f9a <HAL_FLASH_SET_ALIAS_OFFSET+0xe>
20022f8e:	6803      	ldr	r3, [r0, #0]
20022f90:	f36f 0109 	bfc	r1, #0, #10
20022f94:	2000      	movs	r0, #0
20022f96:	6759      	str	r1, [r3, #116]	@ 0x74
20022f98:	4770      	bx	lr
20022f9a:	2001      	movs	r0, #1
20022f9c:	4770      	bx	lr
	...

20022fa0 <HAL_FLASH_SET_CTR>:
20022fa0:	b510      	push	{r4, lr}
20022fa2:	b150      	cbz	r0, 20022fba <HAL_FLASH_SET_CTR+0x1a>
20022fa4:	4b06      	ldr	r3, [pc, #24]	@ (20022fc0 <HAL_FLASH_SET_CTR+0x20>)
20022fa6:	6804      	ldr	r4, [r0, #0]
20022fa8:	4019      	ands	r1, r3
20022faa:	65e1      	str	r1, [r4, #92]	@ 0x5c
20022fac:	6801      	ldr	r1, [r0, #0]
20022fae:	2000      	movs	r0, #0
20022fb0:	f202 32ff 	addw	r2, r2, #1023	@ 0x3ff
20022fb4:	401a      	ands	r2, r3
20022fb6:	660a      	str	r2, [r1, #96]	@ 0x60
20022fb8:	bd10      	pop	{r4, pc}
20022fba:	2001      	movs	r0, #1
20022fbc:	e7fc      	b.n	20022fb8 <HAL_FLASH_SET_CTR+0x18>
20022fbe:	bf00      	nop
20022fc0:	fffffc00 	.word	0xfffffc00

20022fc4 <HAL_FLASH_SET_NONCE>:
20022fc4:	b150      	cbz	r0, 20022fdc <HAL_FLASH_SET_NONCE+0x18>
20022fc6:	b149      	cbz	r1, 20022fdc <HAL_FLASH_SET_NONCE+0x18>
20022fc8:	680b      	ldr	r3, [r1, #0]
20022fca:	6802      	ldr	r2, [r0, #0]
20022fcc:	ba1b      	rev	r3, r3
20022fce:	6653      	str	r3, [r2, #100]	@ 0x64
20022fd0:	684b      	ldr	r3, [r1, #4]
20022fd2:	6802      	ldr	r2, [r0, #0]
20022fd4:	ba1b      	rev	r3, r3
20022fd6:	2000      	movs	r0, #0
20022fd8:	6693      	str	r3, [r2, #104]	@ 0x68
20022fda:	4770      	bx	lr
20022fdc:	2001      	movs	r0, #1
20022fde:	4770      	bx	lr

20022fe0 <HAL_FLASH_SET_AES>:
20022fe0:	b158      	cbz	r0, 20022ffa <HAL_FLASH_SET_AES+0x1a>
20022fe2:	6803      	ldr	r3, [r0, #0]
20022fe4:	2901      	cmp	r1, #1
20022fe6:	681a      	ldr	r2, [r3, #0]
20022fe8:	d104      	bne.n	20022ff4 <HAL_FLASH_SET_AES+0x14>
20022fea:	f042 0280 	orr.w	r2, r2, #128	@ 0x80
20022fee:	2000      	movs	r0, #0
20022ff0:	601a      	str	r2, [r3, #0]
20022ff2:	4770      	bx	lr
20022ff4:	f022 0280 	bic.w	r2, r2, #128	@ 0x80
20022ff8:	e7f9      	b.n	20022fee <HAL_FLASH_SET_AES+0xe>
20022ffa:	2001      	movs	r0, #1
20022ffc:	4770      	bx	lr

20022ffe <HAL_FLASH_ENABLE_AES>:
20022ffe:	b150      	cbz	r0, 20023016 <HAL_FLASH_ENABLE_AES+0x18>
20023000:	6803      	ldr	r3, [r0, #0]
20023002:	681a      	ldr	r2, [r3, #0]
20023004:	b121      	cbz	r1, 20023010 <HAL_FLASH_ENABLE_AES+0x12>
20023006:	f042 0240 	orr.w	r2, r2, #64	@ 0x40
2002300a:	2000      	movs	r0, #0
2002300c:	601a      	str	r2, [r3, #0]
2002300e:	4770      	bx	lr
20023010:	f022 0240 	bic.w	r2, r2, #64	@ 0x40
20023014:	e7f9      	b.n	2002300a <HAL_FLASH_ENABLE_AES+0xc>
20023016:	2001      	movs	r0, #1
20023018:	4770      	bx	lr

2002301a <HAL_FLASH_ENABLE_QSPI>:
2002301a:	b150      	cbz	r0, 20023032 <HAL_FLASH_ENABLE_QSPI+0x18>
2002301c:	6803      	ldr	r3, [r0, #0]
2002301e:	681a      	ldr	r2, [r3, #0]
20023020:	b121      	cbz	r1, 2002302c <HAL_FLASH_ENABLE_QSPI+0x12>
20023022:	f042 0201 	orr.w	r2, r2, #1
20023026:	2000      	movs	r0, #0
20023028:	601a      	str	r2, [r3, #0]
2002302a:	4770      	bx	lr
2002302c:	f022 0201 	bic.w	r2, r2, #1
20023030:	e7f9      	b.n	20023026 <HAL_FLASH_ENABLE_QSPI+0xc>
20023032:	2001      	movs	r0, #1
20023034:	4770      	bx	lr

20023036 <HAL_FLASH_ENABLE_OPI>:
20023036:	b150      	cbz	r0, 2002304e <HAL_FLASH_ENABLE_OPI+0x18>
20023038:	6803      	ldr	r3, [r0, #0]
2002303a:	681a      	ldr	r2, [r3, #0]
2002303c:	b121      	cbz	r1, 20023048 <HAL_FLASH_ENABLE_OPI+0x12>
2002303e:	f442 1200 	orr.w	r2, r2, #2097152	@ 0x200000
20023042:	2000      	movs	r0, #0
20023044:	601a      	str	r2, [r3, #0]
20023046:	4770      	bx	lr
20023048:	f422 1200 	bic.w	r2, r2, #2097152	@ 0x200000
2002304c:	e7f9      	b.n	20023042 <HAL_FLASH_ENABLE_OPI+0xc>
2002304e:	2001      	movs	r0, #1
20023050:	4770      	bx	lr

20023052 <HAL_FLASH_ENABLE_HYPER>:
20023052:	b150      	cbz	r0, 2002306a <HAL_FLASH_ENABLE_HYPER+0x18>
20023054:	6803      	ldr	r3, [r0, #0]
20023056:	689a      	ldr	r2, [r3, #8]
20023058:	b121      	cbz	r1, 20023064 <HAL_FLASH_ENABLE_HYPER+0x12>
2002305a:	f042 0210 	orr.w	r2, r2, #16
2002305e:	2000      	movs	r0, #0
20023060:	609a      	str	r2, [r3, #8]
20023062:	4770      	bx	lr
20023064:	f022 0210 	bic.w	r2, r2, #16
20023068:	e7f9      	b.n	2002305e <HAL_FLASH_ENABLE_HYPER+0xc>
2002306a:	2001      	movs	r0, #1
2002306c:	4770      	bx	lr

2002306e <HAL_FLASH_ENABLE_CMD2>:
2002306e:	b150      	cbz	r0, 20023086 <HAL_FLASH_ENABLE_CMD2+0x18>
20023070:	6803      	ldr	r3, [r0, #0]
20023072:	681a      	ldr	r2, [r3, #0]
20023074:	b121      	cbz	r1, 20023080 <HAL_FLASH_ENABLE_CMD2+0x12>
20023076:	f442 3280 	orr.w	r2, r2, #65536	@ 0x10000
2002307a:	2000      	movs	r0, #0
2002307c:	601a      	str	r2, [r3, #0]
2002307e:	4770      	bx	lr
20023080:	f422 3280 	bic.w	r2, r2, #65536	@ 0x10000
20023084:	e7f9      	b.n	2002307a <HAL_FLASH_ENABLE_CMD2+0xc>
20023086:	2001      	movs	r0, #1
20023088:	4770      	bx	lr

2002308a <HAL_FLASH_STAUS_MATCH_CMD2>:
2002308a:	b150      	cbz	r0, 200230a2 <HAL_FLASH_STAUS_MATCH_CMD2+0x18>
2002308c:	6803      	ldr	r3, [r0, #0]
2002308e:	681a      	ldr	r2, [r3, #0]
20023090:	b121      	cbz	r1, 2002309c <HAL_FLASH_STAUS_MATCH_CMD2+0x12>
20023092:	f442 2280 	orr.w	r2, r2, #262144	@ 0x40000
20023096:	2000      	movs	r0, #0
20023098:	601a      	str	r2, [r3, #0]
2002309a:	4770      	bx	lr
2002309c:	f422 2280 	bic.w	r2, r2, #262144	@ 0x40000
200230a0:	e7f9      	b.n	20023096 <HAL_FLASH_STAUS_MATCH_CMD2+0xc>
200230a2:	2001      	movs	r0, #1
200230a4:	4770      	bx	lr

200230a6 <HAL_FLASH_SET_CS_TIME>:
200230a6:	b530      	push	{r4, r5, lr}
200230a8:	b180      	cbz	r0, 200230cc <HAL_FLASH_SET_CS_TIME+0x26>
200230aa:	6805      	ldr	r5, [r0, #0]
200230ac:	f8bd 000c 	ldrh.w	r0, [sp, #12]
200230b0:	68ac      	ldr	r4, [r5, #8]
200230b2:	0680      	lsls	r0, r0, #26
200230b4:	ea40 5383 	orr.w	r3, r0, r3, lsl #22
200230b8:	2000      	movs	r0, #0
200230ba:	ea43 4181 	orr.w	r1, r3, r1, lsl #18
200230be:	f36f 149e 	bfc	r4, #6, #25
200230c2:	ea41 1282 	orr.w	r2, r1, r2, lsl #6
200230c6:	4322      	orrs	r2, r4
200230c8:	60aa      	str	r2, [r5, #8]
200230ca:	bd30      	pop	{r4, r5, pc}
200230cc:	2001      	movs	r0, #1
200230ce:	e7fc      	b.n	200230ca <HAL_FLASH_SET_CS_TIME+0x24>

200230d0 <HAL_FLASH_SET_ROW_BOUNDARY>:
200230d0:	b130      	cbz	r0, 200230e0 <HAL_FLASH_SET_ROW_BOUNDARY+0x10>
200230d2:	6802      	ldr	r2, [r0, #0]
200230d4:	2000      	movs	r0, #0
200230d6:	6893      	ldr	r3, [r2, #8]
200230d8:	f361 0302 	bfi	r3, r1, #0, #3
200230dc:	6093      	str	r3, [r2, #8]
200230de:	4770      	bx	lr
200230e0:	2001      	movs	r0, #1
200230e2:	4770      	bx	lr

200230e4 <HAL_FLASH_SET_LEGACY>:
200230e4:	b150      	cbz	r0, 200230fc <HAL_FLASH_SET_LEGACY+0x18>
200230e6:	6803      	ldr	r3, [r0, #0]
200230e8:	689a      	ldr	r2, [r3, #8]
200230ea:	b121      	cbz	r1, 200230f6 <HAL_FLASH_SET_LEGACY+0x12>
200230ec:	f042 0220 	orr.w	r2, r2, #32
200230f0:	2000      	movs	r0, #0
200230f2:	609a      	str	r2, [r3, #8]
200230f4:	4770      	bx	lr
200230f6:	f022 0220 	bic.w	r2, r2, #32
200230fa:	e7f9      	b.n	200230f0 <HAL_FLASH_SET_LEGACY+0xc>
200230fc:	2001      	movs	r0, #1
200230fe:	4770      	bx	lr

20023100 <HAL_FLASH_SET_DUAL_MODE>:
20023100:	b150      	cbz	r0, 20023118 <HAL_FLASH_SET_DUAL_MODE+0x18>
20023102:	6803      	ldr	r3, [r0, #0]
20023104:	681a      	ldr	r2, [r3, #0]
20023106:	b121      	cbz	r1, 20023112 <HAL_FLASH_SET_DUAL_MODE+0x12>
20023108:	f042 7280 	orr.w	r2, r2, #16777216	@ 0x1000000
2002310c:	2000      	movs	r0, #0
2002310e:	601a      	str	r2, [r3, #0]
20023110:	4770      	bx	lr
20023112:	f022 7280 	bic.w	r2, r2, #16777216	@ 0x1000000
20023116:	e7f9      	b.n	2002310c <HAL_FLASH_SET_DUAL_MODE+0xc>
20023118:	2001      	movs	r0, #1
2002311a:	4770      	bx	lr

2002311c <HAL_MPI_EN_FIXLAT>:
2002311c:	b150      	cbz	r0, 20023134 <HAL_MPI_EN_FIXLAT+0x18>
2002311e:	6803      	ldr	r3, [r0, #0]
20023120:	689a      	ldr	r2, [r3, #8]
20023122:	b121      	cbz	r1, 2002312e <HAL_MPI_EN_FIXLAT+0x12>
20023124:	f042 4200 	orr.w	r2, r2, #2147483648	@ 0x80000000
20023128:	2000      	movs	r0, #0
2002312a:	609a      	str	r2, [r3, #8]
2002312c:	4770      	bx	lr
2002312e:	f022 4200 	bic.w	r2, r2, #2147483648	@ 0x80000000
20023132:	e7f9      	b.n	20023128 <HAL_MPI_EN_FIXLAT+0xc>
20023134:	2001      	movs	r0, #1
20023136:	4770      	bx	lr

20023138 <HAL_MPI_ENABLE_DQS>:
20023138:	b150      	cbz	r0, 20023150 <HAL_MPI_ENABLE_DQS+0x18>
2002313a:	6803      	ldr	r3, [r0, #0]
2002313c:	689a      	ldr	r2, [r3, #8]
2002313e:	b121      	cbz	r1, 2002314a <HAL_MPI_ENABLE_DQS+0x12>
20023140:	f042 0208 	orr.w	r2, r2, #8
20023144:	2000      	movs	r0, #0
20023146:	609a      	str	r2, [r3, #8]
20023148:	4770      	bx	lr
2002314a:	f022 0208 	bic.w	r2, r2, #8
2002314e:	e7f9      	b.n	20023144 <HAL_MPI_ENABLE_DQS+0xc>
20023150:	2001      	movs	r0, #1
20023152:	4770      	bx	lr

20023154 <HAL_MPI_SET_DQS_DELAY>:
20023154:	b140      	cbz	r0, 20023168 <HAL_MPI_SET_DQS_DELAY+0x14>
20023156:	6802      	ldr	r2, [r0, #0]
20023158:	2000      	movs	r0, #0
2002315a:	6d93      	ldr	r3, [r2, #88]	@ 0x58
2002315c:	f423 037f 	bic.w	r3, r3, #16711680	@ 0xff0000
20023160:	ea43 4101 	orr.w	r1, r3, r1, lsl #16
20023164:	6591      	str	r1, [r2, #88]	@ 0x58
20023166:	4770      	bx	lr
20023168:	2001      	movs	r0, #1
2002316a:	4770      	bx	lr

2002316c <HAL_MPI_SET_SCK>:
2002316c:	b160      	cbz	r0, 20023188 <HAL_MPI_SET_SCK+0x1c>
2002316e:	6800      	ldr	r0, [r0, #0]
20023170:	0652      	lsls	r2, r2, #25
20023172:	6d83      	ldr	r3, [r0, #88]	@ 0x58
20023174:	ea42 2101 	orr.w	r1, r2, r1, lsl #8
20023178:	f023 7300 	bic.w	r3, r3, #33554432	@ 0x2000000
2002317c:	f423 437f 	bic.w	r3, r3, #65280	@ 0xff00
20023180:	4319      	orrs	r1, r3
20023182:	6581      	str	r1, [r0, #88]	@ 0x58
20023184:	2000      	movs	r0, #0
20023186:	4770      	bx	lr
20023188:	2001      	movs	r0, #1
2002318a:	4770      	bx	lr

2002318c <HAL_MPI_CFG_DTR>:
2002318c:	b510      	push	{r4, lr}
2002318e:	b1f0      	cbz	r0, 200231ce <HAL_MPI_CFG_DTR+0x42>
20023190:	6804      	ldr	r4, [r0, #0]
20023192:	6da0      	ldr	r0, [r4, #88]	@ 0x58
20023194:	b1b1      	cbz	r1, 200231c4 <HAL_MPI_CFG_DTR+0x38>
20023196:	2a02      	cmp	r2, #2
20023198:	bf84      	itt	hi
2002319a:	3a02      	subhi	r2, #2
2002319c:	b2d2      	uxtbhi	r2, r2
2002319e:	0213      	lsls	r3, r2, #8
200231a0:	f36f 000f 	bfc	r0, #0, #16
200231a4:	f403 43fe 	and.w	r3, r3, #32512	@ 0x7f00
200231a8:	4303      	orrs	r3, r0
200231aa:	0612      	lsls	r2, r2, #24
200231ac:	bf54      	ite	pl
200231ae:	f043 6380 	orrpl.w	r3, r3, #67108864	@ 0x4000000
200231b2:	f043 63a0 	orrmi.w	r3, r3, #83886080	@ 0x5000000
200231b6:	f043 030a 	orr.w	r3, r3, #10
200231ba:	f023 7300 	bic.w	r3, r3, #33554432	@ 0x2000000
200231be:	2000      	movs	r0, #0
200231c0:	65a3      	str	r3, [r4, #88]	@ 0x58
200231c2:	bd10      	pop	{r4, pc}
200231c4:	4b03      	ldr	r3, [pc, #12]	@ (200231d4 <HAL_MPI_CFG_DTR+0x48>)
200231c6:	4003      	ands	r3, r0
200231c8:	f043 7300 	orr.w	r3, r3, #33554432	@ 0x2000000
200231cc:	e7f7      	b.n	200231be <HAL_MPI_CFG_DTR+0x32>
200231ce:	2001      	movs	r0, #1
200231d0:	e7f7      	b.n	200231c2 <HAL_MPI_CFG_DTR+0x36>
200231d2:	bf00      	nop
200231d4:	faff0000 	.word	0xfaff0000

200231d8 <HAL_MPI_MODIFY_RCMD_DELAY>:
200231d8:	b130      	cbz	r0, 200231e8 <HAL_MPI_MODIFY_RCMD_DELAY+0x10>
200231da:	6802      	ldr	r2, [r0, #0]
200231dc:	6c93      	ldr	r3, [r2, #72]	@ 0x48
200231de:	f423 3378 	bic.w	r3, r3, #253952	@ 0x3e000
200231e2:	ea43 3141 	orr.w	r1, r3, r1, lsl #13
200231e6:	6491      	str	r1, [r2, #72]	@ 0x48
200231e8:	4770      	bx	lr

200231ea <HAL_MPI_MODIFY_WCMD_DELAY>:
200231ea:	b130      	cbz	r0, 200231fa <HAL_MPI_MODIFY_WCMD_DELAY+0x10>
200231ec:	6802      	ldr	r2, [r0, #0]
200231ee:	6d13      	ldr	r3, [r2, #80]	@ 0x50
200231f0:	f423 3378 	bic.w	r3, r3, #253952	@ 0x3e000
200231f4:	ea43 3141 	orr.w	r1, r3, r1, lsl #13
200231f8:	6511      	str	r1, [r2, #80]	@ 0x50
200231fa:	4770      	bx	lr

200231fc <HAL_FLASH_CONFIG_AHB_READ>:
200231fc:	b57f      	push	{r0, r1, r2, r3, r4, r5, r6, lr}
200231fe:	4605      	mov	r5, r0
20023200:	2800      	cmp	r0, #0
20023202:	d03d      	beq.n	20023280 <HAL_FLASH_CONFIG_AHB_READ+0x84>
20023204:	68c4      	ldr	r4, [r0, #12]
20023206:	b301      	cbz	r1, 2002324a <HAL_FLASH_CONFIG_AHB_READ+0x4e>
20023208:	f894 306a 	ldrb.w	r3, [r4, #106]	@ 0x6a
2002320c:	2b00      	cmp	r3, #0
2002320e:	d037      	beq.n	20023280 <HAL_FLASH_CONFIG_AHB_READ+0x84>
20023210:	f994 6072 	ldrsb.w	r6, [r4, #114]	@ 0x72
20023214:	f994 306e 	ldrsb.w	r3, [r4, #110]	@ 0x6e
20023218:	f994 106c 	ldrsb.w	r1, [r4, #108]	@ 0x6c
2002321c:	f994 206d 	ldrsb.w	r2, [r4, #109]	@ 0x6d
20023220:	9603      	str	r6, [sp, #12]
20023222:	f994 6071 	ldrsb.w	r6, [r4, #113]	@ 0x71
20023226:	9602      	str	r6, [sp, #8]
20023228:	f994 6070 	ldrsb.w	r6, [r4, #112]	@ 0x70
2002322c:	9601      	str	r6, [sp, #4]
2002322e:	f994 406f 	ldrsb.w	r4, [r4, #111]	@ 0x6f
20023232:	9400      	str	r4, [sp, #0]
20023234:	f7ff fd9e 	bl	20022d74 <HAL_FLASH_CFG_AHB_RCMD>
20023238:	68eb      	ldr	r3, [r5, #12]
2002323a:	f893 106a 	ldrb.w	r1, [r3, #106]	@ 0x6a
2002323e:	4628      	mov	r0, r5
20023240:	f7ff fd8d 	bl	20022d5e <HAL_FLASH_SET_AHB_RCMD>
20023244:	2000      	movs	r0, #0
20023246:	b004      	add	sp, #16
20023248:	bd70      	pop	{r4, r5, r6, pc}
2002324a:	f894 3046 	ldrb.w	r3, [r4, #70]	@ 0x46
2002324e:	b1bb      	cbz	r3, 20023280 <HAL_FLASH_CONFIG_AHB_READ+0x84>
20023250:	f994 604e 	ldrsb.w	r6, [r4, #78]	@ 0x4e
20023254:	f994 304a 	ldrsb.w	r3, [r4, #74]	@ 0x4a
20023258:	f994 1048 	ldrsb.w	r1, [r4, #72]	@ 0x48
2002325c:	f994 2049 	ldrsb.w	r2, [r4, #73]	@ 0x49
20023260:	9603      	str	r6, [sp, #12]
20023262:	f994 604d 	ldrsb.w	r6, [r4, #77]	@ 0x4d
20023266:	9602      	str	r6, [sp, #8]
20023268:	f994 604c 	ldrsb.w	r6, [r4, #76]	@ 0x4c
2002326c:	9601      	str	r6, [sp, #4]
2002326e:	f994 404b 	ldrsb.w	r4, [r4, #75]	@ 0x4b
20023272:	9400      	str	r4, [sp, #0]
20023274:	f7ff fd7e 	bl	20022d74 <HAL_FLASH_CFG_AHB_RCMD>
20023278:	68eb      	ldr	r3, [r5, #12]
2002327a:	f893 1046 	ldrb.w	r1, [r3, #70]	@ 0x46
2002327e:	e7de      	b.n	2002323e <HAL_FLASH_CONFIG_AHB_READ+0x42>
20023280:	2001      	movs	r0, #1
20023282:	e7e0      	b.n	20023246 <HAL_FLASH_CONFIG_AHB_READ+0x4a>

20023284 <HAL_FLASH_CONFIG_FULL_AHB_READ>:
20023284:	b57f      	push	{r0, r1, r2, r3, r4, r5, r6, lr}
20023286:	4605      	mov	r5, r0
20023288:	2800      	cmp	r0, #0
2002328a:	d036      	beq.n	200232fa <HAL_FLASH_CONFIG_FULL_AHB_READ+0x76>
2002328c:	68c4      	ldr	r4, [r0, #12]
2002328e:	b1e1      	cbz	r1, 200232ca <HAL_FLASH_CONFIG_FULL_AHB_READ+0x46>
20023290:	f994 616e 	ldrsb.w	r6, [r4, #366]	@ 0x16e
20023294:	f994 316a 	ldrsb.w	r3, [r4, #362]	@ 0x16a
20023298:	f994 1168 	ldrsb.w	r1, [r4, #360]	@ 0x168
2002329c:	f994 2169 	ldrsb.w	r2, [r4, #361]	@ 0x169
200232a0:	9603      	str	r6, [sp, #12]
200232a2:	f994 616d 	ldrsb.w	r6, [r4, #365]	@ 0x16d
200232a6:	9602      	str	r6, [sp, #8]
200232a8:	f994 616c 	ldrsb.w	r6, [r4, #364]	@ 0x16c
200232ac:	9601      	str	r6, [sp, #4]
200232ae:	f994 416b 	ldrsb.w	r4, [r4, #363]	@ 0x16b
200232b2:	9400      	str	r4, [sp, #0]
200232b4:	f7ff fd5e 	bl	20022d74 <HAL_FLASH_CFG_AHB_RCMD>
200232b8:	68eb      	ldr	r3, [r5, #12]
200232ba:	f893 1166 	ldrb.w	r1, [r3, #358]	@ 0x166
200232be:	4628      	mov	r0, r5
200232c0:	f7ff fd4d 	bl	20022d5e <HAL_FLASH_SET_AHB_RCMD>
200232c4:	2000      	movs	r0, #0
200232c6:	b004      	add	sp, #16
200232c8:	bd70      	pop	{r4, r5, r6, pc}
200232ca:	f994 615c 	ldrsb.w	r6, [r4, #348]	@ 0x15c
200232ce:	f994 3158 	ldrsb.w	r3, [r4, #344]	@ 0x158
200232d2:	f994 1156 	ldrsb.w	r1, [r4, #342]	@ 0x156
200232d6:	f994 2157 	ldrsb.w	r2, [r4, #343]	@ 0x157
200232da:	9603      	str	r6, [sp, #12]
200232dc:	f994 615b 	ldrsb.w	r6, [r4, #347]	@ 0x15b
200232e0:	9602      	str	r6, [sp, #8]
200232e2:	f994 615a 	ldrsb.w	r6, [r4, #346]	@ 0x15a
200232e6:	9601      	str	r6, [sp, #4]
200232e8:	f994 4159 	ldrsb.w	r4, [r4, #345]	@ 0x159
200232ec:	9400      	str	r4, [sp, #0]
200232ee:	f7ff fd41 	bl	20022d74 <HAL_FLASH_CFG_AHB_RCMD>
200232f2:	68eb      	ldr	r3, [r5, #12]
200232f4:	f893 1154 	ldrb.w	r1, [r3, #340]	@ 0x154
200232f8:	e7e1      	b.n	200232be <HAL_FLASH_CONFIG_FULL_AHB_READ+0x3a>
200232fa:	2001      	movs	r0, #1
200232fc:	e7e3      	b.n	200232c6 <HAL_FLASH_CONFIG_FULL_AHB_READ+0x42>

200232fe <HAL_FLASH_PRE_CMD>:
200232fe:	b530      	push	{r4, r5, lr}
20023300:	68c4      	ldr	r4, [r0, #12]
20023302:	b087      	sub	sp, #28
20023304:	b304      	cbz	r4, 20023348 <HAL_FLASH_PRE_CMD+0x4a>
20023306:	2938      	cmp	r1, #56	@ 0x38
20023308:	d81e      	bhi.n	20023348 <HAL_FLASH_PRE_CMD+0x4a>
2002330a:	eb01 01c1 	add.w	r1, r1, r1, lsl #3
2002330e:	440c      	add	r4, r1
20023310:	7c23      	ldrb	r3, [r4, #16]
20023312:	b1cb      	cbz	r3, 20023348 <HAL_FLASH_PRE_CMD+0x4a>
20023314:	f994 5018 	ldrsb.w	r5, [r4, #24]
20023318:	f994 3013 	ldrsb.w	r3, [r4, #19]
2002331c:	f994 2012 	ldrsb.w	r2, [r4, #18]
20023320:	f994 1011 	ldrsb.w	r1, [r4, #17]
20023324:	9504      	str	r5, [sp, #16]
20023326:	f994 5017 	ldrsb.w	r5, [r4, #23]
2002332a:	9503      	str	r5, [sp, #12]
2002332c:	f994 5016 	ldrsb.w	r5, [r4, #22]
20023330:	9502      	str	r5, [sp, #8]
20023332:	f994 5015 	ldrsb.w	r5, [r4, #21]
20023336:	9501      	str	r5, [sp, #4]
20023338:	f994 4014 	ldrsb.w	r4, [r4, #20]
2002333c:	9400      	str	r4, [sp, #0]
2002333e:	f7ff fdd0 	bl	20022ee2 <HAL_FLASH_MANUAL_CMD>
20023342:	2000      	movs	r0, #0
20023344:	b007      	add	sp, #28
20023346:	bd30      	pop	{r4, r5, pc}
20023348:	2001      	movs	r0, #1
2002334a:	e7fb      	b.n	20023344 <HAL_FLASH_PRE_CMD+0x46>

2002334c <HAL_FLASH_ISSUE_CMD>:
2002334c:	b5f0      	push	{r4, r5, r6, r7, lr}
2002334e:	68c4      	ldr	r4, [r0, #12]
20023350:	4606      	mov	r6, r0
20023352:	4617      	mov	r7, r2
20023354:	b087      	sub	sp, #28
20023356:	b354      	cbz	r4, 200233ae <HAL_FLASH_ISSUE_CMD+0x62>
20023358:	2938      	cmp	r1, #56	@ 0x38
2002335a:	d828      	bhi.n	200233ae <HAL_FLASH_ISSUE_CMD+0x62>
2002335c:	eb01 05c1 	add.w	r5, r1, r1, lsl #3
20023360:	442c      	add	r4, r5
20023362:	7c23      	ldrb	r3, [r4, #16]
20023364:	b31b      	cbz	r3, 200233ae <HAL_FLASH_ISSUE_CMD+0x62>
20023366:	f994 c018 	ldrsb.w	ip, [r4, #24]
2002336a:	f994 3013 	ldrsb.w	r3, [r4, #19]
2002336e:	f994 2012 	ldrsb.w	r2, [r4, #18]
20023372:	f994 1011 	ldrsb.w	r1, [r4, #17]
20023376:	f8cd c010 	str.w	ip, [sp, #16]
2002337a:	f994 c017 	ldrsb.w	ip, [r4, #23]
2002337e:	f8cd c00c 	str.w	ip, [sp, #12]
20023382:	f994 c016 	ldrsb.w	ip, [r4, #22]
20023386:	f8cd c008 	str.w	ip, [sp, #8]
2002338a:	f994 c015 	ldrsb.w	ip, [r4, #21]
2002338e:	f8cd c004 	str.w	ip, [sp, #4]
20023392:	f994 4014 	ldrsb.w	r4, [r4, #20]
20023396:	9400      	str	r4, [sp, #0]
20023398:	f7ff fda3 	bl	20022ee2 <HAL_FLASH_MANUAL_CMD>
2002339c:	68f3      	ldr	r3, [r6, #12]
2002339e:	463a      	mov	r2, r7
200233a0:	442b      	add	r3, r5
200233a2:	4630      	mov	r0, r6
200233a4:	7c19      	ldrb	r1, [r3, #16]
200233a6:	f7ff fd57 	bl	20022e58 <HAL_FLASH_SET_CMD>
200233aa:	b007      	add	sp, #28
200233ac:	bdf0      	pop	{r4, r5, r6, r7, pc}
200233ae:	2001      	movs	r0, #1
200233b0:	e7fb      	b.n	200233aa <HAL_FLASH_ISSUE_CMD+0x5e>

200233b2 <HAL_FLASH_ISSUE_CMD_SEQ>:
200233b2:	e92d 41f0 	stmdb	sp!, {r4, r5, r6, r7, r8, lr}
200233b6:	4690      	mov	r8, r2
200233b8:	68c2      	ldr	r2, [r0, #12]
200233ba:	4604      	mov	r4, r0
200233bc:	b086      	sub	sp, #24
200233be:	2a00      	cmp	r2, #0
200233c0:	d072      	beq.n	200234a8 <HAL_FLASH_ISSUE_CMD_SEQ+0xf6>
200233c2:	2938      	cmp	r1, #56	@ 0x38
200233c4:	d870      	bhi.n	200234a8 <HAL_FLASH_ISSUE_CMD_SEQ+0xf6>
200233c6:	eb01 07c1 	add.w	r7, r1, r1, lsl #3
200233ca:	19d6      	adds	r6, r2, r7
200233cc:	7c31      	ldrb	r1, [r6, #16]
200233ce:	2900      	cmp	r1, #0
200233d0:	d06a      	beq.n	200234a8 <HAL_FLASH_ISSUE_CMD_SEQ+0xf6>
200233d2:	2b38      	cmp	r3, #56	@ 0x38
200233d4:	d868      	bhi.n	200234a8 <HAL_FLASH_ISSUE_CMD_SEQ+0xf6>
200233d6:	eb03 05c3 	add.w	r5, r3, r3, lsl #3
200233da:	442a      	add	r2, r5
200233dc:	7c13      	ldrb	r3, [r2, #16]
200233de:	2b00      	cmp	r3, #0
200233e0:	d062      	beq.n	200234a8 <HAL_FLASH_ISSUE_CMD_SEQ+0xf6>
200233e2:	f996 c018 	ldrsb.w	ip, [r6, #24]
200233e6:	f996 3013 	ldrsb.w	r3, [r6, #19]
200233ea:	f996 2012 	ldrsb.w	r2, [r6, #18]
200233ee:	f996 1011 	ldrsb.w	r1, [r6, #17]
200233f2:	f8cd c010 	str.w	ip, [sp, #16]
200233f6:	f996 c017 	ldrsb.w	ip, [r6, #23]
200233fa:	f8cd c00c 	str.w	ip, [sp, #12]
200233fe:	f996 c016 	ldrsb.w	ip, [r6, #22]
20023402:	f8cd c008 	str.w	ip, [sp, #8]
20023406:	f996 c015 	ldrsb.w	ip, [r6, #21]
2002340a:	f8cd c004 	str.w	ip, [sp, #4]
2002340e:	f996 6014 	ldrsb.w	r6, [r6, #20]
20023412:	9600      	str	r6, [sp, #0]
20023414:	f7ff fd65 	bl	20022ee2 <HAL_FLASH_MANUAL_CMD>
20023418:	68e0      	ldr	r0, [r4, #12]
2002341a:	4428      	add	r0, r5
2002341c:	f990 6018 	ldrsb.w	r6, [r0, #24]
20023420:	f990 3013 	ldrsb.w	r3, [r0, #19]
20023424:	f990 2012 	ldrsb.w	r2, [r0, #18]
20023428:	f990 1011 	ldrsb.w	r1, [r0, #17]
2002342c:	9604      	str	r6, [sp, #16]
2002342e:	f990 6017 	ldrsb.w	r6, [r0, #23]
20023432:	9603      	str	r6, [sp, #12]
20023434:	f990 6016 	ldrsb.w	r6, [r0, #22]
20023438:	9602      	str	r6, [sp, #8]
2002343a:	f990 6015 	ldrsb.w	r6, [r0, #21]
2002343e:	9601      	str	r6, [sp, #4]
20023440:	f990 0014 	ldrsb.w	r0, [r0, #20]
20023444:	9000      	str	r0, [sp, #0]
20023446:	4620      	mov	r0, r4
20023448:	f7ff fd6c 	bl	20022f24 <HAL_FLASH_MANUAL_CMD2>
2002344c:	2200      	movs	r2, #0
2002344e:	6823      	ldr	r3, [r4, #0]
20023450:	2101      	movs	r1, #1
20023452:	67da      	str	r2, [r3, #124]	@ 0x7c
20023454:	68e3      	ldr	r3, [r4, #12]
20023456:	6822      	ldr	r2, [r4, #0]
20023458:	442b      	add	r3, r5
2002345a:	7c1b      	ldrb	r3, [r3, #16]
2002345c:	4620      	mov	r0, r4
2002345e:	62d3      	str	r3, [r2, #44]	@ 0x2c
20023460:	6823      	ldr	r3, [r4, #0]
20023462:	9a0c      	ldr	r2, [sp, #48]	@ 0x30
20023464:	f8c3 2080 	str.w	r2, [r3, #128]	@ 0x80
20023468:	f7ff fe01 	bl	2002306e <HAL_FLASH_ENABLE_CMD2>
2002346c:	4620      	mov	r0, r4
2002346e:	f7ff fe0c 	bl	2002308a <HAL_FLASH_STAUS_MATCH_CMD2>
20023472:	6823      	ldr	r3, [r4, #0]
20023474:	f8c3 801c 	str.w	r8, [r3, #28]
20023478:	68e3      	ldr	r3, [r4, #12]
2002347a:	6822      	ldr	r2, [r4, #0]
2002347c:	443b      	add	r3, r7
2002347e:	7c1b      	ldrb	r3, [r3, #16]
20023480:	6193      	str	r3, [r2, #24]
20023482:	4620      	mov	r0, r4
20023484:	f7ff fd0a 	bl	20022e9c <HAL_FLASH_STATUS_MATCH>
20023488:	2800      	cmp	r0, #0
2002348a:	d0fa      	beq.n	20023482 <HAL_FLASH_ISSUE_CMD_SEQ+0xd0>
2002348c:	2109      	movs	r1, #9
2002348e:	4620      	mov	r0, r4
20023490:	f7ff fcfe 	bl	20022e90 <HAL_FLASH_CLR_STATUS>
20023494:	2100      	movs	r1, #0
20023496:	f7ff fdea 	bl	2002306e <HAL_FLASH_ENABLE_CMD2>
2002349a:	4620      	mov	r0, r4
2002349c:	f7ff fdf5 	bl	2002308a <HAL_FLASH_STAUS_MATCH_CMD2>
200234a0:	4608      	mov	r0, r1
200234a2:	b006      	add	sp, #24
200234a4:	e8bd 81f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, pc}
200234a8:	2001      	movs	r0, #1
200234aa:	e7fa      	b.n	200234a2 <HAL_FLASH_ISSUE_CMD_SEQ+0xf0>

200234ac <nor_qspi_switch>:
200234ac:	b570      	push	{r4, r5, r6, lr}
200234ae:	4604      	mov	r4, r0
200234b0:	b3e0      	cbz	r0, 2002352c <nor_qspi_switch+0x80>
200234b2:	68c3      	ldr	r3, [r0, #12]
200234b4:	b3d3      	cbz	r3, 2002352c <nor_qspi_switch+0x80>
200234b6:	b3c9      	cbz	r1, 2002352c <nor_qspi_switch+0x80>
200234b8:	f893 5193 	ldrb.w	r5, [r3, #403]	@ 0x193
200234bc:	2101      	movs	r1, #1
200234be:	b3b5      	cbz	r5, 2002352e <nor_qspi_switch+0x82>
200234c0:	f7ff fca5 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
200234c4:	2200      	movs	r2, #0
200234c6:	2114      	movs	r1, #20
200234c8:	4620      	mov	r0, r4
200234ca:	f7ff ff3f 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
200234ce:	4620      	mov	r0, r4
200234d0:	f7ff fcf3 	bl	20022eba <HAL_FLASH_READ32>
200234d4:	f010 0501 	ands.w	r5, r0, #1
200234d8:	d000      	beq.n	200234dc <nor_qspi_switch+0x30>
200234da:	e7fe      	b.n	200234da <nor_qspi_switch+0x2e>
200234dc:	462a      	mov	r2, r5
200234de:	2115      	movs	r1, #21
200234e0:	4620      	mov	r0, r4
200234e2:	f7ff ff33 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
200234e6:	4606      	mov	r6, r0
200234e8:	b120      	cbz	r0, 200234f4 <nor_qspi_switch+0x48>
200234ea:	462a      	mov	r2, r5
200234ec:	4629      	mov	r1, r5
200234ee:	4620      	mov	r0, r4
200234f0:	f7ff ff2c 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
200234f4:	2102      	movs	r1, #2
200234f6:	4620      	mov	r0, r4
200234f8:	f7ff fc82 	bl	20022e00 <HAL_FLASH_WRITE_WORD>
200234fc:	2101      	movs	r1, #1
200234fe:	4620      	mov	r0, r4
20023500:	f7ff fc85 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
20023504:	2200      	movs	r2, #0
20023506:	212b      	movs	r1, #43	@ 0x2b
20023508:	4620      	mov	r0, r4
2002350a:	f7ff ff1f 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
2002350e:	b16e      	cbz	r6, 2002352c <nor_qspi_switch+0x80>
20023510:	2101      	movs	r1, #1
20023512:	4620      	mov	r0, r4
20023514:	f7ff fc7b 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
20023518:	2200      	movs	r2, #0
2002351a:	2102      	movs	r1, #2
2002351c:	4620      	mov	r0, r4
2002351e:	f7ff ff15 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
20023522:	4620      	mov	r0, r4
20023524:	f7ff fcc0 	bl	20022ea8 <HAL_FLASH_IS_PROG_DONE>
20023528:	2800      	cmp	r0, #0
2002352a:	d0f5      	beq.n	20023518 <nor_qspi_switch+0x6c>
2002352c:	bd70      	pop	{r4, r5, r6, pc}
2002352e:	f7ff fc6e 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
20023532:	462a      	mov	r2, r5
20023534:	2102      	movs	r1, #2
20023536:	4620      	mov	r0, r4
20023538:	f7ff ff08 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
2002353c:	4620      	mov	r0, r4
2002353e:	f7ff fcbc 	bl	20022eba <HAL_FLASH_READ32>
20023542:	462a      	mov	r2, r5
20023544:	2114      	movs	r1, #20
20023546:	4620      	mov	r0, r4
20023548:	f7ff ff00 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
2002354c:	b910      	cbnz	r0, 20023554 <nor_qspi_switch+0xa8>
2002354e:	4620      	mov	r0, r4
20023550:	f7ff fcb3 	bl	20022eba <HAL_FLASH_READ32>
20023554:	68e3      	ldr	r3, [r4, #12]
20023556:	7a1b      	ldrb	r3, [r3, #8]
20023558:	b3ab      	cbz	r3, 200235c6 <nor_qspi_switch+0x11a>
2002355a:	2101      	movs	r1, #1
2002355c:	f003 050f 	and.w	r5, r3, #15
20023560:	091b      	lsrs	r3, r3, #4
20023562:	fa01 f303 	lsl.w	r3, r1, r3
20023566:	b2db      	uxtb	r3, r3
20023568:	b10d      	cbz	r5, 2002356e <nor_qspi_switch+0xc2>
2002356a:	461d      	mov	r5, r3
2002356c:	2300      	movs	r3, #0
2002356e:	2200      	movs	r2, #0
20023570:	2115      	movs	r1, #21
20023572:	4620      	mov	r0, r4
20023574:	ea43 2505 	orr.w	r5, r3, r5, lsl #8
20023578:	f7ff fee8 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
2002357c:	4606      	mov	r6, r0
2002357e:	b120      	cbz	r0, 2002358a <nor_qspi_switch+0xde>
20023580:	2200      	movs	r2, #0
20023582:	4620      	mov	r0, r4
20023584:	4611      	mov	r1, r2
20023586:	f7ff fee1 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
2002358a:	4629      	mov	r1, r5
2002358c:	4620      	mov	r0, r4
2002358e:	f7ff fc37 	bl	20022e00 <HAL_FLASH_WRITE_WORD>
20023592:	2102      	movs	r1, #2
20023594:	4620      	mov	r0, r4
20023596:	f7ff fc3a 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
2002359a:	2200      	movs	r2, #0
2002359c:	2103      	movs	r1, #3
2002359e:	4620      	mov	r0, r4
200235a0:	f7ff fed4 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
200235a4:	2e00      	cmp	r6, #0
200235a6:	d0c1      	beq.n	2002352c <nor_qspi_switch+0x80>
200235a8:	2101      	movs	r1, #1
200235aa:	4620      	mov	r0, r4
200235ac:	f7ff fc2f 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
200235b0:	2200      	movs	r2, #0
200235b2:	2102      	movs	r1, #2
200235b4:	4620      	mov	r0, r4
200235b6:	f7ff fec9 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
200235ba:	4620      	mov	r0, r4
200235bc:	f7ff fc74 	bl	20022ea8 <HAL_FLASH_IS_PROG_DONE>
200235c0:	2800      	cmp	r0, #0
200235c2:	d0f5      	beq.n	200235b0 <nor_qspi_switch+0x104>
200235c4:	e7b2      	b.n	2002352c <nor_qspi_switch+0x80>
200235c6:	2502      	movs	r5, #2
200235c8:	e7d1      	b.n	2002356e <nor_qspi_switch+0xc2>

200235ca <HAL_FLASH_SET_QUAL_SPI>:
200235ca:	b538      	push	{r3, r4, r5, lr}
200235cc:	4604      	mov	r4, r0
200235ce:	460d      	mov	r5, r1
200235d0:	f7ff ff6c 	bl	200234ac <nor_qspi_switch>
200235d4:	4629      	mov	r1, r5
200235d6:	4620      	mov	r0, r4
200235d8:	e8bd 4038 	ldmia.w	sp!, {r3, r4, r5, lr}
200235dc:	f7ff be0e 	b.w	200231fc <HAL_FLASH_CONFIG_AHB_READ>

200235e0 <HAL_FLASH_FADDR_SET_QSPI>:
200235e0:	b538      	push	{r3, r4, r5, lr}
200235e2:	4604      	mov	r4, r0
200235e4:	460d      	mov	r5, r1
200235e6:	f7ff ff61 	bl	200234ac <nor_qspi_switch>
200235ea:	4629      	mov	r1, r5
200235ec:	4620      	mov	r0, r4
200235ee:	e8bd 4038 	ldmia.w	sp!, {r3, r4, r5, lr}
200235f2:	f7ff be47 	b.w	20023284 <HAL_FLASH_CONFIG_FULL_AHB_READ>

200235f6 <HAL_FLASH_GET_NOR_ID>:
200235f6:	b510      	push	{r4, lr}
200235f8:	4604      	mov	r4, r0
200235fa:	b140      	cbz	r0, 2002360e <HAL_FLASH_GET_NOR_ID+0x18>
200235fc:	6802      	ldr	r2, [r0, #0]
200235fe:	6a93      	ldr	r3, [r2, #40]	@ 0x28
20023600:	f36f 0315 	bfc	r3, #0, #22
20023604:	f443 2380 	orr.w	r3, r3, #262144	@ 0x40000
20023608:	f043 0301 	orr.w	r3, r3, #1
2002360c:	6293      	str	r3, [r2, #40]	@ 0x28
2002360e:	2103      	movs	r1, #3
20023610:	4620      	mov	r0, r4
20023612:	f7ff fbfc 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
20023616:	2200      	movs	r2, #0
20023618:	219f      	movs	r1, #159	@ 0x9f
2002361a:	4620      	mov	r0, r4
2002361c:	f7ff fc1c 	bl	20022e58 <HAL_FLASH_SET_CMD>
20023620:	4620      	mov	r0, r4
20023622:	f7ff fc4a 	bl	20022eba <HAL_FLASH_READ32>
20023626:	f020 407f 	bic.w	r0, r0, #4278190080	@ 0xff000000
2002362a:	bd10      	pop	{r4, pc}

2002362c <HAL_FLASH_CLR_PROTECT>:
2002362c:	b570      	push	{r4, r5, r6, lr}
2002362e:	4604      	mov	r4, r0
20023630:	2800      	cmp	r0, #0
20023632:	d03e      	beq.n	200236b2 <HAL_FLASH_CLR_PROTECT+0x86>
20023634:	68c3      	ldr	r3, [r0, #12]
20023636:	2101      	movs	r1, #1
20023638:	f893 5193 	ldrb.w	r5, [r3, #403]	@ 0x193
2002363c:	2d00      	cmp	r5, #0
2002363e:	d03b      	beq.n	200236b8 <HAL_FLASH_CLR_PROTECT+0x8c>
20023640:	f7ff fbe5 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
20023644:	2200      	movs	r2, #0
20023646:	2102      	movs	r1, #2
20023648:	4620      	mov	r0, r4
2002364a:	f7ff fe7f 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
2002364e:	bb88      	cbnz	r0, 200236b4 <HAL_FLASH_CLR_PROTECT+0x88>
20023650:	4620      	mov	r0, r4
20023652:	f7ff fc32 	bl	20022eba <HAL_FLASH_READ32>
20023656:	b2c0      	uxtb	r0, r0
20023658:	68e3      	ldr	r3, [r4, #12]
2002365a:	79dd      	ldrb	r5, [r3, #7]
2002365c:	b10d      	cbz	r5, 20023662 <HAL_FLASH_CLR_PROTECT+0x36>
2002365e:	ea20 0505 	bic.w	r5, r0, r5
20023662:	2200      	movs	r2, #0
20023664:	2115      	movs	r1, #21
20023666:	4620      	mov	r0, r4
20023668:	f7ff fe70 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
2002366c:	4606      	mov	r6, r0
2002366e:	b120      	cbz	r0, 2002367a <HAL_FLASH_CLR_PROTECT+0x4e>
20023670:	2200      	movs	r2, #0
20023672:	4620      	mov	r0, r4
20023674:	4611      	mov	r1, r2
20023676:	f7ff fe69 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
2002367a:	4629      	mov	r1, r5
2002367c:	4620      	mov	r0, r4
2002367e:	f7ff fbbf 	bl	20022e00 <HAL_FLASH_WRITE_WORD>
20023682:	2101      	movs	r1, #1
20023684:	4620      	mov	r0, r4
20023686:	f7ff fbc2 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
2002368a:	2200      	movs	r2, #0
2002368c:	2103      	movs	r1, #3
2002368e:	4620      	mov	r0, r4
20023690:	f7ff fe5c 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
20023694:	b16e      	cbz	r6, 200236b2 <HAL_FLASH_CLR_PROTECT+0x86>
20023696:	2101      	movs	r1, #1
20023698:	4620      	mov	r0, r4
2002369a:	f7ff fbb8 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
2002369e:	2200      	movs	r2, #0
200236a0:	2102      	movs	r1, #2
200236a2:	4620      	mov	r0, r4
200236a4:	f7ff fe52 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
200236a8:	4620      	mov	r0, r4
200236aa:	f7ff fbfd 	bl	20022ea8 <HAL_FLASH_IS_PROG_DONE>
200236ae:	2800      	cmp	r0, #0
200236b0:	d0f5      	beq.n	2002369e <HAL_FLASH_CLR_PROTECT+0x72>
200236b2:	bd70      	pop	{r4, r5, r6, pc}
200236b4:	2000      	movs	r0, #0
200236b6:	e7cf      	b.n	20023658 <HAL_FLASH_CLR_PROTECT+0x2c>
200236b8:	f7ff fba9 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
200236bc:	462a      	mov	r2, r5
200236be:	2102      	movs	r1, #2
200236c0:	4620      	mov	r0, r4
200236c2:	f7ff fe43 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
200236c6:	2800      	cmp	r0, #0
200236c8:	d13e      	bne.n	20023748 <HAL_FLASH_CLR_PROTECT+0x11c>
200236ca:	4620      	mov	r0, r4
200236cc:	f7ff fbf5 	bl	20022eba <HAL_FLASH_READ32>
200236d0:	b2c6      	uxtb	r6, r0
200236d2:	2200      	movs	r2, #0
200236d4:	2114      	movs	r1, #20
200236d6:	4620      	mov	r0, r4
200236d8:	f7ff fe38 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
200236dc:	b918      	cbnz	r0, 200236e6 <HAL_FLASH_CLR_PROTECT+0xba>
200236de:	4620      	mov	r0, r4
200236e0:	f7ff fbeb 	bl	20022eba <HAL_FLASH_READ32>
200236e4:	b2c5      	uxtb	r5, r0
200236e6:	68e3      	ldr	r3, [r4, #12]
200236e8:	79d9      	ldrb	r1, [r3, #7]
200236ea:	b109      	cbz	r1, 200236f0 <HAL_FLASH_CLR_PROTECT+0xc4>
200236ec:	ea26 0101 	bic.w	r1, r6, r1
200236f0:	2200      	movs	r2, #0
200236f2:	4620      	mov	r0, r4
200236f4:	ea41 2505 	orr.w	r5, r1, r5, lsl #8
200236f8:	2115      	movs	r1, #21
200236fa:	f7ff fe27 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
200236fe:	4606      	mov	r6, r0
20023700:	b120      	cbz	r0, 2002370c <HAL_FLASH_CLR_PROTECT+0xe0>
20023702:	2200      	movs	r2, #0
20023704:	4620      	mov	r0, r4
20023706:	4611      	mov	r1, r2
20023708:	f7ff fe20 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
2002370c:	4629      	mov	r1, r5
2002370e:	4620      	mov	r0, r4
20023710:	f7ff fb76 	bl	20022e00 <HAL_FLASH_WRITE_WORD>
20023714:	2102      	movs	r1, #2
20023716:	4620      	mov	r0, r4
20023718:	f7ff fb79 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
2002371c:	2200      	movs	r2, #0
2002371e:	2103      	movs	r1, #3
20023720:	4620      	mov	r0, r4
20023722:	f7ff fe13 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
20023726:	2e00      	cmp	r6, #0
20023728:	d0c3      	beq.n	200236b2 <HAL_FLASH_CLR_PROTECT+0x86>
2002372a:	2101      	movs	r1, #1
2002372c:	4620      	mov	r0, r4
2002372e:	f7ff fb6e 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
20023732:	2200      	movs	r2, #0
20023734:	2102      	movs	r1, #2
20023736:	4620      	mov	r0, r4
20023738:	f7ff fe08 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
2002373c:	4620      	mov	r0, r4
2002373e:	f7ff fbb3 	bl	20022ea8 <HAL_FLASH_IS_PROG_DONE>
20023742:	2800      	cmp	r0, #0
20023744:	d0f5      	beq.n	20023732 <HAL_FLASH_CLR_PROTECT+0x106>
20023746:	e7b4      	b.n	200236b2 <HAL_FLASH_CLR_PROTECT+0x86>
20023748:	462e      	mov	r6, r5
2002374a:	e7c2      	b.n	200236d2 <HAL_FLASH_CLR_PROTECT+0xa6>

2002374c <HAL_QSPI_SET_CLK_INV>:
2002374c:	b160      	cbz	r0, 20023768 <HAL_QSPI_SET_CLK_INV+0x1c>
2002374e:	6800      	ldr	r0, [r0, #0]
20023750:	b150      	cbz	r0, 20023768 <HAL_QSPI_SET_CLK_INV+0x1c>
20023752:	6d83      	ldr	r3, [r0, #88]	@ 0x58
20023754:	0609      	lsls	r1, r1, #24
20023756:	f023 7380 	bic.w	r3, r3, #16777216	@ 0x1000000
2002375a:	f001 7180 	and.w	r1, r1, #16777216	@ 0x1000000
2002375e:	f023 03ff 	bic.w	r3, r3, #255	@ 0xff
20023762:	4311      	orrs	r1, r2
20023764:	4319      	orrs	r1, r3
20023766:	6581      	str	r1, [r0, #88]	@ 0x58
20023768:	4770      	bx	lr

2002376a <HAL_FLASH_RELEASE_DPD>:
2002376a:	b538      	push	{r3, r4, r5, lr}
2002376c:	4604      	mov	r4, r0
2002376e:	b1d0      	cbz	r0, 200237a6 <HAL_FLASH_RELEASE_DPD+0x3c>
20023770:	6803      	ldr	r3, [r0, #0]
20023772:	21ab      	movs	r1, #171	@ 0xab
20023774:	681d      	ldr	r5, [r3, #0]
20023776:	f015 0501 	ands.w	r5, r5, #1
2002377a:	bf02      	ittt	eq
2002377c:	681a      	ldreq	r2, [r3, #0]
2002377e:	f042 0201 	orreq.w	r2, r2, #1
20023782:	601a      	streq	r2, [r3, #0]
20023784:	6802      	ldr	r2, [r0, #0]
20023786:	6a93      	ldr	r3, [r2, #40]	@ 0x28
20023788:	f36f 0315 	bfc	r3, #0, #22
2002378c:	f043 0301 	orr.w	r3, r3, #1
20023790:	6293      	str	r3, [r2, #40]	@ 0x28
20023792:	2200      	movs	r2, #0
20023794:	f7ff fb60 	bl	20022e58 <HAL_FLASH_SET_CMD>
20023798:	b925      	cbnz	r5, 200237a4 <HAL_FLASH_RELEASE_DPD+0x3a>
2002379a:	6822      	ldr	r2, [r4, #0]
2002379c:	6813      	ldr	r3, [r2, #0]
2002379e:	f023 0301 	bic.w	r3, r3, #1
200237a2:	6013      	str	r3, [r2, #0]
200237a4:	bd38      	pop	{r3, r4, r5, pc}
200237a6:	2001      	movs	r0, #1
200237a8:	e7fc      	b.n	200237a4 <HAL_FLASH_RELEASE_DPD+0x3a>

200237aa <flash_handle_valid>:
200237aa:	b118      	cbz	r0, 200237b4 <flash_handle_valid+0xa>
200237ac:	68c0      	ldr	r0, [r0, #12]
200237ae:	3800      	subs	r0, #0
200237b0:	bf18      	it	ne
200237b2:	2001      	movne	r0, #1
200237b4:	4770      	bx	lr

200237b6 <HAL_GET_FLASH_MID>:
200237b6:	2000      	movs	r0, #0
200237b8:	4770      	bx	lr

200237ba <HAL_FLASH_DMA_START>:
200237ba:	e92d 47f0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, lr}
200237be:	4688      	mov	r8, r1
200237c0:	4699      	mov	r9, r3
200237c2:	4604      	mov	r4, r0
200237c4:	2800      	cmp	r0, #0
200237c6:	d045      	beq.n	20023854 <HAL_FLASH_DMA_START+0x9a>
200237c8:	6883      	ldr	r3, [r0, #8]
200237ca:	2b00      	cmp	r3, #0
200237cc:	d042      	beq.n	20023854 <HAL_FLASH_DMA_START+0x9a>
200237ce:	f1b9 0f00 	cmp.w	r9, #0
200237d2:	d03f      	beq.n	20023854 <HAL_FLASH_DMA_START+0x9a>
200237d4:	6801      	ldr	r1, [r0, #0]
200237d6:	680f      	ldr	r7, [r1, #0]
200237d8:	b332      	cbz	r2, 20023828 <HAL_FLASH_DMA_START+0x6e>
200237da:	2210      	movs	r2, #16
200237dc:	609a      	str	r2, [r3, #8]
200237de:	2300      	movs	r3, #0
200237e0:	6882      	ldr	r2, [r0, #8]
200237e2:	464e      	mov	r6, r9
200237e4:	6153      	str	r3, [r2, #20]
200237e6:	6882      	ldr	r2, [r0, #8]
200237e8:	6193      	str	r3, [r2, #24]
200237ea:	6882      	ldr	r2, [r0, #8]
200237ec:	60d3      	str	r3, [r2, #12]
200237ee:	2280      	movs	r2, #128	@ 0x80
200237f0:	6883      	ldr	r3, [r0, #8]
200237f2:	611a      	str	r2, [r3, #16]
200237f4:	6805      	ldr	r5, [r0, #0]
200237f6:	3504      	adds	r5, #4
200237f8:	68a0      	ldr	r0, [r4, #8]
200237fa:	f7ff f849 	bl	20022890 <HAL_DMA_DeInit>
200237fe:	bb50      	cbnz	r0, 20023856 <HAL_FLASH_DMA_START+0x9c>
20023800:	68a0      	ldr	r0, [r4, #8]
20023802:	f7fe ffe1 	bl	200227c8 <HAL_DMA_Init>
20023806:	bb30      	cbnz	r0, 20023856 <HAL_FLASH_DMA_START+0x9c>
20023808:	6823      	ldr	r3, [r4, #0]
2002380a:	f047 0720 	orr.w	r7, r7, #32
2002380e:	601f      	str	r7, [r3, #0]
20023810:	6822      	ldr	r2, [r4, #0]
20023812:	f109 33ff 	add.w	r3, r9, #4294967295
20023816:	6253      	str	r3, [r2, #36]	@ 0x24
20023818:	4641      	mov	r1, r8
2002381a:	4633      	mov	r3, r6
2002381c:	462a      	mov	r2, r5
2002381e:	68a0      	ldr	r0, [r4, #8]
20023820:	e8bd 47f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, lr}
20023824:	f7ff b9a2 	b.w	20022b6c <HAL_DMA_Start>
20023828:	f44f 7100 	mov.w	r1, #512	@ 0x200
2002382c:	609a      	str	r2, [r3, #8]
2002382e:	6883      	ldr	r3, [r0, #8]
20023830:	f109 0603 	add.w	r6, r9, #3
20023834:	6159      	str	r1, [r3, #20]
20023836:	f44f 6100 	mov.w	r1, #2048	@ 0x800
2002383a:	6883      	ldr	r3, [r0, #8]
2002383c:	4645      	mov	r5, r8
2002383e:	6199      	str	r1, [r3, #24]
20023840:	6883      	ldr	r3, [r0, #8]
20023842:	08b6      	lsrs	r6, r6, #2
20023844:	60da      	str	r2, [r3, #12]
20023846:	2280      	movs	r2, #128	@ 0x80
20023848:	6883      	ldr	r3, [r0, #8]
2002384a:	611a      	str	r2, [r3, #16]
2002384c:	6803      	ldr	r3, [r0, #0]
2002384e:	f103 0804 	add.w	r8, r3, #4
20023852:	e7d1      	b.n	200237f8 <HAL_FLASH_DMA_START+0x3e>
20023854:	2001      	movs	r0, #1
20023856:	e8bd 87f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, pc}

2002385a <HAL_FLASH_DMA_WAIT_DONE>:
2002385a:	b510      	push	{r4, lr}
2002385c:	460a      	mov	r2, r1
2002385e:	4604      	mov	r4, r0
20023860:	b170      	cbz	r0, 20023880 <HAL_FLASH_DMA_WAIT_DONE+0x26>
20023862:	6880      	ldr	r0, [r0, #8]
20023864:	b160      	cbz	r0, 20023880 <HAL_FLASH_DMA_WAIT_DONE+0x26>
20023866:	6b61      	ldr	r1, [r4, #52]	@ 0x34
20023868:	b111      	cbz	r1, 20023870 <HAL_FLASH_DMA_WAIT_DONE+0x16>
2002386a:	f04f 32ff 	mov.w	r2, #4294967295
2002386e:	2100      	movs	r1, #0
20023870:	f7ff f87e 	bl	20022970 <HAL_DMA_PollForTransfer>
20023874:	6822      	ldr	r2, [r4, #0]
20023876:	6813      	ldr	r3, [r2, #0]
20023878:	f023 0320 	bic.w	r3, r3, #32
2002387c:	6013      	str	r3, [r2, #0]
2002387e:	bd10      	pop	{r4, pc}
20023880:	2001      	movs	r0, #1
20023882:	e7fc      	b.n	2002387e <HAL_FLASH_DMA_WAIT_DONE+0x24>

20023884 <HAL_FLASH_ALIAS_CFG>:
20023884:	b538      	push	{r3, r4, r5, lr}
20023886:	461d      	mov	r5, r3
20023888:	4604      	mov	r4, r0
2002388a:	b158      	cbz	r0, 200238a4 <HAL_FLASH_ALIAS_CFG+0x20>
2002388c:	6903      	ldr	r3, [r0, #16]
2002388e:	428b      	cmp	r3, r1
20023890:	bf98      	it	ls
20023892:	1ac9      	subls	r1, r1, r3
20023894:	f7ff fb68 	bl	20022f68 <HAL_FLASH_SET_ALIAS_RANGE>
20023898:	4629      	mov	r1, r5
2002389a:	4620      	mov	r0, r4
2002389c:	e8bd 4038 	ldmia.w	sp!, {r3, r4, r5, lr}
200238a0:	f7ff bb74 	b.w	20022f8c <HAL_FLASH_SET_ALIAS_OFFSET>
200238a4:	bd38      	pop	{r3, r4, r5, pc}

200238a6 <HAL_FLASH_NONCE_CFG>:
200238a6:	b570      	push	{r4, r5, r6, lr}
200238a8:	460c      	mov	r4, r1
200238aa:	4615      	mov	r5, r2
200238ac:	4619      	mov	r1, r3
200238ae:	4606      	mov	r6, r0
200238b0:	b180      	cbz	r0, 200238d4 <HAL_FLASH_NONCE_CFG+0x2e>
200238b2:	b17b      	cbz	r3, 200238d4 <HAL_FLASH_NONCE_CFG+0x2e>
200238b4:	f7ff fb86 	bl	20022fc4 <HAL_FLASH_SET_NONCE>
200238b8:	6933      	ldr	r3, [r6, #16]
200238ba:	4630      	mov	r0, r6
200238bc:	42a3      	cmp	r3, r4
200238be:	bf98      	it	ls
200238c0:	1ae4      	subls	r4, r4, r3
200238c2:	42ab      	cmp	r3, r5
200238c4:	bf98      	it	ls
200238c6:	1aed      	subls	r5, r5, r3
200238c8:	462a      	mov	r2, r5
200238ca:	4621      	mov	r1, r4
200238cc:	e8bd 4070 	ldmia.w	sp!, {r4, r5, r6, lr}
200238d0:	f7ff bb66 	b.w	20022fa0 <HAL_FLASH_SET_CTR>
200238d4:	bd70      	pop	{r4, r5, r6, pc}

200238d6 <HAL_FLASH_AES_CFG>:
200238d6:	b510      	push	{r4, lr}
200238d8:	4604      	mov	r4, r0
200238da:	b148      	cbz	r0, 200238f0 <HAL_FLASH_AES_CFG+0x1a>
200238dc:	b101      	cbz	r1, 200238e0 <HAL_FLASH_AES_CFG+0xa>
200238de:	2101      	movs	r1, #1
200238e0:	f7ff fb7e 	bl	20022fe0 <HAL_FLASH_SET_AES>
200238e4:	4620      	mov	r0, r4
200238e6:	e8bd 4010 	ldmia.w	sp!, {r4, lr}
200238ea:	2101      	movs	r1, #1
200238ec:	f7ff bb87 	b.w	20022ffe <HAL_FLASH_ENABLE_AES>
200238f0:	bd10      	pop	{r4, pc}

200238f2 <nand_read_id>:
200238f2:	b510      	push	{r4, lr}
200238f4:	460b      	mov	r3, r1
200238f6:	4604      	mov	r4, r0
200238f8:	b086      	sub	sp, #24
200238fa:	b320      	cbz	r0, 20023946 <nand_read_id+0x54>
200238fc:	2908      	cmp	r1, #8
200238fe:	f04f 0100 	mov.w	r1, #0
20023902:	f04f 0201 	mov.w	r2, #1
20023906:	bf83      	ittte	hi
20023908:	460b      	movhi	r3, r1
2002390a:	e9cd 1202 	strdhi	r1, r2, [sp, #8]
2002390e:	e9cd 1100 	strdhi	r1, r1, [sp]
20023912:	e9cd 1102 	strdls	r1, r1, [sp, #8]
20023916:	bf8e      	itee	hi
20023918:	4619      	movhi	r1, r3
2002391a:	e9cd 1100 	strdls	r1, r1, [sp]
2002391e:	b25b      	sxtbls	r3, r3
20023920:	9204      	str	r2, [sp, #16]
20023922:	f7ff fade 	bl	20022ee2 <HAL_FLASH_MANUAL_CMD>
20023926:	2103      	movs	r1, #3
20023928:	4620      	mov	r0, r4
2002392a:	f7ff fa70 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
2002392e:	2200      	movs	r2, #0
20023930:	219f      	movs	r1, #159	@ 0x9f
20023932:	4620      	mov	r0, r4
20023934:	f7ff fa90 	bl	20022e58 <HAL_FLASH_SET_CMD>
20023938:	4620      	mov	r0, r4
2002393a:	f7ff fabe 	bl	20022eba <HAL_FLASH_READ32>
2002393e:	f020 407f 	bic.w	r0, r0, #4278190080	@ 0xff000000
20023942:	b006      	add	sp, #24
20023944:	bd10      	pop	{r4, pc}
20023946:	20ff      	movs	r0, #255	@ 0xff
20023948:	e7fb      	b.n	20023942 <nand_read_id+0x50>

2002394a <HAL_NAND_CONF_ECC>:
2002394a:	b538      	push	{r3, r4, r5, lr}
2002394c:	460d      	mov	r5, r1
2002394e:	4604      	mov	r4, r0
20023950:	b398      	cbz	r0, 200239ba <HAL_NAND_CONF_ECC+0x70>
20023952:	68c3      	ldr	r3, [r0, #12]
20023954:	b38b      	cbz	r3, 200239ba <HAL_NAND_CONF_ECC+0x70>
20023956:	799a      	ldrb	r2, [r3, #6]
20023958:	b392      	cbz	r2, 200239c0 <HAL_NAND_CONF_ECC+0x76>
2002395a:	7a9b      	ldrb	r3, [r3, #10]
2002395c:	b383      	cbz	r3, 200239c0 <HAL_NAND_CONF_ECC+0x76>
2002395e:	2101      	movs	r1, #1
20023960:	f7ff fa55 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
20023964:	68e3      	ldr	r3, [r4, #12]
20023966:	2102      	movs	r1, #2
20023968:	799a      	ldrb	r2, [r3, #6]
2002396a:	4620      	mov	r0, r4
2002396c:	f7ff fcee 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
20023970:	4620      	mov	r0, r4
20023972:	f7ff faa2 	bl	20022eba <HAL_FLASH_READ32>
20023976:	68e3      	ldr	r3, [r4, #12]
20023978:	7a9b      	ldrb	r3, [r3, #10]
2002397a:	b1dd      	cbz	r5, 200239b4 <HAL_NAND_CONF_ECC+0x6a>
2002397c:	ea43 0100 	orr.w	r1, r3, r0
20023980:	4620      	mov	r0, r4
20023982:	f7ff fa3d 	bl	20022e00 <HAL_FLASH_WRITE_WORD>
20023986:	2101      	movs	r1, #1
20023988:	4620      	mov	r0, r4
2002398a:	f7ff fa40 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
2002398e:	68e3      	ldr	r3, [r4, #12]
20023990:	2103      	movs	r1, #3
20023992:	799a      	ldrb	r2, [r3, #6]
20023994:	4620      	mov	r0, r4
20023996:	f7ff fcd9 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
2002399a:	68e3      	ldr	r3, [r4, #12]
2002399c:	f884 502d 	strb.w	r5, [r4, #45]	@ 0x2d
200239a0:	2102      	movs	r1, #2
200239a2:	799a      	ldrb	r2, [r3, #6]
200239a4:	4620      	mov	r0, r4
200239a6:	f7ff fcd1 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
200239aa:	4620      	mov	r0, r4
200239ac:	f7ff fa85 	bl	20022eba <HAL_FLASH_READ32>
200239b0:	2000      	movs	r0, #0
200239b2:	bd38      	pop	{r3, r4, r5, pc}
200239b4:	ea20 0103 	bic.w	r1, r0, r3
200239b8:	e7e2      	b.n	20023980 <HAL_NAND_CONF_ECC+0x36>
200239ba:	f04f 30ff 	mov.w	r0, #4294967295
200239be:	e7f8      	b.n	200239b2 <HAL_NAND_CONF_ECC+0x68>
200239c0:	f06f 0001 	mvn.w	r0, #1
200239c4:	e7f5      	b.n	200239b2 <HAL_NAND_CONF_ECC+0x68>

200239c6 <HAL_NAND_GET_ECC_STATUS>:
200239c6:	b510      	push	{r4, lr}
200239c8:	4604      	mov	r4, r0
200239ca:	b320      	cbz	r0, 20023a16 <HAL_NAND_GET_ECC_STATUS+0x50>
200239cc:	68c2      	ldr	r2, [r0, #12]
200239ce:	b31a      	cbz	r2, 20023a18 <HAL_NAND_GET_ECC_STATUS+0x52>
200239d0:	7913      	ldrb	r3, [r2, #4]
200239d2:	b31b      	cbz	r3, 20023a1c <HAL_NAND_GET_ECC_STATUS+0x56>
200239d4:	79d3      	ldrb	r3, [r2, #7]
200239d6:	b30b      	cbz	r3, 20023a1c <HAL_NAND_GET_ECC_STATUS+0x56>
200239d8:	2101      	movs	r1, #1
200239da:	f7ff fa18 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
200239de:	68e3      	ldr	r3, [r4, #12]
200239e0:	2102      	movs	r1, #2
200239e2:	791a      	ldrb	r2, [r3, #4]
200239e4:	4620      	mov	r0, r4
200239e6:	f7ff fcb1 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
200239ea:	4620      	mov	r0, r4
200239ec:	f7ff fa65 	bl	20022eba <HAL_FLASH_READ32>
200239f0:	f894 202c 	ldrb.w	r2, [r4, #44]	@ 0x2c
200239f4:	2a3f      	cmp	r2, #63	@ 0x3f
200239f6:	ea4f 1312 	mov.w	r3, r2, lsr #4
200239fa:	d804      	bhi.n	20023a06 <HAL_NAND_GET_ECC_STATUS+0x40>
200239fc:	2b01      	cmp	r3, #1
200239fe:	d808      	bhi.n	20023a12 <HAL_NAND_GET_ECC_STATUS+0x4c>
20023a00:	f000 0030 	and.w	r0, r0, #48	@ 0x30
20023a04:	e007      	b.n	20023a16 <HAL_NAND_GET_ECC_STATUS+0x50>
20023a06:	3b04      	subs	r3, #4
20023a08:	2b01      	cmp	r3, #1
20023a0a:	d8f9      	bhi.n	20023a00 <HAL_NAND_GET_ECC_STATUS+0x3a>
20023a0c:	f000 00f0 	and.w	r0, r0, #240	@ 0xf0
20023a10:	e001      	b.n	20023a16 <HAL_NAND_GET_ECC_STATUS+0x50>
20023a12:	f000 0070 	and.w	r0, r0, #112	@ 0x70
20023a16:	bd10      	pop	{r4, pc}
20023a18:	4610      	mov	r0, r2
20023a1a:	e7fc      	b.n	20023a16 <HAL_NAND_GET_ECC_STATUS+0x50>
20023a1c:	4618      	mov	r0, r3
20023a1e:	e7fa      	b.n	20023a16 <HAL_NAND_GET_ECC_STATUS+0x50>

20023a20 <HAL_NAND_CHECK_ECC>:
20023a20:	4603      	mov	r3, r0
20023a22:	1108      	asrs	r0, r1, #4
20023a24:	b172      	cbz	r2, 20023a44 <HAL_NAND_CHECK_ECC+0x24>
20023a26:	2b07      	cmp	r3, #7
20023a28:	d80c      	bhi.n	20023a44 <HAL_NAND_CHECK_ECC+0x24>
20023a2a:	e8df f003 	tbb	[pc, r3]
20023a2e:	0d04      	.short	0x0d04
20023a30:	3f352e18 	.word	0x3f352e18
20023a34:	4c47      	.short	0x4c47
20023a36:	b128      	cbz	r0, 20023a44 <HAL_NAND_CHECK_ECC+0x24>
20023a38:	2801      	cmp	r0, #1
20023a3a:	6813      	ldr	r3, [r2, #0]
20023a3c:	d10a      	bne.n	20023a54 <HAL_NAND_CHECK_ECC+0x34>
20023a3e:	f043 0301 	orr.w	r3, r3, #1
20023a42:	6013      	str	r3, [r2, #0]
20023a44:	2000      	movs	r0, #0
20023a46:	4770      	bx	lr
20023a48:	f020 0302 	bic.w	r3, r0, #2
20023a4c:	2b01      	cmp	r3, #1
20023a4e:	d003      	beq.n	20023a58 <HAL_NAND_CHECK_ECC+0x38>
20023a50:	b1d0      	cbz	r0, 20023a88 <HAL_NAND_CHECK_ECC+0x68>
20023a52:	6813      	ldr	r3, [r2, #0]
20023a54:	4303      	orrs	r3, r0
20023a56:	e016      	b.n	20023a86 <HAL_NAND_CHECK_ECC+0x66>
20023a58:	6813      	ldr	r3, [r2, #0]
20023a5a:	4303      	orrs	r3, r0
20023a5c:	e7f1      	b.n	20023a42 <HAL_NAND_CHECK_ECC+0x22>
20023a5e:	2805      	cmp	r0, #5
20023a60:	d8f7      	bhi.n	20023a52 <HAL_NAND_CHECK_ECC+0x32>
20023a62:	a301      	add	r3, pc, #4	@ (adr r3, 20023a68 <HAL_NAND_CHECK_ECC+0x48>)
20023a64:	f853 f020 	ldr.w	pc, [r3, r0, lsl #2]
20023a68:	20023a45 	.word	0x20023a45
20023a6c:	20023a59 	.word	0x20023a59
20023a70:	20023a81 	.word	0x20023a81
20023a74:	20023a59 	.word	0x20023a59
20023a78:	20023a53 	.word	0x20023a53
20023a7c:	20023a59 	.word	0x20023a59
20023a80:	6813      	ldr	r3, [r2, #0]
20023a82:	f043 0302 	orr.w	r3, r3, #2
20023a86:	6013      	str	r3, [r2, #0]
20023a88:	4770      	bx	lr
20023a8a:	2800      	cmp	r0, #0
20023a8c:	d0da      	beq.n	20023a44 <HAL_NAND_CHECK_ECC+0x24>
20023a8e:	1e43      	subs	r3, r0, #1
20023a90:	2b05      	cmp	r3, #5
20023a92:	6813      	ldr	r3, [r2, #0]
20023a94:	d9e1      	bls.n	20023a5a <HAL_NAND_CHECK_ECC+0x3a>
20023a96:	e7dd      	b.n	20023a54 <HAL_NAND_CHECK_ECC+0x34>
20023a98:	07c3      	lsls	r3, r0, #31
20023a9a:	f000 0103 	and.w	r1, r0, #3
20023a9e:	d402      	bmi.n	20023aa6 <HAL_NAND_CHECK_ECC+0x86>
20023aa0:	2900      	cmp	r1, #0
20023aa2:	d0cf      	beq.n	20023a44 <HAL_NAND_CHECK_ECC+0x24>
20023aa4:	e7d5      	b.n	20023a52 <HAL_NAND_CHECK_ECC+0x32>
20023aa6:	6813      	ldr	r3, [r2, #0]
20023aa8:	430b      	orrs	r3, r1
20023aaa:	e7ca      	b.n	20023a42 <HAL_NAND_CHECK_ECC+0x22>
20023aac:	2800      	cmp	r0, #0
20023aae:	d0c9      	beq.n	20023a44 <HAL_NAND_CHECK_ECC+0x24>
20023ab0:	6813      	ldr	r3, [r2, #0]
20023ab2:	2808      	cmp	r0, #8
20023ab4:	ea43 0300 	orr.w	r3, r3, r0
20023ab8:	dce5      	bgt.n	20023a86 <HAL_NAND_CHECK_ECC+0x66>
20023aba:	e7c2      	b.n	20023a42 <HAL_NAND_CHECK_ECC+0x22>
20023abc:	2800      	cmp	r0, #0
20023abe:	d0c1      	beq.n	20023a44 <HAL_NAND_CHECK_ECC+0x24>
20023ac0:	1e43      	subs	r3, r0, #1
20023ac2:	2b01      	cmp	r3, #1
20023ac4:	e7e5      	b.n	20023a92 <HAL_NAND_CHECK_ECC+0x72>
20023ac6:	2800      	cmp	r0, #0
20023ac8:	d0bc      	beq.n	20023a44 <HAL_NAND_CHECK_ECC+0x24>
20023aca:	1e43      	subs	r3, r0, #1
20023acc:	2b02      	cmp	r3, #2
20023ace:	e7e0      	b.n	20023a92 <HAL_NAND_CHECK_ECC+0x72>

20023ad0 <HAL_NAND_GET_ECC_RESULT>:
20023ad0:	b510      	push	{r4, lr}
20023ad2:	f890 302d 	ldrb.w	r3, [r0, #45]	@ 0x2d
20023ad6:	4604      	mov	r4, r0
20023ad8:	b90b      	cbnz	r3, 20023ade <HAL_NAND_GET_ECC_RESULT+0xe>
20023ada:	2000      	movs	r0, #0
20023adc:	bd10      	pop	{r4, pc}
20023ade:	f7ff ff72 	bl	200239c6 <HAL_NAND_GET_ECC_STATUS>
20023ae2:	4601      	mov	r1, r0
20023ae4:	2800      	cmp	r0, #0
20023ae6:	d0f8      	beq.n	20023ada <HAL_NAND_GET_ECC_RESULT+0xa>
20023ae8:	6862      	ldr	r2, [r4, #4]
20023aea:	6be0      	ldr	r0, [r4, #60]	@ 0x3c
20023aec:	f442 4200 	orr.w	r2, r2, #32768	@ 0x8000
20023af0:	6062      	str	r2, [r4, #4]
20023af2:	b938      	cbnz	r0, 20023b04 <HAL_NAND_GET_ECC_RESULT+0x34>
20023af4:	f894 002c 	ldrb.w	r0, [r4, #44]	@ 0x2c
20023af8:	1d22      	adds	r2, r4, #4
20023afa:	0900      	lsrs	r0, r0, #4
20023afc:	e8bd 4010 	ldmia.w	sp!, {r4, lr}
20023b00:	f7ff bf8e 	b.w	20023a20 <HAL_NAND_CHECK_ECC>
20023b04:	f5b1 7f00 	cmp.w	r1, #512	@ 0x200
20023b08:	ea4f 1321 	mov.w	r3, r1, asr #4
20023b0c:	db00      	blt.n	20023b10 <HAL_NAND_GET_ECC_RESULT+0x40>
20023b0e:	e7fe      	b.n	20023b0e <HAL_NAND_GET_ECC_RESULT+0x3e>
20023b10:	6801      	ldr	r1, [r0, #0]
20023b12:	40d9      	lsrs	r1, r3
20023b14:	f011 0f01 	tst.w	r1, #1
20023b18:	bf18      	it	ne
20023b1a:	4618      	movne	r0, r3
20023b1c:	ea43 0302 	orr.w	r3, r3, r2
20023b20:	bf08      	it	eq
20023b22:	2000      	moveq	r0, #0
20023b24:	6063      	str	r3, [r4, #4]
20023b26:	e7d9      	b.n	20023adc <HAL_NAND_GET_ECC_RESULT+0xc>

20023b28 <HAL_NAND_EN_QUAL>:
20023b28:	b538      	push	{r3, r4, r5, lr}
20023b2a:	460d      	mov	r5, r1
20023b2c:	4604      	mov	r4, r0
20023b2e:	b348      	cbz	r0, 20023b84 <HAL_NAND_EN_QUAL+0x5c>
20023b30:	68c3      	ldr	r3, [r0, #12]
20023b32:	b33b      	cbz	r3, 20023b84 <HAL_NAND_EN_QUAL+0x5c>
20023b34:	799a      	ldrb	r2, [r3, #6]
20023b36:	b10a      	cbz	r2, 20023b3c <HAL_NAND_EN_QUAL+0x14>
20023b38:	7a1b      	ldrb	r3, [r3, #8]
20023b3a:	b90b      	cbnz	r3, 20023b40 <HAL_NAND_EN_QUAL+0x18>
20023b3c:	2000      	movs	r0, #0
20023b3e:	bd38      	pop	{r3, r4, r5, pc}
20023b40:	2101      	movs	r1, #1
20023b42:	f7ff f964 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
20023b46:	68e3      	ldr	r3, [r4, #12]
20023b48:	2102      	movs	r1, #2
20023b4a:	799a      	ldrb	r2, [r3, #6]
20023b4c:	4620      	mov	r0, r4
20023b4e:	f7ff fbfd 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
20023b52:	4620      	mov	r0, r4
20023b54:	f7ff f9b1 	bl	20022eba <HAL_FLASH_READ32>
20023b58:	68e3      	ldr	r3, [r4, #12]
20023b5a:	7a1b      	ldrb	r3, [r3, #8]
20023b5c:	b17d      	cbz	r5, 20023b7e <HAL_NAND_EN_QUAL+0x56>
20023b5e:	ea43 0100 	orr.w	r1, r3, r0
20023b62:	4620      	mov	r0, r4
20023b64:	f7ff f94c 	bl	20022e00 <HAL_FLASH_WRITE_WORD>
20023b68:	2101      	movs	r1, #1
20023b6a:	4620      	mov	r0, r4
20023b6c:	f7ff f94f 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
20023b70:	68e3      	ldr	r3, [r4, #12]
20023b72:	2103      	movs	r1, #3
20023b74:	4620      	mov	r0, r4
20023b76:	799a      	ldrb	r2, [r3, #6]
20023b78:	f7ff fbe8 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
20023b7c:	e7de      	b.n	20023b3c <HAL_NAND_EN_QUAL+0x14>
20023b7e:	ea20 0103 	bic.w	r1, r0, r3
20023b82:	e7ee      	b.n	20023b62 <HAL_NAND_EN_QUAL+0x3a>
20023b84:	f04f 30ff 	mov.w	r0, #4294967295
20023b88:	e7d9      	b.n	20023b3e <HAL_NAND_EN_QUAL+0x16>

20023b8a <nand_clear_status>:
20023b8a:	b538      	push	{r3, r4, r5, lr}
20023b8c:	460d      	mov	r5, r1
20023b8e:	2101      	movs	r1, #1
20023b90:	4604      	mov	r4, r0
20023b92:	f7ff f93c 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
20023b96:	2dc9      	cmp	r5, #201	@ 0xc9
20023b98:	d001      	beq.n	20023b9e <nand_clear_status+0x14>
20023b9a:	2d01      	cmp	r5, #1
20023b9c:	d109      	bne.n	20023bb2 <nand_clear_status+0x28>
20023b9e:	2102      	movs	r1, #2
20023ba0:	4620      	mov	r0, r4
20023ba2:	f7ff f92d 	bl	20022e00 <HAL_FLASH_WRITE_WORD>
20023ba6:	68e3      	ldr	r3, [r4, #12]
20023ba8:	2103      	movs	r1, #3
20023baa:	4620      	mov	r0, r4
20023bac:	795a      	ldrb	r2, [r3, #5]
20023bae:	f7ff fbcd 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
20023bb2:	2100      	movs	r1, #0
20023bb4:	4620      	mov	r0, r4
20023bb6:	f7ff f923 	bl	20022e00 <HAL_FLASH_WRITE_WORD>
20023bba:	68e3      	ldr	r3, [r4, #12]
20023bbc:	2103      	movs	r1, #3
20023bbe:	4620      	mov	r0, r4
20023bc0:	795a      	ldrb	r2, [r3, #5]
20023bc2:	f7ff fbc3 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
20023bc6:	2000      	movs	r0, #0
20023bc8:	bd38      	pop	{r3, r4, r5, pc}

20023bca <HAL_NAND_PAGE_SIZE>:
20023bca:	b140      	cbz	r0, 20023bde <HAL_NAND_PAGE_SIZE+0x14>
20023bcc:	f890 302c 	ldrb.w	r3, [r0, #44]	@ 0x2c
20023bd0:	f013 0f01 	tst.w	r3, #1
20023bd4:	bf14      	ite	ne
20023bd6:	f44f 5080 	movne.w	r0, #4096	@ 0x1000
20023bda:	f44f 6000 	moveq.w	r0, #2048	@ 0x800
20023bde:	4770      	bx	lr

20023be0 <HAL_NAND_READ_WITHOOB>:
20023be0:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
20023be4:	b085      	sub	sp, #20
20023be6:	460e      	mov	r6, r1
20023be8:	4691      	mov	r9, r2
20023bea:	461d      	mov	r5, r3
20023bec:	4604      	mov	r4, r0
20023bee:	9f0f      	ldr	r7, [sp, #60]	@ 0x3c
20023bf0:	b1b0      	cbz	r0, 20023c20 <HAL_NAND_READ_WITHOOB+0x40>
20023bf2:	68c3      	ldr	r3, [r0, #12]
20023bf4:	b1a3      	cbz	r3, 20023c20 <HAL_NAND_READ_WITHOOB+0x40>
20023bf6:	69c3      	ldr	r3, [r0, #28]
20023bf8:	b193      	cbz	r3, 20023c20 <HAL_NAND_READ_WITHOOB+0x40>
20023bfa:	2f80      	cmp	r7, #128	@ 0x80
20023bfc:	d810      	bhi.n	20023c20 <HAL_NAND_READ_WITHOOB+0x40>
20023bfe:	f7ff ffe4 	bl	20023bca <HAL_NAND_PAGE_SIZE>
20023c02:	f100 3aff 	add.w	sl, r0, #4294967295
20023c06:	ea0a 0a01 	and.w	sl, sl, r1
20023c0a:	eb0a 0305 	add.w	r3, sl, r5
20023c0e:	4283      	cmp	r3, r0
20023c10:	4680      	mov	r8, r0
20023c12:	d907      	bls.n	20023c24 <HAL_NAND_READ_WITHOOB+0x44>
20023c14:	2002      	movs	r0, #2
20023c16:	6060      	str	r0, [r4, #4]
20023c18:	2000      	movs	r0, #0
20023c1a:	b005      	add	sp, #20
20023c1c:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
20023c20:	2001      	movs	r0, #1
20023c22:	e7f8      	b.n	20023c16 <HAL_NAND_READ_WITHOOB+0x36>
20023c24:	2300      	movs	r3, #0
20023c26:	6063      	str	r3, [r4, #4]
20023c28:	6923      	ldr	r3, [r4, #16]
20023c2a:	f04f 0b00 	mov.w	fp, #0
20023c2e:	428b      	cmp	r3, r1
20023c30:	bf98      	it	ls
20023c32:	1ace      	subls	r6, r1, r3
20023c34:	fbb6 f2f0 	udiv	r2, r6, r0
20023c38:	2104      	movs	r1, #4
20023c3a:	4620      	mov	r0, r4
20023c3c:	f7ff fb86 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
20023c40:	2014      	movs	r0, #20
20023c42:	f7fe fa77 	bl	20022134 <HAL_Delay_us_>
20023c46:	2101      	movs	r1, #1
20023c48:	4620      	mov	r0, r4
20023c4a:	f7ff f8e0 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
20023c4e:	2005      	movs	r0, #5
20023c50:	f7fe fa70 	bl	20022134 <HAL_Delay_us_>
20023c54:	68e2      	ldr	r2, [r4, #12]
20023c56:	2102      	movs	r1, #2
20023c58:	7912      	ldrb	r2, [r2, #4]
20023c5a:	4620      	mov	r0, r4
20023c5c:	f7ff fb76 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
20023c60:	4620      	mov	r0, r4
20023c62:	f7ff f92a 	bl	20022eba <HAL_FLASH_READ32>
20023c66:	07c1      	lsls	r1, r0, #31
20023c68:	d4f1      	bmi.n	20023c4e <HAL_NAND_READ_WITHOOB+0x6e>
20023c6a:	f1bb 0f00 	cmp.w	fp, #0
20023c6e:	d102      	bne.n	20023c76 <HAL_NAND_READ_WITHOOB+0x96>
20023c70:	f04f 0b01 	mov.w	fp, #1
20023c74:	e7eb      	b.n	20023c4e <HAL_NAND_READ_WITHOOB+0x6e>
20023c76:	4620      	mov	r0, r4
20023c78:	f7ff ff2a 	bl	20023ad0 <HAL_NAND_GET_ECC_RESULT>
20023c7c:	b110      	cbz	r0, 20023c84 <HAL_NAND_READ_WITHOOB+0xa4>
20023c7e:	f440 4000 	orr.w	r0, r0, #32768	@ 0x8000
20023c82:	e7c8      	b.n	20023c16 <HAL_NAND_READ_WITHOOB+0x36>
20023c84:	f894 2028 	ldrb.w	r2, [r4, #40]	@ 0x28
20023c88:	68e3      	ldr	r3, [r4, #12]
20023c8a:	bbb2      	cbnz	r2, 20023cfa <HAL_NAND_READ_WITHOOB+0x11a>
20023c8c:	f893 1046 	ldrb.w	r1, [r3, #70]	@ 0x46
20023c90:	4620      	mov	r0, r4
20023c92:	f7ff f864 	bl	20022d5e <HAL_FLASH_SET_AHB_RCMD>
20023c96:	68e0      	ldr	r0, [r4, #12]
20023c98:	f990 c04e 	ldrsb.w	ip, [r0, #78]	@ 0x4e
20023c9c:	f990 304a 	ldrsb.w	r3, [r0, #74]	@ 0x4a
20023ca0:	f990 2049 	ldrsb.w	r2, [r0, #73]	@ 0x49
20023ca4:	f990 1048 	ldrsb.w	r1, [r0, #72]	@ 0x48
20023ca8:	f8cd c00c 	str.w	ip, [sp, #12]
20023cac:	f990 c04d 	ldrsb.w	ip, [r0, #77]	@ 0x4d
20023cb0:	f8cd c008 	str.w	ip, [sp, #8]
20023cb4:	f990 c04c 	ldrsb.w	ip, [r0, #76]	@ 0x4c
20023cb8:	f8cd c004 	str.w	ip, [sp, #4]
20023cbc:	f990 004b 	ldrsb.w	r0, [r0, #75]	@ 0x4b
20023cc0:	9000      	str	r0, [sp, #0]
20023cc2:	4620      	mov	r0, r4
20023cc4:	f7ff f856 	bl	20022d74 <HAL_FLASH_CFG_AHB_RCMD>
20023cc8:	03b2      	lsls	r2, r6, #14
20023cca:	f8d4 b010 	ldr.w	fp, [r4, #16]
20023cce:	d504      	bpl.n	20023cda <HAL_NAND_READ_WITHOOB+0xfa>
20023cd0:	f894 202f 	ldrb.w	r2, [r4, #47]	@ 0x2f
20023cd4:	b10a      	cbz	r2, 20023cda <HAL_NAND_READ_WITHOOB+0xfa>
20023cd6:	f44b 5b80 	orr.w	fp, fp, #4096	@ 0x1000
20023cda:	ea49 0205 	orr.w	r2, r9, r5
20023cde:	ea42 020a 	orr.w	r2, r2, sl
20023ce2:	0793      	lsls	r3, r2, #30
20023ce4:	d102      	bne.n	20023cec <HAL_NAND_READ_WITHOOB+0x10c>
20023ce6:	1e6a      	subs	r2, r5, #1
20023ce8:	2afe      	cmp	r2, #254	@ 0xfe
20023cea:	d821      	bhi.n	20023d30 <HAL_NAND_READ_WITHOOB+0x150>
20023cec:	462a      	mov	r2, r5
20023cee:	4648      	mov	r0, r9
20023cf0:	eb0b 010a 	add.w	r1, fp, sl
20023cf4:	f006 ff08 	bl	2002ab08 <memcpy>
20023cf8:	e01d      	b.n	20023d36 <HAL_NAND_READ_WITHOOB+0x156>
20023cfa:	f893 106a 	ldrb.w	r1, [r3, #106]	@ 0x6a
20023cfe:	4620      	mov	r0, r4
20023d00:	f7ff f82d 	bl	20022d5e <HAL_FLASH_SET_AHB_RCMD>
20023d04:	68e0      	ldr	r0, [r4, #12]
20023d06:	f990 c072 	ldrsb.w	ip, [r0, #114]	@ 0x72
20023d0a:	f990 306e 	ldrsb.w	r3, [r0, #110]	@ 0x6e
20023d0e:	f990 206d 	ldrsb.w	r2, [r0, #109]	@ 0x6d
20023d12:	f990 106c 	ldrsb.w	r1, [r0, #108]	@ 0x6c
20023d16:	f8cd c00c 	str.w	ip, [sp, #12]
20023d1a:	f990 c071 	ldrsb.w	ip, [r0, #113]	@ 0x71
20023d1e:	f8cd c008 	str.w	ip, [sp, #8]
20023d22:	f990 c070 	ldrsb.w	ip, [r0, #112]	@ 0x70
20023d26:	f8cd c004 	str.w	ip, [sp, #4]
20023d2a:	f990 006f 	ldrsb.w	r0, [r0, #111]	@ 0x6f
20023d2e:	e7c7      	b.n	20023cc0 <HAL_NAND_READ_WITHOOB+0xe0>
20023d30:	f1b9 0f00 	cmp.w	r9, #0
20023d34:	d1da      	bne.n	20023cec <HAL_NAND_READ_WITHOOB+0x10c>
20023d36:	9b0e      	ldr	r3, [sp, #56]	@ 0x38
20023d38:	b12b      	cbz	r3, 20023d46 <HAL_NAND_READ_WITHOOB+0x166>
20023d3a:	463a      	mov	r2, r7
20023d3c:	4618      	mov	r0, r3
20023d3e:	eb0b 0108 	add.w	r1, fp, r8
20023d42:	f006 fee1 	bl	2002ab08 <memcpy>
20023d46:	1978      	adds	r0, r7, r5
20023d48:	e767      	b.n	20023c1a <HAL_NAND_READ_WITHOOB+0x3a>

20023d4a <HAL_NAND_BLOCK_SIZE>:
20023d4a:	b508      	push	{r3, lr}
20023d4c:	4602      	mov	r2, r0
20023d4e:	f7ff ff3c 	bl	20023bca <HAL_NAND_PAGE_SIZE>
20023d52:	b128      	cbz	r0, 20023d60 <HAL_NAND_BLOCK_SIZE+0x16>
20023d54:	f892 302c 	ldrb.w	r3, [r2, #44]	@ 0x2c
20023d58:	079b      	lsls	r3, r3, #30
20023d5a:	bf4c      	ite	mi
20023d5c:	01c0      	lslmi	r0, r0, #7
20023d5e:	0180      	lslpl	r0, r0, #6
20023d60:	bd08      	pop	{r3, pc}

20023d62 <HAL_NAND_GET_BADBLK>:
20023d62:	b51f      	push	{r0, r1, r2, r3, r4, lr}
20023d64:	4604      	mov	r4, r0
20023d66:	b910      	cbnz	r0, 20023d6e <HAL_NAND_GET_BADBLK+0xc>
20023d68:	2000      	movs	r0, #0
20023d6a:	b004      	add	sp, #16
20023d6c:	bd10      	pop	{r4, pc}
20023d6e:	6a03      	ldr	r3, [r0, #32]
20023d70:	2b00      	cmp	r3, #0
20023d72:	d0f9      	beq.n	20023d68 <HAL_NAND_GET_BADBLK+0x6>
20023d74:	f7ff ffe9 	bl	20023d4a <HAL_NAND_BLOCK_SIZE>
20023d78:	2304      	movs	r3, #4
20023d7a:	9301      	str	r3, [sp, #4]
20023d7c:	ab03      	add	r3, sp, #12
20023d7e:	9300      	str	r3, [sp, #0]
20023d80:	2300      	movs	r3, #0
20023d82:	4341      	muls	r1, r0
20023d84:	461a      	mov	r2, r3
20023d86:	4620      	mov	r0, r4
20023d88:	f7ff ff2a 	bl	20023be0 <HAL_NAND_READ_WITHOOB>
20023d8c:	b140      	cbz	r0, 20023da0 <HAL_NAND_GET_BADBLK+0x3e>
20023d8e:	f89d 300c 	ldrb.w	r3, [sp, #12]
20023d92:	2bff      	cmp	r3, #255	@ 0xff
20023d94:	d0e8      	beq.n	20023d68 <HAL_NAND_GET_BADBLK+0x6>
20023d96:	9803      	ldr	r0, [sp, #12]
20023d98:	2800      	cmp	r0, #0
20023d9a:	bf08      	it	eq
20023d9c:	2001      	moveq	r0, #1
20023d9e:	e7e4      	b.n	20023d6a <HAL_NAND_GET_BADBLK+0x8>
20023da0:	2001      	movs	r0, #1
20023da2:	e7e2      	b.n	20023d6a <HAL_NAND_GET_BADBLK+0x8>

20023da4 <HAL_QSPIEX_WRITE_PAGE>:
20023da4:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
20023da8:	b099      	sub	sp, #100	@ 0x64
20023daa:	4604      	mov	r4, r0
20023dac:	460e      	mov	r6, r1
20023dae:	4691      	mov	r9, r2
20023db0:	f7ff fcfb 	bl	200237aa <flash_handle_valid>
20023db4:	b318      	cbz	r0, 20023dfe <HAL_QSPIEX_WRITE_PAGE+0x5a>
20023db6:	2b00      	cmp	r3, #0
20023db8:	f000 80d7 	beq.w	20023f6a <HAL_QSPIEX_WRITE_PAGE+0x1c6>
20023dbc:	f5b3 7f80 	cmp.w	r3, #256	@ 0x100
20023dc0:	bf28      	it	cs
20023dc2:	f44f 7380 	movcs.w	r3, #256	@ 0x100
20023dc6:	68a1      	ldr	r1, [r4, #8]
20023dc8:	461d      	mov	r5, r3
20023dca:	6962      	ldr	r2, [r4, #20]
20023dcc:	f894 3028 	ldrb.w	r3, [r4, #40]	@ 0x28
20023dd0:	2900      	cmp	r1, #0
20023dd2:	d03b      	beq.n	20023e4c <HAL_QSPIEX_WRITE_PAGE+0xa8>
20023dd4:	f1b2 7f80 	cmp.w	r2, #16777216	@ 0x1000000
20023dd8:	d914      	bls.n	20023e04 <HAL_QSPIEX_WRITE_PAGE+0x60>
20023dda:	2b02      	cmp	r3, #2
20023ddc:	bf14      	ite	ne
20023dde:	2727      	movne	r7, #39	@ 0x27
20023de0:	2728      	moveq	r7, #40	@ 0x28
20023de2:	4639      	mov	r1, r7
20023de4:	4620      	mov	r0, r4
20023de6:	f7ff fa8a 	bl	200232fe <HAL_FLASH_PRE_CMD>
20023dea:	4649      	mov	r1, r9
20023dec:	462b      	mov	r3, r5
20023dee:	2201      	movs	r2, #1
20023df0:	4620      	mov	r0, r4
20023df2:	f7ff fce2 	bl	200237ba <HAL_FLASH_DMA_START>
20023df6:	4601      	mov	r1, r0
20023df8:	b148      	cbz	r0, 20023e0e <HAL_QSPIEX_WRITE_PAGE+0x6a>
20023dfa:	2500      	movs	r5, #0
20023dfc:	4628      	mov	r0, r5
20023dfe:	b019      	add	sp, #100	@ 0x64
20023e00:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
20023e04:	2b02      	cmp	r3, #2
20023e06:	bf14      	ite	ne
20023e08:	2716      	movne	r7, #22
20023e0a:	2717      	moveq	r7, #23
20023e0c:	e7e9      	b.n	20023de2 <HAL_QSPIEX_WRITE_PAGE+0x3e>
20023e0e:	4632      	mov	r2, r6
20023e10:	4620      	mov	r0, r4
20023e12:	f7ff fa9b 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
20023e16:	2101      	movs	r1, #1
20023e18:	4620      	mov	r0, r4
20023e1a:	f7ff f802 	bl	20022e22 <HAL_FLASH_WRITE_DLEN2>
20023e1e:	2301      	movs	r3, #1
20023e20:	4632      	mov	r2, r6
20023e22:	9300      	str	r3, [sp, #0]
20023e24:	4639      	mov	r1, r7
20023e26:	2302      	movs	r3, #2
20023e28:	4620      	mov	r0, r4
20023e2a:	f7ff fac2 	bl	200233b2 <HAL_FLASH_ISSUE_CMD_SEQ>
20023e2e:	2800      	cmp	r0, #0
20023e30:	d1e3      	bne.n	20023dfa <HAL_QSPIEX_WRITE_PAGE+0x56>
20023e32:	f44f 717a 	mov.w	r1, #1000	@ 0x3e8
20023e36:	4620      	mov	r0, r4
20023e38:	f7ff fd0f 	bl	2002385a <HAL_FLASH_DMA_WAIT_DONE>
20023e3c:	2800      	cmp	r0, #0
20023e3e:	d1dc      	bne.n	20023dfa <HAL_QSPIEX_WRITE_PAGE+0x56>
20023e40:	6822      	ldr	r2, [r4, #0]
20023e42:	6813      	ldr	r3, [r2, #0]
20023e44:	f023 0320 	bic.w	r3, r3, #32
20023e48:	6013      	str	r3, [r2, #0]
20023e4a:	e7d7      	b.n	20023dfc <HAL_QSPIEX_WRITE_PAGE+0x58>
20023e4c:	f1b2 7f80 	cmp.w	r2, #16777216	@ 0x1000000
20023e50:	f240 8082 	bls.w	20023f58 <HAL_QSPIEX_WRITE_PAGE+0x1b4>
20023e54:	2b02      	cmp	r3, #2
20023e56:	bf14      	ite	ne
20023e58:	2327      	movne	r3, #39	@ 0x27
20023e5a:	2328      	moveq	r3, #40	@ 0x28
20023e5c:	462f      	mov	r7, r5
20023e5e:	f04f 0800 	mov.w	r8, #0
20023e62:	9303      	str	r3, [sp, #12]
20023e64:	f64f 7afc 	movw	sl, #65532	@ 0xfffc
20023e68:	2f40      	cmp	r7, #64	@ 0x40
20023e6a:	bfd4      	ite	le
20023e6c:	ea0a 0a07 	andle.w	sl, sl, r7
20023e70:	f00a 0a40 	andgt.w	sl, sl, #64	@ 0x40
20023e74:	f1ba 0f00 	cmp.w	sl, #0
20023e78:	d03f      	beq.n	20023efa <HAL_QSPIEX_WRITE_PAGE+0x156>
20023e7a:	2200      	movs	r2, #0
20023e7c:	4620      	mov	r0, r4
20023e7e:	4611      	mov	r1, r2
20023e80:	f7ff fa64 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
20023e84:	eb09 0308 	add.w	r3, r9, r8
20023e88:	f10d 0c20 	add.w	ip, sp, #32
20023e8c:	f103 0e40 	add.w	lr, r3, #64	@ 0x40
20023e90:	4662      	mov	r2, ip
20023e92:	6818      	ldr	r0, [r3, #0]
20023e94:	6859      	ldr	r1, [r3, #4]
20023e96:	3308      	adds	r3, #8
20023e98:	c203      	stmia	r2!, {r0, r1}
20023e9a:	4573      	cmp	r3, lr
20023e9c:	4694      	mov	ip, r2
20023e9e:	d1f7      	bne.n	20023e90 <HAL_QSPIEX_WRITE_PAGE+0xec>
20023ea0:	f04f 0b00 	mov.w	fp, #0
20023ea4:	ea4f 02aa 	mov.w	r2, sl, asr #2
20023ea8:	ab08      	add	r3, sp, #32
20023eaa:	f853 1b04 	ldr.w	r1, [r3], #4
20023eae:	4620      	mov	r0, r4
20023eb0:	9205      	str	r2, [sp, #20]
20023eb2:	9304      	str	r3, [sp, #16]
20023eb4:	f7fe ffa4 	bl	20022e00 <HAL_FLASH_WRITE_WORD>
20023eb8:	9a05      	ldr	r2, [sp, #20]
20023eba:	f10b 0b01 	add.w	fp, fp, #1
20023ebe:	4593      	cmp	fp, r2
20023ec0:	9b04      	ldr	r3, [sp, #16]
20023ec2:	d1f2      	bne.n	20023eaa <HAL_QSPIEX_WRITE_PAGE+0x106>
20023ec4:	4651      	mov	r1, sl
20023ec6:	4620      	mov	r0, r4
20023ec8:	f7fe ffa1 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
20023ecc:	4620      	mov	r0, r4
20023ece:	9903      	ldr	r1, [sp, #12]
20023ed0:	eb06 0208 	add.w	r2, r6, r8
20023ed4:	f7ff fa3a 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
20023ed8:	2101      	movs	r1, #1
20023eda:	4620      	mov	r0, r4
20023edc:	f7fe ff97 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
20023ee0:	2200      	movs	r2, #0
20023ee2:	2102      	movs	r1, #2
20023ee4:	4620      	mov	r0, r4
20023ee6:	f7ff fa31 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
20023eea:	4620      	mov	r0, r4
20023eec:	f7fe ffdc 	bl	20022ea8 <HAL_FLASH_IS_PROG_DONE>
20023ef0:	2800      	cmp	r0, #0
20023ef2:	d0f1      	beq.n	20023ed8 <HAL_QSPIEX_WRITE_PAGE+0x134>
20023ef4:	eba7 070a 	sub.w	r7, r7, sl
20023ef8:	44d0      	add	r8, sl
20023efa:	1e7b      	subs	r3, r7, #1
20023efc:	2b02      	cmp	r3, #2
20023efe:	d830      	bhi.n	20023f62 <HAL_QSPIEX_WRITE_PAGE+0x1be>
20023f00:	6923      	ldr	r3, [r4, #16]
20023f02:	4446      	add	r6, r8
20023f04:	4333      	orrs	r3, r6
20023f06:	681b      	ldr	r3, [r3, #0]
20023f08:	463a      	mov	r2, r7
20023f0a:	eb09 0108 	add.w	r1, r9, r8
20023f0e:	a807      	add	r0, sp, #28
20023f10:	9307      	str	r3, [sp, #28]
20023f12:	f006 fdf9 	bl	2002ab08 <memcpy>
20023f16:	2200      	movs	r2, #0
20023f18:	4620      	mov	r0, r4
20023f1a:	4611      	mov	r1, r2
20023f1c:	f7ff fa16 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
20023f20:	9907      	ldr	r1, [sp, #28]
20023f22:	4620      	mov	r0, r4
20023f24:	f7fe ff6c 	bl	20022e00 <HAL_FLASH_WRITE_WORD>
20023f28:	2104      	movs	r1, #4
20023f2a:	4620      	mov	r0, r4
20023f2c:	f7fe ff6f 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
20023f30:	4632      	mov	r2, r6
20023f32:	4620      	mov	r0, r4
20023f34:	9903      	ldr	r1, [sp, #12]
20023f36:	f7ff fa09 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
20023f3a:	2101      	movs	r1, #1
20023f3c:	4620      	mov	r0, r4
20023f3e:	f7fe ff66 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
20023f42:	2200      	movs	r2, #0
20023f44:	2102      	movs	r1, #2
20023f46:	4620      	mov	r0, r4
20023f48:	f7ff fa00 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
20023f4c:	4620      	mov	r0, r4
20023f4e:	f7fe ffab 	bl	20022ea8 <HAL_FLASH_IS_PROG_DONE>
20023f52:	2800      	cmp	r0, #0
20023f54:	d0f1      	beq.n	20023f3a <HAL_QSPIEX_WRITE_PAGE+0x196>
20023f56:	e751      	b.n	20023dfc <HAL_QSPIEX_WRITE_PAGE+0x58>
20023f58:	2b02      	cmp	r3, #2
20023f5a:	bf14      	ite	ne
20023f5c:	2316      	movne	r3, #22
20023f5e:	2317      	moveq	r3, #23
20023f60:	e77c      	b.n	20023e5c <HAL_QSPIEX_WRITE_PAGE+0xb8>
20023f62:	2f00      	cmp	r7, #0
20023f64:	f73f af7e 	bgt.w	20023e64 <HAL_QSPIEX_WRITE_PAGE+0xc0>
20023f68:	e748      	b.n	20023dfc <HAL_QSPIEX_WRITE_PAGE+0x58>
20023f6a:	4618      	mov	r0, r3
20023f6c:	e747      	b.n	20023dfe <HAL_QSPIEX_WRITE_PAGE+0x5a>

20023f6e <HAL_QSPIEX_SECT_ERASE>:
20023f6e:	b573      	push	{r0, r1, r4, r5, r6, lr}
20023f70:	4604      	mov	r4, r0
20023f72:	460d      	mov	r5, r1
20023f74:	f7ff fc19 	bl	200237aa <flash_handle_valid>
20023f78:	b1e8      	cbz	r0, 20023fb6 <HAL_QSPIEX_SECT_ERASE+0x48>
20023f7a:	6963      	ldr	r3, [r4, #20]
20023f7c:	460a      	mov	r2, r1
20023f7e:	f1b3 7f80 	cmp.w	r3, #16777216	@ 0x1000000
20023f82:	f04f 0100 	mov.w	r1, #0
20023f86:	4620      	mov	r0, r4
20023f88:	bf94      	ite	ls
20023f8a:	261b      	movls	r6, #27
20023f8c:	2629      	movhi	r6, #41	@ 0x29
20023f8e:	f7ff f9dd 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
20023f92:	2101      	movs	r1, #1
20023f94:	4620      	mov	r0, r4
20023f96:	f7fe ff44 	bl	20022e22 <HAL_FLASH_WRITE_DLEN2>
20023f9a:	2301      	movs	r3, #1
20023f9c:	462a      	mov	r2, r5
20023f9e:	9300      	str	r3, [sp, #0]
20023fa0:	4631      	mov	r1, r6
20023fa2:	2302      	movs	r3, #2
20023fa4:	4620      	mov	r0, r4
20023fa6:	f7ff fa04 	bl	200233b2 <HAL_FLASH_ISSUE_CMD_SEQ>
20023faa:	3800      	subs	r0, #0
20023fac:	bf18      	it	ne
20023fae:	2001      	movne	r0, #1
20023fb0:	4240      	negs	r0, r0
20023fb2:	b002      	add	sp, #8
20023fb4:	bd70      	pop	{r4, r5, r6, pc}
20023fb6:	f04f 30ff 	mov.w	r0, #4294967295
20023fba:	e7fa      	b.n	20023fb2 <HAL_QSPIEX_SECT_ERASE+0x44>

20023fbc <HAL_QSPI_GET_SRC_CLK>:
20023fbc:	b508      	push	{r3, lr}
20023fbe:	b1e8      	cbz	r0, 20023ffc <HAL_QSPI_GET_SRC_CLK+0x40>
20023fc0:	6803      	ldr	r3, [r0, #0]
20023fc2:	4a0f      	ldr	r2, [pc, #60]	@ (20024000 <HAL_QSPI_GET_SRC_CLK+0x44>)
20023fc4:	4293      	cmp	r3, r2
20023fc6:	d00c      	beq.n	20023fe2 <HAL_QSPI_GET_SRC_CLK+0x26>
20023fc8:	f502 5280 	add.w	r2, r2, #4096	@ 0x1000
20023fcc:	4293      	cmp	r3, r2
20023fce:	d115      	bne.n	20023ffc <HAL_QSPI_GET_SRC_CLK+0x40>
20023fd0:	2006      	movs	r0, #6
20023fd2:	f001 f861 	bl	20025098 <HAL_RCC_HCPU_GetClockSrc>
20023fd6:	2802      	cmp	r0, #2
20023fd8:	d105      	bne.n	20023fe6 <HAL_QSPI_GET_SRC_CLK+0x2a>
20023fda:	e8bd 4008 	ldmia.w	sp!, {r3, lr}
20023fde:	f001 b89f 	b.w	20025120 <HAL_RCC_HCPU_GetDLL2Freq>
20023fe2:	2004      	movs	r0, #4
20023fe4:	e7f5      	b.n	20023fd2 <HAL_QSPI_GET_SRC_CLK+0x16>
20023fe6:	2803      	cmp	r0, #3
20023fe8:	d103      	bne.n	20023ff2 <HAL_QSPI_GET_SRC_CLK+0x36>
20023fea:	e8bd 4008 	ldmia.w	sp!, {r3, lr}
20023fee:	f001 b89a 	b.w	20025126 <HAL_RCC_HCPU_GetDLL3Freq>
20023ff2:	2001      	movs	r0, #1
20023ff4:	e8bd 4008 	ldmia.w	sp!, {r3, lr}
20023ff8:	f001 b8fa 	b.w	200251f0 <HAL_RCC_GetSysCLKFreq>
20023ffc:	2000      	movs	r0, #0
20023ffe:	bd08      	pop	{r3, pc}
20024000:	50041000 	.word	0x50041000

20024004 <HAL_QSPI_GET_CLK>:
20024004:	b538      	push	{r3, r4, r5, lr}
20024006:	4605      	mov	r5, r0
20024008:	b908      	cbnz	r0, 2002400e <HAL_QSPI_GET_CLK+0xa>
2002400a:	2000      	movs	r0, #0
2002400c:	bd38      	pop	{r3, r4, r5, pc}
2002400e:	f7fe ff63 	bl	20022ed8 <HAL_FLASH_GET_DIV>
20024012:	4604      	mov	r4, r0
20024014:	2800      	cmp	r0, #0
20024016:	d0f8      	beq.n	2002400a <HAL_QSPI_GET_CLK+0x6>
20024018:	4628      	mov	r0, r5
2002401a:	f7ff ffcf 	bl	20023fbc <HAL_QSPI_GET_SRC_CLK>
2002401e:	fbb0 f0f4 	udiv	r0, r0, r4
20024022:	e7f3      	b.n	2002400c <HAL_QSPI_GET_CLK+0x8>

20024024 <HAL_QSPI_READ_ID>:
20024024:	b138      	cbz	r0, 20024036 <HAL_QSPI_READ_ID+0x12>
20024026:	f890 302b 	ldrb.w	r3, [r0, #43]	@ 0x2b
2002402a:	b113      	cbz	r3, 20024032 <HAL_QSPI_READ_ID+0xe>
2002402c:	2100      	movs	r1, #0
2002402e:	f7ff bc60 	b.w	200238f2 <nand_read_id>
20024032:	f7ff bae0 	b.w	200235f6 <HAL_FLASH_GET_NOR_ID>
20024036:	20ff      	movs	r0, #255	@ 0xff
20024038:	4770      	bx	lr

2002403a <HAL_NOR_CFG_DTR>:
2002403a:	b57f      	push	{r0, r1, r2, r3, r4, r5, r6, lr}
2002403c:	4604      	mov	r4, r0
2002403e:	460a      	mov	r2, r1
20024040:	b351      	cbz	r1, 20024098 <HAL_NOR_CFG_DTR+0x5e>
20024042:	68c5      	ldr	r5, [r0, #12]
20024044:	f895 31ff 	ldrb.w	r3, [r5, #511]	@ 0x1ff
20024048:	2b00      	cmp	r3, #0
2002404a:	d03b      	beq.n	200240c4 <HAL_NOR_CFG_DTR+0x8a>
2002404c:	f890 3028 	ldrb.w	r3, [r0, #40]	@ 0x28
20024050:	b3c3      	cbz	r3, 200240c4 <HAL_NOR_CFG_DTR+0x8a>
20024052:	f995 6207 	ldrsb.w	r6, [r5, #519]	@ 0x207
20024056:	f995 2202 	ldrsb.w	r2, [r5, #514]	@ 0x202
2002405a:	f995 3203 	ldrsb.w	r3, [r5, #515]	@ 0x203
2002405e:	f995 1201 	ldrsb.w	r1, [r5, #513]	@ 0x201
20024062:	9603      	str	r6, [sp, #12]
20024064:	f995 6206 	ldrsb.w	r6, [r5, #518]	@ 0x206
20024068:	9602      	str	r6, [sp, #8]
2002406a:	f995 6205 	ldrsb.w	r6, [r5, #517]	@ 0x205
2002406e:	9601      	str	r6, [sp, #4]
20024070:	f995 5204 	ldrsb.w	r5, [r5, #516]	@ 0x204
20024074:	9500      	str	r5, [sp, #0]
20024076:	f7fe fe7d 	bl	20022d74 <HAL_FLASH_CFG_AHB_RCMD>
2002407a:	68e3      	ldr	r3, [r4, #12]
2002407c:	4620      	mov	r0, r4
2002407e:	f893 11ff 	ldrb.w	r1, [r3, #511]	@ 0x1ff
20024082:	f7fe fe6c 	bl	20022d5e <HAL_FLASH_SET_AHB_RCMD>
20024086:	2101      	movs	r1, #1
20024088:	4620      	mov	r0, r4
2002408a:	f894 202d 	ldrb.w	r2, [r4, #45]	@ 0x2d
2002408e:	f7ff f87d 	bl	2002318c <HAL_MPI_CFG_DTR>
20024092:	2000      	movs	r0, #0
20024094:	b004      	add	sp, #16
20024096:	bd70      	pop	{r4, r5, r6, pc}
20024098:	f7ff f878 	bl	2002318c <HAL_MPI_CFG_DTR>
2002409c:	6963      	ldr	r3, [r4, #20]
2002409e:	f894 1028 	ldrb.w	r1, [r4, #40]	@ 0x28
200240a2:	f1b3 7f80 	cmp.w	r3, #16777216	@ 0x1000000
200240a6:	d906      	bls.n	200240b6 <HAL_NOR_CFG_DTR+0x7c>
200240a8:	b919      	cbnz	r1, 200240b2 <HAL_NOR_CFG_DTR+0x78>
200240aa:	4620      	mov	r0, r4
200240ac:	f7ff f8ea 	bl	20023284 <HAL_FLASH_CONFIG_FULL_AHB_READ>
200240b0:	e7ef      	b.n	20024092 <HAL_NOR_CFG_DTR+0x58>
200240b2:	2101      	movs	r1, #1
200240b4:	e7f9      	b.n	200240aa <HAL_NOR_CFG_DTR+0x70>
200240b6:	b919      	cbnz	r1, 200240c0 <HAL_NOR_CFG_DTR+0x86>
200240b8:	4620      	mov	r0, r4
200240ba:	f7ff f89f 	bl	200231fc <HAL_FLASH_CONFIG_AHB_READ>
200240be:	e7e8      	b.n	20024092 <HAL_NOR_CFG_DTR+0x58>
200240c0:	2101      	movs	r1, #1
200240c2:	e7f9      	b.n	200240b8 <HAL_NOR_CFG_DTR+0x7e>
200240c4:	2001      	movs	r0, #1
200240c6:	e7e5      	b.n	20024094 <HAL_NOR_CFG_DTR+0x5a>

200240c8 <HAL_NOR_DTR_CAL>:
200240c8:	b510      	push	{r4, lr}
200240ca:	4604      	mov	r4, r0
200240cc:	b1f0      	cbz	r0, 2002410c <HAL_NOR_DTR_CAL+0x44>
200240ce:	6802      	ldr	r2, [r0, #0]
200240d0:	2014      	movs	r0, #20
200240d2:	f8d2 3094 	ldr.w	r3, [r2, #148]	@ 0x94
200240d6:	f043 4300 	orr.w	r3, r3, #2147483648	@ 0x80000000
200240da:	f8c2 3094 	str.w	r3, [r2, #148]	@ 0x94
200240de:	f7fe f880 	bl	200221e2 <HAL_Delay_us>
200240e2:	6823      	ldr	r3, [r4, #0]
200240e4:	f8d3 2094 	ldr.w	r2, [r3, #148]	@ 0x94
200240e8:	05d2      	lsls	r2, r2, #23
200240ea:	d5fb      	bpl.n	200240e4 <HAL_NOR_DTR_CAL+0x1c>
200240ec:	f8d3 0094 	ldr.w	r0, [r3, #148]	@ 0x94
200240f0:	f8d3 2094 	ldr.w	r2, [r3, #148]	@ 0x94
200240f4:	b2c0      	uxtb	r0, r0
200240f6:	f022 4200 	bic.w	r2, r2, #2147483648	@ 0x80000000
200240fa:	f8c3 2094 	str.w	r2, [r3, #148]	@ 0x94
200240fe:	f894 302d 	ldrb.w	r3, [r4, #45]	@ 0x2d
20024102:	f023 037f 	bic.w	r3, r3, #127	@ 0x7f
20024106:	4303      	orrs	r3, r0
20024108:	f884 302d 	strb.w	r3, [r4, #45]	@ 0x2d
2002410c:	bd10      	pop	{r4, pc}
	...

20024110 <HAL_FLASH_Init>:
20024110:	e92d 43f0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, lr}
20024114:	460e      	mov	r6, r1
20024116:	4690      	mov	r8, r2
20024118:	461f      	mov	r7, r3
2002411a:	4604      	mov	r4, r0
2002411c:	b087      	sub	sp, #28
2002411e:	2800      	cmp	r0, #0
20024120:	f000 80e5 	beq.w	200242ee <HAL_FLASH_Init+0x1de>
20024124:	2900      	cmp	r1, #0
20024126:	f000 80e2 	beq.w	200242ee <HAL_FLASH_Init+0x1de>
2002412a:	f7fe fdf7 	bl	20022d1c <HAL_QSPI_Init>
2002412e:	6820      	ldr	r0, [r4, #0]
20024130:	f7ff fb41 	bl	200237b6 <HAL_GET_FLASH_MID>
20024134:	6933      	ldr	r3, [r6, #16]
20024136:	2100      	movs	r1, #0
20024138:	f884 3044 	strb.w	r3, [r4, #68]	@ 0x44
2002413c:	68b3      	ldr	r3, [r6, #8]
2002413e:	4605      	mov	r5, r0
20024140:	64a3      	str	r3, [r4, #72]	@ 0x48
20024142:	68f3      	ldr	r3, [r6, #12]
20024144:	f884 102c 	strb.w	r1, [r4, #44]	@ 0x2c
20024148:	051b      	lsls	r3, r3, #20
2002414a:	64e3      	str	r3, [r4, #76]	@ 0x4c
2002414c:	2302      	movs	r3, #2
2002414e:	f884 3046 	strb.w	r3, [r4, #70]	@ 0x46
20024152:	6933      	ldr	r3, [r6, #16]
20024154:	f8c4 8008 	str.w	r8, [r4, #8]
20024158:	1e5a      	subs	r2, r3, #1
2002415a:	4253      	negs	r3, r2
2002415c:	4153      	adcs	r3, r2
2002415e:	f884 302b 	strb.w	r3, [r4, #43]	@ 0x2b
20024162:	f1b8 0f00 	cmp.w	r8, #0
20024166:	d058      	beq.n	2002421a <HAL_FLASH_Init+0x10a>
20024168:	2f00      	cmp	r7, #0
2002416a:	d056      	beq.n	2002421a <HAL_FLASH_Init+0x10a>
2002416c:	683b      	ldr	r3, [r7, #0]
2002416e:	f8c8 3000 	str.w	r3, [r8]
20024172:	68a3      	ldr	r3, [r4, #8]
20024174:	68fa      	ldr	r2, [r7, #12]
20024176:	605a      	str	r2, [r3, #4]
20024178:	2210      	movs	r2, #16
2002417a:	68a3      	ldr	r3, [r4, #8]
2002417c:	609a      	str	r2, [r3, #8]
2002417e:	2280      	movs	r2, #128	@ 0x80
20024180:	68a3      	ldr	r3, [r4, #8]
20024182:	60d9      	str	r1, [r3, #12]
20024184:	68a3      	ldr	r3, [r4, #8]
20024186:	611a      	str	r2, [r3, #16]
20024188:	f44f 5280 	mov.w	r2, #4096	@ 0x1000
2002418c:	68a3      	ldr	r3, [r4, #8]
2002418e:	6159      	str	r1, [r3, #20]
20024190:	68a3      	ldr	r3, [r4, #8]
20024192:	6199      	str	r1, [r3, #24]
20024194:	68a3      	ldr	r3, [r4, #8]
20024196:	61d9      	str	r1, [r3, #28]
20024198:	68a3      	ldr	r3, [r4, #8]
2002419a:	621a      	str	r2, [r3, #32]
2002419c:	68a3      	ldr	r3, [r4, #8]
2002419e:	6259      	str	r1, [r3, #36]	@ 0x24
200241a0:	b1c0      	cbz	r0, 200241d4 <HAL_FLASH_Init+0xc4>
200241a2:	f06f 437f 	mvn.w	r3, #4278190080	@ 0xff000000
200241a6:	4298      	cmp	r0, r3
200241a8:	d014      	beq.n	200241d4 <HAL_FLASH_Init+0xc4>
200241aa:	2701      	movs	r7, #1
200241ac:	f894 302b 	ldrb.w	r3, [r4, #43]	@ 0x2b
200241b0:	2b00      	cmp	r3, #0
200241b2:	d13d      	bne.n	20024230 <HAL_FLASH_Init+0x120>
200241b4:	2f00      	cmp	r7, #0
200241b6:	d15a      	bne.n	2002426e <HAL_FLASH_Init+0x15e>
200241b8:	4620      	mov	r0, r4
200241ba:	f7ff fad6 	bl	2002376a <HAL_FLASH_RELEASE_DPD>
200241be:	4638      	mov	r0, r7
200241c0:	f7fe f80f 	bl	200221e2 <HAL_Delay_us>
200241c4:	2032      	movs	r0, #50	@ 0x32
200241c6:	f7fe f80c 	bl	200221e2 <HAL_Delay_us>
200241ca:	4620      	mov	r0, r4
200241cc:	f7ff ff2a 	bl	20024024 <HAL_QSPI_READ_ID>
200241d0:	4605      	mov	r5, r0
200241d2:	e04c      	b.n	2002426e <HAL_FLASH_Init+0x15e>
200241d4:	2101      	movs	r1, #1
200241d6:	4620      	mov	r0, r4
200241d8:	f7fe fe73 	bl	20022ec2 <HAL_FLASH_SET_TXSLOT>
200241dc:	4bb3      	ldr	r3, [pc, #716]	@ (200244ac <HAL_FLASH_Init+0x39c>)
200241de:	69a2      	ldr	r2, [r4, #24]
200241e0:	4620      	mov	r0, r4
200241e2:	429a      	cmp	r2, r3
200241e4:	f04f 0200 	mov.w	r2, #0
200241e8:	bf8c      	ite	hi
200241ea:	2101      	movhi	r1, #1
200241ec:	4611      	movls	r1, r2
200241ee:	f7ff faad 	bl	2002374c <HAL_QSPI_SET_CLK_INV>
200241f2:	4620      	mov	r0, r4
200241f4:	f89d 1038 	ldrb.w	r1, [sp, #56]	@ 0x38
200241f8:	f7fe fe6a 	bl	20022ed0 <HAL_FLASH_SET_CLK_rom>
200241fc:	f894 3045 	ldrb.w	r3, [r4, #69]	@ 0x45
20024200:	b12b      	cbz	r3, 2002420e <HAL_FLASH_Init+0xfe>
20024202:	2b01      	cmp	r3, #1
20024204:	d110      	bne.n	20024228 <HAL_FLASH_Init+0x118>
20024206:	2100      	movs	r1, #0
20024208:	4620      	mov	r0, r4
2002420a:	f7fe ff79 	bl	20023100 <HAL_FLASH_SET_DUAL_MODE>
2002420e:	2101      	movs	r1, #1
20024210:	4620      	mov	r0, r4
20024212:	f7fe ff02 	bl	2002301a <HAL_FLASH_ENABLE_QSPI>
20024216:	2700      	movs	r7, #0
20024218:	e7c8      	b.n	200241ac <HAL_FLASH_Init+0x9c>
2002421a:	2d00      	cmp	r5, #0
2002421c:	d0de      	beq.n	200241dc <HAL_FLASH_Init+0xcc>
2002421e:	f06f 437f 	mvn.w	r3, #4278190080	@ 0xff000000
20024222:	429d      	cmp	r5, r3
20024224:	d1c1      	bne.n	200241aa <HAL_FLASH_Init+0x9a>
20024226:	e7d9      	b.n	200241dc <HAL_FLASH_Init+0xcc>
20024228:	2b02      	cmp	r3, #2
2002422a:	d1f0      	bne.n	2002420e <HAL_FLASH_Init+0xfe>
2002422c:	2101      	movs	r1, #1
2002422e:	e7eb      	b.n	20024208 <HAL_FLASH_Init+0xf8>
20024230:	6822      	ldr	r2, [r4, #0]
20024232:	2600      	movs	r6, #0
20024234:	6893      	ldr	r3, [r2, #8]
20024236:	4631      	mov	r1, r6
20024238:	f043 7370 	orr.w	r3, r3, #62914560	@ 0x3c00000
2002423c:	6093      	str	r3, [r2, #8]
2002423e:	2301      	movs	r3, #1
20024240:	4632      	mov	r2, r6
20024242:	4620      	mov	r0, r4
20024244:	e9cd 6303 	strd	r6, r3, [sp, #12]
20024248:	e9cd 6601 	strd	r6, r6, [sp, #4]
2002424c:	4633      	mov	r3, r6
2002424e:	9600      	str	r6, [sp, #0]
20024250:	f7fe fe47 	bl	20022ee2 <HAL_FLASH_MANUAL_CMD>
20024254:	4632      	mov	r2, r6
20024256:	21ff      	movs	r1, #255	@ 0xff
20024258:	4620      	mov	r0, r4
2002425a:	f7fe fdfd 	bl	20022e58 <HAL_FLASH_SET_CMD>
2002425e:	4630      	mov	r0, r6
20024260:	f7fd ffbf 	bl	200221e2 <HAL_Delay_us>
20024264:	20c8      	movs	r0, #200	@ 0xc8
20024266:	f7fd ffbc 	bl	200221e2 <HAL_Delay_us>
2002426a:	2f00      	cmp	r7, #0
2002426c:	d0ad      	beq.n	200241ca <HAL_FLASH_Init+0xba>
2002426e:	f894 302b 	ldrb.w	r3, [r4, #43]	@ 0x2b
20024272:	b2ee      	uxtb	r6, r5
20024274:	f3c5 2807 	ubfx	r8, r5, #8, #8
20024278:	6425      	str	r5, [r4, #64]	@ 0x40
2002427a:	f3c5 4507 	ubfx	r5, r5, #16, #8
2002427e:	4642      	mov	r2, r8
20024280:	4629      	mov	r1, r5
20024282:	4630      	mov	r0, r6
20024284:	b3ab      	cbz	r3, 200242f2 <HAL_FLASH_Init+0x1e2>
20024286:	f001 f9f1 	bl	2002566c <spi_nand_get_cmd_by_id>
2002428a:	60e0      	str	r0, [r4, #12]
2002428c:	bba0      	cbnz	r0, 200242f8 <HAL_FLASH_Init+0x1e8>
2002428e:	f894 302b 	ldrb.w	r3, [r4, #43]	@ 0x2b
20024292:	b32b      	cbz	r3, 200242e0 <HAL_FLASH_Init+0x1d0>
20024294:	2108      	movs	r1, #8
20024296:	4620      	mov	r0, r4
20024298:	f7ff fb2b 	bl	200238f2 <nand_read_id>
2002429c:	f3c0 2807 	ubfx	r8, r0, #8, #8
200242a0:	f3c0 4507 	ubfx	r5, r0, #16, #8
200242a4:	b2c6      	uxtb	r6, r0
200242a6:	6420      	str	r0, [r4, #64]	@ 0x40
200242a8:	4642      	mov	r2, r8
200242aa:	4629      	mov	r1, r5
200242ac:	4630      	mov	r0, r6
200242ae:	f001 f9dd 	bl	2002566c <spi_nand_get_cmd_by_id>
200242b2:	60e0      	str	r0, [r4, #12]
200242b4:	bb00      	cbnz	r0, 200242f8 <HAL_FLASH_Init+0x1e8>
200242b6:	210f      	movs	r1, #15
200242b8:	4620      	mov	r0, r4
200242ba:	f7ff fb1a 	bl	200238f2 <nand_read_id>
200242be:	f3c0 2807 	ubfx	r8, r0, #8, #8
200242c2:	f3c0 4507 	ubfx	r5, r0, #16, #8
200242c6:	b2c6      	uxtb	r6, r0
200242c8:	6420      	str	r0, [r4, #64]	@ 0x40
200242ca:	4642      	mov	r2, r8
200242cc:	4629      	mov	r1, r5
200242ce:	4630      	mov	r0, r6
200242d0:	f001 f9cc 	bl	2002566c <spi_nand_get_cmd_by_id>
200242d4:	60e0      	str	r0, [r4, #12]
200242d6:	b978      	cbnz	r0, 200242f8 <HAL_FLASH_Init+0x1e8>
200242d8:	f001 f9e0 	bl	2002569c <spi_nand_get_default_ctable>
200242dc:	60e0      	str	r0, [r4, #12]
200242de:	b958      	cbnz	r0, 200242f8 <HAL_FLASH_Init+0x1e8>
200242e0:	2100      	movs	r1, #0
200242e2:	4620      	mov	r0, r4
200242e4:	f7fe fe99 	bl	2002301a <HAL_FLASH_ENABLE_QSPI>
200242e8:	2300      	movs	r3, #0
200242ea:	e9c4 3312 	strd	r3, r3, [r4, #72]	@ 0x48
200242ee:	2001      	movs	r0, #1
200242f0:	e053      	b.n	2002439a <HAL_FLASH_Init+0x28a>
200242f2:	f001 f95d 	bl	200255b0 <spi_flash_get_cmd_by_id>
200242f6:	e7c8      	b.n	2002428a <HAL_FLASH_Init+0x17a>
200242f8:	f894 302b 	ldrb.w	r3, [r4, #43]	@ 0x2b
200242fc:	4642      	mov	r2, r8
200242fe:	4629      	mov	r1, r5
20024300:	4630      	mov	r0, r6
20024302:	2b00      	cmp	r3, #0
20024304:	d04c      	beq.n	200243a0 <HAL_FLASH_Init+0x290>
20024306:	f001 f9d7 	bl	200256b8 <spi_nand_get_size_by_id>
2002430a:	4642      	mov	r2, r8
2002430c:	4629      	mov	r1, r5
2002430e:	4681      	mov	r9, r0
20024310:	4630      	mov	r0, r6
20024312:	f001 f9db 	bl	200256cc <spi_nand_get_plane_select_flag>
20024316:	4642      	mov	r2, r8
20024318:	4629      	mov	r1, r5
2002431a:	f884 002f 	strb.w	r0, [r4, #47]	@ 0x2f
2002431e:	4630      	mov	r0, r6
20024320:	f001 f9dd 	bl	200256de <spi_nand_get_big_page_flag>
20024324:	4642      	mov	r2, r8
20024326:	4629      	mov	r1, r5
20024328:	f884 002c 	strb.w	r0, [r4, #44]	@ 0x2c
2002432c:	4630      	mov	r0, r6
2002432e:	f001 f9df 	bl	200256f0 <spi_nand_get_ecc_mode>
20024332:	f894 302c 	ldrb.w	r3, [r4, #44]	@ 0x2c
20024336:	4642      	mov	r2, r8
20024338:	ea43 1300 	orr.w	r3, r3, r0, lsl #4
2002433c:	4629      	mov	r1, r5
2002433e:	4630      	mov	r0, r6
20024340:	f884 302c 	strb.w	r3, [r4, #44]	@ 0x2c
20024344:	f001 f9a4 	bl	20025690 <spi_nand_get_ext_cfg_by_id>
20024348:	63e0      	str	r0, [r4, #60]	@ 0x3c
2002434a:	f1b9 0f00 	cmp.w	r9, #0
2002434e:	d003      	beq.n	20024358 <HAL_FLASH_Init+0x248>
20024350:	f8c4 904c 	str.w	r9, [r4, #76]	@ 0x4c
20024354:	f8c4 9014 	str.w	r9, [r4, #20]
20024358:	f894 302b 	ldrb.w	r3, [r4, #43]	@ 0x2b
2002435c:	2b00      	cmp	r3, #0
2002435e:	f040 8084 	bne.w	2002446a <HAL_FLASH_Init+0x35a>
20024362:	2f00      	cmp	r7, #0
20024364:	d17e      	bne.n	20024464 <HAL_FLASH_Init+0x354>
20024366:	4620      	mov	r0, r4
20024368:	f7ff f960 	bl	2002362c <HAL_FLASH_CLR_PROTECT>
2002436c:	6963      	ldr	r3, [r4, #20]
2002436e:	f1b3 7f80 	cmp.w	r3, #16777216	@ 0x1000000
20024372:	d948      	bls.n	20024406 <HAL_FLASH_Init+0x2f6>
20024374:	463a      	mov	r2, r7
20024376:	2121      	movs	r1, #33	@ 0x21
20024378:	4620      	mov	r0, r4
2002437a:	f7fe ffe7 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
2002437e:	f894 3028 	ldrb.w	r3, [r4, #40]	@ 0x28
20024382:	bb0b      	cbnz	r3, 200243c8 <HAL_FLASH_Init+0x2b8>
20024384:	4639      	mov	r1, r7
20024386:	4620      	mov	r0, r4
20024388:	f884 702e 	strb.w	r7, [r4, #46]	@ 0x2e
2002438c:	f7ff f928 	bl	200235e0 <HAL_FLASH_FADDR_SET_QSPI>
20024390:	2107      	movs	r1, #7
20024392:	4620      	mov	r0, r4
20024394:	f7fe fe9c 	bl	200230d0 <HAL_FLASH_SET_ROW_BOUNDARY>
20024398:	2000      	movs	r0, #0
2002439a:	b007      	add	sp, #28
2002439c:	e8bd 83f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, pc}
200243a0:	f001 f91a 	bl	200255d8 <spi_flash_get_size_by_id>
200243a4:	4642      	mov	r2, r8
200243a6:	4629      	mov	r1, r5
200243a8:	4681      	mov	r9, r0
200243aa:	4630      	mov	r0, r6
200243ac:	f001 f928 	bl	20025600 <spi_flash_get_otp_base>
200243b0:	4642      	mov	r2, r8
200243b2:	63a0      	str	r0, [r4, #56]	@ 0x38
200243b4:	4629      	mov	r1, r5
200243b6:	4630      	mov	r0, r6
200243b8:	f001 f8d1 	bl	2002555e <spi_nor_get_ext_cfg_by_id>
200243bc:	63e0      	str	r0, [r4, #60]	@ 0x3c
200243be:	2800      	cmp	r0, #0
200243c0:	d0c3      	beq.n	2002434a <HAL_FLASH_Init+0x23a>
200243c2:	6803      	ldr	r3, [r0, #0]
200243c4:	63a3      	str	r3, [r4, #56]	@ 0x38
200243c6:	e7c0      	b.n	2002434a <HAL_FLASH_Init+0x23a>
200243c8:	2101      	movs	r1, #1
200243ca:	4620      	mov	r0, r4
200243cc:	f7ff f908 	bl	200235e0 <HAL_FLASH_FADDR_SET_QSPI>
200243d0:	f894 902e 	ldrb.w	r9, [r4, #46]	@ 0x2e
200243d4:	f1b9 0f01 	cmp.w	r9, #1
200243d8:	d1da      	bne.n	20024390 <HAL_FLASH_Init+0x280>
200243da:	4642      	mov	r2, r8
200243dc:	4629      	mov	r1, r5
200243de:	4630      	mov	r0, r6
200243e0:	f001 f904 	bl	200255ec <spi_flash_is_support_dtr>
200243e4:	b138      	cbz	r0, 200243f6 <HAL_FLASH_Init+0x2e6>
200243e6:	4620      	mov	r0, r4
200243e8:	f7ff fe6e 	bl	200240c8 <HAL_NOR_DTR_CAL>
200243ec:	4649      	mov	r1, r9
200243ee:	4620      	mov	r0, r4
200243f0:	f7ff fe23 	bl	2002403a <HAL_NOR_CFG_DTR>
200243f4:	e7cc      	b.n	20024390 <HAL_FLASH_Init+0x280>
200243f6:	463a      	mov	r2, r7
200243f8:	4639      	mov	r1, r7
200243fa:	4620      	mov	r0, r4
200243fc:	f7fe fec6 	bl	2002318c <HAL_MPI_CFG_DTR>
20024400:	f884 702e 	strb.w	r7, [r4, #46]	@ 0x2e
20024404:	e7c4      	b.n	20024390 <HAL_FLASH_Init+0x280>
20024406:	f894 3028 	ldrb.w	r3, [r4, #40]	@ 0x28
2002440a:	b933      	cbnz	r3, 2002441a <HAL_FLASH_Init+0x30a>
2002440c:	4639      	mov	r1, r7
2002440e:	4620      	mov	r0, r4
20024410:	f884 702e 	strb.w	r7, [r4, #46]	@ 0x2e
20024414:	f7ff f8d9 	bl	200235ca <HAL_FLASH_SET_QUAL_SPI>
20024418:	e7be      	b.n	20024398 <HAL_FLASH_Init+0x288>
2002441a:	2101      	movs	r1, #1
2002441c:	4620      	mov	r0, r4
2002441e:	f7ff f8d4 	bl	200235ca <HAL_FLASH_SET_QUAL_SPI>
20024422:	f894 902e 	ldrb.w	r9, [r4, #46]	@ 0x2e
20024426:	f1b9 0f01 	cmp.w	r9, #1
2002442a:	d115      	bne.n	20024458 <HAL_FLASH_Init+0x348>
2002442c:	4642      	mov	r2, r8
2002442e:	4629      	mov	r1, r5
20024430:	4630      	mov	r0, r6
20024432:	f001 f8db 	bl	200255ec <spi_flash_is_support_dtr>
20024436:	b138      	cbz	r0, 20024448 <HAL_FLASH_Init+0x338>
20024438:	4620      	mov	r0, r4
2002443a:	f7ff fe45 	bl	200240c8 <HAL_NOR_DTR_CAL>
2002443e:	4649      	mov	r1, r9
20024440:	4620      	mov	r0, r4
20024442:	f7ff fdfa 	bl	2002403a <HAL_NOR_CFG_DTR>
20024446:	e7a7      	b.n	20024398 <HAL_FLASH_Init+0x288>
20024448:	463a      	mov	r2, r7
2002444a:	4639      	mov	r1, r7
2002444c:	4620      	mov	r0, r4
2002444e:	f7fe fe9d 	bl	2002318c <HAL_MPI_CFG_DTR>
20024452:	f884 702e 	strb.w	r7, [r4, #46]	@ 0x2e
20024456:	e79f      	b.n	20024398 <HAL_FLASH_Init+0x288>
20024458:	463a      	mov	r2, r7
2002445a:	4639      	mov	r1, r7
2002445c:	4620      	mov	r0, r4
2002445e:	f7fe fe95 	bl	2002318c <HAL_MPI_CFG_DTR>
20024462:	e799      	b.n	20024398 <HAL_FLASH_Init+0x288>
20024464:	f884 302e 	strb.w	r3, [r4, #46]	@ 0x2e
20024468:	e796      	b.n	20024398 <HAL_FLASH_Init+0x288>
2002446a:	2101      	movs	r1, #1
2002446c:	4620      	mov	r0, r4
2002446e:	f7fe fcce 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
20024472:	68e3      	ldr	r3, [r4, #12]
20024474:	2102      	movs	r1, #2
20024476:	791a      	ldrb	r2, [r3, #4]
20024478:	4620      	mov	r0, r4
2002447a:	f7fe ff67 	bl	2002334c <HAL_FLASH_ISSUE_CMD>
2002447e:	4620      	mov	r0, r4
20024480:	f7fe fd1b 	bl	20022eba <HAL_FLASH_READ32>
20024484:	4605      	mov	r5, r0
20024486:	200a      	movs	r0, #10
20024488:	f7fd feab 	bl	200221e2 <HAL_Delay_us>
2002448c:	07eb      	lsls	r3, r5, #31
2002448e:	d4ec      	bmi.n	2002446a <HAL_FLASH_Init+0x35a>
20024490:	4631      	mov	r1, r6
20024492:	4620      	mov	r0, r4
20024494:	f7ff fb79 	bl	20023b8a <nand_clear_status>
20024498:	f894 3028 	ldrb.w	r3, [r4, #40]	@ 0x28
2002449c:	2b02      	cmp	r3, #2
2002449e:	f47f af7b 	bne.w	20024398 <HAL_FLASH_Init+0x288>
200244a2:	2101      	movs	r1, #1
200244a4:	4620      	mov	r0, r4
200244a6:	f7ff fb3f 	bl	20023b28 <HAL_NAND_EN_QUAL>
200244aa:	e775      	b.n	20024398 <HAL_FLASH_Init+0x288>
200244ac:	05f5e100 	.word	0x05f5e100

200244b0 <HAL_MPI_OPSRAM_CAL_DELAY>:
200244b0:	b570      	push	{r4, r5, r6, lr}
200244b2:	460e      	mov	r6, r1
200244b4:	4615      	mov	r5, r2
200244b6:	4604      	mov	r4, r0
200244b8:	b358      	cbz	r0, 20024512 <HAL_MPI_OPSRAM_CAL_DELAY+0x62>
200244ba:	2202      	movs	r2, #2
200244bc:	6803      	ldr	r3, [r0, #0]
200244be:	60da      	str	r2, [r3, #12]
200244c0:	6802      	ldr	r2, [r0, #0]
200244c2:	6d93      	ldr	r3, [r2, #88]	@ 0x58
200244c4:	f023 7300 	bic.w	r3, r3, #33554432	@ 0x2000000
200244c8:	6593      	str	r3, [r2, #88]	@ 0x58
200244ca:	6802      	ldr	r2, [r0, #0]
200244cc:	2000      	movs	r0, #0
200244ce:	f8d2 3094 	ldr.w	r3, [r2, #148]	@ 0x94
200244d2:	f043 4300 	orr.w	r3, r3, #2147483648	@ 0x80000000
200244d6:	f8c2 3094 	str.w	r3, [r2, #148]	@ 0x94
200244da:	f7fd fe82 	bl	200221e2 <HAL_Delay_us>
200244de:	2014      	movs	r0, #20
200244e0:	f7fd fe7f 	bl	200221e2 <HAL_Delay_us>
200244e4:	6820      	ldr	r0, [r4, #0]
200244e6:	f8d0 3094 	ldr.w	r3, [r0, #148]	@ 0x94
200244ea:	05db      	lsls	r3, r3, #23
200244ec:	d5fb      	bpl.n	200244e6 <HAL_MPI_OPSRAM_CAL_DELAY+0x36>
200244ee:	f8d0 3094 	ldr.w	r3, [r0, #148]	@ 0x94
200244f2:	f8d0 2094 	ldr.w	r2, [r0, #148]	@ 0x94
200244f6:	b2db      	uxtb	r3, r3
200244f8:	f022 4200 	bic.w	r2, r2, #2147483648	@ 0x80000000
200244fc:	f8c0 2094 	str.w	r2, [r0, #148]	@ 0x94
20024500:	1e5a      	subs	r2, r3, #1
20024502:	7032      	strb	r2, [r6, #0]
20024504:	2201      	movs	r2, #1
20024506:	2000      	movs	r0, #0
20024508:	3b04      	subs	r3, #4
2002450a:	702b      	strb	r3, [r5, #0]
2002450c:	6823      	ldr	r3, [r4, #0]
2002450e:	60da      	str	r2, [r3, #12]
20024510:	bd70      	pop	{r4, r5, r6, pc}
20024512:	2001      	movs	r0, #1
20024514:	e7fc      	b.n	20024510 <HAL_MPI_OPSRAM_CAL_DELAY+0x60>
	...

20024518 <HAL_SPI_PSRAM_Init>:
20024518:	b537      	push	{r0, r1, r2, r4, r5, lr}
2002451a:	4614      	mov	r4, r2
2002451c:	4605      	mov	r5, r0
2002451e:	2800      	cmp	r0, #0
20024520:	d043      	beq.n	200245aa <HAL_SPI_PSRAM_Init+0x92>
20024522:	2900      	cmp	r1, #0
20024524:	d041      	beq.n	200245aa <HAL_SPI_PSRAM_Init+0x92>
20024526:	f7fe fbf9 	bl	20022d1c <HAL_QSPI_Init>
2002452a:	4628      	mov	r0, r5
2002452c:	b2e1      	uxtb	r1, r4
2002452e:	f7fe fccf 	bl	20022ed0 <HAL_FLASH_SET_CLK_rom>
20024532:	4628      	mov	r0, r5
20024534:	f7ff fd66 	bl	20024004 <HAL_QSPI_GET_CLK>
20024538:	4b1d      	ldr	r3, [pc, #116]	@ (200245b0 <HAL_SPI_PSRAM_Init+0x98>)
2002453a:	4298      	cmp	r0, r3
2002453c:	d930      	bls.n	200245a0 <HAL_SPI_PSRAM_Init+0x88>
2002453e:	4b1d      	ldr	r3, [pc, #116]	@ (200245b4 <HAL_SPI_PSRAM_Init+0x9c>)
20024540:	4298      	cmp	r0, r3
20024542:	d92f      	bls.n	200245a4 <HAL_SPI_PSRAM_Init+0x8c>
20024544:	4b1c      	ldr	r3, [pc, #112]	@ (200245b8 <HAL_SPI_PSRAM_Init+0xa0>)
20024546:	4298      	cmp	r0, r3
20024548:	d922      	bls.n	20024590 <HAL_SPI_PSRAM_Init+0x78>
2002454a:	f240 34b6 	movw	r4, #950	@ 0x3b6
2002454e:	f240 4374 	movw	r3, #1140	@ 0x474
20024552:	4a1a      	ldr	r2, [pc, #104]	@ (200245bc <HAL_SPI_PSRAM_Init+0xa4>)
20024554:	4290      	cmp	r0, r2
20024556:	bf88      	it	hi
20024558:	461c      	movhi	r4, r3
2002455a:	2200      	movs	r2, #0
2002455c:	2101      	movs	r1, #1
2002455e:	4628      	mov	r0, r5
20024560:	f7ff f8f4 	bl	2002374c <HAL_QSPI_SET_CLK_INV>
20024564:	2100      	movs	r1, #0
20024566:	4622      	mov	r2, r4
20024568:	2302      	movs	r3, #2
2002456a:	4628      	mov	r0, r5
2002456c:	9100      	str	r1, [sp, #0]
2002456e:	f7fe fd9a 	bl	200230a6 <HAL_FLASH_SET_CS_TIME>
20024572:	4604      	mov	r4, r0
20024574:	b948      	cbnz	r0, 2002458a <HAL_SPI_PSRAM_Init+0x72>
20024576:	2106      	movs	r1, #6
20024578:	4628      	mov	r0, r5
2002457a:	f7fe fda9 	bl	200230d0 <HAL_FLASH_SET_ROW_BOUNDARY>
2002457e:	4604      	mov	r4, r0
20024580:	b918      	cbnz	r0, 2002458a <HAL_SPI_PSRAM_Init+0x72>
20024582:	2101      	movs	r1, #1
20024584:	4628      	mov	r0, r5
20024586:	f7fe fd48 	bl	2002301a <HAL_FLASH_ENABLE_QSPI>
2002458a:	4620      	mov	r0, r4
2002458c:	b003      	add	sp, #12
2002458e:	bd30      	pop	{r4, r5, pc}
20024590:	4b0b      	ldr	r3, [pc, #44]	@ (200245c0 <HAL_SPI_PSRAM_Init+0xa8>)
20024592:	f44f 743e 	mov.w	r4, #760	@ 0x2f8
20024596:	4298      	cmp	r0, r3
20024598:	d8df      	bhi.n	2002455a <HAL_SPI_PSRAM_Init+0x42>
2002459a:	2200      	movs	r2, #0
2002459c:	4611      	mov	r1, r2
2002459e:	e7de      	b.n	2002455e <HAL_SPI_PSRAM_Init+0x46>
200245a0:	24b4      	movs	r4, #180	@ 0xb4
200245a2:	e7fa      	b.n	2002459a <HAL_SPI_PSRAM_Init+0x82>
200245a4:	f44f 74be 	mov.w	r4, #380	@ 0x17c
200245a8:	e7f7      	b.n	2002459a <HAL_SPI_PSRAM_Init+0x82>
200245aa:	2401      	movs	r4, #1
200245ac:	e7ed      	b.n	2002458a <HAL_SPI_PSRAM_Init+0x72>
200245ae:	bf00      	nop
200245b0:	016e3600 	.word	0x016e3600
200245b4:	02dc6c00 	.word	0x02dc6c00
200245b8:	05b8d800 	.word	0x05b8d800
200245bc:	07270e00 	.word	0x07270e00
200245c0:	03938700 	.word	0x03938700

200245c4 <HAL_MPI_MR_WRITE>:
200245c4:	b5f0      	push	{r4, r5, r6, r7, lr}
200245c6:	460e      	mov	r6, r1
200245c8:	4617      	mov	r7, r2
200245ca:	4605      	mov	r5, r0
200245cc:	b087      	sub	sp, #28
200245ce:	b1d8      	cbz	r0, 20024608 <HAL_MPI_MR_WRITE+0x44>
200245d0:	2207      	movs	r2, #7
200245d2:	2400      	movs	r4, #0
200245d4:	2303      	movs	r3, #3
200245d6:	e9cd 2203 	strd	r2, r2, [sp, #12]
200245da:	2101      	movs	r1, #1
200245dc:	e9cd 4301 	strd	r4, r3, [sp, #4]
200245e0:	9400      	str	r4, [sp, #0]
200245e2:	4623      	mov	r3, r4
200245e4:	f7fe fc7d 	bl	20022ee2 <HAL_FLASH_MANUAL_CMD>
200245e8:	2102      	movs	r1, #2
200245ea:	4628      	mov	r0, r5
200245ec:	f7fe fc0f 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
200245f0:	4639      	mov	r1, r7
200245f2:	4628      	mov	r0, r5
200245f4:	f7fe fc04 	bl	20022e00 <HAL_FLASH_WRITE_WORD>
200245f8:	4632      	mov	r2, r6
200245fa:	21c0      	movs	r1, #192	@ 0xc0
200245fc:	4628      	mov	r0, r5
200245fe:	f7fe fc2b 	bl	20022e58 <HAL_FLASH_SET_CMD>
20024602:	4620      	mov	r0, r4
20024604:	b007      	add	sp, #28
20024606:	bdf0      	pop	{r4, r5, r6, r7, pc}
20024608:	2001      	movs	r0, #1
2002460a:	e7fb      	b.n	20024604 <HAL_MPI_MR_WRITE+0x40>

2002460c <HAL_MPI_SET_FIXLAT>:
2002460c:	e92d 41ff 	stmdb	sp!, {r0, r1, r2, r3, r4, r5, r6, r7, r8, lr}
20024610:	460c      	mov	r4, r1
20024612:	4616      	mov	r6, r2
20024614:	461f      	mov	r7, r3
20024616:	4605      	mov	r5, r0
20024618:	2800      	cmp	r0, #0
2002461a:	d040      	beq.n	2002469e <HAL_MPI_SET_FIXLAT+0x92>
2002461c:	466b      	mov	r3, sp
2002461e:	4a21      	ldr	r2, [pc, #132]	@ (200246a4 <HAL_MPI_SET_FIXLAT+0x98>)
20024620:	6810      	ldr	r0, [r2, #0]
20024622:	6851      	ldr	r1, [r2, #4]
20024624:	c303      	stmia	r3!, {r0, r1}
20024626:	6890      	ldr	r0, [r2, #8]
20024628:	68d1      	ldr	r1, [r2, #12]
2002462a:	c303      	stmia	r3!, {r0, r1}
2002462c:	4628      	mov	r0, r5
2002462e:	b2e1      	uxtb	r1, r4
20024630:	f7fe fd74 	bl	2002311c <HAL_MPI_EN_FIXLAT>
20024634:	f107 0310 	add.w	r3, r7, #16
20024638:	446b      	add	r3, sp
2002463a:	f813 8c08 	ldrb.w	r8, [r3, #-8]
2002463e:	ea4f 1848 	mov.w	r8, r8, lsl #5
20024642:	fa5f f888 	uxtb.w	r8, r8
20024646:	b30c      	cbz	r4, 2002468c <HAL_MPI_SET_FIXLAT+0x80>
20024648:	ab04      	add	r3, sp, #16
2002464a:	eb03 0356 	add.w	r3, r3, r6, lsr #1
2002464e:	f813 4c10 	ldrb.w	r4, [r3, #-16]
20024652:	00a4      	lsls	r4, r4, #2
20024654:	f044 0421 	orr.w	r4, r4, #33	@ 0x21
20024658:	b264      	sxtb	r4, r4
2002465a:	f004 02fd 	and.w	r2, r4, #253	@ 0xfd
2002465e:	2100      	movs	r1, #0
20024660:	4628      	mov	r0, r5
20024662:	f7ff ffaf 	bl	200245c4 <HAL_MPI_MR_WRITE>
20024666:	1e71      	subs	r1, r6, #1
20024668:	4628      	mov	r0, r5
2002466a:	b249      	sxtb	r1, r1
2002466c:	f7fe fdb4 	bl	200231d8 <HAL_MPI_MODIFY_RCMD_DELAY>
20024670:	4642      	mov	r2, r8
20024672:	2104      	movs	r1, #4
20024674:	4628      	mov	r0, r5
20024676:	f7ff ffa5 	bl	200245c4 <HAL_MPI_MR_WRITE>
2002467a:	1e79      	subs	r1, r7, #1
2002467c:	4628      	mov	r0, r5
2002467e:	b249      	sxtb	r1, r1
20024680:	f7fe fdb3 	bl	200231ea <HAL_MPI_MODIFY_WCMD_DELAY>
20024684:	2000      	movs	r0, #0
20024686:	b004      	add	sp, #16
20024688:	e8bd 81f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, pc}
2002468c:	f106 0310 	add.w	r3, r6, #16
20024690:	446b      	add	r3, sp
20024692:	f813 4c10 	ldrb.w	r4, [r3, #-16]
20024696:	00a4      	lsls	r4, r4, #2
20024698:	f044 0401 	orr.w	r4, r4, #1
2002469c:	e7dc      	b.n	20024658 <HAL_MPI_SET_FIXLAT+0x4c>
2002469e:	2001      	movs	r0, #1
200246a0:	e7f1      	b.n	20024686 <HAL_MPI_SET_FIXLAT+0x7a>
200246a2:	bf00      	nop
200246a4:	2002bae0 	.word	0x2002bae0

200246a8 <HAL_LEGACY_MR_WRITE>:
200246a8:	b5f0      	push	{r4, r5, r6, r7, lr}
200246aa:	460e      	mov	r6, r1
200246ac:	4617      	mov	r7, r2
200246ae:	4604      	mov	r4, r0
200246b0:	b087      	sub	sp, #28
200246b2:	b1e0      	cbz	r0, 200246ee <HAL_LEGACY_MR_WRITE+0x46>
200246b4:	2207      	movs	r2, #7
200246b6:	2500      	movs	r5, #0
200246b8:	2302      	movs	r3, #2
200246ba:	e9cd 2203 	strd	r2, r2, [sp, #12]
200246be:	e9cd 5301 	strd	r5, r3, [sp, #4]
200246c2:	9500      	str	r5, [sp, #0]
200246c4:	f990 302e 	ldrsb.w	r3, [r0, #46]	@ 0x2e
200246c8:	2101      	movs	r1, #1
200246ca:	f7fe fc0a 	bl	20022ee2 <HAL_FLASH_MANUAL_CMD>
200246ce:	2104      	movs	r1, #4
200246d0:	4620      	mov	r0, r4
200246d2:	f7fe fb9c 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
200246d6:	4639      	mov	r1, r7
200246d8:	4620      	mov	r0, r4
200246da:	f7fe fb91 	bl	20022e00 <HAL_FLASH_WRITE_WORD>
200246de:	4632      	mov	r2, r6
200246e0:	21c0      	movs	r1, #192	@ 0xc0
200246e2:	4620      	mov	r0, r4
200246e4:	f7fe fbb8 	bl	20022e58 <HAL_FLASH_SET_CMD>
200246e8:	4628      	mov	r0, r5
200246ea:	b007      	add	sp, #28
200246ec:	bdf0      	pop	{r4, r5, r6, r7, pc}
200246ee:	2001      	movs	r0, #1
200246f0:	e7fb      	b.n	200246ea <HAL_LEGACY_MR_WRITE+0x42>

200246f2 <HAL_LEGACY_CFG_READ>:
200246f2:	b530      	push	{r4, r5, lr}
200246f4:	4605      	mov	r5, r0
200246f6:	b085      	sub	sp, #20
200246f8:	b1a0      	cbz	r0, 20024724 <HAL_LEGACY_CFG_READ+0x32>
200246fa:	2400      	movs	r4, #0
200246fc:	2107      	movs	r1, #7
200246fe:	2302      	movs	r3, #2
20024700:	f890 202d 	ldrb.w	r2, [r0, #45]	@ 0x2d
20024704:	e9cd 1102 	strd	r1, r1, [sp, #8]
20024708:	0052      	lsls	r2, r2, #1
2002470a:	e9cd 4300 	strd	r4, r3, [sp]
2002470e:	b252      	sxtb	r2, r2
20024710:	4623      	mov	r3, r4
20024712:	f7fe fb2f 	bl	20022d74 <HAL_FLASH_CFG_AHB_RCMD>
20024716:	4621      	mov	r1, r4
20024718:	4628      	mov	r0, r5
2002471a:	f7fe fb20 	bl	20022d5e <HAL_FLASH_SET_AHB_RCMD>
2002471e:	4620      	mov	r0, r4
20024720:	b005      	add	sp, #20
20024722:	bd30      	pop	{r4, r5, pc}
20024724:	2001      	movs	r0, #1
20024726:	e7fb      	b.n	20024720 <HAL_LEGACY_CFG_READ+0x2e>

20024728 <HAL_LEGACY_CFG_WRITE>:
20024728:	b530      	push	{r4, r5, lr}
2002472a:	4605      	mov	r5, r0
2002472c:	b085      	sub	sp, #20
2002472e:	b190      	cbz	r0, 20024756 <HAL_LEGACY_CFG_WRITE+0x2e>
20024730:	2107      	movs	r1, #7
20024732:	2400      	movs	r4, #0
20024734:	2302      	movs	r3, #2
20024736:	e9cd 1102 	strd	r1, r1, [sp, #8]
2002473a:	e9cd 4300 	strd	r4, r3, [sp]
2002473e:	4623      	mov	r3, r4
20024740:	f990 202e 	ldrsb.w	r2, [r0, #46]	@ 0x2e
20024744:	f7fe fb3f 	bl	20022dc6 <HAL_FLASH_CFG_AHB_WCMD>
20024748:	2180      	movs	r1, #128	@ 0x80
2002474a:	4628      	mov	r0, r5
2002474c:	f7fe fb2f 	bl	20022dae <HAL_FLASH_SET_AHB_WCMD>
20024750:	4620      	mov	r0, r4
20024752:	b005      	add	sp, #20
20024754:	bd30      	pop	{r4, r5, pc}
20024756:	2001      	movs	r0, #1
20024758:	e7fb      	b.n	20024752 <HAL_LEGACY_CFG_WRITE+0x2a>

2002475a <HAL_PSRAM_RESET>:
2002475a:	b5f0      	push	{r4, r5, r6, r7, lr}
2002475c:	4604      	mov	r4, r0
2002475e:	b087      	sub	sp, #28
20024760:	2800      	cmp	r0, #0
20024762:	d03b      	beq.n	200247dc <HAL_PSRAM_RESET+0x82>
20024764:	f890 302b 	ldrb.w	r3, [r0, #43]	@ 0x2b
20024768:	2b05      	cmp	r3, #5
2002476a:	d034      	beq.n	200247d6 <HAL_PSRAM_RESET+0x7c>
2002476c:	3b03      	subs	r3, #3
2002476e:	2b01      	cmp	r3, #1
20024770:	d82e      	bhi.n	200247d0 <HAL_PSRAM_RESET+0x76>
20024772:	2601      	movs	r6, #1
20024774:	2703      	movs	r7, #3
20024776:	2300      	movs	r3, #0
20024778:	2507      	movs	r5, #7
2002477a:	b276      	sxtb	r6, r6
2002477c:	b27f      	sxtb	r7, r7
2002477e:	461a      	mov	r2, r3
20024780:	2101      	movs	r1, #1
20024782:	4620      	mov	r0, r4
20024784:	e9cd 5503 	strd	r5, r5, [sp, #12]
20024788:	e9cd 5701 	strd	r5, r7, [sp, #4]
2002478c:	9600      	str	r6, [sp, #0]
2002478e:	f7fe fba8 	bl	20022ee2 <HAL_FLASH_MANUAL_CMD>
20024792:	2200      	movs	r2, #0
20024794:	21ff      	movs	r1, #255	@ 0xff
20024796:	4620      	mov	r0, r4
20024798:	f7fe fb5e 	bl	20022e58 <HAL_FLASH_SET_CMD>
2002479c:	f894 302b 	ldrb.w	r3, [r4, #43]	@ 0x2b
200247a0:	2b05      	cmp	r3, #5
200247a2:	d10f      	bne.n	200247c4 <HAL_PSRAM_RESET+0x6a>
200247a4:	2300      	movs	r3, #0
200247a6:	2101      	movs	r1, #1
200247a8:	461a      	mov	r2, r3
200247aa:	4620      	mov	r0, r4
200247ac:	e9cd 5503 	strd	r5, r5, [sp, #12]
200247b0:	e9cd 5701 	strd	r5, r7, [sp, #4]
200247b4:	9600      	str	r6, [sp, #0]
200247b6:	f7fe fb94 	bl	20022ee2 <HAL_FLASH_MANUAL_CMD>
200247ba:	2200      	movs	r2, #0
200247bc:	21ff      	movs	r1, #255	@ 0xff
200247be:	4620      	mov	r0, r4
200247c0:	f7fe fb4a 	bl	20022e58 <HAL_FLASH_SET_CMD>
200247c4:	2000      	movs	r0, #0
200247c6:	f7fd fd0c 	bl	200221e2 <HAL_Delay_us>
200247ca:	2003      	movs	r0, #3
200247cc:	f7fd fd09 	bl	200221e2 <HAL_Delay_us>
200247d0:	2000      	movs	r0, #0
200247d2:	b007      	add	sp, #28
200247d4:	bdf0      	pop	{r4, r5, r6, r7, pc}
200247d6:	2603      	movs	r6, #3
200247d8:	2702      	movs	r7, #2
200247da:	e7cc      	b.n	20024776 <HAL_PSRAM_RESET+0x1c>
200247dc:	2001      	movs	r0, #1
200247de:	e7f8      	b.n	200247d2 <HAL_PSRAM_RESET+0x78>

200247e0 <HAL_OPI_PSRAM_Init>:
200247e0:	b530      	push	{r4, r5, lr}
200247e2:	4604      	mov	r4, r0
200247e4:	b085      	sub	sp, #20
200247e6:	2800      	cmp	r0, #0
200247e8:	d07e      	beq.n	200248e8 <HAL_OPI_PSRAM_Init+0x108>
200247ea:	2900      	cmp	r1, #0
200247ec:	d07c      	beq.n	200248e8 <HAL_OPI_PSRAM_Init+0x108>
200247ee:	f7fe fa95 	bl	20022d1c <HAL_QSPI_Init>
200247f2:	6823      	ldr	r3, [r4, #0]
200247f4:	2101      	movs	r1, #1
200247f6:	4620      	mov	r0, r4
200247f8:	681d      	ldr	r5, [r3, #0]
200247fa:	f7fe fc1c 	bl	20023036 <HAL_FLASH_ENABLE_OPI>
200247fe:	2101      	movs	r1, #1
20024800:	4620      	mov	r0, r4
20024802:	f7fe fb65 	bl	20022ed0 <HAL_FLASH_SET_CLK_rom>
20024806:	4620      	mov	r0, r4
20024808:	f7ff fbfc 	bl	20024004 <HAL_QSPI_GET_CLK>
2002480c:	0840      	lsrs	r0, r0, #1
2002480e:	61a0      	str	r0, [r4, #24]
20024810:	f10d 020e 	add.w	r2, sp, #14
20024814:	4620      	mov	r0, r4
20024816:	f10d 010f 	add.w	r1, sp, #15
2002481a:	f7ff fe49 	bl	200244b0 <HAL_MPI_OPSRAM_CAL_DELAY>
2002481e:	4603      	mov	r3, r0
20024820:	b100      	cbz	r0, 20024824 <HAL_OPI_PSRAM_Init+0x44>
20024822:	e7fe      	b.n	20024822 <HAL_OPI_PSRAM_Init+0x42>
20024824:	69a2      	ldr	r2, [r4, #24]
20024826:	4931      	ldr	r1, [pc, #196]	@ (200248ec <HAL_OPI_PSRAM_Init+0x10c>)
20024828:	428a      	cmp	r2, r1
2002482a:	d832      	bhi.n	20024892 <HAL_OPI_PSRAM_Init+0xb2>
2002482c:	2220      	movs	r2, #32
2002482e:	2103      	movs	r1, #3
20024830:	f88d 200e 	strb.w	r2, [sp, #14]
20024834:	f88d 200f 	strb.w	r2, [sp, #15]
20024838:	4608      	mov	r0, r1
2002483a:	22b4      	movs	r2, #180	@ 0xb4
2002483c:	f884 102d 	strb.w	r1, [r4, #45]	@ 0x2d
20024840:	f884 102e 	strb.w	r1, [r4, #46]	@ 0x2e
20024844:	2106      	movs	r1, #6
20024846:	9000      	str	r0, [sp, #0]
20024848:	4620      	mov	r0, r4
2002484a:	f7fe fc2c 	bl	200230a6 <HAL_FLASH_SET_CS_TIME>
2002484e:	2107      	movs	r1, #7
20024850:	4620      	mov	r0, r4
20024852:	f7fe fc3d 	bl	200230d0 <HAL_FLASH_SET_ROW_BOUNDARY>
20024856:	2101      	movs	r1, #1
20024858:	4620      	mov	r0, r4
2002485a:	f7fe fc6d 	bl	20023138 <HAL_MPI_ENABLE_DQS>
2002485e:	f89d 100e 	ldrb.w	r1, [sp, #14]
20024862:	4620      	mov	r0, r4
20024864:	f7fe fc76 	bl	20023154 <HAL_MPI_SET_DQS_DELAY>
20024868:	2200      	movs	r2, #0
2002486a:	f89d 100f 	ldrb.w	r1, [sp, #15]
2002486e:	4620      	mov	r0, r4
20024870:	f7fe fc7c 	bl	2002316c <HAL_MPI_SET_SCK>
20024874:	2101      	movs	r1, #1
20024876:	4620      	mov	r0, r4
20024878:	f7fe fbcf 	bl	2002301a <HAL_FLASH_ENABLE_QSPI>
2002487c:	07eb      	lsls	r3, r5, #31
2002487e:	d405      	bmi.n	2002488c <HAL_OPI_PSRAM_Init+0xac>
20024880:	4b1b      	ldr	r3, [pc, #108]	@ (200248f0 <HAL_OPI_PSRAM_Init+0x110>)
20024882:	681b      	ldr	r3, [r3, #0]
20024884:	f003 0303 	and.w	r3, r3, #3
20024888:	2b03      	cmp	r3, #3
2002488a:	d129      	bne.n	200248e0 <HAL_OPI_PSRAM_Init+0x100>
2002488c:	2000      	movs	r0, #0
2002488e:	b005      	add	sp, #20
20024890:	bd30      	pop	{r4, r5, pc}
20024892:	4b18      	ldr	r3, [pc, #96]	@ (200248f4 <HAL_OPI_PSRAM_Init+0x114>)
20024894:	429a      	cmp	r2, r3
20024896:	d911      	bls.n	200248bc <HAL_OPI_PSRAM_Init+0xdc>
20024898:	f103 73b7 	add.w	r3, r3, #23986176	@ 0x16e0000
2002489c:	f503 5358 	add.w	r3, r3, #13824	@ 0x3600
200248a0:	429a      	cmp	r2, r3
200248a2:	d911      	bls.n	200248c8 <HAL_OPI_PSRAM_Init+0xe8>
200248a4:	f503 0337 	add.w	r3, r3, #11993088	@ 0xb70000
200248a8:	f503 53d8 	add.w	r3, r3, #6912	@ 0x1b00
200248ac:	429a      	cmp	r2, r3
200248ae:	d911      	bls.n	200248d4 <HAL_OPI_PSRAM_Init+0xf4>
200248b0:	2107      	movs	r1, #7
200248b2:	2014      	movs	r0, #20
200248b4:	2308      	movs	r3, #8
200248b6:	f240 5232 	movw	r2, #1330	@ 0x532
200248ba:	e7bf      	b.n	2002483c <HAL_OPI_PSRAM_Init+0x5c>
200248bc:	2105      	movs	r1, #5
200248be:	200e      	movs	r0, #14
200248c0:	2303      	movs	r3, #3
200248c2:	f240 32b6 	movw	r2, #950	@ 0x3b6
200248c6:	e7b9      	b.n	2002483c <HAL_OPI_PSRAM_Init+0x5c>
200248c8:	2106      	movs	r1, #6
200248ca:	2011      	movs	r0, #17
200248cc:	2305      	movs	r3, #5
200248ce:	f240 4274 	movw	r2, #1140	@ 0x474
200248d2:	e7b3      	b.n	2002483c <HAL_OPI_PSRAM_Init+0x5c>
200248d4:	2106      	movs	r1, #6
200248d6:	2013      	movs	r0, #19
200248d8:	460b      	mov	r3, r1
200248da:	f240 42d3 	movw	r2, #1235	@ 0x4d3
200248de:	e7ad      	b.n	2002483c <HAL_OPI_PSRAM_Init+0x5c>
200248e0:	4620      	mov	r0, r4
200248e2:	f7ff ff3a 	bl	2002475a <HAL_PSRAM_RESET>
200248e6:	e7d1      	b.n	2002488c <HAL_OPI_PSRAM_Init+0xac>
200248e8:	2001      	movs	r0, #1
200248ea:	e7d0      	b.n	2002488e <HAL_OPI_PSRAM_Init+0xae>
200248ec:	016e3600 	.word	0x016e3600
200248f0:	500c0000 	.word	0x500c0000
200248f4:	07270e00 	.word	0x07270e00

200248f8 <HAL_LEGACY_PSRAM_Init>:
200248f8:	b5f0      	push	{r4, r5, r6, r7, lr}
200248fa:	4604      	mov	r4, r0
200248fc:	b085      	sub	sp, #20
200248fe:	2800      	cmp	r0, #0
20024900:	f000 80a3 	beq.w	20024a4a <HAL_LEGACY_PSRAM_Init+0x152>
20024904:	2900      	cmp	r1, #0
20024906:	f000 80a0 	beq.w	20024a4a <HAL_LEGACY_PSRAM_Init+0x152>
2002490a:	f7fe fa07 	bl	20022d1c <HAL_QSPI_Init>
2002490e:	6823      	ldr	r3, [r4, #0]
20024910:	2101      	movs	r1, #1
20024912:	4620      	mov	r0, r4
20024914:	681e      	ldr	r6, [r3, #0]
20024916:	f7fe fb8e 	bl	20023036 <HAL_FLASH_ENABLE_OPI>
2002491a:	2101      	movs	r1, #1
2002491c:	4620      	mov	r0, r4
2002491e:	f7fe fad7 	bl	20022ed0 <HAL_FLASH_SET_CLK_rom>
20024922:	4620      	mov	r0, r4
20024924:	f7ff fb6e 	bl	20024004 <HAL_QSPI_GET_CLK>
20024928:	0845      	lsrs	r5, r0, #1
2002492a:	61a5      	str	r5, [r4, #24]
2002492c:	4620      	mov	r0, r4
2002492e:	f10d 020e 	add.w	r2, sp, #14
20024932:	f10d 010f 	add.w	r1, sp, #15
20024936:	f7ff fdbb 	bl	200244b0 <HAL_MPI_OPSRAM_CAL_DELAY>
2002493a:	4603      	mov	r3, r0
2002493c:	b100      	cbz	r0, 20024940 <HAL_LEGACY_PSRAM_Init+0x48>
2002493e:	e7fe      	b.n	2002493e <HAL_LEGACY_PSRAM_Init+0x46>
20024940:	4a43      	ldr	r2, [pc, #268]	@ (20024a50 <HAL_LEGACY_PSRAM_Init+0x158>)
20024942:	4f44      	ldr	r7, [pc, #272]	@ (20024a54 <HAL_LEGACY_PSRAM_Init+0x15c>)
20024944:	4295      	cmp	r5, r2
20024946:	d84c      	bhi.n	200249e2 <HAL_LEGACY_PSRAM_Init+0xea>
20024948:	2220      	movs	r2, #32
2002494a:	2103      	movs	r1, #3
2002494c:	f88d 200e 	strb.w	r2, [sp, #14]
20024950:	f88d 200f 	strb.w	r2, [sp, #15]
20024954:	22b4      	movs	r2, #180	@ 0xb4
20024956:	9100      	str	r1, [sp, #0]
20024958:	4620      	mov	r0, r4
2002495a:	2106      	movs	r1, #6
2002495c:	f7fe fba3 	bl	200230a6 <HAL_FLASH_SET_CS_TIME>
20024960:	2107      	movs	r1, #7
20024962:	4620      	mov	r0, r4
20024964:	f7fe fbb4 	bl	200230d0 <HAL_FLASH_SET_ROW_BOUNDARY>
20024968:	2101      	movs	r1, #1
2002496a:	4620      	mov	r0, r4
2002496c:	f7fe fbe4 	bl	20023138 <HAL_MPI_ENABLE_DQS>
20024970:	f89d 100e 	ldrb.w	r1, [sp, #14]
20024974:	4620      	mov	r0, r4
20024976:	f7fe fbed 	bl	20023154 <HAL_MPI_SET_DQS_DELAY>
2002497a:	2200      	movs	r2, #0
2002497c:	f89d 100f 	ldrb.w	r1, [sp, #15]
20024980:	4620      	mov	r0, r4
20024982:	f7fe fbf3 	bl	2002316c <HAL_MPI_SET_SCK>
20024986:	2101      	movs	r1, #1
20024988:	4620      	mov	r0, r4
2002498a:	f7fe fbab 	bl	200230e4 <HAL_FLASH_SET_LEGACY>
2002498e:	2101      	movs	r1, #1
20024990:	4620      	mov	r0, r4
20024992:	f7fe fb42 	bl	2002301a <HAL_FLASH_ENABLE_QSPI>
20024996:	07f3      	lsls	r3, r6, #31
20024998:	d405      	bmi.n	200249a6 <HAL_LEGACY_PSRAM_Init+0xae>
2002499a:	f894 302f 	ldrb.w	r3, [r4, #47]	@ 0x2f
2002499e:	b913      	cbnz	r3, 200249a6 <HAL_LEGACY_PSRAM_Init+0xae>
200249a0:	4620      	mov	r0, r4
200249a2:	f7ff feda 	bl	2002475a <HAL_PSRAM_RESET>
200249a6:	42bd      	cmp	r5, r7
200249a8:	d945      	bls.n	20024a36 <HAL_LEGACY_PSRAM_Init+0x13e>
200249aa:	4b2b      	ldr	r3, [pc, #172]	@ (20024a58 <HAL_LEGACY_PSRAM_Init+0x160>)
200249ac:	429d      	cmp	r5, r3
200249ae:	d947      	bls.n	20024a40 <HAL_LEGACY_PSRAM_Init+0x148>
200249b0:	2206      	movs	r2, #6
200249b2:	2302      	movs	r3, #2
200249b4:	2588      	movs	r5, #136	@ 0x88
200249b6:	263b      	movs	r6, #59	@ 0x3b
200249b8:	f884 302e 	strb.w	r3, [r4, #46]	@ 0x2e
200249bc:	2101      	movs	r1, #1
200249be:	f884 202d 	strb.w	r2, [r4, #45]	@ 0x2d
200249c2:	4620      	mov	r0, r4
200249c4:	f7fe fbaa 	bl	2002311c <HAL_MPI_EN_FIXLAT>
200249c8:	4632      	mov	r2, r6
200249ca:	2100      	movs	r1, #0
200249cc:	4620      	mov	r0, r4
200249ce:	f7ff fe6b 	bl	200246a8 <HAL_LEGACY_MR_WRITE>
200249d2:	462a      	mov	r2, r5
200249d4:	2104      	movs	r1, #4
200249d6:	4620      	mov	r0, r4
200249d8:	f7ff fe66 	bl	200246a8 <HAL_LEGACY_MR_WRITE>
200249dc:	2000      	movs	r0, #0
200249de:	b005      	add	sp, #20
200249e0:	bdf0      	pop	{r4, r5, r6, r7, pc}
200249e2:	42bd      	cmp	r5, r7
200249e4:	d913      	bls.n	20024a0e <HAL_LEGACY_PSRAM_Init+0x116>
200249e6:	4b1d      	ldr	r3, [pc, #116]	@ (20024a5c <HAL_LEGACY_PSRAM_Init+0x164>)
200249e8:	429d      	cmp	r5, r3
200249ea:	d915      	bls.n	20024a18 <HAL_LEGACY_PSRAM_Init+0x120>
200249ec:	f503 0337 	add.w	r3, r3, #11993088	@ 0xb70000
200249f0:	f503 53d8 	add.w	r3, r3, #6912	@ 0x1b00
200249f4:	429d      	cmp	r5, r3
200249f6:	d914      	bls.n	20024a22 <HAL_LEGACY_PSRAM_Init+0x12a>
200249f8:	f503 0337 	add.w	r3, r3, #11993088	@ 0xb70000
200249fc:	f503 53d8 	add.w	r3, r3, #6912	@ 0x1b00
20024a00:	429d      	cmp	r5, r3
20024a02:	d813      	bhi.n	20024a2c <HAL_LEGACY_PSRAM_Init+0x134>
20024a04:	2114      	movs	r1, #20
20024a06:	2308      	movs	r3, #8
20024a08:	f240 5232 	movw	r2, #1330	@ 0x532
20024a0c:	e7a3      	b.n	20024956 <HAL_LEGACY_PSRAM_Init+0x5e>
20024a0e:	210e      	movs	r1, #14
20024a10:	2303      	movs	r3, #3
20024a12:	f240 32b6 	movw	r2, #950	@ 0x3b6
20024a16:	e79e      	b.n	20024956 <HAL_LEGACY_PSRAM_Init+0x5e>
20024a18:	2111      	movs	r1, #17
20024a1a:	2305      	movs	r3, #5
20024a1c:	f240 4274 	movw	r2, #1140	@ 0x474
20024a20:	e799      	b.n	20024956 <HAL_LEGACY_PSRAM_Init+0x5e>
20024a22:	2113      	movs	r1, #19
20024a24:	2306      	movs	r3, #6
20024a26:	f240 42d3 	movw	r2, #1235	@ 0x4d3
20024a2a:	e794      	b.n	20024956 <HAL_LEGACY_PSRAM_Init+0x5e>
20024a2c:	2117      	movs	r1, #23
20024a2e:	2309      	movs	r3, #9
20024a30:	f44f 62be 	mov.w	r2, #1520	@ 0x5f0
20024a34:	e78f      	b.n	20024956 <HAL_LEGACY_PSRAM_Init+0x5e>
20024a36:	2204      	movs	r2, #4
20024a38:	2300      	movs	r3, #0
20024a3a:	2508      	movs	r5, #8
20024a3c:	2633      	movs	r6, #51	@ 0x33
20024a3e:	e7bb      	b.n	200249b8 <HAL_LEGACY_PSRAM_Init+0xc0>
20024a40:	2205      	movs	r2, #5
20024a42:	2300      	movs	r3, #0
20024a44:	2508      	movs	r5, #8
20024a46:	2637      	movs	r6, #55	@ 0x37
20024a48:	e7b6      	b.n	200249b8 <HAL_LEGACY_PSRAM_Init+0xc0>
20024a4a:	2001      	movs	r0, #1
20024a4c:	e7c7      	b.n	200249de <HAL_LEGACY_PSRAM_Init+0xe6>
20024a4e:	bf00      	nop
20024a50:	016e3600 	.word	0x016e3600
20024a54:	07270e00 	.word	0x07270e00
20024a58:	094c5f00 	.word	0x094c5f00
20024a5c:	08954400 	.word	0x08954400

20024a60 <HAL_HYPER_PSRAM_WriteCR>:
20024a60:	b570      	push	{r4, r5, r6, lr}
20024a62:	460e      	mov	r6, r1
20024a64:	4615      	mov	r5, r2
20024a66:	4604      	mov	r4, r0
20024a68:	b086      	sub	sp, #24
20024a6a:	b1f8      	cbz	r0, 20024aac <HAL_HYPER_PSRAM_WriteCR+0x4c>
20024a6c:	2207      	movs	r2, #7
20024a6e:	2303      	movs	r3, #3
20024a70:	e9cd 2301 	strd	r2, r3, [sp, #4]
20024a74:	2300      	movs	r3, #0
20024a76:	e9cd 2203 	strd	r2, r2, [sp, #12]
20024a7a:	9300      	str	r3, [sp, #0]
20024a7c:	2101      	movs	r1, #1
20024a7e:	f7fe fa30 	bl	20022ee2 <HAL_FLASH_MANUAL_CMD>
20024a82:	4631      	mov	r1, r6
20024a84:	4620      	mov	r0, r4
20024a86:	f7fe f9d6 	bl	20022e36 <HAL_FLASH_WRITE_ABYTE>
20024a8a:	2102      	movs	r1, #2
20024a8c:	4620      	mov	r0, r4
20024a8e:	f7fe f9be 	bl	20022e0e <HAL_FLASH_WRITE_DLEN>
20024a92:	4629      	mov	r1, r5
20024a94:	4620      	mov	r0, r4
20024a96:	f7fe f9b3 	bl	20022e00 <HAL_FLASH_WRITE_WORD>
20024a9a:	f44f 3280 	mov.w	r2, #65536	@ 0x10000
20024a9e:	2160      	movs	r1, #96	@ 0x60
20024aa0:	4620      	mov	r0, r4
20024aa2:	b006      	add	sp, #24
20024aa4:	e8bd 4070 	ldmia.w	sp!, {r4, r5, r6, lr}
20024aa8:	f7fe b9d6 	b.w	20022e58 <HAL_FLASH_SET_CMD>
20024aac:	b006      	add	sp, #24
20024aae:	bd70      	pop	{r4, r5, r6, pc}

20024ab0 <HAL_HYPER_PSRAM_Init>:
20024ab0:	b538      	push	{r3, r4, r5, lr}
20024ab2:	4605      	mov	r5, r0
20024ab4:	2201      	movs	r2, #1
20024ab6:	f7ff fe93 	bl	200247e0 <HAL_OPI_PSRAM_Init>
20024aba:	69ac      	ldr	r4, [r5, #24]
20024abc:	4b12      	ldr	r3, [pc, #72]	@ (20024b08 <HAL_HYPER_PSRAM_Init+0x58>)
20024abe:	429c      	cmp	r4, r3
20024ac0:	d91c      	bls.n	20024afc <HAL_HYPER_PSRAM_Init+0x4c>
20024ac2:	4b12      	ldr	r3, [pc, #72]	@ (20024b0c <HAL_HYPER_PSRAM_Init+0x5c>)
20024ac4:	429c      	cmp	r4, r3
20024ac6:	d91b      	bls.n	20024b00 <HAL_HYPER_PSRAM_Init+0x50>
20024ac8:	4b11      	ldr	r3, [pc, #68]	@ (20024b10 <HAL_HYPER_PSRAM_Init+0x60>)
20024aca:	429c      	cmp	r4, r3
20024acc:	d91a      	bls.n	20024b04 <HAL_HYPER_PSRAM_Init+0x54>
20024ace:	4b11      	ldr	r3, [pc, #68]	@ (20024b14 <HAL_HYPER_PSRAM_Init+0x64>)
20024ad0:	429c      	cmp	r4, r3
20024ad2:	bf8c      	ite	hi
20024ad4:	2402      	movhi	r4, #2
20024ad6:	2401      	movls	r4, #1
20024ad8:	2101      	movs	r1, #1
20024ada:	4628      	mov	r0, r5
20024adc:	f7fe fab9 	bl	20023052 <HAL_FLASH_ENABLE_HYPER>
20024ae0:	f240 428f 	movw	r2, #1167	@ 0x48f
20024ae4:	4628      	mov	r0, r5
20024ae6:	ea42 3204 	orr.w	r2, r2, r4, lsl #12
20024aea:	2100      	movs	r1, #0
20024aec:	f7ff ffb8 	bl	20024a60 <HAL_HYPER_PSRAM_WriteCR>
20024af0:	2101      	movs	r1, #1
20024af2:	4628      	mov	r0, r5
20024af4:	f7fe fb12 	bl	2002311c <HAL_MPI_EN_FIXLAT>
20024af8:	2000      	movs	r0, #0
20024afa:	bd38      	pop	{r3, r4, r5, pc}
20024afc:	240e      	movs	r4, #14
20024afe:	e7eb      	b.n	20024ad8 <HAL_HYPER_PSRAM_Init+0x28>
20024b00:	240f      	movs	r4, #15
20024b02:	e7e9      	b.n	20024ad8 <HAL_HYPER_PSRAM_Init+0x28>
20024b04:	2400      	movs	r4, #0
20024b06:	e7e7      	b.n	20024ad8 <HAL_HYPER_PSRAM_Init+0x28>
20024b08:	0510ff40 	.word	0x0510ff40
20024b0c:	0632ea00 	.word	0x0632ea00
20024b10:	07ed6b40 	.word	0x07ed6b40
20024b14:	09e4f580 	.word	0x09e4f580

20024b18 <HAL_HYPER_CFG_READ>:
20024b18:	b51f      	push	{r0, r1, r2, r3, r4, lr}
20024b1a:	b160      	cbz	r0, 20024b36 <HAL_HYPER_CFG_READ+0x1e>
20024b1c:	2107      	movs	r1, #7
20024b1e:	2303      	movs	r3, #3
20024b20:	f890 202d 	ldrb.w	r2, [r0, #45]	@ 0x2d
20024b24:	e9cd 1300 	strd	r1, r3, [sp]
20024b28:	3a01      	subs	r2, #1
20024b2a:	2300      	movs	r3, #0
20024b2c:	e9cd 1102 	strd	r1, r1, [sp, #8]
20024b30:	b252      	sxtb	r2, r2
20024b32:	f7fe f91f 	bl	20022d74 <HAL_FLASH_CFG_AHB_RCMD>
20024b36:	b005      	add	sp, #20
20024b38:	f85d fb04 	ldr.w	pc, [sp], #4

20024b3c <HAL_HYPER_CFG_WRITE>:
20024b3c:	b51f      	push	{r0, r1, r2, r3, r4, lr}
20024b3e:	b160      	cbz	r0, 20024b5a <HAL_HYPER_CFG_WRITE+0x1e>
20024b40:	2107      	movs	r1, #7
20024b42:	2303      	movs	r3, #3
20024b44:	f890 202e 	ldrb.w	r2, [r0, #46]	@ 0x2e
20024b48:	e9cd 1300 	strd	r1, r3, [sp]
20024b4c:	3a01      	subs	r2, #1
20024b4e:	2300      	movs	r3, #0
20024b50:	e9cd 1102 	strd	r1, r1, [sp, #8]
20024b54:	b252      	sxtb	r2, r2
20024b56:	f7fe f936 	bl	20022dc6 <HAL_FLASH_CFG_AHB_WCMD>
20024b5a:	b005      	add	sp, #20
20024b5c:	f85d fb04 	ldr.w	pc, [sp], #4

20024b60 <HAL_PIN_SetUartFunc.part.0>:
20024b60:	108b      	asrs	r3, r1, #2
20024b62:	f1a3 0248 	sub.w	r2, r3, #72	@ 0x48
20024b66:	b5f0      	push	{r4, r5, r6, r7, lr}
20024b68:	b2d6      	uxtb	r6, r2
20024b6a:	2e04      	cmp	r6, #4
20024b6c:	d849      	bhi.n	20024c02 <HAL_PIN_SetUartFunc.part.0+0xa2>
20024b6e:	2e02      	cmp	r6, #2
20024b70:	d810      	bhi.n	20024b94 <HAL_PIN_SetUartFunc.part.0+0x34>
20024b72:	4d25      	ldr	r5, [pc, #148]	@ (20024c08 <HAL_PIN_SetUartFunc.part.0+0xa8>)
20024b74:	240e      	movs	r4, #14
20024b76:	eb05 0582 	add.w	r5, r5, r2, lsl #2
20024b7a:	f240 22b2 	movw	r2, #690	@ 0x2b2
20024b7e:	eba1 0386 	sub.w	r3, r1, r6, lsl #2
20024b82:	b29b      	uxth	r3, r3
20024b84:	f5a3 7390 	sub.w	r3, r3, #288	@ 0x120
20024b88:	2b03      	cmp	r3, #3
20024b8a:	d83a      	bhi.n	20024c02 <HAL_PIN_SetUartFunc.part.0+0xa2>
20024b8c:	e8df f003 	tbb	[pc, r3]
20024b90:	20271a09 	.word	0x20271a09
20024b94:	4d1d      	ldr	r5, [pc, #116]	@ (20024c0c <HAL_PIN_SetUartFunc.part.0+0xac>)
20024b96:	009b      	lsls	r3, r3, #2
20024b98:	243d      	movs	r4, #61	@ 0x3d
20024b9a:	f240 3221 	movw	r2, #801	@ 0x321
20024b9e:	441d      	add	r5, r3
20024ba0:	e7ed      	b.n	20024b7e <HAL_PIN_SetUartFunc.part.0+0x1e>
20024ba2:	2c0e      	cmp	r4, #14
20024ba4:	f04f 0608 	mov.w	r6, #8
20024ba8:	d120      	bne.n	20024bec <HAL_PIN_SetUartFunc.part.0+0x8c>
20024baa:	f44f 517c 	mov.w	r1, #16128	@ 0x3f00
20024bae:	682f      	ldr	r7, [r5, #0]
20024bb0:	1b03      	subs	r3, r0, r4
20024bb2:	40b3      	lsls	r3, r6
20024bb4:	407b      	eors	r3, r7
20024bb6:	400b      	ands	r3, r1
20024bb8:	4410      	add	r0, r2
20024bba:	407b      	eors	r3, r7
20024bbc:	1b00      	subs	r0, r0, r4
20024bbe:	602b      	str	r3, [r5, #0]
20024bc0:	b280      	uxth	r0, r0
20024bc2:	bdf0      	pop	{r4, r5, r6, r7, pc}
20024bc4:	2c0e      	cmp	r4, #14
20024bc6:	f04f 0600 	mov.w	r6, #0
20024bca:	d112      	bne.n	20024bf2 <HAL_PIN_SetUartFunc.part.0+0x92>
20024bcc:	213f      	movs	r1, #63	@ 0x3f
20024bce:	e7ee      	b.n	20024bae <HAL_PIN_SetUartFunc.part.0+0x4e>
20024bd0:	2c0e      	cmp	r4, #14
20024bd2:	f04f 0610 	mov.w	r6, #16
20024bd6:	d10e      	bne.n	20024bf6 <HAL_PIN_SetUartFunc.part.0+0x96>
20024bd8:	f44f 117c 	mov.w	r1, #4128768	@ 0x3f0000
20024bdc:	e7e7      	b.n	20024bae <HAL_PIN_SetUartFunc.part.0+0x4e>
20024bde:	2c0e      	cmp	r4, #14
20024be0:	f04f 0618 	mov.w	r6, #24
20024be4:	d10a      	bne.n	20024bfc <HAL_PIN_SetUartFunc.part.0+0x9c>
20024be6:	f04f 517c 	mov.w	r1, #1056964608	@ 0x3f000000
20024bea:	e7e0      	b.n	20024bae <HAL_PIN_SetUartFunc.part.0+0x4e>
20024bec:	f44f 61e0 	mov.w	r1, #1792	@ 0x700
20024bf0:	e7dd      	b.n	20024bae <HAL_PIN_SetUartFunc.part.0+0x4e>
20024bf2:	2107      	movs	r1, #7
20024bf4:	e7db      	b.n	20024bae <HAL_PIN_SetUartFunc.part.0+0x4e>
20024bf6:	f44f 21e0 	mov.w	r1, #458752	@ 0x70000
20024bfa:	e7d8      	b.n	20024bae <HAL_PIN_SetUartFunc.part.0+0x4e>
20024bfc:	f04f 61e0 	mov.w	r1, #117440512	@ 0x7000000
20024c00:	e7d5      	b.n	20024bae <HAL_PIN_SetUartFunc.part.0+0x4e>
20024c02:	2000      	movs	r0, #0
20024c04:	e7dd      	b.n	20024bc2 <HAL_PIN_SetUartFunc.part.0+0x62>
20024c06:	bf00      	nop
20024c08:	5000b058 	.word	0x5000b058
20024c0c:	4000ef0c 	.word	0x4000ef0c

20024c10 <HAL_PIN_SetAonPE>:
20024c10:	2a00      	cmp	r2, #0
20024c12:	d031      	beq.n	20024c78 <HAL_PIN_SetAonPE+0x68>
20024c14:	282f      	cmp	r0, #47	@ 0x2f
20024c16:	dd16      	ble.n	20024c46 <HAL_PIN_SetAonPE+0x36>
20024c18:	283a      	cmp	r0, #58	@ 0x3a
20024c1a:	dc2d      	bgt.n	20024c78 <HAL_PIN_SetAonPE+0x68>
20024c1c:	2301      	movs	r3, #1
20024c1e:	4a17      	ldr	r2, [pc, #92]	@ (20024c7c <HAL_PIN_SetAonPE+0x6c>)
20024c20:	382a      	subs	r0, #42	@ 0x2a
20024c22:	4083      	lsls	r3, r0
20024c24:	6f10      	ldr	r0, [r2, #112]	@ 0x70
20024c26:	f011 0f20 	tst.w	r1, #32
20024c2a:	bf14      	ite	ne
20024c2c:	4318      	orrne	r0, r3
20024c2e:	4398      	biceq	r0, r3
20024c30:	6710      	str	r0, [r2, #112]	@ 0x70
20024c32:	4a12      	ldr	r2, [pc, #72]	@ (20024c7c <HAL_PIN_SetAonPE+0x6c>)
20024c34:	f011 0f10 	tst.w	r1, #16
20024c38:	6ed1      	ldr	r1, [r2, #108]	@ 0x6c
20024c3a:	bf14      	ite	ne
20024c3c:	430b      	orrne	r3, r1
20024c3e:	ea21 0303 	biceq.w	r3, r1, r3
20024c42:	66d3      	str	r3, [r2, #108]	@ 0x6c
20024c44:	4770      	bx	lr
20024c46:	3826      	subs	r0, #38	@ 0x26
20024c48:	2803      	cmp	r0, #3
20024c4a:	d815      	bhi.n	20024c78 <HAL_PIN_SetAonPE+0x68>
20024c4c:	4b0c      	ldr	r3, [pc, #48]	@ (20024c80 <HAL_PIN_SetAonPE+0x70>)
20024c4e:	f011 0f20 	tst.w	r1, #32
20024c52:	f853 2020 	ldr.w	r2, [r3, r0, lsl #2]
20024c56:	bf14      	ite	ne
20024c58:	f042 0210 	orrne.w	r2, r2, #16
20024c5c:	f022 0210 	biceq.w	r2, r2, #16
20024c60:	f843 2020 	str.w	r2, [r3, r0, lsl #2]
20024c64:	f853 2020 	ldr.w	r2, [r3, r0, lsl #2]
20024c68:	06c9      	lsls	r1, r1, #27
20024c6a:	bf4c      	ite	mi
20024c6c:	f042 0208 	orrmi.w	r2, r2, #8
20024c70:	f022 0208 	bicpl.w	r2, r2, #8
20024c74:	f843 2020 	str.w	r2, [r3, r0, lsl #2]
20024c78:	4770      	bx	lr
20024c7a:	bf00      	nop
20024c7c:	500cb000 	.word	0x500cb000
20024c80:	500cb05c 	.word	0x500cb05c

20024c84 <HAL_PIN_Get_Base>:
20024c84:	b138      	cbz	r0, 20024c96 <HAL_PIN_Get_Base+0x12>
20024c86:	f04f 42a0 	mov.w	r2, #1342177280	@ 0x50000000
20024c8a:	6893      	ldr	r3, [r2, #8]
20024c8c:	4806      	ldr	r0, [pc, #24]	@ (20024ca8 <HAL_PIN_Get_Base+0x24>)
20024c8e:	f043 0304 	orr.w	r3, r3, #4
20024c92:	6093      	str	r3, [r2, #8]
20024c94:	4770      	bx	lr
20024c96:	f04f 4280 	mov.w	r2, #1073741824	@ 0x40000000
20024c9a:	6853      	ldr	r3, [r2, #4]
20024c9c:	4803      	ldr	r0, [pc, #12]	@ (20024cac <HAL_PIN_Get_Base+0x28>)
20024c9e:	f043 0308 	orr.w	r3, r3, #8
20024ca2:	6053      	str	r3, [r2, #4]
20024ca4:	4770      	bx	lr
20024ca6:	bf00      	nop
20024ca8:	50003000 	.word	0x50003000
20024cac:	40003000 	.word	0x40003000

20024cb0 <HAL_PIN_Func2Idx>:
20024cb0:	283b      	cmp	r0, #59	@ 0x3b
20024cb2:	bfc8      	it	gt
20024cb4:	383c      	subgt	r0, #60	@ 0x3c
20024cb6:	0143      	lsls	r3, r0, #5
20024cb8:	b162      	cbz	r2, 20024cd4 <HAL_PIN_Func2Idx+0x24>
20024cba:	4a07      	ldr	r2, [pc, #28]	@ (20024cd8 <HAL_PIN_Func2Idx+0x28>)
20024cbc:	2000      	movs	r0, #0
20024cbe:	4413      	add	r3, r2
20024cc0:	f833 2010 	ldrh.w	r2, [r3, r0, lsl #1]
20024cc4:	428a      	cmp	r2, r1
20024cc6:	d004      	beq.n	20024cd2 <HAL_PIN_Func2Idx+0x22>
20024cc8:	3001      	adds	r0, #1
20024cca:	2810      	cmp	r0, #16
20024ccc:	d1f8      	bne.n	20024cc0 <HAL_PIN_Func2Idx+0x10>
20024cce:	f04f 30ff 	mov.w	r0, #4294967295
20024cd2:	4770      	bx	lr
20024cd4:	4a01      	ldr	r2, [pc, #4]	@ (20024cdc <HAL_PIN_Func2Idx+0x2c>)
20024cd6:	e7f1      	b.n	20024cbc <HAL_PIN_Func2Idx+0xc>
20024cd8:	2002b37c 	.word	0x2002b37c
20024cdc:	2002b2dc 	.word	0x2002b2dc

20024ce0 <HAL_PIN_Set>:
20024ce0:	e92d 47f0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, lr}
20024ce4:	4615      	mov	r5, r2
20024ce6:	4604      	mov	r4, r0
20024ce8:	b918      	cbnz	r0, 20024cf2 <HAL_PIN_Set+0x12>
20024cea:	f04f 30ff 	mov.w	r0, #4294967295
20024cee:	e8bd 87f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, pc}
20024cf2:	283a      	cmp	r0, #58	@ 0x3a
20024cf4:	bfcd      	iteet	gt
20024cf6:	2700      	movgt	r7, #0
20024cf8:	2701      	movle	r7, #1
20024cfa:	4606      	movle	r6, r0
20024cfc:	f1a0 063c 	subgt.w	r6, r0, #60	@ 0x3c
20024d00:	4638      	mov	r0, r7
20024d02:	f7ff ffbf 	bl	20024c84 <HAL_PIN_Get_Base>
20024d06:	4680      	mov	r8, r0
20024d08:	2f00      	cmp	r7, #0
20024d0a:	f000 8150 	beq.w	20024fae <HAL_PIN_Set+0x2ce>
20024d0e:	f1a4 0026 	sub.w	r0, r4, #38	@ 0x26
20024d12:	2803      	cmp	r0, #3
20024d14:	d80a      	bhi.n	20024d2c <HAL_PIN_Set+0x4c>
20024d16:	f8df c2c4 	ldr.w	ip, [pc, #708]	@ 20024fdc <HAL_PIN_Set+0x2fc>
20024d1a:	f104 4380 	add.w	r3, r4, #1073741824	@ 0x40000000
20024d1e:	3b26      	subs	r3, #38	@ 0x26
20024d20:	f85c 2023 	ldr.w	r2, [ip, r3, lsl #2]
20024d24:	f022 0202 	bic.w	r2, r2, #2
20024d28:	f84c 2023 	str.w	r2, [ip, r3, lsl #2]
20024d2c:	f5a1 7390 	sub.w	r3, r1, #288	@ 0x120
20024d30:	b29b      	uxth	r3, r3
20024d32:	2b0b      	cmp	r3, #11
20024d34:	d804      	bhi.n	20024d40 <HAL_PIN_Set+0x60>
20024d36:	4620      	mov	r0, r4
20024d38:	f7ff ff12 	bl	20024b60 <HAL_PIN_SetUartFunc.part.0>
20024d3c:	4601      	mov	r1, r0
20024d3e:	e025      	b.n	20024d8c <HAL_PIN_Set+0xac>
20024d40:	f5a1 739c 	sub.w	r3, r1, #312	@ 0x138
20024d44:	b29b      	uxth	r3, r3
20024d46:	2b07      	cmp	r3, #7
20024d48:	d844      	bhi.n	20024dd4 <HAL_PIN_Set+0xf4>
20024d4a:	104a      	asrs	r2, r1, #1
20024d4c:	3a9c      	subs	r2, #156	@ 0x9c
20024d4e:	eba1 0142 	sub.w	r1, r1, r2, lsl #1
20024d52:	b289      	uxth	r1, r1
20024d54:	f5b1 7f9c 	cmp.w	r1, #312	@ 0x138
20024d58:	d037      	beq.n	20024dca <HAL_PIN_Set+0xea>
20024d5a:	f240 1339 	movw	r3, #313	@ 0x139
20024d5e:	4299      	cmp	r1, r3
20024d60:	f040 812c 	bne.w	20024fbc <HAL_PIN_Set+0x2dc>
20024d64:	f04f 0e08 	mov.w	lr, #8
20024d68:	f44f 5c7c 	mov.w	ip, #16128	@ 0x3f00
20024d6c:	4994      	ldr	r1, [pc, #592]	@ (20024fc0 <HAL_PIN_Set+0x2e0>)
20024d6e:	f1a4 030e 	sub.w	r3, r4, #14
20024d72:	f851 0022 	ldr.w	r0, [r1, r2, lsl #2]
20024d76:	fa03 f30e 	lsl.w	r3, r3, lr
20024d7a:	4043      	eors	r3, r0
20024d7c:	ea03 030c 	and.w	r3, r3, ip
20024d80:	4043      	eors	r3, r0
20024d82:	f841 3022 	str.w	r3, [r1, r2, lsl #2]
20024d86:	f504 7129 	add.w	r1, r4, #676	@ 0x2a4
20024d8a:	b289      	uxth	r1, r1
20024d8c:	463a      	mov	r2, r7
20024d8e:	4620      	mov	r0, r4
20024d90:	f7ff ff8e 	bl	20024cb0 <HAL_PIN_Func2Idx>
20024d94:	f1b0 0900 	subs.w	r9, r0, #0
20024d98:	dba7      	blt.n	20024cea <HAL_PIN_Set+0xa>
20024d9a:	f106 4680 	add.w	r6, r6, #1073741824	@ 0x40000000
20024d9e:	4629      	mov	r1, r5
20024da0:	4620      	mov	r0, r4
20024da2:	3e01      	subs	r6, #1
20024da4:	463a      	mov	r2, r7
20024da6:	f7ff ff33 	bl	20024c10 <HAL_PIN_SetAonPE>
20024daa:	f858 3026 	ldr.w	r3, [r8, r6, lsl #2]
20024dae:	f009 000f 	and.w	r0, r9, #15
20024db2:	f005 0530 	and.w	r5, r5, #48	@ 0x30
20024db6:	4305      	orrs	r5, r0
20024db8:	f023 033f 	bic.w	r3, r3, #63	@ 0x3f
20024dbc:	431d      	orrs	r5, r3
20024dbe:	f045 0540 	orr.w	r5, r5, #64	@ 0x40
20024dc2:	2000      	movs	r0, #0
20024dc4:	f848 5026 	str.w	r5, [r8, r6, lsl #2]
20024dc8:	e791      	b.n	20024cee <HAL_PIN_Set+0xe>
20024dca:	f04f 0e00 	mov.w	lr, #0
20024dce:	f04f 0c3f 	mov.w	ip, #63	@ 0x3f
20024dd2:	e7cb      	b.n	20024d6c <HAL_PIN_Set+0x8c>
20024dd4:	f5a1 73ec 	sub.w	r3, r1, #472	@ 0x1d8
20024dd8:	b29a      	uxth	r2, r3
20024dda:	2a09      	cmp	r2, #9
20024ddc:	d837      	bhi.n	20024e4e <HAL_PIN_Set+0x16e>
20024dde:	2205      	movs	r2, #5
20024de0:	fbb3 f3f2 	udiv	r3, r3, r2
20024de4:	ebc3 3283 	rsb	r2, r3, r3, lsl #14
20024de8:	ebc3 0282 	rsb	r2, r3, r2, lsl #2
20024dec:	440a      	add	r2, r1
20024dee:	b292      	uxth	r2, r2
20024df0:	f5a2 71ec 	sub.w	r1, r2, #472	@ 0x1d8
20024df4:	b288      	uxth	r0, r1
20024df6:	2803      	cmp	r0, #3
20024df8:	d814      	bhi.n	20024e24 <HAL_PIN_Set+0x144>
20024dfa:	f04f 0e3f 	mov.w	lr, #63	@ 0x3f
20024dfe:	4871      	ldr	r0, [pc, #452]	@ (20024fc4 <HAL_PIN_Set+0x2e4>)
20024e00:	00c9      	lsls	r1, r1, #3
20024e02:	f850 c023 	ldr.w	ip, [r0, r3, lsl #2]
20024e06:	f1a4 020e 	sub.w	r2, r4, #14
20024e0a:	408a      	lsls	r2, r1
20024e0c:	ea82 020c 	eor.w	r2, r2, ip
20024e10:	fa0e f101 	lsl.w	r1, lr, r1
20024e14:	400a      	ands	r2, r1
20024e16:	ea82 020c 	eor.w	r2, r2, ip
20024e1a:	f840 2023 	str.w	r2, [r0, r3, lsl #2]
20024e1e:	f204 2155 	addw	r1, r4, #597	@ 0x255
20024e22:	e7b2      	b.n	20024d8a <HAL_PIN_Set+0xaa>
20024e24:	f5b2 7fee 	cmp.w	r2, #476	@ 0x1dc
20024e28:	f040 80c8 	bne.w	20024fbc <HAL_PIN_Set+0x2dc>
20024e2c:	213f      	movs	r1, #63	@ 0x3f
20024e2e:	4866      	ldr	r0, [pc, #408]	@ (20024fc8 <HAL_PIN_Set+0x2e8>)
20024e30:	00da      	lsls	r2, r3, #3
20024e32:	f8d0 c06c 	ldr.w	ip, [r0, #108]	@ 0x6c
20024e36:	f1a4 030e 	sub.w	r3, r4, #14
20024e3a:	4093      	lsls	r3, r2
20024e3c:	ea83 030c 	eor.w	r3, r3, ip
20024e40:	fa01 f202 	lsl.w	r2, r1, r2
20024e44:	4013      	ands	r3, r2
20024e46:	ea83 030c 	eor.w	r3, r3, ip
20024e4a:	66c3      	str	r3, [r0, #108]	@ 0x6c
20024e4c:	e7e7      	b.n	20024e1e <HAL_PIN_Set+0x13e>
20024e4e:	f46f 7c01 	mvn.w	ip, #516	@ 0x204
20024e52:	eb01 020c 	add.w	r2, r1, ip
20024e56:	b293      	uxth	r3, r2
20024e58:	2b05      	cmp	r3, #5
20024e5a:	d828      	bhi.n	20024eae <HAL_PIN_Set+0x1ce>
20024e5c:	2303      	movs	r3, #3
20024e5e:	fbb2 f2f3 	udiv	r2, r2, r3
20024e62:	ebc2 3382 	rsb	r3, r2, r2, lsl #14
20024e66:	eb02 0383 	add.w	r3, r2, r3, lsl #2
20024e6a:	440b      	add	r3, r1
20024e6c:	f46f 7101 	mvn.w	r1, #516	@ 0x204
20024e70:	b29b      	uxth	r3, r3
20024e72:	eb03 0c01 	add.w	ip, r3, r1
20024e76:	fa1f fc8c 	uxth.w	ip, ip
20024e7a:	f1bc 0f02 	cmp.w	ip, #2
20024e7e:	f200 809d 	bhi.w	20024fbc <HAL_PIN_Set+0x2dc>
20024e82:	00db      	lsls	r3, r3, #3
20024e84:	f5a3 5381 	sub.w	r3, r3, #4128	@ 0x1020
20024e88:	4950      	ldr	r1, [pc, #320]	@ (20024fcc <HAL_PIN_Set+0x2ec>)
20024e8a:	f1a4 0e0e 	sub.w	lr, r4, #14
20024e8e:	3b08      	subs	r3, #8
20024e90:	fa0e f303 	lsl.w	r3, lr, r3
20024e94:	f8df e148 	ldr.w	lr, [pc, #328]	@ 20024fe0 <HAL_PIN_Set+0x300>
20024e98:	f851 0022 	ldr.w	r0, [r1, r2, lsl #2]
20024e9c:	f85e c02c 	ldr.w	ip, [lr, ip, lsl #2]
20024ea0:	4043      	eors	r3, r0
20024ea2:	ea03 030c 	and.w	r3, r3, ip
20024ea6:	4043      	eors	r3, r0
20024ea8:	f841 3022 	str.w	r3, [r1, r2, lsl #2]
20024eac:	e7b7      	b.n	20024e1e <HAL_PIN_Set+0x13e>
20024eae:	f46f 72f8 	mvn.w	r2, #496	@ 0x1f0
20024eb2:	188b      	adds	r3, r1, r2
20024eb4:	b29a      	uxth	r2, r3
20024eb6:	2a09      	cmp	r2, #9
20024eb8:	d82a      	bhi.n	20024f10 <HAL_PIN_Set+0x230>
20024eba:	f5b1 7ffc 	cmp.w	r1, #504	@ 0x1f8
20024ebe:	d216      	bcs.n	20024eee <HAL_PIN_Set+0x20e>
20024ec0:	0859      	lsrs	r1, r3, #1
20024ec2:	f013 0f01 	tst.w	r3, #1
20024ec6:	4b42      	ldr	r3, [pc, #264]	@ (20024fd0 <HAL_PIN_Set+0x2f0>)
20024ec8:	f04f 003f 	mov.w	r0, #63	@ 0x3f
20024ecc:	4a41      	ldr	r2, [pc, #260]	@ (20024fd4 <HAL_PIN_Set+0x2f4>)
20024ece:	bf18      	it	ne
20024ed0:	461a      	movne	r2, r3
20024ed2:	00c9      	lsls	r1, r1, #3
20024ed4:	4088      	lsls	r0, r1
20024ed6:	f8d2 c000 	ldr.w	ip, [r2]
20024eda:	f1a4 030e 	sub.w	r3, r4, #14
20024ede:	408b      	lsls	r3, r1
20024ee0:	ea83 030c 	eor.w	r3, r3, ip
20024ee4:	4003      	ands	r3, r0
20024ee6:	ea83 030c 	eor.w	r3, r3, ip
20024eea:	6013      	str	r3, [r2, #0]
20024eec:	e797      	b.n	20024e1e <HAL_PIN_Set+0x13e>
20024eee:	d007      	beq.n	20024f00 <HAL_PIN_Set+0x220>
20024ef0:	f240 13f9 	movw	r3, #505	@ 0x1f9
20024ef4:	4299      	cmp	r1, r3
20024ef6:	d107      	bne.n	20024f08 <HAL_PIN_Set+0x228>
20024ef8:	2100      	movs	r1, #0
20024efa:	203f      	movs	r0, #63	@ 0x3f
20024efc:	4a36      	ldr	r2, [pc, #216]	@ (20024fd8 <HAL_PIN_Set+0x2f8>)
20024efe:	e7ea      	b.n	20024ed6 <HAL_PIN_Set+0x1f6>
20024f00:	2110      	movs	r1, #16
20024f02:	f44f 107c 	mov.w	r0, #4128768	@ 0x3f0000
20024f06:	e7f9      	b.n	20024efc <HAL_PIN_Set+0x21c>
20024f08:	2108      	movs	r1, #8
20024f0a:	f44f 507c 	mov.w	r0, #16128	@ 0x3f00
20024f0e:	e7f5      	b.n	20024efc <HAL_PIN_Set+0x21c>
20024f10:	f46f 7358 	mvn.w	r3, #864	@ 0x360
20024f14:	18cb      	adds	r3, r1, r3
20024f16:	b29b      	uxth	r3, r3
20024f18:	2b05      	cmp	r3, #5
20024f1a:	f63f af37 	bhi.w	20024d8c <HAL_PIN_Set+0xac>
20024f1e:	2803      	cmp	r0, #3
20024f20:	d84c      	bhi.n	20024fbc <HAL_PIN_Set+0x2dc>
20024f22:	f104 4380 	add.w	r3, r4, #1073741824	@ 0x40000000
20024f26:	f2a1 3262 	subw	r2, r1, #866	@ 0x362
20024f2a:	f8df c0b0 	ldr.w	ip, [pc, #176]	@ 20024fdc <HAL_PIN_Set+0x2fc>
20024f2e:	3b26      	subs	r3, #38	@ 0x26
20024f30:	2a04      	cmp	r2, #4
20024f32:	d815      	bhi.n	20024f60 <HAL_PIN_Set+0x280>
20024f34:	e8df f002 	tbb	[pc, r2]
20024f38:	31032a38 	.word	0x31032a38
20024f3c:	23          	.byte	0x23
20024f3d:	00          	.byte	0x00
20024f3e:	f44f 5240 	mov.w	r2, #12288	@ 0x3000
20024f42:	f04f 4ae0 	mov.w	sl, #1879048192	@ 0x70000000
20024f46:	f04f 5e00 	mov.w	lr, #536870912	@ 0x20000000
20024f4a:	f8df 9098 	ldr.w	r9, [pc, #152]	@ 20024fe4 <HAL_PIN_Set+0x304>
20024f4e:	f8d9 0004 	ldr.w	r0, [r9, #4]
20024f52:	ea20 000a 	bic.w	r0, r0, sl
20024f56:	ea40 000e 	orr.w	r0, r0, lr
20024f5a:	f8c9 0004 	str.w	r0, [r9, #4]
20024f5e:	e000      	b.n	20024f62 <HAL_PIN_Set+0x282>
20024f60:	2200      	movs	r2, #0
20024f62:	f85c 0023 	ldr.w	r0, [ip, r3, lsl #2]
20024f66:	f420 40e0 	bic.w	r0, r0, #28672	@ 0x7000
20024f6a:	4302      	orrs	r2, r0
20024f6c:	f84c 2023 	str.w	r2, [ip, r3, lsl #2]
20024f70:	f85c 2023 	ldr.w	r2, [ip, r3, lsl #2]
20024f74:	f042 0202 	orr.w	r2, r2, #2
20024f78:	f84c 2023 	str.w	r2, [ip, r3, lsl #2]
20024f7c:	e706      	b.n	20024d8c <HAL_PIN_Set+0xac>
20024f7e:	f44f 5240 	mov.w	r2, #12288	@ 0x3000
20024f82:	f04f 4ae0 	mov.w	sl, #1879048192	@ 0x70000000
20024f86:	f04f 5e40 	mov.w	lr, #805306368	@ 0x30000000
20024f8a:	e7de      	b.n	20024f4a <HAL_PIN_Set+0x26a>
20024f8c:	f44f 5200 	mov.w	r2, #8192	@ 0x2000
20024f90:	f04f 6a60 	mov.w	sl, #234881024	@ 0xe000000
20024f94:	f04f 6e80 	mov.w	lr, #67108864	@ 0x4000000
20024f98:	e7d7      	b.n	20024f4a <HAL_PIN_Set+0x26a>
20024f9a:	f44f 5200 	mov.w	r2, #8192	@ 0x2000
20024f9e:	f04f 6a60 	mov.w	sl, #234881024	@ 0xe000000
20024fa2:	f04f 6ec0 	mov.w	lr, #100663296	@ 0x6000000
20024fa6:	e7d0      	b.n	20024f4a <HAL_PIN_Set+0x26a>
20024fa8:	f44f 5280 	mov.w	r2, #4096	@ 0x1000
20024fac:	e7d9      	b.n	20024f62 <HAL_PIN_Set+0x282>
20024fae:	f5a1 7396 	sub.w	r3, r1, #300	@ 0x12c
20024fb2:	b29b      	uxth	r3, r3
20024fb4:	2b07      	cmp	r3, #7
20024fb6:	f63f aee9 	bhi.w	20024d8c <HAL_PIN_Set+0xac>
20024fba:	e6bc      	b.n	20024d36 <HAL_PIN_Set+0x56>
20024fbc:	2100      	movs	r1, #0
20024fbe:	e6e5      	b.n	20024d8c <HAL_PIN_Set+0xac>
20024fc0:	5000b048 	.word	0x5000b048
20024fc4:	5000b064 	.word	0x5000b064
20024fc8:	5000b000 	.word	0x5000b000
20024fcc:	5000b070 	.word	0x5000b070
20024fd0:	5000b07c 	.word	0x5000b07c
20024fd4:	5000b078 	.word	0x5000b078
20024fd8:	5000b080 	.word	0x5000b080
20024fdc:	500cb05c 	.word	0x500cb05c
20024fe0:	2002baf0 	.word	0x2002baf0
20024fe4:	500c0000 	.word	0x500c0000

20024fe8 <HAL_PIN_Set_Analog>:
20024fe8:	283a      	cmp	r0, #58	@ 0x3a
20024fea:	b538      	push	{r3, r4, r5, lr}
20024fec:	bfcd      	iteet	gt
20024fee:	2500      	movgt	r5, #0
20024ff0:	2501      	movle	r5, #1
20024ff2:	4601      	movle	r1, r0
20024ff4:	f1a0 013c 	subgt.w	r1, r0, #60	@ 0x3c
20024ff8:	4604      	mov	r4, r0
20024ffa:	4628      	mov	r0, r5
20024ffc:	f7ff fe42 	bl	20024c84 <HAL_PIN_Get_Base>
20025000:	f101 4380 	add.w	r3, r1, #1073741824	@ 0x40000000
20025004:	3b01      	subs	r3, #1
20025006:	f850 1023 	ldr.w	r1, [r0, r3, lsl #2]
2002500a:	462a      	mov	r2, r5
2002500c:	f021 015f 	bic.w	r1, r1, #95	@ 0x5f
20025010:	f041 010f 	orr.w	r1, r1, #15
20025014:	f840 1023 	str.w	r1, [r0, r3, lsl #2]
20025018:	4620      	mov	r0, r4
2002501a:	2100      	movs	r1, #0
2002501c:	f7ff fdf8 	bl	20024c10 <HAL_PIN_SetAonPE>
20025020:	2000      	movs	r0, #0
20025022:	bd38      	pop	{r3, r4, r5, pc}

20025024 <HAL_PMU_EnableDLL>:
20025024:	4b05      	ldr	r3, [pc, #20]	@ (2002503c <HAL_PMU_EnableDLL+0x18>)
20025026:	6e9a      	ldr	r2, [r3, #104]	@ 0x68
20025028:	b120      	cbz	r0, 20025034 <HAL_PMU_EnableDLL+0x10>
2002502a:	f042 0220 	orr.w	r2, r2, #32
2002502e:	2000      	movs	r0, #0
20025030:	669a      	str	r2, [r3, #104]	@ 0x68
20025032:	4770      	bx	lr
20025034:	f022 0220 	bic.w	r2, r2, #32
20025038:	e7f9      	b.n	2002502e <HAL_PMU_EnableDLL+0xa>
2002503a:	bf00      	nop
2002503c:	500ca000 	.word	0x500ca000

20025040 <HAL_RCC_HCPU_ConfigSxModeVolt>:
20025040:	b507      	push	{r0, r1, r2, lr}
20025042:	4a13      	ldr	r2, [pc, #76]	@ (20025090 <HAL_RCC_HCPU_ConfigSxModeVolt+0x50>)
20025044:	4913      	ldr	r1, [pc, #76]	@ (20025094 <HAL_RCC_HCPU_ConfigSxModeVolt+0x54>)
20025046:	eb02 02c0 	add.w	r2, r2, r0, lsl #3
2002504a:	f8d1 309c 	ldr.w	r3, [r1, #156]	@ 0x9c
2002504e:	7892      	ldrb	r2, [r2, #2]
20025050:	2802      	cmp	r0, #2
20025052:	f362 0303 	bfi	r3, r2, #0, #4
20025056:	f8c1 309c 	str.w	r3, [r1, #156]	@ 0x9c
2002505a:	f10d 0007 	add.w	r0, sp, #7
2002505e:	d111      	bne.n	20025084 <HAL_RCC_HCPU_ConfigSxModeVolt+0x44>
20025060:	f007 fafc 	bl	2002c65c <HAL_PMU_GetHpsysVoutRef>
20025064:	b110      	cbz	r0, 2002506c <HAL_RCC_HCPU_ConfigSxModeVolt+0x2c>
20025066:	230b      	movs	r3, #11
20025068:	f88d 3007 	strb.w	r3, [sp, #7]
2002506c:	4a09      	ldr	r2, [pc, #36]	@ (20025094 <HAL_RCC_HCPU_ConfigSxModeVolt+0x54>)
2002506e:	f89d 1007 	ldrb.w	r1, [sp, #7]
20025072:	f8d2 3094 	ldr.w	r3, [r2, #148]	@ 0x94
20025076:	f361 0303 	bfi	r3, r1, #0, #4
2002507a:	f8c2 3094 	str.w	r3, [r2, #148]	@ 0x94
2002507e:	b003      	add	sp, #12
20025080:	f85d fb04 	ldr.w	pc, [sp], #4
20025084:	f007 faf6 	bl	2002c674 <HAL_PMU_GetHpsysVoutRef2>
20025088:	2800      	cmp	r0, #0
2002508a:	d0ef      	beq.n	2002506c <HAL_RCC_HCPU_ConfigSxModeVolt+0x2c>
2002508c:	230d      	movs	r3, #13
2002508e:	e7eb      	b.n	20025068 <HAL_RCC_HCPU_ConfigSxModeVolt+0x28>
20025090:	2002bb0c 	.word	0x2002bb0c
20025094:	500ca000 	.word	0x500ca000

20025098 <HAL_RCC_HCPU_GetClockSrc>:
20025098:	f04f 43a0 	mov.w	r3, #1342177280	@ 0x50000000
2002509c:	280d      	cmp	r0, #13
2002509e:	6a1a      	ldr	r2, [r3, #32]
200250a0:	d80d      	bhi.n	200250be <HAL_RCC_HCPU_GetClockSrc+0x26>
200250a2:	f642 73f1 	movw	r3, #12273	@ 0x2ff1
200250a6:	40c3      	lsrs	r3, r0
200250a8:	f013 0f01 	tst.w	r3, #1
200250ac:	bf0c      	ite	eq
200250ae:	2301      	moveq	r3, #1
200250b0:	2303      	movne	r3, #3
200250b2:	4083      	lsls	r3, r0
200250b4:	4013      	ands	r3, r2
200250b6:	fa23 f000 	lsr.w	r0, r3, r0
200250ba:	b2c0      	uxtb	r0, r0
200250bc:	4770      	bx	lr
200250be:	2301      	movs	r3, #1
200250c0:	e7f7      	b.n	200250b2 <HAL_RCC_HCPU_GetClockSrc+0x1a>
	...

200250c4 <HAL_RCC_HCPU_GetDLLFreq>:
200250c4:	2801      	cmp	r0, #1
200250c6:	d003      	beq.n	200250d0 <HAL_RCC_HCPU_GetDLLFreq+0xc>
200250c8:	2802      	cmp	r0, #2
200250ca:	d00e      	beq.n	200250ea <HAL_RCC_HCPU_GetDLLFreq+0x26>
200250cc:	2000      	movs	r0, #0
200250ce:	4770      	bx	lr
200250d0:	f04f 43a0 	mov.w	r3, #1342177280	@ 0x50000000
200250d4:	6adb      	ldr	r3, [r3, #44]	@ 0x2c
200250d6:	b163      	cbz	r3, 200250f2 <HAL_RCC_HCPU_GetDLLFreq+0x2e>
200250d8:	f013 0001 	ands.w	r0, r3, #1
200250dc:	d00a      	beq.n	200250f4 <HAL_RCC_HCPU_GetDLLFreq+0x30>
200250de:	4806      	ldr	r0, [pc, #24]	@ (200250f8 <HAL_RCC_HCPU_GetDLLFreq+0x34>)
200250e0:	f3c3 0383 	ubfx	r3, r3, #2, #4
200250e4:	fb03 0000 	mla	r0, r3, r0, r0
200250e8:	4770      	bx	lr
200250ea:	f04f 43a0 	mov.w	r3, #1342177280	@ 0x50000000
200250ee:	6b1b      	ldr	r3, [r3, #48]	@ 0x30
200250f0:	e7f1      	b.n	200250d6 <HAL_RCC_HCPU_GetDLLFreq+0x12>
200250f2:	4618      	mov	r0, r3
200250f4:	4770      	bx	lr
200250f6:	bf00      	nop
200250f8:	016e3600 	.word	0x016e3600

200250fc <HAL_RCC_HCPU_GetDLL1Freq>:
200250fc:	2001      	movs	r0, #1
200250fe:	f7ff bfe1 	b.w	200250c4 <HAL_RCC_HCPU_GetDLLFreq>
	...

20025104 <HAL_RCC_GetSysCLKFreq.part.0>:
20025104:	f04f 43a0 	mov.w	r3, #1342177280	@ 0x50000000
20025108:	6a1b      	ldr	r3, [r3, #32]
2002510a:	f003 0303 	and.w	r3, r3, #3
2002510e:	2b03      	cmp	r3, #3
20025110:	d101      	bne.n	20025116 <HAL_RCC_GetSysCLKFreq.part.0+0x12>
20025112:	f7ff bff3 	b.w	200250fc <HAL_RCC_HCPU_GetDLL1Freq>
20025116:	4801      	ldr	r0, [pc, #4]	@ (2002511c <HAL_RCC_GetSysCLKFreq.part.0+0x18>)
20025118:	4770      	bx	lr
2002511a:	bf00      	nop
2002511c:	02dc6c00 	.word	0x02dc6c00

20025120 <HAL_RCC_HCPU_GetDLL2Freq>:
20025120:	2002      	movs	r0, #2
20025122:	f7ff bfcf 	b.w	200250c4 <HAL_RCC_HCPU_GetDLLFreq>

20025126 <HAL_RCC_HCPU_GetDLL3Freq>:
20025126:	2000      	movs	r0, #0
20025128:	4770      	bx	lr
	...

2002512c <HAL_RCC_HCPU_EnableDLL>:
2002512c:	4b23      	ldr	r3, [pc, #140]	@ (200251bc <HAL_RCC_HCPU_EnableDLL+0x90>)
2002512e:	f1a1 71b7 	sub.w	r1, r1, #23986176	@ 0x16e0000
20025132:	f5a1 5158 	sub.w	r1, r1, #13824	@ 0x3600
20025136:	4299      	cmp	r1, r3
20025138:	b510      	push	{r4, lr}
2002513a:	d83c      	bhi.n	200251b6 <HAL_RCC_HCPU_EnableDLL+0x8a>
2002513c:	2801      	cmp	r0, #1
2002513e:	d002      	beq.n	20025146 <HAL_RCC_HCPU_EnableDLL+0x1a>
20025140:	2802      	cmp	r0, #2
20025142:	d036      	beq.n	200251b2 <HAL_RCC_HCPU_EnableDLL+0x86>
20025144:	e7fe      	b.n	20025144 <HAL_RCC_HCPU_EnableDLL+0x18>
20025146:	4c1e      	ldr	r4, [pc, #120]	@ (200251c0 <HAL_RCC_HCPU_EnableDLL+0x94>)
20025148:	4b1e      	ldr	r3, [pc, #120]	@ (200251c4 <HAL_RCC_HCPU_EnableDLL+0x98>)
2002514a:	f8d3 2094 	ldr.w	r2, [r3, #148]	@ 0x94
2002514e:	0790      	lsls	r0, r2, #30
20025150:	bf58      	it	pl
20025152:	f8d3 2094 	ldrpl.w	r2, [r3, #148]	@ 0x94
20025156:	f04f 0000 	mov.w	r0, #0
2002515a:	bf5c      	itt	pl
2002515c:	f042 0202 	orrpl.w	r2, r2, #2
20025160:	f8c3 2094 	strpl.w	r2, [r3, #148]	@ 0x94
20025164:	f8d3 2094 	ldr.w	r2, [r3, #148]	@ 0x94
20025168:	07d2      	lsls	r2, r2, #31
2002516a:	bf5e      	ittt	pl
2002516c:	f8d3 2094 	ldrpl.w	r2, [r3, #148]	@ 0x94
20025170:	f042 0201 	orrpl.w	r2, r2, #1
20025174:	f8c3 2094 	strpl.w	r2, [r3, #148]	@ 0x94
20025178:	4a13      	ldr	r2, [pc, #76]	@ (200251c8 <HAL_RCC_HCPU_EnableDLL+0x9c>)
2002517a:	6823      	ldr	r3, [r4, #0]
2002517c:	fbb1 f1f2 	udiv	r1, r1, r2
20025180:	f023 0301 	bic.w	r3, r3, #1
20025184:	6023      	str	r3, [r4, #0]
20025186:	6823      	ldr	r3, [r4, #0]
20025188:	f423 5300 	bic.w	r3, r3, #8192	@ 0x2000
2002518c:	f023 033c 	bic.w	r3, r3, #60	@ 0x3c
20025190:	ea43 0381 	orr.w	r3, r3, r1, lsl #2
20025194:	f443 5380 	orr.w	r3, r3, #4096	@ 0x1000
20025198:	f043 0301 	orr.w	r3, r3, #1
2002519c:	6023      	str	r3, [r4, #0]
2002519e:	f7fd f820 	bl	200221e2 <HAL_Delay_us>
200251a2:	200a      	movs	r0, #10
200251a4:	f7fd f81d 	bl	200221e2 <HAL_Delay_us>
200251a8:	6823      	ldr	r3, [r4, #0]
200251aa:	2b00      	cmp	r3, #0
200251ac:	dafc      	bge.n	200251a8 <HAL_RCC_HCPU_EnableDLL+0x7c>
200251ae:	2000      	movs	r0, #0
200251b0:	bd10      	pop	{r4, pc}
200251b2:	4c06      	ldr	r4, [pc, #24]	@ (200251cc <HAL_RCC_HCPU_EnableDLL+0xa0>)
200251b4:	e7c8      	b.n	20025148 <HAL_RCC_HCPU_EnableDLL+0x1c>
200251b6:	2001      	movs	r0, #1
200251b8:	e7fa      	b.n	200251b0 <HAL_RCC_HCPU_EnableDLL+0x84>
200251ba:	bf00      	nop
200251bc:	15752a00 	.word	0x15752a00
200251c0:	5000002c 	.word	0x5000002c
200251c4:	5000b000 	.word	0x5000b000
200251c8:	016e3600 	.word	0x016e3600
200251cc:	50000030 	.word	0x50000030

200251d0 <HAL_RCC_HCPU_EnableDLL1>:
200251d0:	4601      	mov	r1, r0
200251d2:	2001      	movs	r0, #1
200251d4:	f7ff bfaa 	b.w	2002512c <HAL_RCC_HCPU_EnableDLL>

200251d8 <HAL_RCC_HCPU_EnableDLL2>:
200251d8:	4601      	mov	r1, r0
200251da:	2002      	movs	r0, #2
200251dc:	f7ff bfa6 	b.w	2002512c <HAL_RCC_HCPU_EnableDLL>

200251e0 <HAL_RCC_HCPU_DisableDLL1>:
200251e0:	f04f 42a0 	mov.w	r2, #1342177280	@ 0x50000000
200251e4:	6ad3      	ldr	r3, [r2, #44]	@ 0x2c
200251e6:	2000      	movs	r0, #0
200251e8:	f023 0301 	bic.w	r3, r3, #1
200251ec:	62d3      	str	r3, [r2, #44]	@ 0x2c
200251ee:	4770      	bx	lr

200251f0 <HAL_RCC_GetSysCLKFreq>:
200251f0:	2801      	cmp	r0, #1
200251f2:	d101      	bne.n	200251f8 <HAL_RCC_GetSysCLKFreq+0x8>
200251f4:	f7ff bf86 	b.w	20025104 <HAL_RCC_GetSysCLKFreq.part.0>
200251f8:	4800      	ldr	r0, [pc, #0]	@ (200251fc <HAL_RCC_GetSysCLKFreq+0xc>)
200251fa:	4770      	bx	lr
200251fc:	02dc6c00 	.word	0x02dc6c00

20025200 <HAL_RCC_GetHCLKFreq>:
20025200:	1e02      	subs	r2, r0, #0
20025202:	bf08      	it	eq
20025204:	2201      	moveq	r2, #1
20025206:	b508      	push	{r3, lr}
20025208:	4610      	mov	r0, r2
2002520a:	f7ff fff1 	bl	200251f0 <HAL_RCC_GetSysCLKFreq>
2002520e:	2a01      	cmp	r2, #1
20025210:	d002      	beq.n	20025218 <HAL_RCC_GetHCLKFreq+0x18>
20025212:	2a02      	cmp	r2, #2
20025214:	d00a      	beq.n	2002522c <HAL_RCC_GetHCLKFreq+0x2c>
20025216:	e7fe      	b.n	20025216 <HAL_RCC_GetHCLKFreq+0x16>
20025218:	f04f 43a0 	mov.w	r3, #1342177280	@ 0x50000000
2002521c:	6a5b      	ldr	r3, [r3, #36]	@ 0x24
2002521e:	b2db      	uxtb	r3, r3
20025220:	2b01      	cmp	r3, #1
20025222:	bfb8      	it	lt
20025224:	2301      	movlt	r3, #1
20025226:	fbb0 f0f3 	udiv	r0, r0, r3
2002522a:	bd08      	pop	{r3, pc}
2002522c:	f04f 4380 	mov.w	r3, #1073741824	@ 0x40000000
20025230:	695b      	ldr	r3, [r3, #20]
20025232:	f003 033f 	and.w	r3, r3, #63	@ 0x3f
20025236:	e7f3      	b.n	20025220 <HAL_RCC_GetHCLKFreq+0x20>

20025238 <HAL_RCC_HCPU_ClockSelect>:
20025238:	f04f 43a0 	mov.w	r3, #1342177280	@ 0x50000000
2002523c:	b510      	push	{r4, lr}
2002523e:	280d      	cmp	r0, #13
20025240:	6a1b      	ldr	r3, [r3, #32]
20025242:	d818      	bhi.n	20025276 <HAL_RCC_HCPU_ClockSelect+0x3e>
20025244:	f642 72f1 	movw	r2, #12273	@ 0x2ff1
20025248:	40c2      	lsrs	r2, r0
2002524a:	f012 0f01 	tst.w	r2, #1
2002524e:	bf0c      	ite	eq
20025250:	2201      	moveq	r2, #1
20025252:	2203      	movne	r2, #3
20025254:	fa02 f400 	lsl.w	r4, r2, r0
20025258:	4011      	ands	r1, r2
2002525a:	f04f 42a0 	mov.w	r2, #1342177280	@ 0x50000000
2002525e:	ea23 0304 	bic.w	r3, r3, r4
20025262:	4081      	lsls	r1, r0
20025264:	430b      	orrs	r3, r1
20025266:	6213      	str	r3, [r2, #32]
20025268:	b920      	cbnz	r0, 20025274 <HAL_RCC_HCPU_ClockSelect+0x3c>
2002526a:	2001      	movs	r0, #1
2002526c:	f7ff ffc8 	bl	20025200 <HAL_RCC_GetHCLKFreq>
20025270:	4b02      	ldr	r3, [pc, #8]	@ (2002527c <HAL_RCC_HCPU_ClockSelect+0x44>)
20025272:	6018      	str	r0, [r3, #0]
20025274:	bd10      	pop	{r4, pc}
20025276:	2201      	movs	r2, #1
20025278:	e7ec      	b.n	20025254 <HAL_RCC_HCPU_ClockSelect+0x1c>
2002527a:	bf00      	nop
2002527c:	20002c10 	.word	0x20002c10

20025280 <HAL_RCC_HCPU_SetDiv>:
20025280:	2800      	cmp	r0, #0
20025282:	bfd8      	it	le
20025284:	2000      	movle	r0, #0
20025286:	b508      	push	{r3, lr}
20025288:	bfcc      	ite	gt
2002528a:	23ff      	movgt	r3, #255	@ 0xff
2002528c:	4603      	movle	r3, r0
2002528e:	2900      	cmp	r1, #0
20025290:	db12      	blt.n	200252b8 <HAL_RCC_HCPU_SetDiv+0x38>
20025292:	2a00      	cmp	r2, #0
20025294:	f443 63e0 	orr.w	r3, r3, #1792	@ 0x700
20025298:	ea40 2001 	orr.w	r0, r0, r1, lsl #8
2002529c:	da0e      	bge.n	200252bc <HAL_RCC_HCPU_SetDiv+0x3c>
2002529e:	f04f 41a0 	mov.w	r1, #1342177280	@ 0x50000000
200252a2:	6a4a      	ldr	r2, [r1, #36]	@ 0x24
200252a4:	ea22 0303 	bic.w	r3, r2, r3
200252a8:	4303      	orrs	r3, r0
200252aa:	624b      	str	r3, [r1, #36]	@ 0x24
200252ac:	2001      	movs	r0, #1
200252ae:	f7ff ffa7 	bl	20025200 <HAL_RCC_GetHCLKFreq>
200252b2:	4b07      	ldr	r3, [pc, #28]	@ (200252d0 <HAL_RCC_HCPU_SetDiv+0x50>)
200252b4:	6018      	str	r0, [r3, #0]
200252b6:	bd08      	pop	{r3, pc}
200252b8:	2a00      	cmp	r2, #0
200252ba:	db04      	blt.n	200252c6 <HAL_RCC_HCPU_SetDiv+0x46>
200252bc:	f443 43e0 	orr.w	r3, r3, #28672	@ 0x7000
200252c0:	ea40 3002 	orr.w	r0, r0, r2, lsl #12
200252c4:	e7eb      	b.n	2002529e <HAL_RCC_HCPU_SetDiv+0x1e>
200252c6:	2b00      	cmp	r3, #0
200252c8:	d0f0      	beq.n	200252ac <HAL_RCC_HCPU_SetDiv+0x2c>
200252ca:	23ff      	movs	r3, #255	@ 0xff
200252cc:	e7e7      	b.n	2002529e <HAL_RCC_HCPU_SetDiv+0x1e>
200252ce:	bf00      	nop
200252d0:	20002c10 	.word	0x20002c10

200252d4 <HAL_RCC_HCPU_SwitchDvfsD2S>:
200252d4:	b570      	push	{r4, r5, r6, lr}
200252d6:	460c      	mov	r4, r1
200252d8:	4d19      	ldr	r5, [pc, #100]	@ (20025340 <HAL_RCC_HCPU_SwitchDvfsD2S+0x6c>)
200252da:	4606      	mov	r6, r0
200252dc:	f7ff feb0 	bl	20025040 <HAL_RCC_HCPU_ConfigSxModeVolt>
200252e0:	692b      	ldr	r3, [r5, #16]
200252e2:	20fa      	movs	r0, #250	@ 0xfa
200252e4:	f023 0304 	bic.w	r3, r3, #4
200252e8:	612b      	str	r3, [r5, #16]
200252ea:	f7fc ff7a 	bl	200221e2 <HAL_Delay_us>
200252ee:	2c30      	cmp	r4, #48	@ 0x30
200252f0:	d80d      	bhi.n	2002530e <HAL_RCC_HCPU_SwitchDvfsD2S+0x3a>
200252f2:	2100      	movs	r1, #0
200252f4:	4608      	mov	r0, r1
200252f6:	f7ff ff9f 	bl	20025238 <HAL_RCC_HCPU_ClockSelect>
200252fa:	2030      	movs	r0, #48	@ 0x30
200252fc:	2204      	movs	r2, #4
200252fe:	2100      	movs	r1, #0
20025300:	fbb0 f0f4 	udiv	r0, r0, r4
20025304:	f7ff ffbc 	bl	20025280 <HAL_RCC_HCPU_SetDiv>
20025308:	2400      	movs	r4, #0
2002530a:	4620      	mov	r0, r4
2002530c:	bd70      	pop	{r4, r5, r6, pc}
2002530e:	f7fd fcf1 	bl	20022cf4 <HAL_HPAON_EnableXT48>
20025312:	480c      	ldr	r0, [pc, #48]	@ (20025344 <HAL_RCC_HCPU_SwitchDvfsD2S+0x70>)
20025314:	eb00 00c6 	add.w	r0, r0, r6, lsl #3
20025318:	6843      	ldr	r3, [r0, #4]
2002531a:	480b      	ldr	r0, [pc, #44]	@ (20025348 <HAL_RCC_HCPU_SwitchDvfsD2S+0x74>)
2002531c:	61eb      	str	r3, [r5, #28]
2002531e:	4360      	muls	r0, r4
20025320:	f7ff ff56 	bl	200251d0 <HAL_RCC_HCPU_EnableDLL1>
20025324:	4604      	mov	r4, r0
20025326:	2800      	cmp	r0, #0
20025328:	d1ef      	bne.n	2002530a <HAL_RCC_HCPU_SwitchDvfsD2S+0x36>
2002532a:	2101      	movs	r1, #1
2002532c:	2206      	movs	r2, #6
2002532e:	4608      	mov	r0, r1
20025330:	f7ff ffa6 	bl	20025280 <HAL_RCC_HCPU_SetDiv>
20025334:	2103      	movs	r1, #3
20025336:	4620      	mov	r0, r4
20025338:	f7ff ff7e 	bl	20025238 <HAL_RCC_HCPU_ClockSelect>
2002533c:	e7e4      	b.n	20025308 <HAL_RCC_HCPU_SwitchDvfsD2S+0x34>
2002533e:	bf00      	nop
20025340:	5000b000 	.word	0x5000b000
20025344:	2002bb0c 	.word	0x2002bb0c
20025348:	000f4240 	.word	0x000f4240

2002534c <HAL_RCC_HCPU_SwitchDvfsS2D.isra.0>:
2002534c:	e92d 41f3 	stmdb	sp!, {r0, r1, r4, r5, r6, r7, r8, lr}
20025350:	4c1d      	ldr	r4, [pc, #116]	@ (200253c8 <HAL_RCC_HCPU_SwitchDvfsS2D.isra.0+0x7c>)
20025352:	4f1e      	ldr	r7, [pc, #120]	@ (200253cc <HAL_RCC_HCPU_SwitchDvfsS2D.isra.0+0x80>)
20025354:	eb04 02c0 	add.w	r2, r4, r0, lsl #3
20025358:	6b3b      	ldr	r3, [r7, #48]	@ 0x30
2002535a:	7892      	ldrb	r2, [r2, #2]
2002535c:	4605      	mov	r5, r0
2002535e:	f362 5317 	bfi	r3, r2, #20, #4
20025362:	ea4f 08c0 	mov.w	r8, r0, lsl #3
20025366:	633b      	str	r3, [r7, #48]	@ 0x30
20025368:	f10d 0007 	add.w	r0, sp, #7
2002536c:	460e      	mov	r6, r1
2002536e:	f007 f975 	bl	2002c65c <HAL_PMU_GetHpsysVoutRef>
20025372:	b110      	cbz	r0, 2002537a <HAL_RCC_HCPU_SwitchDvfsS2D.isra.0+0x2e>
20025374:	230b      	movs	r3, #11
20025376:	f88d 3007 	strb.w	r3, [sp, #7]
2002537a:	f89d 1007 	ldrb.w	r1, [sp, #7]
2002537e:	f914 2035 	ldrsb.w	r2, [r4, r5, lsl #3]
20025382:	6cfb      	ldr	r3, [r7, #76]	@ 0x4c
20025384:	440a      	add	r2, r1
20025386:	2100      	movs	r1, #0
20025388:	f362 0385 	bfi	r3, r2, #2, #4
2002538c:	4608      	mov	r0, r1
2002538e:	64fb      	str	r3, [r7, #76]	@ 0x4c
20025390:	f7ff ff52 	bl	20025238 <HAL_RCC_HCPU_ClockSelect>
20025394:	2e30      	cmp	r6, #48	@ 0x30
20025396:	d900      	bls.n	2002539a <HAL_RCC_HCPU_SwitchDvfsS2D.isra.0+0x4e>
20025398:	e7fe      	b.n	20025398 <HAL_RCC_HCPU_SwitchDvfsS2D.isra.0+0x4c>
2002539a:	2030      	movs	r0, #48	@ 0x30
2002539c:	2204      	movs	r2, #4
2002539e:	2100      	movs	r1, #0
200253a0:	fbb0 f0f6 	udiv	r0, r0, r6
200253a4:	f7ff ff6c 	bl	20025280 <HAL_RCC_HCPU_SetDiv>
200253a8:	f7ff ff1a 	bl	200251e0 <HAL_RCC_HCPU_DisableDLL1>
200253ac:	f7fd fcae 	bl	20022d0c <HAL_HPAON_DisableXT48>
200253b0:	4444      	add	r4, r8
200253b2:	4b07      	ldr	r3, [pc, #28]	@ (200253d0 <HAL_RCC_HCPU_SwitchDvfsS2D.isra.0+0x84>)
200253b4:	6862      	ldr	r2, [r4, #4]
200253b6:	61da      	str	r2, [r3, #28]
200253b8:	691a      	ldr	r2, [r3, #16]
200253ba:	f042 0204 	orr.w	r2, r2, #4
200253be:	611a      	str	r2, [r3, #16]
200253c0:	b002      	add	sp, #8
200253c2:	e8bd 81f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, pc}
200253c6:	bf00      	nop
200253c8:	2002bb0c 	.word	0x2002bb0c
200253cc:	500ca000 	.word	0x500ca000
200253d0:	5000b000 	.word	0x5000b000

200253d4 <HAL_RCC_HCPU_ConfigDvfs>:
200253d4:	b570      	push	{r4, r5, r6, lr}
200253d6:	4e31      	ldr	r6, [pc, #196]	@ (2002549c <HAL_RCC_HCPU_ConfigDvfs+0xc8>)
200253d8:	4605      	mov	r5, r0
200253da:	7833      	ldrb	r3, [r6, #0]
200253dc:	460c      	mov	r4, r1
200253de:	2b01      	cmp	r3, #1
200253e0:	d943      	bls.n	2002546a <HAL_RCC_HCPU_ConfigDvfs+0x96>
200253e2:	3b02      	subs	r3, #2
200253e4:	2b01      	cmp	r3, #1
200253e6:	d902      	bls.n	200253ee <HAL_RCC_HCPU_ConfigDvfs+0x1a>
200253e8:	2501      	movs	r5, #1
200253ea:	4628      	mov	r0, r5
200253ec:	bd70      	pop	{r4, r5, r6, pc}
200253ee:	4b2c      	ldr	r3, [pc, #176]	@ (200254a0 <HAL_RCC_HCPU_ConfigDvfs+0xcc>)
200253f0:	f853 2021 	ldr.w	r2, [r3, r1, lsl #2]
200253f4:	f7ff fe94 	bl	20025120 <HAL_RCC_HCPU_GetDLL2Freq>
200253f8:	4290      	cmp	r0, r2
200253fa:	d8f5      	bhi.n	200253e8 <HAL_RCC_HCPU_ConfigDvfs+0x14>
200253fc:	2901      	cmp	r1, #1
200253fe:	d805      	bhi.n	2002540c <HAL_RCC_HCPU_ConfigDvfs+0x38>
20025400:	4629      	mov	r1, r5
20025402:	4620      	mov	r0, r4
20025404:	f7ff ffa2 	bl	2002534c <HAL_RCC_HCPU_SwitchDvfsS2D.isra.0>
20025408:	2500      	movs	r5, #0
2002540a:	e035      	b.n	20025478 <HAL_RCC_HCPU_ConfigDvfs+0xa4>
2002540c:	2100      	movs	r1, #0
2002540e:	4608      	mov	r0, r1
20025410:	f7ff ff12 	bl	20025238 <HAL_RCC_HCPU_ClockSelect>
20025414:	4620      	mov	r0, r4
20025416:	f7ff fe13 	bl	20025040 <HAL_RCC_HCPU_ConfigSxModeVolt>
2002541a:	20fa      	movs	r0, #250	@ 0xfa
2002541c:	f7fc fee1 	bl	200221e2 <HAL_Delay_us>
20025420:	f7ff fede 	bl	200251e0 <HAL_RCC_HCPU_DisableDLL1>
20025424:	2d30      	cmp	r5, #48	@ 0x30
20025426:	d80d      	bhi.n	20025444 <HAL_RCC_HCPU_ConfigDvfs+0x70>
20025428:	f7fd fc70 	bl	20022d0c <HAL_HPAON_DisableXT48>
2002542c:	2100      	movs	r1, #0
2002542e:	4608      	mov	r0, r1
20025430:	f7ff ff02 	bl	20025238 <HAL_RCC_HCPU_ClockSelect>
20025434:	2204      	movs	r2, #4
20025436:	2100      	movs	r1, #0
20025438:	2030      	movs	r0, #48	@ 0x30
2002543a:	fbb0 f0f5 	udiv	r0, r0, r5
2002543e:	f7ff ff1f 	bl	20025280 <HAL_RCC_HCPU_SetDiv>
20025442:	e7e1      	b.n	20025408 <HAL_RCC_HCPU_ConfigDvfs+0x34>
20025444:	f7fd fc56 	bl	20022cf4 <HAL_HPAON_EnableXT48>
20025448:	4816      	ldr	r0, [pc, #88]	@ (200254a4 <HAL_RCC_HCPU_ConfigDvfs+0xd0>)
2002544a:	4368      	muls	r0, r5
2002544c:	f7ff fec0 	bl	200251d0 <HAL_RCC_HCPU_EnableDLL1>
20025450:	4605      	mov	r5, r0
20025452:	2800      	cmp	r0, #0
20025454:	d1c8      	bne.n	200253e8 <HAL_RCC_HCPU_ConfigDvfs+0x14>
20025456:	2101      	movs	r1, #1
20025458:	2206      	movs	r2, #6
2002545a:	4608      	mov	r0, r1
2002545c:	f7ff ff10 	bl	20025280 <HAL_RCC_HCPU_SetDiv>
20025460:	2103      	movs	r1, #3
20025462:	4628      	mov	r0, r5
20025464:	f7ff fee8 	bl	20025238 <HAL_RCC_HCPU_ClockSelect>
20025468:	e7ce      	b.n	20025408 <HAL_RCC_HCPU_ConfigDvfs+0x34>
2002546a:	2901      	cmp	r1, #1
2002546c:	d909      	bls.n	20025482 <HAL_RCC_HCPU_ConfigDvfs+0xae>
2002546e:	4601      	mov	r1, r0
20025470:	4620      	mov	r0, r4
20025472:	f7ff ff2f 	bl	200252d4 <HAL_RCC_HCPU_SwitchDvfsD2S>
20025476:	4605      	mov	r5, r0
20025478:	2000      	movs	r0, #0
2002547a:	7034      	strb	r4, [r6, #0]
2002547c:	f7fc feb1 	bl	200221e2 <HAL_Delay_us>
20025480:	e7b3      	b.n	200253ea <HAL_RCC_HCPU_ConfigDvfs+0x16>
20025482:	428b      	cmp	r3, r1
20025484:	d103      	bne.n	2002548e <HAL_RCC_HCPU_ConfigDvfs+0xba>
20025486:	f04f 32ff 	mov.w	r2, #4294967295
2002548a:	4611      	mov	r1, r2
2002548c:	e7d4      	b.n	20025438 <HAL_RCC_HCPU_ConfigDvfs+0x64>
2002548e:	2190      	movs	r1, #144	@ 0x90
20025490:	2002      	movs	r0, #2
20025492:	f7ff ff1f 	bl	200252d4 <HAL_RCC_HCPU_SwitchDvfsD2S>
20025496:	2800      	cmp	r0, #0
20025498:	d1a6      	bne.n	200253e8 <HAL_RCC_HCPU_ConfigDvfs+0x14>
2002549a:	e7b1      	b.n	20025400 <HAL_RCC_HCPU_ConfigDvfs+0x2c>
2002549c:	20002c14 	.word	0x20002c14
200254a0:	2002bafc 	.word	0x2002bafc
200254a4:	000f4240 	.word	0x000f4240

200254a8 <HAL_RCC_Reset_and_Halt_LCPU>:
200254a8:	4a13      	ldr	r2, [pc, #76]	@ (200254f8 <HAL_RCC_Reset_and_Halt_LCPU+0x50>)
200254aa:	6813      	ldr	r3, [r2, #0]
200254ac:	0759      	lsls	r1, r3, #29
200254ae:	d421      	bmi.n	200254f4 <HAL_RCC_Reset_and_Halt_LCPU+0x4c>
200254b0:	6811      	ldr	r1, [r2, #0]
200254b2:	2800      	cmp	r0, #0
200254b4:	bf0c      	ite	eq
200254b6:	2301      	moveq	r3, #1
200254b8:	f04f 33ff 	movne.w	r3, #4294967295
200254bc:	f041 0104 	orr.w	r1, r1, #4
200254c0:	6011      	str	r1, [r2, #0]
200254c2:	f04f 4280 	mov.w	r2, #1073741824	@ 0x40000000
200254c6:	f443 1380 	orr.w	r3, r3, #1048576	@ 0x100000
200254ca:	6013      	str	r3, [r2, #0]
200254cc:	6811      	ldr	r1, [r2, #0]
200254ce:	2900      	cmp	r1, #0
200254d0:	d0fc      	beq.n	200254cc <HAL_RCC_Reset_and_Halt_LCPU+0x24>
200254d2:	4a09      	ldr	r2, [pc, #36]	@ (200254f8 <HAL_RCC_Reset_and_Halt_LCPU+0x50>)
200254d4:	6c11      	ldr	r1, [r2, #64]	@ 0x40
200254d6:	06c8      	lsls	r0, r1, #27
200254d8:	d506      	bpl.n	200254e8 <HAL_RCC_Reset_and_Halt_LCPU+0x40>
200254da:	6c11      	ldr	r1, [r2, #64]	@ 0x40
200254dc:	f041 0102 	orr.w	r1, r1, #2
200254e0:	6411      	str	r1, [r2, #64]	@ 0x40
200254e2:	6c11      	ldr	r1, [r2, #64]	@ 0x40
200254e4:	06c9      	lsls	r1, r1, #27
200254e6:	d4fc      	bmi.n	200254e2 <HAL_RCC_Reset_and_Halt_LCPU+0x3a>
200254e8:	f04f 4180 	mov.w	r1, #1073741824	@ 0x40000000
200254ec:	680a      	ldr	r2, [r1, #0]
200254ee:	ea22 0303 	bic.w	r3, r2, r3
200254f2:	600b      	str	r3, [r1, #0]
200254f4:	4770      	bx	lr
200254f6:	bf00      	nop
200254f8:	40040000 	.word	0x40040000

200254fc <HAL_RCC_EnableModule>:
200254fc:	1c43      	adds	r3, r0, #1
200254fe:	d013      	beq.n	20025528 <HAL_RCC_EnableModule+0x2c>
20025500:	f010 0fe0 	tst.w	r0, #224	@ 0xe0
20025504:	b281      	uxth	r1, r0
20025506:	d000      	beq.n	2002550a <HAL_RCC_EnableModule+0xe>
20025508:	e7fe      	b.n	20025508 <HAL_RCC_EnableModule+0xc>
2002550a:	f410 6f40 	tst.w	r0, #3072	@ 0xc00
2002550e:	f3c0 2281 	ubfx	r2, r0, #10, #2
20025512:	f3c0 2301 	ubfx	r3, r0, #8, #2
20025516:	d108      	bne.n	2002552a <HAL_RCC_EnableModule+0x2e>
20025518:	009b      	lsls	r3, r3, #2
2002551a:	f103 43a0 	add.w	r3, r3, #1342177280	@ 0x50000000
2002551e:	3310      	adds	r3, #16
20025520:	2201      	movs	r2, #1
20025522:	b2c9      	uxtb	r1, r1
20025524:	408a      	lsls	r2, r1
20025526:	601a      	str	r2, [r3, #0]
20025528:	4770      	bx	lr
2002552a:	2a01      	cmp	r2, #1
2002552c:	d104      	bne.n	20025538 <HAL_RCC_EnableModule+0x3c>
2002552e:	009b      	lsls	r3, r3, #2
20025530:	f103 4380 	add.w	r3, r3, #1073741824	@ 0x40000000
20025534:	3308      	adds	r3, #8
20025536:	e7f3      	b.n	20025520 <HAL_RCC_EnableModule+0x24>
20025538:	e7fe      	b.n	20025538 <HAL_RCC_EnableModule+0x3c>

2002553a <HAL_RCC_HCPU_ConfigHCLK>:
2002553a:	28f0      	cmp	r0, #240	@ 0xf0
2002553c:	d80d      	bhi.n	2002555a <HAL_RCC_HCPU_ConfigHCLK+0x20>
2002553e:	2890      	cmp	r0, #144	@ 0x90
20025540:	d807      	bhi.n	20025552 <HAL_RCC_HCPU_ConfigHCLK+0x18>
20025542:	2830      	cmp	r0, #48	@ 0x30
20025544:	d807      	bhi.n	20025556 <HAL_RCC_HCPU_ConfigHCLK+0x1c>
20025546:	2818      	cmp	r0, #24
20025548:	bf94      	ite	ls
2002554a:	2100      	movls	r1, #0
2002554c:	2101      	movhi	r1, #1
2002554e:	f7ff bf41 	b.w	200253d4 <HAL_RCC_HCPU_ConfigDvfs>
20025552:	2103      	movs	r1, #3
20025554:	e7fb      	b.n	2002554e <HAL_RCC_HCPU_ConfigHCLK+0x14>
20025556:	2102      	movs	r1, #2
20025558:	e7f9      	b.n	2002554e <HAL_RCC_HCPU_ConfigHCLK+0x14>
2002555a:	2001      	movs	r0, #1
2002555c:	4770      	bx	lr

2002555e <spi_nor_get_ext_cfg_by_id>:
2002555e:	2000      	movs	r0, #0
20025560:	4770      	bx	lr

20025562 <spi_nor_get_user_flash_cfg>:
20025562:	2000      	movs	r0, #0
20025564:	4770      	bx	lr
	...

20025568 <spi_flash_get_rdid>:
20025568:	b5f8      	push	{r3, r4, r5, r6, r7, lr}
2002556a:	4604      	mov	r4, r0
2002556c:	3801      	subs	r0, #1
2002556e:	b2c0      	uxtb	r0, r0
20025570:	28fd      	cmp	r0, #253	@ 0xfd
20025572:	d816      	bhi.n	200255a2 <spi_flash_get_rdid+0x3a>
20025574:	2500      	movs	r5, #0
20025576:	4e0d      	ldr	r6, [pc, #52]	@ (200255ac <spi_flash_get_rdid+0x44>)
20025578:	f856 0b04 	ldr.w	r0, [r6], #4
2002557c:	7807      	ldrb	r7, [r0, #0]
2002557e:	b937      	cbnz	r7, 2002558e <spi_flash_get_rdid+0x26>
20025580:	3501      	adds	r5, #1
20025582:	2d06      	cmp	r5, #6
20025584:	d1f8      	bne.n	20025578 <spi_flash_get_rdid+0x10>
20025586:	4620      	mov	r0, r4
20025588:	f7ff ffeb 	bl	20025562 <spi_nor_get_user_flash_cfg>
2002558c:	e00d      	b.n	200255aa <spi_flash_get_rdid+0x42>
2002558e:	42a7      	cmp	r7, r4
20025590:	d105      	bne.n	2002559e <spi_flash_get_rdid+0x36>
20025592:	7847      	ldrb	r7, [r0, #1]
20025594:	4297      	cmp	r7, r2
20025596:	d102      	bne.n	2002559e <spi_flash_get_rdid+0x36>
20025598:	7887      	ldrb	r7, [r0, #2]
2002559a:	428f      	cmp	r7, r1
2002559c:	d003      	beq.n	200255a6 <spi_flash_get_rdid+0x3e>
2002559e:	3008      	adds	r0, #8
200255a0:	e7ec      	b.n	2002557c <spi_flash_get_rdid+0x14>
200255a2:	2000      	movs	r0, #0
200255a4:	e001      	b.n	200255aa <spi_flash_get_rdid+0x42>
200255a6:	b103      	cbz	r3, 200255aa <spi_flash_get_rdid+0x42>
200255a8:	701d      	strb	r5, [r3, #0]
200255aa:	bdf8      	pop	{r3, r4, r5, r6, r7, pc}
200255ac:	20002c18 	.word	0x20002c18

200255b0 <spi_flash_get_cmd_by_id>:
200255b0:	b507      	push	{r0, r1, r2, lr}
200255b2:	f10d 0307 	add.w	r3, sp, #7
200255b6:	f7ff ffd7 	bl	20025568 <spi_flash_get_rdid>
200255ba:	4b06      	ldr	r3, [pc, #24]	@ (200255d4 <spi_flash_get_cmd_by_id+0x24>)
200255bc:	b140      	cbz	r0, 200255d0 <spi_flash_get_cmd_by_id+0x20>
200255be:	f44f 7105 	mov.w	r1, #532	@ 0x214
200255c2:	f89d 2007 	ldrb.w	r2, [sp, #7]
200255c6:	fb01 3002 	mla	r0, r1, r2, r3
200255ca:	b003      	add	sp, #12
200255cc:	f85d fb04 	ldr.w	pc, [sp], #4
200255d0:	4618      	mov	r0, r3
200255d2:	e7fa      	b.n	200255ca <spi_flash_get_cmd_by_id+0x1a>
200255d4:	20002e60 	.word	0x20002e60

200255d8 <spi_flash_get_size_by_id>:
200255d8:	b508      	push	{r3, lr}
200255da:	2300      	movs	r3, #0
200255dc:	f7ff ffc4 	bl	20025568 <spi_flash_get_rdid>
200255e0:	b108      	cbz	r0, 200255e6 <spi_flash_get_size_by_id+0xe>
200255e2:	6840      	ldr	r0, [r0, #4]
200255e4:	bd08      	pop	{r3, pc}
200255e6:	f44f 2000 	mov.w	r0, #524288	@ 0x80000
200255ea:	e7fb      	b.n	200255e4 <spi_flash_get_size_by_id+0xc>

200255ec <spi_flash_is_support_dtr>:
200255ec:	b508      	push	{r3, lr}
200255ee:	2300      	movs	r3, #0
200255f0:	f7ff ffba 	bl	20025568 <spi_flash_get_rdid>
200255f4:	b110      	cbz	r0, 200255fc <spi_flash_is_support_dtr+0x10>
200255f6:	78c0      	ldrb	r0, [r0, #3]
200255f8:	f000 0001 	and.w	r0, r0, #1
200255fc:	bd08      	pop	{r3, pc}
	...

20025600 <spi_flash_get_otp_base>:
20025600:	b508      	push	{r3, lr}
20025602:	2300      	movs	r3, #0
20025604:	f7ff ffb0 	bl	20025568 <spi_flash_get_rdid>
20025608:	b130      	cbz	r0, 20025618 <spi_flash_get_otp_base+0x18>
2002560a:	78c3      	ldrb	r3, [r0, #3]
2002560c:	4803      	ldr	r0, [pc, #12]	@ (2002561c <spi_flash_get_otp_base+0x1c>)
2002560e:	f003 0306 	and.w	r3, r3, #6
20025612:	2b02      	cmp	r3, #2
20025614:	bf18      	it	ne
20025616:	2000      	movne	r0, #0
20025618:	bd08      	pop	{r3, pc}
2002561a:	bf00      	nop
2002561c:	00ffc000 	.word	0x00ffc000

20025620 <spi_nand_get_user_flash_cfg>:
20025620:	2000      	movs	r0, #0
20025622:	4770      	bx	lr

20025624 <spi_nand_get_rdid>:
20025624:	b5f8      	push	{r3, r4, r5, r6, r7, lr}
20025626:	4604      	mov	r4, r0
20025628:	3801      	subs	r0, #1
2002562a:	b2c0      	uxtb	r0, r0
2002562c:	28fd      	cmp	r0, #253	@ 0xfd
2002562e:	d816      	bhi.n	2002565e <spi_nand_get_rdid+0x3a>
20025630:	2500      	movs	r5, #0
20025632:	4e0d      	ldr	r6, [pc, #52]	@ (20025668 <spi_nand_get_rdid+0x44>)
20025634:	f856 0b04 	ldr.w	r0, [r6], #4
20025638:	7807      	ldrb	r7, [r0, #0]
2002563a:	b937      	cbnz	r7, 2002564a <spi_nand_get_rdid+0x26>
2002563c:	3501      	adds	r5, #1
2002563e:	2d06      	cmp	r5, #6
20025640:	d1f8      	bne.n	20025634 <spi_nand_get_rdid+0x10>
20025642:	4620      	mov	r0, r4
20025644:	f7ff ffec 	bl	20025620 <spi_nand_get_user_flash_cfg>
20025648:	e00d      	b.n	20025666 <spi_nand_get_rdid+0x42>
2002564a:	42a7      	cmp	r7, r4
2002564c:	d105      	bne.n	2002565a <spi_nand_get_rdid+0x36>
2002564e:	7847      	ldrb	r7, [r0, #1]
20025650:	4297      	cmp	r7, r2
20025652:	d102      	bne.n	2002565a <spi_nand_get_rdid+0x36>
20025654:	7887      	ldrb	r7, [r0, #2]
20025656:	428f      	cmp	r7, r1
20025658:	d003      	beq.n	20025662 <spi_nand_get_rdid+0x3e>
2002565a:	3008      	adds	r0, #8
2002565c:	e7ec      	b.n	20025638 <spi_nand_get_rdid+0x14>
2002565e:	2000      	movs	r0, #0
20025660:	e001      	b.n	20025666 <spi_nand_get_rdid+0x42>
20025662:	b103      	cbz	r3, 20025666 <spi_nand_get_rdid+0x42>
20025664:	701d      	strb	r5, [r3, #0]
20025666:	bdf8      	pop	{r3, r4, r5, r6, r7, pc}
20025668:	20003ad8 	.word	0x20003ad8

2002566c <spi_nand_get_cmd_by_id>:
2002566c:	b507      	push	{r0, r1, r2, lr}
2002566e:	f10d 0307 	add.w	r3, sp, #7
20025672:	f7ff ffd7 	bl	20025624 <spi_nand_get_rdid>
20025676:	b130      	cbz	r0, 20025686 <spi_nand_get_cmd_by_id+0x1a>
20025678:	f44f 7205 	mov.w	r2, #532	@ 0x214
2002567c:	f89d 3007 	ldrb.w	r3, [sp, #7]
20025680:	4802      	ldr	r0, [pc, #8]	@ (2002568c <spi_nand_get_cmd_by_id+0x20>)
20025682:	fb02 0003 	mla	r0, r2, r3, r0
20025686:	b003      	add	sp, #12
20025688:	f85d fb04 	ldr.w	pc, [sp], #4
2002568c:	20003d28 	.word	0x20003d28

20025690 <spi_nand_get_ext_cfg_by_id>:
20025690:	2000      	movs	r0, #0
20025692:	4770      	bx	lr

20025694 <HAL_GET_NAND_FLASH_DEFAUT_IDX>:
20025694:	f04f 30ff 	mov.w	r0, #4294967295
20025698:	4770      	bx	lr
	...

2002569c <spi_nand_get_default_ctable>:
2002569c:	b508      	push	{r3, lr}
2002569e:	f7ff fff9 	bl	20025694 <HAL_GET_NAND_FLASH_DEFAUT_IDX>
200256a2:	1e03      	subs	r3, r0, #0
200256a4:	bfa5      	ittet	ge
200256a6:	f44f 7205 	movge.w	r2, #532	@ 0x214
200256aa:	4802      	ldrge	r0, [pc, #8]	@ (200256b4 <spi_nand_get_default_ctable+0x18>)
200256ac:	2000      	movlt	r0, #0
200256ae:	fb02 0003 	mlage	r0, r2, r3, r0
200256b2:	bd08      	pop	{r3, pc}
200256b4:	20003d28 	.word	0x20003d28

200256b8 <spi_nand_get_size_by_id>:
200256b8:	b508      	push	{r3, lr}
200256ba:	2300      	movs	r3, #0
200256bc:	f7ff ffb2 	bl	20025624 <spi_nand_get_rdid>
200256c0:	b108      	cbz	r0, 200256c6 <spi_nand_get_size_by_id+0xe>
200256c2:	6840      	ldr	r0, [r0, #4]
200256c4:	bd08      	pop	{r3, pc}
200256c6:	f04f 6080 	mov.w	r0, #67108864	@ 0x4000000
200256ca:	e7fb      	b.n	200256c4 <spi_nand_get_size_by_id+0xc>

200256cc <spi_nand_get_plane_select_flag>:
200256cc:	b508      	push	{r3, lr}
200256ce:	2300      	movs	r3, #0
200256d0:	f7ff ffa8 	bl	20025624 <spi_nand_get_rdid>
200256d4:	b110      	cbz	r0, 200256dc <spi_nand_get_plane_select_flag+0x10>
200256d6:	78c0      	ldrb	r0, [r0, #3]
200256d8:	f3c0 0040 	ubfx	r0, r0, #1, #1
200256dc:	bd08      	pop	{r3, pc}

200256de <spi_nand_get_big_page_flag>:
200256de:	b508      	push	{r3, lr}
200256e0:	2300      	movs	r3, #0
200256e2:	f7ff ff9f 	bl	20025624 <spi_nand_get_rdid>
200256e6:	b110      	cbz	r0, 200256ee <spi_nand_get_big_page_flag+0x10>
200256e8:	78c0      	ldrb	r0, [r0, #3]
200256ea:	f3c0 0081 	ubfx	r0, r0, #2, #2
200256ee:	bd08      	pop	{r3, pc}

200256f0 <spi_nand_get_ecc_mode>:
200256f0:	b508      	push	{r3, lr}
200256f2:	2300      	movs	r3, #0
200256f4:	f7ff ff96 	bl	20025624 <spi_nand_get_rdid>
200256f8:	b108      	cbz	r0, 200256fe <spi_nand_get_ecc_mode+0xe>
200256fa:	78c0      	ldrb	r0, [r0, #3]
200256fc:	0900      	lsrs	r0, r0, #4
200256fe:	bd08      	pop	{r3, pc}

20025700 <bbm_map_check.part.0>:
20025700:	b5f7      	push	{r0, r1, r2, r4, r5, r6, r7, lr}
20025702:	4b21      	ldr	r3, [pc, #132]	@ (20025788 <bbm_map_check.part.0+0x88>)
20025704:	4606      	mov	r6, r0
20025706:	681d      	ldr	r5, [r3, #0]
20025708:	4b20      	ldr	r3, [pc, #128]	@ (2002578c <bbm_map_check.part.0+0x8c>)
2002570a:	3d04      	subs	r5, #4
2002570c:	681f      	ldr	r7, [r3, #0]
2002570e:	2300      	movs	r3, #0
20025710:	f100 0e1a 	add.w	lr, r0, #26
20025714:	42ab      	cmp	r3, r5
20025716:	db02      	blt.n	2002571e <bbm_map_check.part.0+0x1e>
20025718:	2000      	movs	r0, #0
2002571a:	b003      	add	sp, #12
2002571c:	bdf0      	pop	{r4, r5, r6, r7, pc}
2002571e:	8b31      	ldrh	r1, [r6, #24]
20025720:	b321      	cbz	r1, 2002576c <bbm_map_check.part.0+0x6c>
20025722:	8b72      	ldrh	r2, [r6, #26]
20025724:	b33a      	cbz	r2, 20025776 <bbm_map_check.part.0+0x76>
20025726:	42b9      	cmp	r1, r7
20025728:	d201      	bcs.n	2002572e <bbm_map_check.part.0+0x2e>
2002572a:	4297      	cmp	r7, r2
2002572c:	d905      	bls.n	2002573a <bbm_map_check.part.0+0x3a>
2002572e:	4b18      	ldr	r3, [pc, #96]	@ (20025790 <bbm_map_check.part.0+0x90>)
20025730:	681b      	ldr	r3, [r3, #0]
20025732:	b10b      	cbz	r3, 20025738 <bbm_map_check.part.0+0x38>
20025734:	4817      	ldr	r0, [pc, #92]	@ (20025794 <bbm_map_check.part.0+0x94>)
20025736:	4798      	blx	r3
20025738:	e7fe      	b.n	20025738 <bbm_map_check.part.0+0x38>
2002573a:	3301      	adds	r3, #1
2002573c:	461c      	mov	r4, r3
2002573e:	42ac      	cmp	r4, r5
20025740:	db01      	blt.n	20025746 <bbm_map_check.part.0+0x46>
20025742:	3604      	adds	r6, #4
20025744:	e7e6      	b.n	20025714 <bbm_map_check.part.0+0x14>
20025746:	f83e c024 	ldrh.w	ip, [lr, r4, lsl #2]
2002574a:	f1bc 0f00 	cmp.w	ip, #0
2002574e:	d0f8      	beq.n	20025742 <bbm_map_check.part.0+0x42>
20025750:	4562      	cmp	r2, ip
20025752:	d109      	bne.n	20025768 <bbm_map_check.part.0+0x68>
20025754:	4b0e      	ldr	r3, [pc, #56]	@ (20025790 <bbm_map_check.part.0+0x90>)
20025756:	681d      	ldr	r5, [r3, #0]
20025758:	b12d      	cbz	r5, 20025766 <bbm_map_check.part.0+0x66>
2002575a:	3406      	adds	r4, #6
2002575c:	f830 3024 	ldrh.w	r3, [r0, r4, lsl #2]
20025760:	480d      	ldr	r0, [pc, #52]	@ (20025798 <bbm_map_check.part.0+0x98>)
20025762:	9200      	str	r2, [sp, #0]
20025764:	47a8      	blx	r5
20025766:	e7fe      	b.n	20025766 <bbm_map_check.part.0+0x66>
20025768:	3401      	adds	r4, #1
2002576a:	e7e8      	b.n	2002573e <bbm_map_check.part.0+0x3e>
2002576c:	eb00 0283 	add.w	r2, r0, r3, lsl #2
20025770:	8b52      	ldrh	r2, [r2, #26]
20025772:	2a00      	cmp	r2, #0
20025774:	d0d0      	beq.n	20025718 <bbm_map_check.part.0+0x18>
20025776:	4a06      	ldr	r2, [pc, #24]	@ (20025790 <bbm_map_check.part.0+0x90>)
20025778:	6814      	ldr	r4, [r2, #0]
2002577a:	b124      	cbz	r4, 20025786 <bbm_map_check.part.0+0x86>
2002577c:	eb00 0383 	add.w	r3, r0, r3, lsl #2
20025780:	8b5a      	ldrh	r2, [r3, #26]
20025782:	4806      	ldr	r0, [pc, #24]	@ (2002579c <bbm_map_check.part.0+0x9c>)
20025784:	47a0      	blx	r4
20025786:	e7fe      	b.n	20025786 <bbm_map_check.part.0+0x86>
20025788:	2000cc90 	.word	0x2000cc90
2002578c:	2000cc94 	.word	0x2000cc94
20025790:	2000cc80 	.word	0x2000cc80
20025794:	2002ac9c 	.word	0x2002ac9c
20025798:	2002acb9 	.word	0x2002acb9
2002579c:	2002ad06 	.word	0x2002ad06

200257a0 <bbm_crc_check>:
200257a0:	f04f 32ff 	mov.w	r2, #4294967295
200257a4:	b510      	push	{r4, lr}
200257a6:	4c07      	ldr	r4, [pc, #28]	@ (200257c4 <bbm_crc_check+0x24>)
200257a8:	4401      	add	r1, r0
200257aa:	4288      	cmp	r0, r1
200257ac:	d101      	bne.n	200257b2 <bbm_crc_check+0x12>
200257ae:	43d0      	mvns	r0, r2
200257b0:	bd10      	pop	{r4, pc}
200257b2:	f810 3b01 	ldrb.w	r3, [r0], #1
200257b6:	4053      	eors	r3, r2
200257b8:	b2db      	uxtb	r3, r3
200257ba:	f854 3023 	ldr.w	r3, [r4, r3, lsl #2]
200257be:	ea83 2212 	eor.w	r2, r3, r2, lsr #8
200257c2:	e7f2      	b.n	200257aa <bbm_crc_check+0xa>
200257c4:	2002bb2c 	.word	0x2002bb2c

200257c8 <bbm_get_phy_blk>:
200257c8:	b5f8      	push	{r3, r4, r5, r6, r7, lr}
200257ca:	4b14      	ldr	r3, [pc, #80]	@ (2002581c <bbm_get_phy_blk+0x54>)
200257cc:	4601      	mov	r1, r0
200257ce:	681e      	ldr	r6, [r3, #0]
200257d0:	42b0      	cmp	r0, r6
200257d2:	d21e      	bcs.n	20025812 <bbm_get_phy_blk+0x4a>
200257d4:	b138      	cbz	r0, 200257e6 <bbm_get_phy_blk+0x1e>
200257d6:	4b12      	ldr	r3, [pc, #72]	@ (20025820 <bbm_get_phy_blk+0x58>)
200257d8:	2200      	movs	r2, #0
200257da:	681c      	ldr	r4, [r3, #0]
200257dc:	4b11      	ldr	r3, [pc, #68]	@ (20025824 <bbm_get_phy_blk+0x5c>)
200257de:	3c04      	subs	r4, #4
200257e0:	461d      	mov	r5, r3
200257e2:	4294      	cmp	r4, r2
200257e4:	dc00      	bgt.n	200257e8 <bbm_get_phy_blk+0x20>
200257e6:	bdf8      	pop	{r3, r4, r5, r6, r7, pc}
200257e8:	8b1f      	ldrh	r7, [r3, #24]
200257ea:	428f      	cmp	r7, r1
200257ec:	d10a      	bne.n	20025804 <bbm_get_phy_blk+0x3c>
200257ee:	eb05 0582 	add.w	r5, r5, r2, lsl #2
200257f2:	8b6a      	ldrh	r2, [r5, #26]
200257f4:	4296      	cmp	r6, r2
200257f6:	dd0f      	ble.n	20025818 <bbm_get_phy_blk+0x50>
200257f8:	4b0b      	ldr	r3, [pc, #44]	@ (20025828 <bbm_get_phy_blk+0x60>)
200257fa:	681b      	ldr	r3, [r3, #0]
200257fc:	b10b      	cbz	r3, 20025802 <bbm_get_phy_blk+0x3a>
200257fe:	480b      	ldr	r0, [pc, #44]	@ (2002582c <bbm_get_phy_blk+0x64>)
20025800:	4798      	blx	r3
20025802:	e7fe      	b.n	20025802 <bbm_get_phy_blk+0x3a>
20025804:	b917      	cbnz	r7, 2002580c <bbm_get_phy_blk+0x44>
20025806:	8b5f      	ldrh	r7, [r3, #26]
20025808:	2f00      	cmp	r7, #0
2002580a:	d0ec      	beq.n	200257e6 <bbm_get_phy_blk+0x1e>
2002580c:	3201      	adds	r2, #1
2002580e:	3304      	adds	r3, #4
20025810:	e7e7      	b.n	200257e2 <bbm_get_phy_blk+0x1a>
20025812:	f04f 30ff 	mov.w	r0, #4294967295
20025816:	e7e6      	b.n	200257e6 <bbm_get_phy_blk+0x1e>
20025818:	4610      	mov	r0, r2
2002581a:	e7e4      	b.n	200257e6 <bbm_get_phy_blk+0x1e>
2002581c:	2000cc94 	.word	0x2000cc94
20025820:	2000cc90 	.word	0x2000cc90
20025824:	2000cc98 	.word	0x2000cc98
20025828:	2000cc80 	.word	0x2000cc80
2002582c:	2002ad24 	.word	0x2002ad24

20025830 <bbm_get_version_inblk>:
20025830:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
20025834:	4607      	mov	r7, r0
20025836:	4688      	mov	r8, r1
20025838:	b087      	sub	sp, #28
2002583a:	2900      	cmp	r1, #0
2002583c:	d14b      	bne.n	200258d6 <bbm_get_version_inblk+0xa6>
2002583e:	2500      	movs	r5, #0
20025840:	4628      	mov	r0, r5
20025842:	b007      	add	sp, #28
20025844:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
20025848:	2200      	movs	r2, #0
2002584a:	e9cd 2201 	strd	r2, r2, [sp, #4]
2002584e:	4e26      	ldr	r6, [pc, #152]	@ (200258e8 <bbm_get_version_inblk+0xb8>)
20025850:	9100      	str	r1, [sp, #0]
20025852:	4638      	mov	r0, r7
20025854:	4621      	mov	r1, r4
20025856:	6833      	ldr	r3, [r6, #0]
20025858:	f7fb f9aa 	bl	20020bb0 <port_read_page>
2002585c:	2800      	cmp	r0, #0
2002585e:	dd32      	ble.n	200258c6 <bbm_get_version_inblk+0x96>
20025860:	6832      	ldr	r2, [r6, #0]
20025862:	6813      	ldr	r3, [r2, #0]
20025864:	455b      	cmp	r3, fp
20025866:	d123      	bne.n	200258b0 <bbm_get_version_inblk+0x80>
20025868:	6856      	ldr	r6, [r2, #4]
2002586a:	f3c6 061e 	ubfx	r6, r6, #0, #31
2002586e:	42ae      	cmp	r6, r5
20025870:	dd15      	ble.n	2002589e <bbm_get_version_inblk+0x6e>
20025872:	4610      	mov	r0, r2
20025874:	2110      	movs	r1, #16
20025876:	9205      	str	r2, [sp, #20]
20025878:	f7ff ff92 	bl	200257a0 <bbm_crc_check>
2002587c:	9a05      	ldr	r2, [sp, #20]
2002587e:	6913      	ldr	r3, [r2, #16]
20025880:	4283      	cmp	r3, r0
20025882:	d113      	bne.n	200258ac <bbm_get_version_inblk+0x7c>
20025884:	f8c8 4000 	str.w	r4, [r8]
20025888:	4635      	mov	r5, r6
2002588a:	3401      	adds	r4, #1
2002588c:	f8da 1000 	ldr.w	r1, [sl]
20025890:	f8d9 3000 	ldr.w	r3, [r9]
20025894:	fbb3 f3f1 	udiv	r3, r3, r1
20025898:	42a3      	cmp	r3, r4
2002589a:	d8d5      	bhi.n	20025848 <bbm_get_version_inblk+0x18>
2002589c:	e7d0      	b.n	20025840 <bbm_get_version_inblk+0x10>
2002589e:	4b13      	ldr	r3, [pc, #76]	@ (200258ec <bbm_get_version_inblk+0xbc>)
200258a0:	681b      	ldr	r3, [r3, #0]
200258a2:	b11b      	cbz	r3, 200258ac <bbm_get_version_inblk+0x7c>
200258a4:	4632      	mov	r2, r6
200258a6:	4629      	mov	r1, r5
200258a8:	4811      	ldr	r0, [pc, #68]	@ (200258f0 <bbm_get_version_inblk+0xc0>)
200258aa:	4798      	blx	r3
200258ac:	462e      	mov	r6, r5
200258ae:	e7eb      	b.n	20025888 <bbm_get_version_inblk+0x58>
200258b0:	1c5a      	adds	r2, r3, #1
200258b2:	d0c5      	beq.n	20025840 <bbm_get_version_inblk+0x10>
200258b4:	4a0d      	ldr	r2, [pc, #52]	@ (200258ec <bbm_get_version_inblk+0xbc>)
200258b6:	6815      	ldr	r5, [r2, #0]
200258b8:	2d00      	cmp	r5, #0
200258ba:	d0c0      	beq.n	2002583e <bbm_get_version_inblk+0xe>
200258bc:	4622      	mov	r2, r4
200258be:	4639      	mov	r1, r7
200258c0:	480c      	ldr	r0, [pc, #48]	@ (200258f4 <bbm_get_version_inblk+0xc4>)
200258c2:	47a8      	blx	r5
200258c4:	e7bb      	b.n	2002583e <bbm_get_version_inblk+0xe>
200258c6:	4b09      	ldr	r3, [pc, #36]	@ (200258ec <bbm_get_version_inblk+0xbc>)
200258c8:	681b      	ldr	r3, [r3, #0]
200258ca:	2b00      	cmp	r3, #0
200258cc:	d0ee      	beq.n	200258ac <bbm_get_version_inblk+0x7c>
200258ce:	4622      	mov	r2, r4
200258d0:	4639      	mov	r1, r7
200258d2:	4809      	ldr	r0, [pc, #36]	@ (200258f8 <bbm_get_version_inblk+0xc8>)
200258d4:	e7e9      	b.n	200258aa <bbm_get_version_inblk+0x7a>
200258d6:	2400      	movs	r4, #0
200258d8:	f8df a020 	ldr.w	sl, [pc, #32]	@ 200258fc <bbm_get_version_inblk+0xcc>
200258dc:	4625      	mov	r5, r4
200258de:	f8df 9020 	ldr.w	r9, [pc, #32]	@ 20025900 <bbm_get_version_inblk+0xd0>
200258e2:	f8df b020 	ldr.w	fp, [pc, #32]	@ 20025904 <bbm_get_version_inblk+0xd4>
200258e6:	e7d1      	b.n	2002588c <bbm_get_version_inblk+0x5c>
200258e8:	2000cc84 	.word	0x2000cc84
200258ec:	2000cc80 	.word	0x2000cc80
200258f0:	2002ad43 	.word	0x2002ad43
200258f4:	2002ad70 	.word	0x2002ad70
200258f8:	2002ada1 	.word	0x2002ada1
200258fc:	200049a0 	.word	0x200049a0
20025900:	200049a4 	.word	0x200049a4
20025904:	5366424d 	.word	0x5366424d

20025908 <bbm_get_map_table>:
20025908:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
2002590c:	2801      	cmp	r0, #1
2002590e:	4607      	mov	r7, r0
20025910:	f8df b15c 	ldr.w	fp, [pc, #348]	@ 20025a70 <bbm_get_map_table+0x168>
20025914:	b087      	sub	sp, #28
20025916:	dd0a      	ble.n	2002592e <bbm_get_map_table+0x26>
20025918:	f8db 3000 	ldr.w	r3, [fp]
2002591c:	b91b      	cbnz	r3, 20025926 <bbm_get_map_table+0x1e>
2002591e:	2000      	movs	r0, #0
20025920:	b007      	add	sp, #28
20025922:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
20025926:	4601      	mov	r1, r0
20025928:	4847      	ldr	r0, [pc, #284]	@ (20025a48 <bbm_get_map_table+0x140>)
2002592a:	4798      	blx	r3
2002592c:	e7f7      	b.n	2002591e <bbm_get_map_table+0x16>
2002592e:	f8df 8144 	ldr.w	r8, [pc, #324]	@ 20025a74 <bbm_get_map_table+0x16c>
20025932:	2800      	cmp	r0, #0
20025934:	d163      	bne.n	200259fe <bbm_get_map_table+0xf6>
20025936:	f8b8 6000 	ldrh.w	r6, [r8]
2002593a:	f8b8 5002 	ldrh.w	r5, [r8, #2]
2002593e:	2e00      	cmp	r6, #0
20025940:	d062      	beq.n	20025a08 <bbm_get_map_table+0x100>
20025942:	4630      	mov	r0, r6
20025944:	a904      	add	r1, sp, #16
20025946:	f7ff ff73 	bl	20025830 <bbm_get_version_inblk>
2002594a:	4681      	mov	r9, r0
2002594c:	2d00      	cmp	r5, #0
2002594e:	d05d      	beq.n	20025a0c <bbm_get_map_table+0x104>
20025950:	4628      	mov	r0, r5
20025952:	a905      	add	r1, sp, #20
20025954:	f7ff ff6c 	bl	20025830 <bbm_get_version_inblk>
20025958:	4604      	mov	r4, r0
2002595a:	f8db a000 	ldr.w	sl, [fp]
2002595e:	f1ba 0f00 	cmp.w	sl, #0
20025962:	d005      	beq.n	20025970 <bbm_get_map_table+0x68>
20025964:	4623      	mov	r3, r4
20025966:	4632      	mov	r2, r6
20025968:	4649      	mov	r1, r9
2002596a:	4838      	ldr	r0, [pc, #224]	@ (20025a4c <bbm_get_map_table+0x144>)
2002596c:	9500      	str	r5, [sp, #0]
2002596e:	47d0      	blx	sl
20025970:	45a1      	cmp	r9, r4
20025972:	d0d4      	beq.n	2002591e <bbm_get_map_table+0x16>
20025974:	f04f 0200 	mov.w	r2, #0
20025978:	bf98      	it	ls
2002597a:	462e      	movls	r6, r5
2002597c:	f107 0308 	add.w	r3, r7, #8
20025980:	bf94      	ite	ls
20025982:	f828 5013 	strhls.w	r5, [r8, r3, lsl #1]
20025986:	f828 6013 	strhhi.w	r6, [r8, r3, lsl #1]
2002598a:	e9cd 2201 	strd	r2, r2, [sp, #4]
2002598e:	4b30      	ldr	r3, [pc, #192]	@ (20025a50 <bbm_get_map_table+0x148>)
20025990:	bf88      	it	hi
20025992:	f8dd a010 	ldrhi.w	sl, [sp, #16]
20025996:	681b      	ldr	r3, [r3, #0]
20025998:	bf98      	it	ls
2002599a:	f8dd a014 	ldrls.w	sl, [sp, #20]
2002599e:	f8df 80d8 	ldr.w	r8, [pc, #216]	@ 20025a78 <bbm_get_map_table+0x170>
200259a2:	9300      	str	r3, [sp, #0]
200259a4:	4651      	mov	r1, sl
200259a6:	4630      	mov	r0, r6
200259a8:	f8d8 3000 	ldr.w	r3, [r8]
200259ac:	bf88      	it	hi
200259ae:	464c      	movhi	r4, r9
200259b0:	f7fb f8fe 	bl	20020bb0 <port_read_page>
200259b4:	2800      	cmp	r0, #0
200259b6:	f8db 5000 	ldr.w	r5, [fp]
200259ba:	dd38      	ble.n	20025a2e <bbm_get_map_table+0x126>
200259bc:	f8d8 8000 	ldr.w	r8, [r8]
200259c0:	4b24      	ldr	r3, [pc, #144]	@ (20025a54 <bbm_get_map_table+0x14c>)
200259c2:	f8d8 2000 	ldr.w	r2, [r8]
200259c6:	429a      	cmp	r2, r3
200259c8:	d12b      	bne.n	20025a22 <bbm_get_map_table+0x11a>
200259ca:	2110      	movs	r1, #16
200259cc:	4640      	mov	r0, r8
200259ce:	f7ff fee7 	bl	200257a0 <bbm_crc_check>
200259d2:	f8d8 2010 	ldr.w	r2, [r8, #16]
200259d6:	4601      	mov	r1, r0
200259d8:	4282      	cmp	r2, r0
200259da:	d11e      	bne.n	20025a1a <bbm_get_map_table+0x112>
200259dc:	f8d8 1004 	ldr.w	r1, [r8, #4]
200259e0:	f3c1 011e 	ubfx	r1, r1, #0, #31
200259e4:	42a1      	cmp	r1, r4
200259e6:	d113      	bne.n	20025a10 <bbm_get_map_table+0x108>
200259e8:	f44f 7202 	mov.w	r2, #520	@ 0x208
200259ec:	481a      	ldr	r0, [pc, #104]	@ (20025a58 <bbm_get_map_table+0x150>)
200259ee:	4641      	mov	r1, r8
200259f0:	fb02 0007 	mla	r0, r2, r7, r0
200259f4:	f005 f888 	bl	2002ab08 <memcpy>
200259f8:	bb0d      	cbnz	r5, 20025a3e <bbm_get_map_table+0x136>
200259fa:	4620      	mov	r0, r4
200259fc:	e790      	b.n	20025920 <bbm_get_map_table+0x18>
200259fe:	f8b8 6004 	ldrh.w	r6, [r8, #4]
20025a02:	f8b8 5006 	ldrh.w	r5, [r8, #6]
20025a06:	e79a      	b.n	2002593e <bbm_get_map_table+0x36>
20025a08:	46b1      	mov	r9, r6
20025a0a:	e79f      	b.n	2002594c <bbm_get_map_table+0x44>
20025a0c:	462c      	mov	r4, r5
20025a0e:	e7a4      	b.n	2002595a <bbm_get_map_table+0x52>
20025a10:	b115      	cbz	r5, 20025a18 <bbm_get_map_table+0x110>
20025a12:	4622      	mov	r2, r4
20025a14:	4811      	ldr	r0, [pc, #68]	@ (20025a5c <bbm_get_map_table+0x154>)
20025a16:	47a8      	blx	r5
20025a18:	e7fe      	b.n	20025a18 <bbm_get_map_table+0x110>
20025a1a:	b10d      	cbz	r5, 20025a20 <bbm_get_map_table+0x118>
20025a1c:	4810      	ldr	r0, [pc, #64]	@ (20025a60 <bbm_get_map_table+0x158>)
20025a1e:	47a8      	blx	r5
20025a20:	e7fe      	b.n	20025a20 <bbm_get_map_table+0x118>
20025a22:	b11d      	cbz	r5, 20025a2c <bbm_get_map_table+0x124>
20025a24:	4652      	mov	r2, sl
20025a26:	4631      	mov	r1, r6
20025a28:	480e      	ldr	r0, [pc, #56]	@ (20025a64 <bbm_get_map_table+0x15c>)
20025a2a:	47a8      	blx	r5
20025a2c:	e7fe      	b.n	20025a2c <bbm_get_map_table+0x124>
20025a2e:	2d00      	cmp	r5, #0
20025a30:	f43f af75 	beq.w	2002591e <bbm_get_map_table+0x16>
20025a34:	4652      	mov	r2, sl
20025a36:	4631      	mov	r1, r6
20025a38:	480b      	ldr	r0, [pc, #44]	@ (20025a68 <bbm_get_map_table+0x160>)
20025a3a:	47a8      	blx	r5
20025a3c:	e76f      	b.n	2002591e <bbm_get_map_table+0x16>
20025a3e:	4621      	mov	r1, r4
20025a40:	480a      	ldr	r0, [pc, #40]	@ (20025a6c <bbm_get_map_table+0x164>)
20025a42:	47a8      	blx	r5
20025a44:	e7d9      	b.n	200259fa <bbm_get_map_table+0xf2>
20025a46:	bf00      	nop
20025a48:	2002adbf 	.word	0x2002adbf
20025a4c:	2002add3 	.word	0x2002add3
20025a50:	200049a0 	.word	0x200049a0
20025a54:	5366424d 	.word	0x5366424d
20025a58:	2000cc98 	.word	0x2000cc98
20025a5c:	2002adf9 	.word	0x2002adf9
20025a60:	2002ae43 	.word	0x2002ae43
20025a64:	2002ae55 	.word	0x2002ae55
20025a68:	2002ae8a 	.word	0x2002ae8a
20025a6c:	2002aeb6 	.word	0x2002aeb6
20025a70:	2000cc80 	.word	0x2000cc80
20025a74:	2000d0a8 	.word	0x2000d0a8
20025a78:	2000cc84 	.word	0x2000cc84

20025a7c <bbm_get_page_num>:
20025a7c:	e92d 43f0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, lr}
20025a80:	4605      	mov	r5, r0
20025a82:	2400      	movs	r4, #0
20025a84:	4f13      	ldr	r7, [pc, #76]	@ (20025ad4 <bbm_get_page_num+0x58>)
20025a86:	4e14      	ldr	r6, [pc, #80]	@ (20025ad8 <bbm_get_page_num+0x5c>)
20025a88:	f8df 8050 	ldr.w	r8, [pc, #80]	@ 20025adc <bbm_get_page_num+0x60>
20025a8c:	b085      	sub	sp, #20
20025a8e:	6839      	ldr	r1, [r7, #0]
20025a90:	6833      	ldr	r3, [r6, #0]
20025a92:	fbb3 f3f1 	udiv	r3, r3, r1
20025a96:	42a3      	cmp	r3, r4
20025a98:	d802      	bhi.n	20025aa0 <bbm_get_page_num+0x24>
20025a9a:	f04f 34ff 	mov.w	r4, #4294967295
20025a9e:	e015      	b.n	20025acc <bbm_get_page_num+0x50>
20025aa0:	2200      	movs	r2, #0
20025aa2:	e9cd 2201 	strd	r2, r2, [sp, #4]
20025aa6:	f8df 9038 	ldr.w	r9, [pc, #56]	@ 20025ae0 <bbm_get_page_num+0x64>
20025aaa:	9100      	str	r1, [sp, #0]
20025aac:	4628      	mov	r0, r5
20025aae:	4621      	mov	r1, r4
20025ab0:	f8d9 3000 	ldr.w	r3, [r9]
20025ab4:	f7fb f87c 	bl	20020bb0 <port_read_page>
20025ab8:	b120      	cbz	r0, 20025ac4 <bbm_get_page_num+0x48>
20025aba:	f8d9 3000 	ldr.w	r3, [r9]
20025abe:	681b      	ldr	r3, [r3, #0]
20025ac0:	4543      	cmp	r3, r8
20025ac2:	d101      	bne.n	20025ac8 <bbm_get_page_num+0x4c>
20025ac4:	3401      	adds	r4, #1
20025ac6:	e7e2      	b.n	20025a8e <bbm_get_page_num+0x12>
20025ac8:	3301      	adds	r3, #1
20025aca:	d1fb      	bne.n	20025ac4 <bbm_get_page_num+0x48>
20025acc:	4620      	mov	r0, r4
20025ace:	b005      	add	sp, #20
20025ad0:	e8bd 83f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, pc}
20025ad4:	200049a0 	.word	0x200049a0
20025ad8:	200049a4 	.word	0x200049a4
20025adc:	5366424d 	.word	0x5366424d
20025ae0:	2000cc84 	.word	0x2000cc84

20025ae4 <bbm_read_page>:
20025ae4:	b5f0      	push	{r4, r5, r6, r7, lr}
20025ae6:	4604      	mov	r4, r0
20025ae8:	b085      	sub	sp, #20
20025aea:	b280      	uxth	r0, r0
20025aec:	461f      	mov	r7, r3
20025aee:	460d      	mov	r5, r1
20025af0:	4616      	mov	r6, r2
20025af2:	f7ff fe69 	bl	200257c8 <bbm_get_phy_blk>
20025af6:	1c43      	adds	r3, r0, #1
20025af8:	d108      	bne.n	20025b0c <bbm_read_page+0x28>
20025afa:	4b0a      	ldr	r3, [pc, #40]	@ (20025b24 <bbm_read_page+0x40>)
20025afc:	681b      	ldr	r3, [r3, #0]
20025afe:	b113      	cbz	r3, 20025b06 <bbm_read_page+0x22>
20025b00:	4621      	mov	r1, r4
20025b02:	4809      	ldr	r0, [pc, #36]	@ (20025b28 <bbm_read_page+0x44>)
20025b04:	4798      	blx	r3
20025b06:	2000      	movs	r0, #0
20025b08:	b005      	add	sp, #20
20025b0a:	bdf0      	pop	{r4, r5, r6, r7, pc}
20025b0c:	9b0c      	ldr	r3, [sp, #48]	@ 0x30
20025b0e:	4632      	mov	r2, r6
20025b10:	9302      	str	r3, [sp, #8]
20025b12:	9b0b      	ldr	r3, [sp, #44]	@ 0x2c
20025b14:	4629      	mov	r1, r5
20025b16:	9301      	str	r3, [sp, #4]
20025b18:	9b0a      	ldr	r3, [sp, #40]	@ 0x28
20025b1a:	9300      	str	r3, [sp, #0]
20025b1c:	463b      	mov	r3, r7
20025b1e:	f7fb f847 	bl	20020bb0 <port_read_page>
20025b22:	e7f1      	b.n	20025b08 <bbm_read_page+0x24>
20025b24:	2000cc80 	.word	0x2000cc80
20025b28:	2002aec9 	.word	0x2002aec9

20025b2c <port_write_page>:
20025b2c:	4b01      	ldr	r3, [pc, #4]	@ (20025b34 <port_write_page+0x8>)
20025b2e:	6818      	ldr	r0, [r3, #0]
20025b30:	4770      	bx	lr
20025b32:	bf00      	nop
20025b34:	200049a0 	.word	0x200049a0

20025b38 <bbm_write_talbe.isra.0>:
20025b38:	b5f7      	push	{r0, r1, r2, r4, r5, r6, r7, lr}
20025b3a:	4604      	mov	r4, r0
20025b3c:	4608      	mov	r0, r1
20025b3e:	460e      	mov	r6, r1
20025b40:	f7ff ff9c 	bl	20025a7c <bbm_get_page_num>
20025b44:	1e05      	subs	r5, r0, #0
20025b46:	db25      	blt.n	20025b94 <bbm_write_talbe.isra.0+0x5c>
20025b48:	4b13      	ldr	r3, [pc, #76]	@ (20025b98 <bbm_write_talbe.isra.0+0x60>)
20025b4a:	681a      	ldr	r2, [r3, #0]
20025b4c:	4b13      	ldr	r3, [pc, #76]	@ (20025b9c <bbm_write_talbe.isra.0+0x64>)
20025b4e:	681b      	ldr	r3, [r3, #0]
20025b50:	fbb3 f3f2 	udiv	r3, r3, r2
20025b54:	429d      	cmp	r5, r3
20025b56:	da1d      	bge.n	20025b94 <bbm_write_talbe.isra.0+0x5c>
20025b58:	4f11      	ldr	r7, [pc, #68]	@ (20025ba0 <bbm_write_talbe.isra.0+0x68>)
20025b5a:	21ff      	movs	r1, #255	@ 0xff
20025b5c:	6838      	ldr	r0, [r7, #0]
20025b5e:	f004 ffb9 	bl	2002aad4 <memset>
20025b62:	4264      	negs	r4, r4
20025b64:	490f      	ldr	r1, [pc, #60]	@ (20025ba4 <bbm_write_talbe.isra.0+0x6c>)
20025b66:	f404 7402 	and.w	r4, r4, #520	@ 0x208
20025b6a:	f44f 7202 	mov.w	r2, #520	@ 0x208
20025b6e:	6838      	ldr	r0, [r7, #0]
20025b70:	4421      	add	r1, r4
20025b72:	f004 ffc9 	bl	2002ab08 <memcpy>
20025b76:	6838      	ldr	r0, [r7, #0]
20025b78:	b160      	cbz	r0, 20025b94 <bbm_write_talbe.isra.0+0x5c>
20025b7a:	6802      	ldr	r2, [r0, #0]
20025b7c:	4b0a      	ldr	r3, [pc, #40]	@ (20025ba8 <bbm_write_talbe.isra.0+0x70>)
20025b7e:	429a      	cmp	r2, r3
20025b80:	d108      	bne.n	20025b94 <bbm_write_talbe.isra.0+0x5c>
20025b82:	f7ff fdbd 	bl	20025700 <bbm_map_check.part.0>
20025b86:	2300      	movs	r3, #0
20025b88:	9300      	str	r3, [sp, #0]
20025b8a:	4629      	mov	r1, r5
20025b8c:	4630      	mov	r0, r6
20025b8e:	683a      	ldr	r2, [r7, #0]
20025b90:	f7ff ffcc 	bl	20025b2c <port_write_page>
20025b94:	b003      	add	sp, #12
20025b96:	bdf0      	pop	{r4, r5, r6, r7, pc}
20025b98:	200049a0 	.word	0x200049a0
20025b9c:	200049a4 	.word	0x200049a4
20025ba0:	2000cc84 	.word	0x2000cc84
20025ba4:	2000cc98 	.word	0x2000cc98
20025ba8:	5366424d 	.word	0x5366424d

20025bac <port_erase_block>:
20025bac:	2000      	movs	r0, #0
20025bae:	4770      	bx	lr

20025bb0 <bbm_init_table>:
20025bb0:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
20025bb4:	4c7c      	ldr	r4, [pc, #496]	@ (20025da8 <bbm_init_table+0x1f8>)
20025bb6:	4b7d      	ldr	r3, [pc, #500]	@ (20025dac <bbm_init_table+0x1fc>)
20025bb8:	6822      	ldr	r2, [r4, #0]
20025bba:	b085      	sub	sp, #20
20025bbc:	429a      	cmp	r2, r3
20025bbe:	f000 80ed 	beq.w	20025d9c <bbm_init_table+0x1ec>
20025bc2:	f8d4 2208 	ldr.w	r2, [r4, #520]	@ 0x208
20025bc6:	429a      	cmp	r2, r3
20025bc8:	f000 80e8 	beq.w	20025d9c <bbm_init_table+0x1ec>
20025bcc:	6023      	str	r3, [r4, #0]
20025bce:	2301      	movs	r3, #1
20025bd0:	6063      	str	r3, [r4, #4]
20025bd2:	2300      	movs	r3, #0
20025bd4:	f8df 9208 	ldr.w	r9, [pc, #520]	@ 20025de0 <bbm_init_table+0x230>
20025bd8:	8123      	strh	r3, [r4, #8]
20025bda:	f8d9 3000 	ldr.w	r3, [r9]
20025bde:	f8df 8204 	ldr.w	r8, [pc, #516]	@ 20025de4 <bbm_init_table+0x234>
20025be2:	3b04      	subs	r3, #4
20025be4:	f8df a200 	ldr.w	sl, [pc, #512]	@ 20025de8 <bbm_init_table+0x238>
20025be8:	8163      	strh	r3, [r4, #10]
20025bea:	f8d8 3000 	ldr.w	r3, [r8]
20025bee:	f8da 5000 	ldr.w	r5, [sl]
20025bf2:	3b01      	subs	r3, #1
20025bf4:	4e6e      	ldr	r6, [pc, #440]	@ (20025db0 <bbm_init_table+0x200>)
20025bf6:	81a3      	strh	r3, [r4, #12]
20025bf8:	81e5      	strh	r5, [r4, #14]
20025bfa:	f8d8 3000 	ldr.w	r3, [r8]
20025bfe:	429d      	cmp	r5, r3
20025c00:	db10      	blt.n	20025c24 <bbm_init_table+0x74>
20025c02:	2500      	movs	r5, #0
20025c04:	462f      	mov	r7, r5
20025c06:	f8df b1a8 	ldr.w	fp, [pc, #424]	@ 20025db0 <bbm_init_table+0x200>
20025c0a:	f8da 6000 	ldr.w	r6, [sl]
20025c0e:	42b5      	cmp	r5, r6
20025c10:	db1d      	blt.n	20025c4e <bbm_init_table+0x9e>
20025c12:	8963      	ldrh	r3, [r4, #10]
20025c14:	2b00      	cmp	r3, #0
20025c16:	d148      	bne.n	20025caa <bbm_init_table+0xfa>
20025c18:	4b65      	ldr	r3, [pc, #404]	@ (20025db0 <bbm_init_table+0x200>)
20025c1a:	681b      	ldr	r3, [r3, #0]
20025c1c:	b10b      	cbz	r3, 20025c22 <bbm_init_table+0x72>
20025c1e:	4865      	ldr	r0, [pc, #404]	@ (20025db4 <bbm_init_table+0x204>)
20025c20:	4798      	blx	r3
20025c22:	e7fe      	b.n	20025c22 <bbm_init_table+0x72>
20025c24:	4628      	mov	r0, r5
20025c26:	f7fb f827 	bl	20020c78 <bbm_get_bb>
20025c2a:	b950      	cbnz	r0, 20025c42 <bbm_init_table+0x92>
20025c2c:	4628      	mov	r0, r5
20025c2e:	f7ff ffbd 	bl	20025bac <port_erase_block>
20025c32:	b120      	cbz	r0, 20025c3e <bbm_init_table+0x8e>
20025c34:	6833      	ldr	r3, [r6, #0]
20025c36:	b113      	cbz	r3, 20025c3e <bbm_init_table+0x8e>
20025c38:	4629      	mov	r1, r5
20025c3a:	485f      	ldr	r0, [pc, #380]	@ (20025db8 <bbm_init_table+0x208>)
20025c3c:	4798      	blx	r3
20025c3e:	3501      	adds	r5, #1
20025c40:	e7db      	b.n	20025bfa <bbm_init_table+0x4a>
20025c42:	6833      	ldr	r3, [r6, #0]
20025c44:	2b00      	cmp	r3, #0
20025c46:	d0fa      	beq.n	20025c3e <bbm_init_table+0x8e>
20025c48:	4629      	mov	r1, r5
20025c4a:	485c      	ldr	r0, [pc, #368]	@ (20025dbc <bbm_init_table+0x20c>)
20025c4c:	e7f6      	b.n	20025c3c <bbm_init_table+0x8c>
20025c4e:	4628      	mov	r0, r5
20025c50:	f7fb f812 	bl	20020c78 <bbm_get_bb>
20025c54:	b338      	cbz	r0, 20025ca6 <bbm_init_table+0xf6>
20025c56:	f8db 3000 	ldr.w	r3, [fp]
20025c5a:	b113      	cbz	r3, 20025c62 <bbm_init_table+0xb2>
20025c5c:	4629      	mov	r1, r5
20025c5e:	4858      	ldr	r0, [pc, #352]	@ (20025dc0 <bbm_init_table+0x210>)
20025c60:	4798      	blx	r3
20025c62:	89a0      	ldrh	r0, [r4, #12]
20025c64:	f7fb f808 	bl	20020c78 <bbm_get_bb>
20025c68:	89a3      	ldrh	r3, [r4, #12]
20025c6a:	4606      	mov	r6, r0
20025c6c:	3b01      	subs	r3, #1
20025c6e:	81a3      	strh	r3, [r4, #12]
20025c70:	8963      	ldrh	r3, [r4, #10]
20025c72:	3b01      	subs	r3, #1
20025c74:	b29b      	uxth	r3, r3
20025c76:	8163      	strh	r3, [r4, #10]
20025c78:	b108      	cbz	r0, 20025c7e <bbm_init_table+0xce>
20025c7a:	2b00      	cmp	r3, #0
20025c7c:	d1f1      	bne.n	20025c62 <bbm_init_table+0xb2>
20025c7e:	f8db 3000 	ldr.w	r3, [fp]
20025c82:	b11b      	cbz	r3, 20025c8c <bbm_init_table+0xdc>
20025c84:	463a      	mov	r2, r7
20025c86:	4629      	mov	r1, r5
20025c88:	484e      	ldr	r0, [pc, #312]	@ (20025dc4 <bbm_init_table+0x214>)
20025c8a:	4798      	blx	r3
20025c8c:	b93e      	cbnz	r6, 20025c9e <bbm_init_table+0xee>
20025c8e:	89a2      	ldrh	r2, [r4, #12]
20025c90:	1dbb      	adds	r3, r7, #6
20025c92:	f824 5023 	strh.w	r5, [r4, r3, lsl #2]
20025c96:	3201      	adds	r2, #1
20025c98:	eb04 0383 	add.w	r3, r4, r3, lsl #2
20025c9c:	805a      	strh	r2, [r3, #2]
20025c9e:	8923      	ldrh	r3, [r4, #8]
20025ca0:	3701      	adds	r7, #1
20025ca2:	3301      	adds	r3, #1
20025ca4:	8123      	strh	r3, [r4, #8]
20025ca6:	3501      	adds	r5, #1
20025ca8:	e7af      	b.n	20025c0a <bbm_init_table+0x5a>
20025caa:	2110      	movs	r1, #16
20025cac:	483e      	ldr	r0, [pc, #248]	@ (20025da8 <bbm_init_table+0x1f8>)
20025cae:	f7ff fd77 	bl	200257a0 <bbm_crc_check>
20025cb2:	f8d9 1000 	ldr.w	r1, [r9]
20025cb6:	6120      	str	r0, [r4, #16]
20025cb8:	3904      	subs	r1, #4
20025cba:	0089      	lsls	r1, r1, #2
20025cbc:	4842      	ldr	r0, [pc, #264]	@ (20025dc8 <bbm_init_table+0x218>)
20025cbe:	f7ff fd6f 	bl	200257a0 <bbm_crc_check>
20025cc2:	f44f 7202 	mov.w	r2, #520	@ 0x208
20025cc6:	4938      	ldr	r1, [pc, #224]	@ (20025da8 <bbm_init_table+0x1f8>)
20025cc8:	6160      	str	r0, [r4, #20]
20025cca:	1888      	adds	r0, r1, r2
20025ccc:	f004 ff1c 	bl	2002ab08 <memcpy>
20025cd0:	f894 320f 	ldrb.w	r3, [r4, #527]	@ 0x20f
20025cd4:	2110      	movs	r1, #16
20025cd6:	f043 0380 	orr.w	r3, r3, #128	@ 0x80
20025cda:	483c      	ldr	r0, [pc, #240]	@ (20025dcc <bbm_init_table+0x21c>)
20025cdc:	f884 320f 	strb.w	r3, [r4, #527]	@ 0x20f
20025ce0:	f7ff fd5e 	bl	200257a0 <bbm_crc_check>
20025ce4:	2700      	movs	r7, #0
20025ce6:	f8df a104 	ldr.w	sl, [pc, #260]	@ 20025dec <bbm_init_table+0x23c>
20025cea:	f8df 9104 	ldr.w	r9, [pc, #260]	@ 20025df0 <bbm_init_table+0x240>
20025cee:	f8c4 0218 	str.w	r0, [r4, #536]	@ 0x218
20025cf2:	f8d8 3000 	ldr.w	r3, [r8]
20025cf6:	429e      	cmp	r6, r3
20025cf8:	db08      	blt.n	20025d0c <bbm_init_table+0x15c>
20025cfa:	2f03      	cmp	r7, #3
20025cfc:	dc2f      	bgt.n	20025d5e <bbm_init_table+0x1ae>
20025cfe:	4b2c      	ldr	r3, [pc, #176]	@ (20025db0 <bbm_init_table+0x200>)
20025d00:	681b      	ldr	r3, [r3, #0]
20025d02:	b113      	cbz	r3, 20025d0a <bbm_init_table+0x15a>
20025d04:	4639      	mov	r1, r7
20025d06:	4832      	ldr	r0, [pc, #200]	@ (20025dd0 <bbm_init_table+0x220>)
20025d08:	4798      	blx	r3
20025d0a:	e7fe      	b.n	20025d0a <bbm_init_table+0x15a>
20025d0c:	4630      	mov	r0, r6
20025d0e:	f7fa ffb3 	bl	20020c78 <bbm_get_bb>
20025d12:	4604      	mov	r4, r0
20025d14:	bb08      	cbnz	r0, 20025d5a <bbm_init_table+0x1aa>
20025d16:	f8da 5000 	ldr.w	r5, [sl]
20025d1a:	21ff      	movs	r1, #255	@ 0xff
20025d1c:	462a      	mov	r2, r5
20025d1e:	f8d9 0000 	ldr.w	r0, [r9]
20025d22:	f004 fed7 	bl	2002aad4 <memset>
20025d26:	e9cd 4401 	strd	r4, r4, [sp, #4]
20025d2a:	9500      	str	r5, [sp, #0]
20025d2c:	f8d9 3000 	ldr.w	r3, [r9]
20025d30:	4622      	mov	r2, r4
20025d32:	4621      	mov	r1, r4
20025d34:	4630      	mov	r0, r6
20025d36:	f7fa ff3b 	bl	20020bb0 <port_read_page>
20025d3a:	f8da 3000 	ldr.w	r3, [sl]
20025d3e:	4298      	cmp	r0, r3
20025d40:	d109      	bne.n	20025d56 <bbm_init_table+0x1a6>
20025d42:	f8d9 3000 	ldr.w	r3, [r9]
20025d46:	681b      	ldr	r3, [r3, #0]
20025d48:	3301      	adds	r3, #1
20025d4a:	bf01      	itttt	eq
20025d4c:	4b21      	ldreq	r3, [pc, #132]	@ (20025dd4 <bbm_init_table+0x224>)
20025d4e:	1d3a      	addeq	r2, r7, #4
20025d50:	f823 6012 	strheq.w	r6, [r3, r2, lsl #1]
20025d54:	3701      	addeq	r7, #1
20025d56:	2f03      	cmp	r7, #3
20025d58:	dc01      	bgt.n	20025d5e <bbm_init_table+0x1ae>
20025d5a:	3601      	adds	r6, #1
20025d5c:	e7c9      	b.n	20025cf2 <bbm_init_table+0x142>
20025d5e:	2500      	movs	r5, #0
20025d60:	4c1c      	ldr	r4, [pc, #112]	@ (20025dd4 <bbm_init_table+0x224>)
20025d62:	2000      	movs	r0, #0
20025d64:	8921      	ldrh	r1, [r4, #8]
20025d66:	f7ff fee7 	bl	20025b38 <bbm_write_talbe.isra.0>
20025d6a:	8923      	ldrh	r3, [r4, #8]
20025d6c:	2001      	movs	r0, #1
20025d6e:	8961      	ldrh	r1, [r4, #10]
20025d70:	8023      	strh	r3, [r4, #0]
20025d72:	8223      	strh	r3, [r4, #16]
20025d74:	8125      	strh	r5, [r4, #8]
20025d76:	f7ff fedf 	bl	20025b38 <bbm_write_talbe.isra.0>
20025d7a:	8963      	ldrh	r3, [r4, #10]
20025d7c:	8165      	strh	r5, [r4, #10]
20025d7e:	80a3      	strh	r3, [r4, #4]
20025d80:	8263      	strh	r3, [r4, #18]
20025d82:	89a3      	ldrh	r3, [r4, #12]
20025d84:	8063      	strh	r3, [r4, #2]
20025d86:	89e3      	ldrh	r3, [r4, #14]
20025d88:	80e3      	strh	r3, [r4, #6]
20025d8a:	4b09      	ldr	r3, [pc, #36]	@ (20025db0 <bbm_init_table+0x200>)
20025d8c:	681b      	ldr	r3, [r3, #0]
20025d8e:	b10b      	cbz	r3, 20025d94 <bbm_init_table+0x1e4>
20025d90:	4811      	ldr	r0, [pc, #68]	@ (20025dd8 <bbm_init_table+0x228>)
20025d92:	4798      	blx	r3
20025d94:	2000      	movs	r0, #0
20025d96:	b005      	add	sp, #20
20025d98:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
20025d9c:	4b04      	ldr	r3, [pc, #16]	@ (20025db0 <bbm_init_table+0x200>)
20025d9e:	681b      	ldr	r3, [r3, #0]
20025da0:	b10b      	cbz	r3, 20025da6 <bbm_init_table+0x1f6>
20025da2:	480e      	ldr	r0, [pc, #56]	@ (20025ddc <bbm_init_table+0x22c>)
20025da4:	4798      	blx	r3
20025da6:	e7fe      	b.n	20025da6 <bbm_init_table+0x1f6>
20025da8:	2000cc98 	.word	0x2000cc98
20025dac:	5366424d 	.word	0x5366424d
20025db0:	2000cc80 	.word	0x2000cc80
20025db4:	2002af5e 	.word	0x2002af5e
20025db8:	2002aeec 	.word	0x2002aeec
20025dbc:	2002af0e 	.word	0x2002af0e
20025dc0:	2002af2b 	.word	0x2002af2b
20025dc4:	2002af4a 	.word	0x2002af4a
20025dc8:	2000ccb0 	.word	0x2000ccb0
20025dcc:	2000cea0 	.word	0x2000cea0
20025dd0:	2002af78 	.word	0x2002af78
20025dd4:	2000d0a8 	.word	0x2000d0a8
20025dd8:	2002af9f 	.word	0x2002af9f
20025ddc:	2002afbb 	.word	0x2002afbb
20025de0:	2000cc90 	.word	0x2000cc90
20025de4:	2000cc8c 	.word	0x2000cc8c
20025de8:	2000cc94 	.word	0x2000cc94
20025dec:	200049a0 	.word	0x200049a0
20025df0:	2000cc84 	.word	0x2000cc84

20025df4 <sif_bbm_init>:
20025df4:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
20025df8:	b087      	sub	sp, #28
20025dfa:	2900      	cmp	r1, #0
20025dfc:	f000 8129 	beq.w	20026052 <sif_bbm_init+0x25e>
20025e00:	4b95      	ldr	r3, [pc, #596]	@ (20026058 <sif_bbm_init+0x264>)
20025e02:	681a      	ldr	r2, [r3, #0]
20025e04:	2a01      	cmp	r2, #1
20025e06:	d108      	bne.n	20025e1a <sif_bbm_init+0x26>
20025e08:	4b94      	ldr	r3, [pc, #592]	@ (2002605c <sif_bbm_init+0x268>)
20025e0a:	681b      	ldr	r3, [r3, #0]
20025e0c:	b10b      	cbz	r3, 20025e12 <sif_bbm_init+0x1e>
20025e0e:	4894      	ldr	r0, [pc, #592]	@ (20026060 <sif_bbm_init+0x26c>)
20025e10:	4798      	blx	r3
20025e12:	2000      	movs	r0, #0
20025e14:	b007      	add	sp, #28
20025e16:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
20025e1a:	2201      	movs	r2, #1
20025e1c:	601a      	str	r2, [r3, #0]
20025e1e:	4b91      	ldr	r3, [pc, #580]	@ (20026064 <sif_bbm_init+0x270>)
20025e20:	681c      	ldr	r4, [r3, #0]
20025e22:	b904      	cbnz	r4, 20025e26 <sif_bbm_init+0x32>
20025e24:	e7fe      	b.n	20025e24 <sif_bbm_init+0x30>
20025e26:	f8df a27c 	ldr.w	sl, [pc, #636]	@ 200260a4 <sif_bbm_init+0x2b0>
20025e2a:	f8da 2000 	ldr.w	r2, [sl]
20025e2e:	b902      	cbnz	r2, 20025e32 <sif_bbm_init+0x3e>
20025e30:	e7fe      	b.n	20025e30 <sif_bbm_init+0x3c>
20025e32:	fbb0 f4f4 	udiv	r4, r0, r4
20025e36:	f04f 0800 	mov.w	r8, #0
20025e3a:	4a8b      	ldr	r2, [pc, #556]	@ (20026068 <sif_bbm_init+0x274>)
20025e3c:	f8df b268 	ldr.w	fp, [pc, #616]	@ 200260a8 <sif_bbm_init+0x2b4>
20025e40:	0963      	lsrs	r3, r4, #5
20025e42:	f8df 9268 	ldr.w	r9, [pc, #616]	@ 200260ac <sif_bbm_init+0x2b8>
20025e46:	6013      	str	r3, [r2, #0]
20025e48:	f8cb 4000 	str.w	r4, [fp]
20025e4c:	1ae4      	subs	r4, r4, r3
20025e4e:	4b87      	ldr	r3, [pc, #540]	@ (2002606c <sif_bbm_init+0x278>)
20025e50:	2218      	movs	r2, #24
20025e52:	f8c9 1000 	str.w	r1, [r9]
20025e56:	4886      	ldr	r0, [pc, #536]	@ (20026070 <sif_bbm_init+0x27c>)
20025e58:	2100      	movs	r1, #0
20025e5a:	601c      	str	r4, [r3, #0]
20025e5c:	f004 fe3a 	bl	2002aad4 <memset>
20025e60:	f44f 6282 	mov.w	r2, #1040	@ 0x410
20025e64:	2100      	movs	r1, #0
20025e66:	4883      	ldr	r0, [pc, #524]	@ (20026074 <sif_bbm_init+0x280>)
20025e68:	f004 fe34 	bl	2002aad4 <memset>
20025e6c:	4647      	mov	r7, r8
20025e6e:	4646      	mov	r6, r8
20025e70:	f8db 3000 	ldr.w	r3, [fp]
20025e74:	429c      	cmp	r4, r3
20025e76:	db02      	blt.n	20025e7e <sif_bbm_init+0x8a>
20025e78:	f04f 35ff 	mov.w	r5, #4294967295
20025e7c:	e064      	b.n	20025f48 <sif_bbm_init+0x154>
20025e7e:	4620      	mov	r0, r4
20025e80:	f7fa fefa 	bl	20020c78 <bbm_get_bb>
20025e84:	4605      	mov	r5, r0
20025e86:	b138      	cbz	r0, 20025e98 <sif_bbm_init+0xa4>
20025e88:	4b74      	ldr	r3, [pc, #464]	@ (2002605c <sif_bbm_init+0x268>)
20025e8a:	681b      	ldr	r3, [r3, #0]
20025e8c:	b113      	cbz	r3, 20025e94 <sif_bbm_init+0xa0>
20025e8e:	4621      	mov	r1, r4
20025e90:	4879      	ldr	r0, [pc, #484]	@ (20026078 <sif_bbm_init+0x284>)
20025e92:	4798      	blx	r3
20025e94:	3401      	adds	r4, #1
20025e96:	e7eb      	b.n	20025e70 <sif_bbm_init+0x7c>
20025e98:	f8da 2000 	ldr.w	r2, [sl]
20025e9c:	21ff      	movs	r1, #255	@ 0xff
20025e9e:	f8d9 0000 	ldr.w	r0, [r9]
20025ea2:	9205      	str	r2, [sp, #20]
20025ea4:	f004 fe16 	bl	2002aad4 <memset>
20025ea8:	9a05      	ldr	r2, [sp, #20]
20025eaa:	e9cd 5501 	strd	r5, r5, [sp, #4]
20025eae:	9200      	str	r2, [sp, #0]
20025eb0:	f8d9 3000 	ldr.w	r3, [r9]
20025eb4:	462a      	mov	r2, r5
20025eb6:	4629      	mov	r1, r5
20025eb8:	4620      	mov	r0, r4
20025eba:	f7fa fe79 	bl	20020bb0 <port_read_page>
20025ebe:	f8da 3000 	ldr.w	r3, [sl]
20025ec2:	4298      	cmp	r0, r3
20025ec4:	d12e      	bne.n	20025f24 <sif_bbm_init+0x130>
20025ec6:	f8d9 1000 	ldr.w	r1, [r9]
20025eca:	486c      	ldr	r0, [pc, #432]	@ (2002607c <sif_bbm_init+0x288>)
20025ecc:	680b      	ldr	r3, [r1, #0]
20025ece:	b2a2      	uxth	r2, r4
20025ed0:	4283      	cmp	r3, r0
20025ed2:	4b67      	ldr	r3, [pc, #412]	@ (20026070 <sif_bbm_init+0x27c>)
20025ed4:	d11f      	bne.n	20025f16 <sif_bbm_init+0x122>
20025ed6:	f991 1007 	ldrsb.w	r1, [r1, #7]
20025eda:	2900      	cmp	r1, #0
20025edc:	bfb5      	itete	lt
20025ede:	eb03 0147 	addlt.w	r1, r3, r7, lsl #1
20025ee2:	f823 2016 	strhge.w	r2, [r3, r6, lsl #1]
20025ee6:	808a      	strhlt	r2, [r1, #4]
20025ee8:	3601      	addge	r6, #1
20025eea:	bfb8      	it	lt
20025eec:	3701      	addlt	r7, #1
20025eee:	eb06 0208 	add.w	r2, r6, r8
20025ef2:	443a      	add	r2, r7
20025ef4:	2a03      	cmp	r2, #3
20025ef6:	ddcd      	ble.n	20025e94 <sif_bbm_init+0xa0>
20025ef8:	2e00      	cmp	r6, #0
20025efa:	f000 8081 	beq.w	20026000 <sif_bbm_init+0x20c>
20025efe:	2f00      	cmp	r7, #0
20025f00:	d07e      	beq.n	20026000 <sif_bbm_init+0x20c>
20025f02:	2e01      	cmp	r6, #1
20025f04:	d001      	beq.n	20025f0a <sif_bbm_init+0x116>
20025f06:	2f01      	cmp	r7, #1
20025f08:	d11e      	bne.n	20025f48 <sif_bbm_init+0x154>
20025f0a:	8819      	ldrh	r1, [r3, #0]
20025f0c:	891a      	ldrh	r2, [r3, #8]
20025f0e:	b981      	cbnz	r1, 20025f32 <sif_bbm_init+0x13e>
20025f10:	801a      	strh	r2, [r3, #0]
20025f12:	895a      	ldrh	r2, [r3, #10]
20025f14:	e013      	b.n	20025f3e <sif_bbm_init+0x14a>
20025f16:	f108 0104 	add.w	r1, r8, #4
20025f1a:	f823 2011 	strh.w	r2, [r3, r1, lsl #1]
20025f1e:	f108 0801 	add.w	r8, r8, #1
20025f22:	e7e4      	b.n	20025eee <sif_bbm_init+0xfa>
20025f24:	4b4d      	ldr	r3, [pc, #308]	@ (2002605c <sif_bbm_init+0x268>)
20025f26:	681b      	ldr	r3, [r3, #0]
20025f28:	2b00      	cmp	r3, #0
20025f2a:	d0b3      	beq.n	20025e94 <sif_bbm_init+0xa0>
20025f2c:	4854      	ldr	r0, [pc, #336]	@ (20026080 <sif_bbm_init+0x28c>)
20025f2e:	1c61      	adds	r1, r4, #1
20025f30:	e7af      	b.n	20025e92 <sif_bbm_init+0x9e>
20025f32:	8859      	ldrh	r1, [r3, #2]
20025f34:	b909      	cbnz	r1, 20025f3a <sif_bbm_init+0x146>
20025f36:	805a      	strh	r2, [r3, #2]
20025f38:	e7eb      	b.n	20025f12 <sif_bbm_init+0x11e>
20025f3a:	2a00      	cmp	r2, #0
20025f3c:	d0e9      	beq.n	20025f12 <sif_bbm_init+0x11e>
20025f3e:	8899      	ldrh	r1, [r3, #4]
20025f40:	2900      	cmp	r1, #0
20025f42:	d158      	bne.n	20025ff6 <sif_bbm_init+0x202>
20025f44:	809a      	strh	r2, [r3, #4]
20025f46:	2502      	movs	r5, #2
20025f48:	f8df 9110 	ldr.w	r9, [pc, #272]	@ 2002605c <sif_bbm_init+0x268>
20025f4c:	f8d9 4000 	ldr.w	r4, [r9]
20025f50:	b124      	cbz	r4, 20025f5c <sif_bbm_init+0x168>
20025f52:	4643      	mov	r3, r8
20025f54:	463a      	mov	r2, r7
20025f56:	4631      	mov	r1, r6
20025f58:	484a      	ldr	r0, [pc, #296]	@ (20026084 <sif_bbm_init+0x290>)
20025f5a:	47a0      	blx	r4
20025f5c:	f8d9 3000 	ldr.w	r3, [r9]
20025f60:	b113      	cbz	r3, 20025f68 <sif_bbm_init+0x174>
20025f62:	4629      	mov	r1, r5
20025f64:	4848      	ldr	r0, [pc, #288]	@ (20026088 <sif_bbm_init+0x294>)
20025f66:	4798      	blx	r3
20025f68:	f035 0002 	bics.w	r0, r5, #2
20025f6c:	d164      	bne.n	20026038 <sif_bbm_init+0x244>
20025f6e:	f7ff fccb 	bl	20025908 <bbm_get_map_table>
20025f72:	4605      	mov	r5, r0
20025f74:	2001      	movs	r0, #1
20025f76:	f7ff fcc7 	bl	20025908 <bbm_get_map_table>
20025f7a:	f8d9 6000 	ldr.w	r6, [r9]
20025f7e:	4604      	mov	r4, r0
20025f80:	b13e      	cbz	r6, 20025f92 <sif_bbm_init+0x19e>
20025f82:	4a3b      	ldr	r2, [pc, #236]	@ (20026070 <sif_bbm_init+0x27c>)
20025f84:	4629      	mov	r1, r5
20025f86:	8a53      	ldrh	r3, [r2, #18]
20025f88:	9300      	str	r3, [sp, #0]
20025f8a:	8a12      	ldrh	r2, [r2, #16]
20025f8c:	4603      	mov	r3, r0
20025f8e:	483f      	ldr	r0, [pc, #252]	@ (2002608c <sif_bbm_init+0x298>)
20025f90:	47b0      	blx	r6
20025f92:	42a5      	cmp	r5, r4
20025f94:	4c37      	ldr	r4, [pc, #220]	@ (20026074 <sif_bbm_init+0x280>)
20025f96:	dd35      	ble.n	20026004 <sif_bbm_init+0x210>
20025f98:	f44f 7202 	mov.w	r2, #520	@ 0x208
20025f9c:	4621      	mov	r1, r4
20025f9e:	18a0      	adds	r0, r4, r2
20025fa0:	f004 fdb2 	bl	2002ab08 <memcpy>
20025fa4:	f894 320f 	ldrb.w	r3, [r4, #527]	@ 0x20f
20025fa8:	2110      	movs	r1, #16
20025faa:	f043 0380 	orr.w	r3, r3, #128	@ 0x80
20025fae:	f884 320f 	strb.w	r3, [r4, #527]	@ 0x20f
20025fb2:	f504 7002 	add.w	r0, r4, #520	@ 0x208
20025fb6:	f7ff fbf3 	bl	200257a0 <bbm_crc_check>
20025fba:	f8c4 0218 	str.w	r0, [r4, #536]	@ 0x218
20025fbe:	2001      	movs	r0, #1
20025fc0:	4b2b      	ldr	r3, [pc, #172]	@ (20026070 <sif_bbm_init+0x27c>)
20025fc2:	8a59      	ldrh	r1, [r3, #18]
20025fc4:	f7ff fdb8 	bl	20025b38 <bbm_write_talbe.isra.0>
20025fc8:	6822      	ldr	r2, [r4, #0]
20025fca:	4b2c      	ldr	r3, [pc, #176]	@ (2002607c <sif_bbm_init+0x288>)
20025fcc:	429a      	cmp	r2, r3
20025fce:	d12d      	bne.n	2002602c <sif_bbm_init+0x238>
20025fd0:	4828      	ldr	r0, [pc, #160]	@ (20026074 <sif_bbm_init+0x280>)
20025fd2:	f7ff fb95 	bl	20025700 <bbm_map_check.part.0>
20025fd6:	f8d9 4000 	ldr.w	r4, [r9]
20025fda:	b12c      	cbz	r4, 20025fe8 <sif_bbm_init+0x1f4>
20025fdc:	4b2c      	ldr	r3, [pc, #176]	@ (20026090 <sif_bbm_init+0x29c>)
20025fde:	4924      	ldr	r1, [pc, #144]	@ (20026070 <sif_bbm_init+0x27c>)
20025fe0:	482c      	ldr	r0, [pc, #176]	@ (20026094 <sif_bbm_init+0x2a0>)
20025fe2:	f5a3 7202 	sub.w	r2, r3, #520	@ 0x208
20025fe6:	47a0      	blx	r4
20025fe8:	f8d9 3000 	ldr.w	r3, [r9]
20025fec:	2b00      	cmp	r3, #0
20025fee:	f43f af10 	beq.w	20025e12 <sif_bbm_init+0x1e>
20025ff2:	4829      	ldr	r0, [pc, #164]	@ (20026098 <sif_bbm_init+0x2a4>)
20025ff4:	e70c      	b.n	20025e10 <sif_bbm_init+0x1c>
20025ff6:	88d9      	ldrh	r1, [r3, #6]
20025ff8:	2900      	cmp	r1, #0
20025ffa:	d1a4      	bne.n	20025f46 <sif_bbm_init+0x152>
20025ffc:	80da      	strh	r2, [r3, #6]
20025ffe:	e7a2      	b.n	20025f46 <sif_bbm_init+0x152>
20026000:	2501      	movs	r5, #1
20026002:	e7a1      	b.n	20025f48 <sif_bbm_init+0x154>
20026004:	dae0      	bge.n	20025fc8 <sif_bbm_init+0x1d4>
20026006:	f44f 7202 	mov.w	r2, #520	@ 0x208
2002600a:	4620      	mov	r0, r4
2002600c:	18a1      	adds	r1, r4, r2
2002600e:	f004 fd7b 	bl	2002ab08 <memcpy>
20026012:	79e3      	ldrb	r3, [r4, #7]
20026014:	2110      	movs	r1, #16
20026016:	f023 0380 	bic.w	r3, r3, #128	@ 0x80
2002601a:	71e3      	strb	r3, [r4, #7]
2002601c:	4620      	mov	r0, r4
2002601e:	f7ff fbbf 	bl	200257a0 <bbm_crc_check>
20026022:	4b13      	ldr	r3, [pc, #76]	@ (20026070 <sif_bbm_init+0x27c>)
20026024:	6120      	str	r0, [r4, #16]
20026026:	8a19      	ldrh	r1, [r3, #16]
20026028:	2000      	movs	r0, #0
2002602a:	e7cb      	b.n	20025fc4 <sif_bbm_init+0x1d0>
2002602c:	f8d9 3000 	ldr.w	r3, [r9]
20026030:	b10b      	cbz	r3, 20026036 <sif_bbm_init+0x242>
20026032:	481a      	ldr	r0, [pc, #104]	@ (2002609c <sif_bbm_init+0x2a8>)
20026034:	4798      	blx	r3
20026036:	e7fe      	b.n	20026036 <sif_bbm_init+0x242>
20026038:	2d01      	cmp	r5, #1
2002603a:	d102      	bne.n	20026042 <sif_bbm_init+0x24e>
2002603c:	f7ff fdb8 	bl	20025bb0 <bbm_init_table>
20026040:	e7c9      	b.n	20025fd6 <sif_bbm_init+0x1e2>
20026042:	f8d9 3000 	ldr.w	r3, [r9]
20026046:	b11b      	cbz	r3, 20026050 <sif_bbm_init+0x25c>
20026048:	f04f 31ff 	mov.w	r1, #4294967295
2002604c:	4814      	ldr	r0, [pc, #80]	@ (200260a0 <sif_bbm_init+0x2ac>)
2002604e:	4798      	blx	r3
20026050:	e7fe      	b.n	20026050 <sif_bbm_init+0x25c>
20026052:	f04f 30ff 	mov.w	r0, #4294967295
20026056:	e6dd      	b.n	20025e14 <sif_bbm_init+0x20>
20026058:	2000cc88 	.word	0x2000cc88
2002605c:	2000cc80 	.word	0x2000cc80
20026060:	2002afcf 	.word	0x2002afcf
20026064:	200049a4 	.word	0x200049a4
20026068:	2000cc90 	.word	0x2000cc90
2002606c:	2000cc94 	.word	0x2000cc94
20026070:	2000d0a8 	.word	0x2000d0a8
20026074:	2000cc98 	.word	0x2000cc98
20026078:	2002affd 	.word	0x2002affd
2002607c:	5366424d 	.word	0x5366424d
20026080:	2002b009 	.word	0x2002b009
20026084:	2002b028 	.word	0x2002b028
20026088:	2002b047 	.word	0x2002b047
2002608c:	2002b059 	.word	0x2002b059
20026090:	2000cea0 	.word	0x2000cea0
20026094:	2002b0b4 	.word	0x2002b0b4
20026098:	2002b0d8 	.word	0x2002b0d8
2002609c:	2002b07d 	.word	0x2002b07d
200260a0:	2002b093 	.word	0x2002b093
200260a4:	200049a0 	.word	0x200049a0
200260a8:	2000cc8c 	.word	0x2000cc8c
200260ac:	2000cc84 	.word	0x2000cc84

200260b0 <bbm_set_page_size>:
200260b0:	4b01      	ldr	r3, [pc, #4]	@ (200260b8 <bbm_set_page_size+0x8>)
200260b2:	6018      	str	r0, [r3, #0]
200260b4:	4770      	bx	lr
200260b6:	bf00      	nop
200260b8:	200049a0 	.word	0x200049a0

200260bc <bbm_set_blk_size>:
200260bc:	4b01      	ldr	r3, [pc, #4]	@ (200260c4 <bbm_set_blk_size+0x8>)
200260be:	6018      	str	r0, [r3, #0]
200260c0:	4770      	bx	lr
200260c2:	bf00      	nop
200260c4:	200049a4 	.word	0x200049a4

200260c8 <mbedtls_md_info_from_type>:
200260c8:	3805      	subs	r0, #5
200260ca:	b2c0      	uxtb	r0, r0
200260cc:	2803      	cmp	r0, #3
200260ce:	bf9a      	itte	ls
200260d0:	4b02      	ldrls	r3, [pc, #8]	@ (200260dc <mbedtls_md_info_from_type+0x14>)
200260d2:	f853 0020 	ldrls.w	r0, [r3, r0, lsl #2]
200260d6:	2000      	movhi	r0, #0
200260d8:	4770      	bx	lr
200260da:	bf00      	nop
200260dc:	2002bf2c 	.word	0x2002bf2c

200260e0 <mbedtls_md_get_size>:
200260e0:	b100      	cbz	r0, 200260e4 <mbedtls_md_get_size+0x4>
200260e2:	7a00      	ldrb	r0, [r0, #8]
200260e4:	4770      	bx	lr

200260e6 <sha224_process_wrap>:
200260e6:	f000 b8a9 	b.w	2002623c <mbedtls_sha256_process>

200260ea <sha224_clone_wrap>:
200260ea:	f000 b85a 	b.w	200261a2 <mbedtls_sha256_clone>

200260ee <sha224_ctx_free>:
200260ee:	b510      	push	{r4, lr}
200260f0:	4604      	mov	r4, r0
200260f2:	f000 f84c 	bl	2002618e <mbedtls_sha256_free>
200260f6:	4620      	mov	r0, r4
200260f8:	e8bd 4010 	ldmia.w	sp!, {r4, lr}
200260fc:	f004 bc24 	b.w	2002a948 <free>

20026100 <sha224_ctx_alloc>:
20026100:	b510      	push	{r4, lr}
20026102:	216c      	movs	r1, #108	@ 0x6c
20026104:	2001      	movs	r0, #1
20026106:	f004 fc03 	bl	2002a910 <calloc>
2002610a:	4604      	mov	r4, r0
2002610c:	b108      	cbz	r0, 20026112 <sha224_ctx_alloc+0x12>
2002610e:	f000 f83a 	bl	20026186 <mbedtls_sha256_init>
20026112:	4620      	mov	r0, r4
20026114:	bd10      	pop	{r4, pc}

20026116 <sha224_wrap>:
20026116:	2301      	movs	r3, #1
20026118:	f000 bc94 	b.w	20026a44 <mbedtls_sha256>

2002611c <sha256_wrap>:
2002611c:	2300      	movs	r3, #0
2002611e:	f000 bc91 	b.w	20026a44 <mbedtls_sha256>

20026122 <sha224_finish_wrap>:
20026122:	f000 bc21 	b.w	20026968 <mbedtls_sha256_finish>

20026126 <sha224_update_wrap>:
20026126:	f000 bc1b 	b.w	20026960 <mbedtls_sha256_update>

2002612a <sha224_starts_wrap>:
2002612a:	2101      	movs	r1, #1
2002612c:	f000 b83e 	b.w	200261ac <mbedtls_sha256_starts>

20026130 <sha256_starts_wrap>:
20026130:	2100      	movs	r1, #0
20026132:	f000 b83b 	b.w	200261ac <mbedtls_sha256_starts>

20026136 <sha384_process_wrap>:
20026136:	f000 bd8f 	b.w	20026c58 <mbedtls_sha512_process>

2002613a <sha384_clone_wrap>:
2002613a:	f000 bcf5 	b.w	20026b28 <mbedtls_sha512_clone>

2002613e <sha384_ctx_free>:
2002613e:	b510      	push	{r4, lr}
20026140:	4604      	mov	r4, r0
20026142:	f000 fce7 	bl	20026b14 <mbedtls_sha512_free>
20026146:	4620      	mov	r0, r4
20026148:	e8bd 4010 	ldmia.w	sp!, {r4, lr}
2002614c:	f004 bbfc 	b.w	2002a948 <free>

20026150 <sha384_ctx_alloc>:
20026150:	b510      	push	{r4, lr}
20026152:	21d8      	movs	r1, #216	@ 0xd8
20026154:	2001      	movs	r0, #1
20026156:	f004 fbdb 	bl	2002a910 <calloc>
2002615a:	4604      	mov	r4, r0
2002615c:	b108      	cbz	r0, 20026162 <sha384_ctx_alloc+0x12>
2002615e:	f000 fcd5 	bl	20026b0c <mbedtls_sha512_init>
20026162:	4620      	mov	r0, r4
20026164:	bd10      	pop	{r4, pc}

20026166 <sha384_wrap>:
20026166:	2301      	movs	r3, #1
20026168:	f001 bbfa 	b.w	20027960 <mbedtls_sha512>

2002616c <sha512_wrap>:
2002616c:	2300      	movs	r3, #0
2002616e:	f001 bbf7 	b.w	20027960 <mbedtls_sha512>

20026172 <sha384_finish_wrap>:
20026172:	f001 baef 	b.w	20027754 <mbedtls_sha512_finish>

20026176 <sha384_update_wrap>:
20026176:	f001 bae8 	b.w	2002774a <mbedtls_sha512_update>

2002617a <sha384_starts_wrap>:
2002617a:	2101      	movs	r1, #1
2002617c:	f000 bcdc 	b.w	20026b38 <mbedtls_sha512_starts>

20026180 <sha512_starts_wrap>:
20026180:	2100      	movs	r1, #0
20026182:	f000 bcd9 	b.w	20026b38 <mbedtls_sha512_starts>

20026186 <mbedtls_sha256_init>:
20026186:	226c      	movs	r2, #108	@ 0x6c
20026188:	2100      	movs	r1, #0
2002618a:	f004 bca3 	b.w	2002aad4 <memset>

2002618e <mbedtls_sha256_free>:
2002618e:	b138      	cbz	r0, 200261a0 <mbedtls_sha256_free+0x12>
20026190:	2100      	movs	r1, #0
20026192:	f100 036c 	add.w	r3, r0, #108	@ 0x6c
20026196:	4602      	mov	r2, r0
20026198:	3001      	adds	r0, #1
2002619a:	4298      	cmp	r0, r3
2002619c:	7011      	strb	r1, [r2, #0]
2002619e:	d1fa      	bne.n	20026196 <mbedtls_sha256_free+0x8>
200261a0:	4770      	bx	lr

200261a2 <mbedtls_sha256_clone>:
200261a2:	b508      	push	{r3, lr}
200261a4:	226c      	movs	r2, #108	@ 0x6c
200261a6:	f004 fcaf 	bl	2002ab08 <memcpy>
200261aa:	bd08      	pop	{r3, pc}

200261ac <mbedtls_sha256_starts>:
200261ac:	e92d 41f0 	stmdb	sp!, {r4, r5, r6, r7, r8, lr}
200261b0:	b1c1      	cbz	r1, 200261e4 <mbedtls_sha256_starts+0x38>
200261b2:	f8df e078 	ldr.w	lr, [pc, #120]	@ 2002622c <mbedtls_sha256_starts+0x80>
200261b6:	f8df c078 	ldr.w	ip, [pc, #120]	@ 20026230 <mbedtls_sha256_starts+0x84>
200261ba:	4f10      	ldr	r7, [pc, #64]	@ (200261fc <mbedtls_sha256_starts+0x50>)
200261bc:	4e10      	ldr	r6, [pc, #64]	@ (20026200 <mbedtls_sha256_starts+0x54>)
200261be:	4d11      	ldr	r5, [pc, #68]	@ (20026204 <mbedtls_sha256_starts+0x58>)
200261c0:	4c11      	ldr	r4, [pc, #68]	@ (20026208 <mbedtls_sha256_starts+0x5c>)
200261c2:	4a12      	ldr	r2, [pc, #72]	@ (2002620c <mbedtls_sha256_starts+0x60>)
200261c4:	4b12      	ldr	r3, [pc, #72]	@ (20026210 <mbedtls_sha256_starts+0x64>)
200261c6:	f04f 0800 	mov.w	r8, #0
200261ca:	e9c0 ec02 	strd	lr, ip, [r0, #8]
200261ce:	e9c0 8800 	strd	r8, r8, [r0]
200261d2:	e9c0 7604 	strd	r7, r6, [r0, #16]
200261d6:	e9c0 5406 	strd	r5, r4, [r0, #24]
200261da:	e9c0 2308 	strd	r2, r3, [r0, #32]
200261de:	6681      	str	r1, [r0, #104]	@ 0x68
200261e0:	e8bd 81f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, pc}
200261e4:	f8df e04c 	ldr.w	lr, [pc, #76]	@ 20026234 <mbedtls_sha256_starts+0x88>
200261e8:	f8df c04c 	ldr.w	ip, [pc, #76]	@ 20026238 <mbedtls_sha256_starts+0x8c>
200261ec:	4f09      	ldr	r7, [pc, #36]	@ (20026214 <mbedtls_sha256_starts+0x68>)
200261ee:	4e0a      	ldr	r6, [pc, #40]	@ (20026218 <mbedtls_sha256_starts+0x6c>)
200261f0:	4d0a      	ldr	r5, [pc, #40]	@ (2002621c <mbedtls_sha256_starts+0x70>)
200261f2:	4c0b      	ldr	r4, [pc, #44]	@ (20026220 <mbedtls_sha256_starts+0x74>)
200261f4:	4a0b      	ldr	r2, [pc, #44]	@ (20026224 <mbedtls_sha256_starts+0x78>)
200261f6:	4b0c      	ldr	r3, [pc, #48]	@ (20026228 <mbedtls_sha256_starts+0x7c>)
200261f8:	e7e5      	b.n	200261c6 <mbedtls_sha256_starts+0x1a>
200261fa:	bf00      	nop
200261fc:	3070dd17 	.word	0x3070dd17
20026200:	f70e5939 	.word	0xf70e5939
20026204:	ffc00b31 	.word	0xffc00b31
20026208:	68581511 	.word	0x68581511
2002620c:	64f98fa7 	.word	0x64f98fa7
20026210:	befa4fa4 	.word	0xbefa4fa4
20026214:	3c6ef372 	.word	0x3c6ef372
20026218:	a54ff53a 	.word	0xa54ff53a
2002621c:	510e527f 	.word	0x510e527f
20026220:	9b05688c 	.word	0x9b05688c
20026224:	1f83d9ab 	.word	0x1f83d9ab
20026228:	5be0cd19 	.word	0x5be0cd19
2002622c:	c1059ed8 	.word	0xc1059ed8
20026230:	367cd507 	.word	0x367cd507
20026234:	6a09e667 	.word	0x6a09e667
20026238:	bb67ae85 	.word	0xbb67ae85

2002623c <mbedtls_sha256_process>:
2002623c:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
20026240:	b0cf      	sub	sp, #316	@ 0x13c
20026242:	aa06      	add	r2, sp, #24
20026244:	460b      	mov	r3, r1
20026246:	4616      	mov	r6, r2
20026248:	9004      	str	r0, [sp, #16]
2002624a:	f100 0408 	add.w	r4, r0, #8
2002624e:	f100 0728 	add.w	r7, r0, #40	@ 0x28
20026252:	4635      	mov	r5, r6
20026254:	6820      	ldr	r0, [r4, #0]
20026256:	6861      	ldr	r1, [r4, #4]
20026258:	3408      	adds	r4, #8
2002625a:	c503      	stmia	r5!, {r0, r1}
2002625c:	42bc      	cmp	r4, r7
2002625e:	462e      	mov	r6, r5
20026260:	d1f7      	bne.n	20026252 <mbedtls_sha256_process+0x16>
20026262:	f10d 0a38 	add.w	sl, sp, #56	@ 0x38
20026266:	4619      	mov	r1, r3
20026268:	4650      	mov	r0, sl
2002626a:	f103 0440 	add.w	r4, r3, #64	@ 0x40
2002626e:	784b      	ldrb	r3, [r1, #1]
20026270:	780d      	ldrb	r5, [r1, #0]
20026272:	041b      	lsls	r3, r3, #16
20026274:	ea43 6305 	orr.w	r3, r3, r5, lsl #24
20026278:	78cd      	ldrb	r5, [r1, #3]
2002627a:	3104      	adds	r1, #4
2002627c:	432b      	orrs	r3, r5
2002627e:	f811 5c02 	ldrb.w	r5, [r1, #-2]
20026282:	428c      	cmp	r4, r1
20026284:	ea43 2305 	orr.w	r3, r3, r5, lsl #8
20026288:	f840 3b04 	str.w	r3, [r0], #4
2002628c:	d1ef      	bne.n	2002626e <mbedtls_sha256_process+0x32>
2002628e:	4996      	ldr	r1, [pc, #600]	@ (200264e8 <mbedtls_sha256_process+0x2ac>)
20026290:	46d4      	mov	ip, sl
20026292:	e9d2 e705 	ldrd	lr, r7, [r2, #20]
20026296:	e9d2 9600 	ldrd	r9, r6, [r2]
2002629a:	460d      	mov	r5, r1
2002629c:	9100      	str	r1, [sp, #0]
2002629e:	f8d2 801c 	ldr.w	r8, [r2, #28]
200262a2:	f8d2 b010 	ldr.w	fp, [r2, #16]
200262a6:	e9d2 3202 	ldrd	r3, r2, [r2, #8]
200262aa:	6829      	ldr	r1, [r5, #0]
200262ac:	f8dc 0000 	ldr.w	r0, [ip]
200262b0:	ea4f 24fb 	mov.w	r4, fp, ror #11
200262b4:	ea84 14bb 	eor.w	r4, r4, fp, ror #6
200262b8:	4401      	add	r1, r0
200262ba:	ea87 000e 	eor.w	r0, r7, lr
200262be:	ea84 647b 	eor.w	r4, r4, fp, ror #25
200262c2:	ea00 000b 	and.w	r0, r0, fp
200262c6:	4078      	eors	r0, r7
200262c8:	4421      	add	r1, r4
200262ca:	4401      	add	r1, r0
200262cc:	4441      	add	r1, r8
200262ce:	ea4f 3879 	mov.w	r8, r9, ror #13
200262d2:	ea88 08b9 	eor.w	r8, r8, r9, ror #2
200262d6:	ea88 58b9 	eor.w	r8, r8, r9, ror #22
200262da:	440a      	add	r2, r1
200262dc:	4488      	add	r8, r1
200262de:	ea49 0106 	orr.w	r1, r9, r6
200262e2:	ea09 0006 	and.w	r0, r9, r6
200262e6:	4019      	ands	r1, r3
200262e8:	4301      	orrs	r1, r0
200262ea:	4488      	add	r8, r1
200262ec:	f8dc 0004 	ldr.w	r0, [ip, #4]
200262f0:	6869      	ldr	r1, [r5, #4]
200262f2:	ea4f 3478 	mov.w	r4, r8, ror #13
200262f6:	4401      	add	r1, r0
200262f8:	ea8b 000e 	eor.w	r0, fp, lr
200262fc:	4010      	ands	r0, r2
200262fe:	ea80 000e 	eor.w	r0, r0, lr
20026302:	4439      	add	r1, r7
20026304:	4401      	add	r1, r0
20026306:	ea4f 20f2 	mov.w	r0, r2, ror #11
2002630a:	ea80 10b2 	eor.w	r0, r0, r2, ror #6
2002630e:	ea80 6072 	eor.w	r0, r0, r2, ror #25
20026312:	ea84 04b8 	eor.w	r4, r4, r8, ror #2
20026316:	4401      	add	r1, r0
20026318:	ea84 54b8 	eor.w	r4, r4, r8, ror #22
2002631c:	440b      	add	r3, r1
2002631e:	440c      	add	r4, r1
20026320:	ea48 0109 	orr.w	r1, r8, r9
20026324:	ea08 0009 	and.w	r0, r8, r9
20026328:	4031      	ands	r1, r6
2002632a:	4301      	orrs	r1, r0
2002632c:	440c      	add	r4, r1
2002632e:	f8dc 0008 	ldr.w	r0, [ip, #8]
20026332:	68a9      	ldr	r1, [r5, #8]
20026334:	ea82 0703 	eor.w	r7, r2, r3
20026338:	4401      	add	r1, r0
2002633a:	ea82 000b 	eor.w	r0, r2, fp
2002633e:	4018      	ands	r0, r3
20026340:	ea80 000b 	eor.w	r0, r0, fp
20026344:	4471      	add	r1, lr
20026346:	4401      	add	r1, r0
20026348:	ea4f 20f3 	mov.w	r0, r3, ror #11
2002634c:	ea80 10b3 	eor.w	r0, r0, r3, ror #6
20026350:	ea80 6073 	eor.w	r0, r0, r3, ror #25
20026354:	4401      	add	r1, r0
20026356:	ea4f 3074 	mov.w	r0, r4, ror #13
2002635a:	ea80 00b4 	eor.w	r0, r0, r4, ror #2
2002635e:	ea80 50b4 	eor.w	r0, r0, r4, ror #22
20026362:	eb06 0e01 	add.w	lr, r6, r1
20026366:	4408      	add	r0, r1
20026368:	ea48 0104 	orr.w	r1, r8, r4
2002636c:	ea08 0604 	and.w	r6, r8, r4
20026370:	ea01 0109 	and.w	r1, r1, r9
20026374:	4331      	orrs	r1, r6
20026376:	4408      	add	r0, r1
20026378:	f8dc 600c 	ldr.w	r6, [ip, #12]
2002637c:	68e9      	ldr	r1, [r5, #12]
2002637e:	ea07 070e 	and.w	r7, r7, lr
20026382:	440e      	add	r6, r1
20026384:	ea4f 21fe 	mov.w	r1, lr, ror #11
20026388:	4057      	eors	r7, r2
2002638a:	445e      	add	r6, fp
2002638c:	ea81 11be 	eor.w	r1, r1, lr, ror #6
20026390:	ea81 617e 	eor.w	r1, r1, lr, ror #25
20026394:	443e      	add	r6, r7
20026396:	440e      	add	r6, r1
20026398:	ea4f 3170 	mov.w	r1, r0, ror #13
2002639c:	ea81 01b0 	eor.w	r1, r1, r0, ror #2
200263a0:	ea81 51b0 	eor.w	r1, r1, r0, ror #22
200263a4:	44b1      	add	r9, r6
200263a6:	4431      	add	r1, r6
200263a8:	ea44 0600 	orr.w	r6, r4, r0
200263ac:	ea04 0700 	and.w	r7, r4, r0
200263b0:	ea06 0608 	and.w	r6, r6, r8
200263b4:	433e      	orrs	r6, r7
200263b6:	4431      	add	r1, r6
200263b8:	f8dc 7010 	ldr.w	r7, [ip, #16]
200263bc:	692e      	ldr	r6, [r5, #16]
200263be:	3520      	adds	r5, #32
200263c0:	443e      	add	r6, r7
200263c2:	4416      	add	r6, r2
200263c4:	ea83 020e 	eor.w	r2, r3, lr
200263c8:	ea02 0209 	and.w	r2, r2, r9
200263cc:	405a      	eors	r2, r3
200263ce:	4416      	add	r6, r2
200263d0:	ea4f 22f9 	mov.w	r2, r9, ror #11
200263d4:	ea82 12b9 	eor.w	r2, r2, r9, ror #6
200263d8:	ea82 6279 	eor.w	r2, r2, r9, ror #25
200263dc:	4416      	add	r6, r2
200263de:	ea4f 3271 	mov.w	r2, r1, ror #13
200263e2:	ea82 02b1 	eor.w	r2, r2, r1, ror #2
200263e6:	ea82 52b1 	eor.w	r2, r2, r1, ror #22
200263ea:	44b0      	add	r8, r6
200263ec:	4432      	add	r2, r6
200263ee:	ea40 0601 	orr.w	r6, r0, r1
200263f2:	ea00 0701 	and.w	r7, r0, r1
200263f6:	4026      	ands	r6, r4
200263f8:	433e      	orrs	r6, r7
200263fa:	4432      	add	r2, r6
200263fc:	f8dc 7014 	ldr.w	r7, [ip, #20]
20026400:	f855 6c0c 	ldr.w	r6, [r5, #-12]
20026404:	f10c 0c20 	add.w	ip, ip, #32
20026408:	443e      	add	r6, r7
2002640a:	441e      	add	r6, r3
2002640c:	ea8e 0309 	eor.w	r3, lr, r9
20026410:	ea03 0308 	and.w	r3, r3, r8
20026414:	ea83 030e 	eor.w	r3, r3, lr
20026418:	441e      	add	r6, r3
2002641a:	ea4f 23f8 	mov.w	r3, r8, ror #11
2002641e:	ea83 13b8 	eor.w	r3, r3, r8, ror #6
20026422:	ea83 6378 	eor.w	r3, r3, r8, ror #25
20026426:	441e      	add	r6, r3
20026428:	ea4f 3372 	mov.w	r3, r2, ror #13
2002642c:	ea83 03b2 	eor.w	r3, r3, r2, ror #2
20026430:	19a7      	adds	r7, r4, r6
20026432:	ea83 53b2 	eor.w	r3, r3, r2, ror #22
20026436:	ea41 0402 	orr.w	r4, r1, r2
2002643a:	4433      	add	r3, r6
2002643c:	4004      	ands	r4, r0
2002643e:	ea01 0602 	and.w	r6, r1, r2
20026442:	4334      	orrs	r4, r6
20026444:	4423      	add	r3, r4
20026446:	f85c 6c08 	ldr.w	r6, [ip, #-8]
2002644a:	f855 4c08 	ldr.w	r4, [r5, #-8]
2002644e:	4434      	add	r4, r6
20026450:	ea89 0608 	eor.w	r6, r9, r8
20026454:	403e      	ands	r6, r7
20026456:	ea86 0609 	eor.w	r6, r6, r9
2002645a:	4474      	add	r4, lr
2002645c:	4434      	add	r4, r6
2002645e:	ea4f 26f7 	mov.w	r6, r7, ror #11
20026462:	ea86 16b7 	eor.w	r6, r6, r7, ror #6
20026466:	ea86 6677 	eor.w	r6, r6, r7, ror #25
2002646a:	4434      	add	r4, r6
2002646c:	eb00 0e04 	add.w	lr, r0, r4
20026470:	ea4f 3073 	mov.w	r0, r3, ror #13
20026474:	ea80 00b3 	eor.w	r0, r0, r3, ror #2
20026478:	ea80 50b3 	eor.w	r0, r0, r3, ror #22
2002647c:	4420      	add	r0, r4
2002647e:	ea42 0403 	orr.w	r4, r2, r3
20026482:	400c      	ands	r4, r1
20026484:	ea02 0603 	and.w	r6, r2, r3
20026488:	4334      	orrs	r4, r6
2002648a:	1906      	adds	r6, r0, r4
2002648c:	f855 0c04 	ldr.w	r0, [r5, #-4]
20026490:	f85c 4c04 	ldr.w	r4, [ip, #-4]
20026494:	4420      	add	r0, r4
20026496:	ea88 0407 	eor.w	r4, r8, r7
2002649a:	ea04 040e 	and.w	r4, r4, lr
2002649e:	4448      	add	r0, r9
200264a0:	ea84 0408 	eor.w	r4, r4, r8
200264a4:	4420      	add	r0, r4
200264a6:	ea4f 24fe 	mov.w	r4, lr, ror #11
200264aa:	ea84 14be 	eor.w	r4, r4, lr, ror #6
200264ae:	ea84 647e 	eor.w	r4, r4, lr, ror #25
200264b2:	4420      	add	r0, r4
200264b4:	eb01 0b00 	add.w	fp, r1, r0
200264b8:	ea4f 3176 	mov.w	r1, r6, ror #13
200264bc:	ea81 01b6 	eor.w	r1, r1, r6, ror #2
200264c0:	ea81 51b6 	eor.w	r1, r1, r6, ror #22
200264c4:	4401      	add	r1, r0
200264c6:	ea43 0006 	orr.w	r0, r3, r6
200264ca:	4010      	ands	r0, r2
200264cc:	ea03 0406 	and.w	r4, r3, r6
200264d0:	4320      	orrs	r0, r4
200264d2:	eb01 0900 	add.w	r9, r1, r0
200264d6:	4905      	ldr	r1, [pc, #20]	@ (200264ec <mbedtls_sha256_process+0x2b0>)
200264d8:	42a9      	cmp	r1, r5
200264da:	f47f aee6 	bne.w	200262aa <mbedtls_sha256_process+0x6e>
200264de:	f10a 01c0 	add.w	r1, sl, #192	@ 0xc0
200264e2:	9105      	str	r1, [sp, #20]
200264e4:	e004      	b.n	200264f0 <mbedtls_sha256_process+0x2b4>
200264e6:	bf00      	nop
200264e8:	2002c03c 	.word	0x2002c03c
200264ec:	2002c07c 	.word	0x2002c07c
200264f0:	f8da 1038 	ldr.w	r1, [sl, #56]	@ 0x38
200264f4:	f8da 5004 	ldr.w	r5, [sl, #4]
200264f8:	ea4f 44f1 	mov.w	r4, r1, ror #19
200264fc:	ea84 4471 	eor.w	r4, r4, r1, ror #17
20026500:	f8da 0000 	ldr.w	r0, [sl]
20026504:	ea84 2491 	eor.w	r4, r4, r1, lsr #10
20026508:	f8da 1024 	ldr.w	r1, [sl, #36]	@ 0x24
2002650c:	f10a 0a20 	add.w	sl, sl, #32
20026510:	4401      	add	r1, r0
20026512:	ea4f 40b5 	mov.w	r0, r5, ror #18
20026516:	ea80 10f5 	eor.w	r0, r0, r5, ror #7
2002651a:	ea80 00d5 	eor.w	r0, r0, r5, lsr #3
2002651e:	4421      	add	r1, r4
20026520:	4401      	add	r1, r0
20026522:	9103      	str	r1, [sp, #12]
20026524:	ea87 000e 	eor.w	r0, r7, lr
20026528:	9900      	ldr	r1, [sp, #0]
2002652a:	ea4f 24fb 	mov.w	r4, fp, ror #11
2002652e:	ea84 14bb 	eor.w	r4, r4, fp, ror #6
20026532:	ea00 000b 	and.w	r0, r0, fp
20026536:	ea84 647b 	eor.w	r4, r4, fp, ror #25
2002653a:	6c09      	ldr	r1, [r1, #64]	@ 0x40
2002653c:	4078      	eors	r0, r7
2002653e:	4420      	add	r0, r4
20026540:	4401      	add	r1, r0
20026542:	9803      	ldr	r0, [sp, #12]
20026544:	ea4f 3479 	mov.w	r4, r9, ror #13
20026548:	4401      	add	r1, r0
2002654a:	4441      	add	r1, r8
2002654c:	eb02 0801 	add.w	r8, r2, r1
20026550:	ea49 0206 	orr.w	r2, r9, r6
20026554:	f8ca 0020 	str.w	r0, [sl, #32]
20026558:	ea84 04b9 	eor.w	r4, r4, r9, ror #2
2002655c:	ea09 0006 	and.w	r0, r9, r6
20026560:	401a      	ands	r2, r3
20026562:	4302      	orrs	r2, r0
20026564:	ea84 54b9 	eor.w	r4, r4, r9, ror #22
20026568:	4414      	add	r4, r2
2002656a:	f8da 201c 	ldr.w	r2, [sl, #28]
2002656e:	440c      	add	r4, r1
20026570:	ea4f 4cf2 	mov.w	ip, r2, ror #19
20026574:	ea8c 4c72 	eor.w	ip, ip, r2, ror #17
20026578:	f85a 1c18 	ldr.w	r1, [sl, #-24]
2002657c:	ea8c 2c92 	eor.w	ip, ip, r2, lsr #10
20026580:	f8da 2008 	ldr.w	r2, [sl, #8]
20026584:	18a8      	adds	r0, r5, r2
20026586:	ea4f 42b1 	mov.w	r2, r1, ror #18
2002658a:	ea82 12f1 	eor.w	r2, r2, r1, ror #7
2002658e:	ea82 02d1 	eor.w	r2, r2, r1, lsr #3
20026592:	4460      	add	r0, ip
20026594:	4410      	add	r0, r2
20026596:	9a00      	ldr	r2, [sp, #0]
20026598:	ea8b 050e 	eor.w	r5, fp, lr
2002659c:	6c52      	ldr	r2, [r2, #68]	@ 0x44
2002659e:	ea05 0508 	and.w	r5, r5, r8
200265a2:	443a      	add	r2, r7
200265a4:	4402      	add	r2, r0
200265a6:	ea85 050e 	eor.w	r5, r5, lr
200265aa:	4415      	add	r5, r2
200265ac:	ea4f 22f8 	mov.w	r2, r8, ror #11
200265b0:	ea82 12b8 	eor.w	r2, r2, r8, ror #6
200265b4:	ea82 6278 	eor.w	r2, r2, r8, ror #25
200265b8:	442a      	add	r2, r5
200265ba:	4413      	add	r3, r2
200265bc:	9301      	str	r3, [sp, #4]
200265be:	ea49 0504 	orr.w	r5, r9, r4
200265c2:	ea4f 3374 	mov.w	r3, r4, ror #13
200265c6:	ea09 0704 	and.w	r7, r9, r4
200265ca:	ea83 03b4 	eor.w	r3, r3, r4, ror #2
200265ce:	4035      	ands	r5, r6
200265d0:	433d      	orrs	r5, r7
200265d2:	ea83 53b4 	eor.w	r3, r3, r4, ror #22
200265d6:	442b      	add	r3, r5
200265d8:	4413      	add	r3, r2
200265da:	9a03      	ldr	r2, [sp, #12]
200265dc:	f85a 5c14 	ldr.w	r5, [sl, #-20]
200265e0:	ea4f 4cf2 	mov.w	ip, r2, ror #19
200265e4:	ea8c 4c72 	eor.w	ip, ip, r2, ror #17
200265e8:	ea8c 2c92 	eor.w	ip, ip, r2, lsr #10
200265ec:	f8da 200c 	ldr.w	r2, [sl, #12]
200265f0:	f8ca 0024 	str.w	r0, [sl, #36]	@ 0x24
200265f4:	188f      	adds	r7, r1, r2
200265f6:	ea4f 42b5 	mov.w	r2, r5, ror #18
200265fa:	ea82 12f5 	eor.w	r2, r2, r5, ror #7
200265fe:	ea82 02d5 	eor.w	r2, r2, r5, lsr #3
20026602:	4467      	add	r7, ip
20026604:	4417      	add	r7, r2
20026606:	9a01      	ldr	r2, [sp, #4]
20026608:	ea8b 0108 	eor.w	r1, fp, r8
2002660c:	4011      	ands	r1, r2
2002660e:	9a00      	ldr	r2, [sp, #0]
20026610:	ea81 010b 	eor.w	r1, r1, fp
20026614:	6c92      	ldr	r2, [r2, #72]	@ 0x48
20026616:	f8ca 7028 	str.w	r7, [sl, #40]	@ 0x28
2002661a:	4472      	add	r2, lr
2002661c:	443a      	add	r2, r7
2002661e:	eb01 0c02 	add.w	ip, r1, r2
20026622:	9a01      	ldr	r2, [sp, #4]
20026624:	9901      	ldr	r1, [sp, #4]
20026626:	ea4f 22f2 	mov.w	r2, r2, ror #11
2002662a:	ea82 12b1 	eor.w	r2, r2, r1, ror #6
2002662e:	ea82 6271 	eor.w	r2, r2, r1, ror #25
20026632:	4462      	add	r2, ip
20026634:	18b1      	adds	r1, r6, r2
20026636:	9102      	str	r1, [sp, #8]
20026638:	ea44 0603 	orr.w	r6, r4, r3
2002663c:	ea4f 3173 	mov.w	r1, r3, ror #13
20026640:	ea04 0c03 	and.w	ip, r4, r3
20026644:	ea81 01b3 	eor.w	r1, r1, r3, ror #2
20026648:	ea06 0609 	and.w	r6, r6, r9
2002664c:	ea46 060c 	orr.w	r6, r6, ip
20026650:	ea81 51b3 	eor.w	r1, r1, r3, ror #22
20026654:	4431      	add	r1, r6
20026656:	4411      	add	r1, r2
20026658:	ea4f 42f0 	mov.w	r2, r0, ror #19
2002665c:	ea82 4270 	eor.w	r2, r2, r0, ror #17
20026660:	f85a 6c10 	ldr.w	r6, [sl, #-16]
20026664:	ea82 2090 	eor.w	r0, r2, r0, lsr #10
20026668:	f8da 2010 	ldr.w	r2, [sl, #16]
2002666c:	ea03 0e01 	and.w	lr, r3, r1
20026670:	4415      	add	r5, r2
20026672:	ea4f 42b6 	mov.w	r2, r6, ror #18
20026676:	ea82 12f6 	eor.w	r2, r2, r6, ror #7
2002667a:	ea82 02d6 	eor.w	r2, r2, r6, lsr #3
2002667e:	4405      	add	r5, r0
20026680:	4415      	add	r5, r2
20026682:	9a01      	ldr	r2, [sp, #4]
20026684:	ea88 0002 	eor.w	r0, r8, r2
20026688:	9a02      	ldr	r2, [sp, #8]
2002668a:	4010      	ands	r0, r2
2002668c:	9a00      	ldr	r2, [sp, #0]
2002668e:	ea80 0008 	eor.w	r0, r0, r8
20026692:	6cd2      	ldr	r2, [r2, #76]	@ 0x4c
20026694:	f8ca 502c 	str.w	r5, [sl, #44]	@ 0x2c
20026698:	445a      	add	r2, fp
2002669a:	442a      	add	r2, r5
2002669c:	eb00 0c02 	add.w	ip, r0, r2
200266a0:	9a02      	ldr	r2, [sp, #8]
200266a2:	9802      	ldr	r0, [sp, #8]
200266a4:	ea4f 22f2 	mov.w	r2, r2, ror #11
200266a8:	ea82 12b0 	eor.w	r2, r2, r0, ror #6
200266ac:	ea82 6270 	eor.w	r2, r2, r0, ror #25
200266b0:	4462      	add	r2, ip
200266b2:	ea4f 3071 	mov.w	r0, r1, ror #13
200266b6:	ea43 0c01 	orr.w	ip, r3, r1
200266ba:	ea80 00b1 	eor.w	r0, r0, r1, ror #2
200266be:	ea0c 0c04 	and.w	ip, ip, r4
200266c2:	ea4c 0c0e 	orr.w	ip, ip, lr
200266c6:	ea80 50b1 	eor.w	r0, r0, r1, ror #22
200266ca:	4460      	add	r0, ip
200266cc:	4410      	add	r0, r2
200266ce:	4491      	add	r9, r2
200266d0:	ea4f 42f7 	mov.w	r2, r7, ror #19
200266d4:	ea82 4277 	eor.w	r2, r2, r7, ror #17
200266d8:	f85a cc0c 	ldr.w	ip, [sl, #-12]
200266dc:	ea82 2797 	eor.w	r7, r2, r7, lsr #10
200266e0:	f8da 2014 	ldr.w	r2, [sl, #20]
200266e4:	ea01 0e00 	and.w	lr, r1, r0
200266e8:	4416      	add	r6, r2
200266ea:	ea4f 42bc 	mov.w	r2, ip, ror #18
200266ee:	ea82 12fc 	eor.w	r2, r2, ip, ror #7
200266f2:	ea82 02dc 	eor.w	r2, r2, ip, lsr #3
200266f6:	443e      	add	r6, r7
200266f8:	4416      	add	r6, r2
200266fa:	e9dd 2701 	ldrd	r2, r7, [sp, #4]
200266fe:	4057      	eors	r7, r2
20026700:	ea07 0709 	and.w	r7, r7, r9
20026704:	4057      	eors	r7, r2
20026706:	9a00      	ldr	r2, [sp, #0]
20026708:	f8ca 6030 	str.w	r6, [sl, #48]	@ 0x30
2002670c:	6d12      	ldr	r2, [r2, #80]	@ 0x50
2002670e:	4432      	add	r2, r6
20026710:	4442      	add	r2, r8
20026712:	443a      	add	r2, r7
20026714:	ea4f 27f9 	mov.w	r7, r9, ror #11
20026718:	ea87 17b9 	eor.w	r7, r7, r9, ror #6
2002671c:	ea87 6779 	eor.w	r7, r7, r9, ror #25
20026720:	4417      	add	r7, r2
20026722:	eb04 0807 	add.w	r8, r4, r7
20026726:	ea4f 3270 	mov.w	r2, r0, ror #13
2002672a:	ea41 0400 	orr.w	r4, r1, r0
2002672e:	ea82 02b0 	eor.w	r2, r2, r0, ror #2
20026732:	401c      	ands	r4, r3
20026734:	ea44 040e 	orr.w	r4, r4, lr
20026738:	ea82 52b0 	eor.w	r2, r2, r0, ror #22
2002673c:	4422      	add	r2, r4
2002673e:	ea4f 44f5 	mov.w	r4, r5, ror #19
20026742:	ea84 4475 	eor.w	r4, r4, r5, ror #17
20026746:	ea84 2495 	eor.w	r4, r4, r5, lsr #10
2002674a:	f8da 5018 	ldr.w	r5, [sl, #24]
2002674e:	f85a ec08 	ldr.w	lr, [sl, #-8]
20026752:	4465      	add	r5, ip
20026754:	4425      	add	r5, r4
20026756:	ea4f 44be 	mov.w	r4, lr, ror #18
2002675a:	ea84 14fe 	eor.w	r4, r4, lr, ror #7
2002675e:	ea84 04de 	eor.w	r4, r4, lr, lsr #3
20026762:	4425      	add	r5, r4
20026764:	9c02      	ldr	r4, [sp, #8]
20026766:	443a      	add	r2, r7
20026768:	ea84 0709 	eor.w	r7, r4, r9
2002676c:	ea07 0708 	and.w	r7, r7, r8
20026770:	ea87 0c04 	eor.w	ip, r7, r4
20026774:	9c00      	ldr	r4, [sp, #0]
20026776:	9f01      	ldr	r7, [sp, #4]
20026778:	6d64      	ldr	r4, [r4, #84]	@ 0x54
2002677a:	ea00 0b02 	and.w	fp, r0, r2
2002677e:	442c      	add	r4, r5
20026780:	443c      	add	r4, r7
20026782:	eb0c 0704 	add.w	r7, ip, r4
20026786:	ea4f 24f8 	mov.w	r4, r8, ror #11
2002678a:	ea84 14b8 	eor.w	r4, r4, r8, ror #6
2002678e:	ea84 6478 	eor.w	r4, r4, r8, ror #25
20026792:	443c      	add	r4, r7
20026794:	191f      	adds	r7, r3, r4
20026796:	ea40 0c02 	orr.w	ip, r0, r2
2002679a:	ea4f 3372 	mov.w	r3, r2, ror #13
2002679e:	ea0c 0c01 	and.w	ip, ip, r1
200267a2:	ea83 03b2 	eor.w	r3, r3, r2, ror #2
200267a6:	ea4c 0c0b 	orr.w	ip, ip, fp
200267aa:	ea83 53b2 	eor.w	r3, r3, r2, ror #22
200267ae:	4463      	add	r3, ip
200267b0:	4423      	add	r3, r4
200267b2:	ea4f 44f6 	mov.w	r4, r6, ror #19
200267b6:	ea84 4476 	eor.w	r4, r4, r6, ror #17
200267ba:	ea84 2496 	eor.w	r4, r4, r6, lsr #10
200267be:	f8da 601c 	ldr.w	r6, [sl, #28]
200267c2:	f85a cc04 	ldr.w	ip, [sl, #-4]
200267c6:	4476      	add	r6, lr
200267c8:	4426      	add	r6, r4
200267ca:	ea4f 44bc 	mov.w	r4, ip, ror #18
200267ce:	ea84 14fc 	eor.w	r4, r4, ip, ror #7
200267d2:	ea84 04dc 	eor.w	r4, r4, ip, lsr #3
200267d6:	eb06 0b04 	add.w	fp, r6, r4
200267da:	9c00      	ldr	r4, [sp, #0]
200267dc:	9e02      	ldr	r6, [sp, #8]
200267de:	6da4      	ldr	r4, [r4, #88]	@ 0x58
200267e0:	ea89 0e08 	eor.w	lr, r9, r8
200267e4:	445c      	add	r4, fp
200267e6:	4434      	add	r4, r6
200267e8:	ea0e 0e07 	and.w	lr, lr, r7
200267ec:	ea4f 26f7 	mov.w	r6, r7, ror #11
200267f0:	ea8e 0e09 	eor.w	lr, lr, r9
200267f4:	ea86 16b7 	eor.w	r6, r6, r7, ror #6
200267f8:	4474      	add	r4, lr
200267fa:	ea86 6677 	eor.w	r6, r6, r7, ror #25
200267fe:	4434      	add	r4, r6
20026800:	eb01 0e04 	add.w	lr, r1, r4
20026804:	ea42 0603 	orr.w	r6, r2, r3
20026808:	ea4f 3173 	mov.w	r1, r3, ror #13
2002680c:	f8ca b038 	str.w	fp, [sl, #56]	@ 0x38
20026810:	4006      	ands	r6, r0
20026812:	ea02 0b03 	and.w	fp, r2, r3
20026816:	ea81 01b3 	eor.w	r1, r1, r3, ror #2
2002681a:	ea46 060b 	orr.w	r6, r6, fp
2002681e:	ea81 51b3 	eor.w	r1, r1, r3, ror #22
20026822:	4431      	add	r1, r6
20026824:	190e      	adds	r6, r1, r4
20026826:	ea4f 41f5 	mov.w	r1, r5, ror #19
2002682a:	ea81 4175 	eor.w	r1, r1, r5, ror #17
2002682e:	f8ca 5034 	str.w	r5, [sl, #52]	@ 0x34
20026832:	ea81 2195 	eor.w	r1, r1, r5, lsr #10
20026836:	9d03      	ldr	r5, [sp, #12]
20026838:	f8da 4000 	ldr.w	r4, [sl]
2002683c:	4465      	add	r5, ip
2002683e:	4429      	add	r1, r5
20026840:	ea4f 45b4 	mov.w	r5, r4, ror #18
20026844:	ea85 15f4 	eor.w	r5, r5, r4, ror #7
20026848:	ea85 05d4 	eor.w	r5, r5, r4, lsr #3
2002684c:	194c      	adds	r4, r1, r5
2002684e:	9900      	ldr	r1, [sp, #0]
20026850:	ea88 0507 	eor.w	r5, r8, r7
20026854:	6dc9      	ldr	r1, [r1, #92]	@ 0x5c
20026856:	ea05 050e 	and.w	r5, r5, lr
2002685a:	4421      	add	r1, r4
2002685c:	4449      	add	r1, r9
2002685e:	ea85 0508 	eor.w	r5, r5, r8
20026862:	440d      	add	r5, r1
20026864:	ea4f 21fe 	mov.w	r1, lr, ror #11
20026868:	ea81 11be 	eor.w	r1, r1, lr, ror #6
2002686c:	ea81 617e 	eor.w	r1, r1, lr, ror #25
20026870:	4429      	add	r1, r5
20026872:	f8ca 403c 	str.w	r4, [sl, #60]	@ 0x3c
20026876:	eb00 0b01 	add.w	fp, r0, r1
2002687a:	ea43 0406 	orr.w	r4, r3, r6
2002687e:	ea4f 3076 	mov.w	r0, r6, ror #13
20026882:	ea80 00b6 	eor.w	r0, r0, r6, ror #2
20026886:	4014      	ands	r4, r2
20026888:	ea03 0506 	and.w	r5, r3, r6
2002688c:	ea80 50b6 	eor.w	r0, r0, r6, ror #22
20026890:	432c      	orrs	r4, r5
20026892:	4420      	add	r0, r4
20026894:	eb00 0901 	add.w	r9, r0, r1
20026898:	9900      	ldr	r1, [sp, #0]
2002689a:	3120      	adds	r1, #32
2002689c:	9100      	str	r1, [sp, #0]
2002689e:	9905      	ldr	r1, [sp, #20]
200268a0:	4551      	cmp	r1, sl
200268a2:	f47f ae25 	bne.w	200264f0 <mbedtls_sha256_process+0x2b4>
200268a6:	9308      	str	r3, [sp, #32]
200268a8:	9b04      	ldr	r3, [sp, #16]
200268aa:	a906      	add	r1, sp, #24
200268ac:	60ca      	str	r2, [r1, #12]
200268ae:	f8c1 801c 	str.w	r8, [r1, #28]
200268b2:	1d1a      	adds	r2, r3, #4
200268b4:	618f      	str	r7, [r1, #24]
200268b6:	3324      	adds	r3, #36	@ 0x24
200268b8:	f8c1 e014 	str.w	lr, [r1, #20]
200268bc:	604e      	str	r6, [r1, #4]
200268be:	f8c1 b010 	str.w	fp, [r1, #16]
200268c2:	f8c1 9000 	str.w	r9, [r1]
200268c6:	f852 0f04 	ldr.w	r0, [r2, #4]!
200268ca:	f851 4b04 	ldr.w	r4, [r1], #4
200268ce:	4293      	cmp	r3, r2
200268d0:	4420      	add	r0, r4
200268d2:	6010      	str	r0, [r2, #0]
200268d4:	d1f7      	bne.n	200268c6 <mbedtls_sha256_process+0x68a>
200268d6:	b04f      	add	sp, #316	@ 0x13c
200268d8:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}

200268dc <mbedtls_sha256_update.part.0>:
200268dc:	e92d 43f8 	stmdb	sp!, {r3, r4, r5, r6, r7, r8, r9, lr}
200268e0:	6803      	ldr	r3, [r0, #0]
200268e2:	4605      	mov	r5, r0
200268e4:	f003 073f 	and.w	r7, r3, #63	@ 0x3f
200268e8:	189b      	adds	r3, r3, r2
200268ea:	6003      	str	r3, [r0, #0]
200268ec:	bf28      	it	cs
200268ee:	6843      	ldrcs	r3, [r0, #4]
200268f0:	460e      	mov	r6, r1
200268f2:	bf28      	it	cs
200268f4:	3301      	addcs	r3, #1
200268f6:	4614      	mov	r4, r2
200268f8:	bf28      	it	cs
200268fa:	6043      	strcs	r3, [r0, #4]
200268fc:	b197      	cbz	r7, 20026924 <mbedtls_sha256_update.part.0+0x48>
200268fe:	f1c7 0940 	rsb	r9, r7, #64	@ 0x40
20026902:	4591      	cmp	r9, r2
20026904:	d80e      	bhi.n	20026924 <mbedtls_sha256_update.part.0+0x48>
20026906:	f100 0828 	add.w	r8, r0, #40	@ 0x28
2002690a:	464a      	mov	r2, r9
2002690c:	eb08 0007 	add.w	r0, r8, r7
20026910:	f004 f8fa 	bl	2002ab08 <memcpy>
20026914:	3c40      	subs	r4, #64	@ 0x40
20026916:	4641      	mov	r1, r8
20026918:	4628      	mov	r0, r5
2002691a:	443c      	add	r4, r7
2002691c:	f7ff fc8e 	bl	2002623c <mbedtls_sha256_process>
20026920:	2700      	movs	r7, #0
20026922:	444e      	add	r6, r9
20026924:	46a0      	mov	r8, r4
20026926:	eb04 0906 	add.w	r9, r4, r6
2002692a:	e004      	b.n	20026936 <mbedtls_sha256_update.part.0+0x5a>
2002692c:	4628      	mov	r0, r5
2002692e:	f7ff fc85 	bl	2002623c <mbedtls_sha256_process>
20026932:	f1a8 0840 	sub.w	r8, r8, #64	@ 0x40
20026936:	f1b8 0f3f 	cmp.w	r8, #63	@ 0x3f
2002693a:	eba9 0108 	sub.w	r1, r9, r8
2002693e:	d8f5      	bhi.n	2002692c <mbedtls_sha256_update.part.0+0x50>
20026940:	f06f 033f 	mvn.w	r3, #63	@ 0x3f
20026944:	09a1      	lsrs	r1, r4, #6
20026946:	4359      	muls	r1, r3
20026948:	1862      	adds	r2, r4, r1
2002694a:	d007      	beq.n	2002695c <mbedtls_sha256_update.part.0+0x80>
2002694c:	f105 0028 	add.w	r0, r5, #40	@ 0x28
20026950:	1a71      	subs	r1, r6, r1
20026952:	4438      	add	r0, r7
20026954:	e8bd 43f8 	ldmia.w	sp!, {r3, r4, r5, r6, r7, r8, r9, lr}
20026958:	f004 b8d6 	b.w	2002ab08 <memcpy>
2002695c:	e8bd 83f8 	ldmia.w	sp!, {r3, r4, r5, r6, r7, r8, r9, pc}

20026960 <mbedtls_sha256_update>:
20026960:	b10a      	cbz	r2, 20026966 <mbedtls_sha256_update+0x6>
20026962:	f7ff bfbb 	b.w	200268dc <mbedtls_sha256_update.part.0>
20026966:	4770      	bx	lr

20026968 <mbedtls_sha256_finish>:
20026968:	b537      	push	{r0, r1, r2, r4, r5, lr}
2002696a:	4604      	mov	r4, r0
2002696c:	460d      	mov	r5, r1
2002696e:	e9d0 2100 	ldrd	r2, r1, [r0]
20026972:	0f53      	lsrs	r3, r2, #29
20026974:	ea43 03c1 	orr.w	r3, r3, r1, lsl #3
20026978:	ba1b      	rev	r3, r3
2002697a:	9300      	str	r3, [sp, #0]
2002697c:	00d3      	lsls	r3, r2, #3
2002697e:	f002 023f 	and.w	r2, r2, #63	@ 0x3f
20026982:	2a37      	cmp	r2, #55	@ 0x37
20026984:	ba1b      	rev	r3, r3
20026986:	bf94      	ite	ls
20026988:	f1c2 0238 	rsbls	r2, r2, #56	@ 0x38
2002698c:	f1c2 0278 	rsbhi	r2, r2, #120	@ 0x78
20026990:	492b      	ldr	r1, [pc, #172]	@ (20026a40 <mbedtls_sha256_finish+0xd8>)
20026992:	9301      	str	r3, [sp, #4]
20026994:	f7ff ffe4 	bl	20026960 <mbedtls_sha256_update>
20026998:	2208      	movs	r2, #8
2002699a:	4669      	mov	r1, sp
2002699c:	4620      	mov	r0, r4
2002699e:	f7ff ff9d 	bl	200268dc <mbedtls_sha256_update.part.0>
200269a2:	7ae3      	ldrb	r3, [r4, #11]
200269a4:	702b      	strb	r3, [r5, #0]
200269a6:	8963      	ldrh	r3, [r4, #10]
200269a8:	706b      	strb	r3, [r5, #1]
200269aa:	68a3      	ldr	r3, [r4, #8]
200269ac:	0a1b      	lsrs	r3, r3, #8
200269ae:	70ab      	strb	r3, [r5, #2]
200269b0:	68a3      	ldr	r3, [r4, #8]
200269b2:	70eb      	strb	r3, [r5, #3]
200269b4:	7be3      	ldrb	r3, [r4, #15]
200269b6:	712b      	strb	r3, [r5, #4]
200269b8:	89e3      	ldrh	r3, [r4, #14]
200269ba:	716b      	strb	r3, [r5, #5]
200269bc:	68e3      	ldr	r3, [r4, #12]
200269be:	0a1b      	lsrs	r3, r3, #8
200269c0:	71ab      	strb	r3, [r5, #6]
200269c2:	68e3      	ldr	r3, [r4, #12]
200269c4:	71eb      	strb	r3, [r5, #7]
200269c6:	7ce3      	ldrb	r3, [r4, #19]
200269c8:	722b      	strb	r3, [r5, #8]
200269ca:	8a63      	ldrh	r3, [r4, #18]
200269cc:	726b      	strb	r3, [r5, #9]
200269ce:	6923      	ldr	r3, [r4, #16]
200269d0:	0a1b      	lsrs	r3, r3, #8
200269d2:	72ab      	strb	r3, [r5, #10]
200269d4:	6923      	ldr	r3, [r4, #16]
200269d6:	72eb      	strb	r3, [r5, #11]
200269d8:	7de3      	ldrb	r3, [r4, #23]
200269da:	732b      	strb	r3, [r5, #12]
200269dc:	8ae3      	ldrh	r3, [r4, #22]
200269de:	736b      	strb	r3, [r5, #13]
200269e0:	6963      	ldr	r3, [r4, #20]
200269e2:	0a1b      	lsrs	r3, r3, #8
200269e4:	73ab      	strb	r3, [r5, #14]
200269e6:	6963      	ldr	r3, [r4, #20]
200269e8:	73eb      	strb	r3, [r5, #15]
200269ea:	7ee3      	ldrb	r3, [r4, #27]
200269ec:	742b      	strb	r3, [r5, #16]
200269ee:	8b63      	ldrh	r3, [r4, #26]
200269f0:	746b      	strb	r3, [r5, #17]
200269f2:	69a3      	ldr	r3, [r4, #24]
200269f4:	0a1b      	lsrs	r3, r3, #8
200269f6:	74ab      	strb	r3, [r5, #18]
200269f8:	69a3      	ldr	r3, [r4, #24]
200269fa:	74eb      	strb	r3, [r5, #19]
200269fc:	7fe3      	ldrb	r3, [r4, #31]
200269fe:	752b      	strb	r3, [r5, #20]
20026a00:	8be3      	ldrh	r3, [r4, #30]
20026a02:	756b      	strb	r3, [r5, #21]
20026a04:	69e3      	ldr	r3, [r4, #28]
20026a06:	0a1b      	lsrs	r3, r3, #8
20026a08:	75ab      	strb	r3, [r5, #22]
20026a0a:	69e3      	ldr	r3, [r4, #28]
20026a0c:	75eb      	strb	r3, [r5, #23]
20026a0e:	f894 3023 	ldrb.w	r3, [r4, #35]	@ 0x23
20026a12:	762b      	strb	r3, [r5, #24]
20026a14:	8c63      	ldrh	r3, [r4, #34]	@ 0x22
20026a16:	766b      	strb	r3, [r5, #25]
20026a18:	6a23      	ldr	r3, [r4, #32]
20026a1a:	0a1b      	lsrs	r3, r3, #8
20026a1c:	76ab      	strb	r3, [r5, #26]
20026a1e:	6a23      	ldr	r3, [r4, #32]
20026a20:	76eb      	strb	r3, [r5, #27]
20026a22:	6ea3      	ldr	r3, [r4, #104]	@ 0x68
20026a24:	b94b      	cbnz	r3, 20026a3a <mbedtls_sha256_finish+0xd2>
20026a26:	f894 3027 	ldrb.w	r3, [r4, #39]	@ 0x27
20026a2a:	772b      	strb	r3, [r5, #28]
20026a2c:	8ce3      	ldrh	r3, [r4, #38]	@ 0x26
20026a2e:	776b      	strb	r3, [r5, #29]
20026a30:	6a63      	ldr	r3, [r4, #36]	@ 0x24
20026a32:	0a1b      	lsrs	r3, r3, #8
20026a34:	77ab      	strb	r3, [r5, #30]
20026a36:	6a63      	ldr	r3, [r4, #36]	@ 0x24
20026a38:	77eb      	strb	r3, [r5, #31]
20026a3a:	b003      	add	sp, #12
20026a3c:	bd30      	pop	{r4, r5, pc}
20026a3e:	bf00      	nop
20026a40:	2002bffc 	.word	0x2002bffc

20026a44 <mbedtls_sha256>:
20026a44:	e92d 47f0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, lr}
20026a48:	461d      	mov	r5, r3
20026a4a:	b09c      	sub	sp, #112	@ 0x70
20026a4c:	4607      	mov	r7, r0
20026a4e:	a801      	add	r0, sp, #4
20026a50:	4688      	mov	r8, r1
20026a52:	4616      	mov	r6, r2
20026a54:	f7ff fb97 	bl	20026186 <mbedtls_sha256_init>
20026a58:	b355      	cbz	r5, 20026ab0 <mbedtls_sha256+0x6c>
20026a5a:	f8df a090 	ldr.w	sl, [pc, #144]	@ 20026aec <mbedtls_sha256+0xa8>
20026a5e:	f8df 9090 	ldr.w	r9, [pc, #144]	@ 20026af0 <mbedtls_sha256+0xac>
20026a62:	f8df e090 	ldr.w	lr, [pc, #144]	@ 20026af4 <mbedtls_sha256+0xb0>
20026a66:	f8df c090 	ldr.w	ip, [pc, #144]	@ 20026af8 <mbedtls_sha256+0xb4>
20026a6a:	4818      	ldr	r0, [pc, #96]	@ (20026acc <mbedtls_sha256+0x88>)
20026a6c:	4918      	ldr	r1, [pc, #96]	@ (20026ad0 <mbedtls_sha256+0x8c>)
20026a6e:	4a19      	ldr	r2, [pc, #100]	@ (20026ad4 <mbedtls_sha256+0x90>)
20026a70:	4b19      	ldr	r3, [pc, #100]	@ (20026ad8 <mbedtls_sha256+0x94>)
20026a72:	2400      	movs	r4, #0
20026a74:	e9cd 2309 	strd	r2, r3, [sp, #36]	@ 0x24
20026a78:	e9cd 0107 	strd	r0, r1, [sp, #28]
20026a7c:	4642      	mov	r2, r8
20026a7e:	4639      	mov	r1, r7
20026a80:	a801      	add	r0, sp, #4
20026a82:	e9cd ec05 	strd	lr, ip, [sp, #20]
20026a86:	e9cd 4401 	strd	r4, r4, [sp, #4]
20026a8a:	e9cd a903 	strd	sl, r9, [sp, #12]
20026a8e:	951b      	str	r5, [sp, #108]	@ 0x6c
20026a90:	f7ff ff66 	bl	20026960 <mbedtls_sha256_update>
20026a94:	4631      	mov	r1, r6
20026a96:	a801      	add	r0, sp, #4
20026a98:	f7ff ff66 	bl	20026968 <mbedtls_sha256_finish>
20026a9c:	4623      	mov	r3, r4
20026a9e:	4622      	mov	r2, r4
20026aa0:	a901      	add	r1, sp, #4
20026aa2:	54ca      	strb	r2, [r1, r3]
20026aa4:	3301      	adds	r3, #1
20026aa6:	2b6c      	cmp	r3, #108	@ 0x6c
20026aa8:	d1fa      	bne.n	20026aa0 <mbedtls_sha256+0x5c>
20026aaa:	b01c      	add	sp, #112	@ 0x70
20026aac:	e8bd 87f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, pc}
20026ab0:	f8df a048 	ldr.w	sl, [pc, #72]	@ 20026afc <mbedtls_sha256+0xb8>
20026ab4:	f8df 9048 	ldr.w	r9, [pc, #72]	@ 20026b00 <mbedtls_sha256+0xbc>
20026ab8:	f8df e048 	ldr.w	lr, [pc, #72]	@ 20026b04 <mbedtls_sha256+0xc0>
20026abc:	f8df c048 	ldr.w	ip, [pc, #72]	@ 20026b08 <mbedtls_sha256+0xc4>
20026ac0:	4806      	ldr	r0, [pc, #24]	@ (20026adc <mbedtls_sha256+0x98>)
20026ac2:	4907      	ldr	r1, [pc, #28]	@ (20026ae0 <mbedtls_sha256+0x9c>)
20026ac4:	4a07      	ldr	r2, [pc, #28]	@ (20026ae4 <mbedtls_sha256+0xa0>)
20026ac6:	4b08      	ldr	r3, [pc, #32]	@ (20026ae8 <mbedtls_sha256+0xa4>)
20026ac8:	e7d3      	b.n	20026a72 <mbedtls_sha256+0x2e>
20026aca:	bf00      	nop
20026acc:	ffc00b31 	.word	0xffc00b31
20026ad0:	68581511 	.word	0x68581511
20026ad4:	64f98fa7 	.word	0x64f98fa7
20026ad8:	befa4fa4 	.word	0xbefa4fa4
20026adc:	510e527f 	.word	0x510e527f
20026ae0:	9b05688c 	.word	0x9b05688c
20026ae4:	1f83d9ab 	.word	0x1f83d9ab
20026ae8:	5be0cd19 	.word	0x5be0cd19
20026aec:	c1059ed8 	.word	0xc1059ed8
20026af0:	367cd507 	.word	0x367cd507
20026af4:	3070dd17 	.word	0x3070dd17
20026af8:	f70e5939 	.word	0xf70e5939
20026afc:	6a09e667 	.word	0x6a09e667
20026b00:	bb67ae85 	.word	0xbb67ae85
20026b04:	3c6ef372 	.word	0x3c6ef372
20026b08:	a54ff53a 	.word	0xa54ff53a

20026b0c <mbedtls_sha512_init>:
20026b0c:	22d8      	movs	r2, #216	@ 0xd8
20026b0e:	2100      	movs	r1, #0
20026b10:	f003 bfe0 	b.w	2002aad4 <memset>

20026b14 <mbedtls_sha512_free>:
20026b14:	b138      	cbz	r0, 20026b26 <mbedtls_sha512_free+0x12>
20026b16:	2100      	movs	r1, #0
20026b18:	f100 03d8 	add.w	r3, r0, #216	@ 0xd8
20026b1c:	4602      	mov	r2, r0
20026b1e:	3001      	adds	r0, #1
20026b20:	4298      	cmp	r0, r3
20026b22:	7011      	strb	r1, [r2, #0]
20026b24:	d1fa      	bne.n	20026b1c <mbedtls_sha512_free+0x8>
20026b26:	4770      	bx	lr

20026b28 <mbedtls_sha512_clone>:
20026b28:	b508      	push	{r3, lr}
20026b2a:	22d8      	movs	r2, #216	@ 0xd8
20026b2c:	f003 ffec 	bl	2002ab08 <memcpy>
20026b30:	bd08      	pop	{r3, pc}
20026b32:	0000      	movs	r0, r0
20026b34:	0000      	movs	r0, r0
	...

20026b38 <mbedtls_sha512_starts>:
20026b38:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
20026b3c:	b381      	cbz	r1, 20026ba0 <mbedtls_sha512_starts+0x68>
20026b3e:	f20f 0bc8 	addw	fp, pc, #200	@ 0xc8
20026b42:	e9db ab00 	ldrd	sl, fp, [fp]
20026b46:	f20f 09c8 	addw	r9, pc, #200	@ 0xc8
20026b4a:	e9d9 8900 	ldrd	r8, r9, [r9]
20026b4e:	a732      	add	r7, pc, #200	@ (adr r7, 20026c18 <mbedtls_sha512_starts+0xe0>)
20026b50:	e9d7 6700 	ldrd	r6, r7, [r7]
20026b54:	a532      	add	r5, pc, #200	@ (adr r5, 20026c20 <mbedtls_sha512_starts+0xe8>)
20026b56:	e9d5 4500 	ldrd	r4, r5, [r5]
20026b5a:	a333      	add	r3, pc, #204	@ (adr r3, 20026c28 <mbedtls_sha512_starts+0xf0>)
20026b5c:	e9d3 2300 	ldrd	r2, r3, [r3]
20026b60:	ed9f 5b1b 	vldr	d5, [pc, #108]	@ 20026bd0 <mbedtls_sha512_starts+0x98>
20026b64:	ed9f 6b1c 	vldr	d6, [pc, #112]	@ 20026bd8 <mbedtls_sha512_starts+0xa0>
20026b68:	ed9f 7b1d 	vldr	d7, [pc, #116]	@ 20026be0 <mbedtls_sha512_starts+0xa8>
20026b6c:	ed9f 4b1e 	vldr	d4, [pc, #120]	@ 20026be8 <mbedtls_sha512_starts+0xb0>
20026b70:	ed80 5b04 	vstr	d5, [r0, #16]
20026b74:	ed80 4b00 	vstr	d4, [r0]
20026b78:	ed80 4b02 	vstr	d4, [r0, #8]
20026b7c:	ed80 6b06 	vstr	d6, [r0, #24]
20026b80:	ed80 7b08 	vstr	d7, [r0, #32]
20026b84:	e9c0 ab0a 	strd	sl, fp, [r0, #40]	@ 0x28
20026b88:	e9c0 890c 	strd	r8, r9, [r0, #48]	@ 0x30
20026b8c:	e9c0 670e 	strd	r6, r7, [r0, #56]	@ 0x38
20026b90:	e9c0 4510 	strd	r4, r5, [r0, #64]	@ 0x40
20026b94:	e9c0 2312 	strd	r2, r3, [r0, #72]	@ 0x48
20026b98:	f8c0 10d0 	str.w	r1, [r0, #208]	@ 0xd0
20026b9c:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
20026ba0:	ed9f 5b13 	vldr	d5, [pc, #76]	@ 20026bf0 <mbedtls_sha512_starts+0xb8>
20026ba4:	f20f 0b88 	addw	fp, pc, #136	@ 0x88
20026ba8:	e9db ab00 	ldrd	sl, fp, [fp]
20026bac:	f20f 0988 	addw	r9, pc, #136	@ 0x88
20026bb0:	e9d9 8900 	ldrd	r8, r9, [r9]
20026bb4:	a722      	add	r7, pc, #136	@ (adr r7, 20026c40 <mbedtls_sha512_starts+0x108>)
20026bb6:	e9d7 6700 	ldrd	r6, r7, [r7]
20026bba:	a523      	add	r5, pc, #140	@ (adr r5, 20026c48 <mbedtls_sha512_starts+0x110>)
20026bbc:	e9d5 4500 	ldrd	r4, r5, [r5]
20026bc0:	a323      	add	r3, pc, #140	@ (adr r3, 20026c50 <mbedtls_sha512_starts+0x118>)
20026bc2:	e9d3 2300 	ldrd	r2, r3, [r3]
20026bc6:	ed9f 6b0c 	vldr	d6, [pc, #48]	@ 20026bf8 <mbedtls_sha512_starts+0xc0>
20026bca:	ed9f 7b0d 	vldr	d7, [pc, #52]	@ 20026c00 <mbedtls_sha512_starts+0xc8>
20026bce:	e7cd      	b.n	20026b6c <mbedtls_sha512_starts+0x34>
20026bd0:	c1059ed8 	.word	0xc1059ed8
20026bd4:	cbbb9d5d 	.word	0xcbbb9d5d
20026bd8:	367cd507 	.word	0x367cd507
20026bdc:	629a292a 	.word	0x629a292a
20026be0:	3070dd17 	.word	0x3070dd17
20026be4:	9159015a 	.word	0x9159015a
	...
20026bf0:	f3bcc908 	.word	0xf3bcc908
20026bf4:	6a09e667 	.word	0x6a09e667
20026bf8:	84caa73b 	.word	0x84caa73b
20026bfc:	bb67ae85 	.word	0xbb67ae85
20026c00:	fe94f82b 	.word	0xfe94f82b
20026c04:	3c6ef372 	.word	0x3c6ef372
20026c08:	f70e5939 	.word	0xf70e5939
20026c0c:	152fecd8 	.word	0x152fecd8
20026c10:	ffc00b31 	.word	0xffc00b31
20026c14:	67332667 	.word	0x67332667
20026c18:	68581511 	.word	0x68581511
20026c1c:	8eb44a87 	.word	0x8eb44a87
20026c20:	64f98fa7 	.word	0x64f98fa7
20026c24:	db0c2e0d 	.word	0xdb0c2e0d
20026c28:	befa4fa4 	.word	0xbefa4fa4
20026c2c:	47b5481d 	.word	0x47b5481d
20026c30:	5f1d36f1 	.word	0x5f1d36f1
20026c34:	a54ff53a 	.word	0xa54ff53a
20026c38:	ade682d1 	.word	0xade682d1
20026c3c:	510e527f 	.word	0x510e527f
20026c40:	2b3e6c1f 	.word	0x2b3e6c1f
20026c44:	9b05688c 	.word	0x9b05688c
20026c48:	fb41bd6b 	.word	0xfb41bd6b
20026c4c:	1f83d9ab 	.word	0x1f83d9ab
20026c50:	137e2179 	.word	0x137e2179
20026c54:	5be0cd19 	.word	0x5be0cd19

20026c58 <mbedtls_sha512_process>:
20026c58:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
20026c5c:	f5ad 7d3f 	sub.w	sp, sp, #764	@ 0x2fc
20026c60:	4682      	mov	sl, r0
20026c62:	a81e      	add	r0, sp, #120	@ 0x78
20026c64:	4604      	mov	r4, r0
20026c66:	f101 0580 	add.w	r5, r1, #128	@ 0x80
20026c6a:	784b      	ldrb	r3, [r1, #1]
20026c6c:	780a      	ldrb	r2, [r1, #0]
20026c6e:	041b      	lsls	r3, r3, #16
20026c70:	790f      	ldrb	r7, [r1, #4]
20026c72:	ea43 6302 	orr.w	r3, r3, r2, lsl #24
20026c76:	79ca      	ldrb	r2, [r1, #7]
20026c78:	788e      	ldrb	r6, [r1, #2]
20026c7a:	ea42 6207 	orr.w	r2, r2, r7, lsl #24
20026c7e:	794f      	ldrb	r7, [r1, #5]
20026c80:	ea43 2306 	orr.w	r3, r3, r6, lsl #8
20026c84:	ea42 4207 	orr.w	r2, r2, r7, lsl #16
20026c88:	78ce      	ldrb	r6, [r1, #3]
20026c8a:	798f      	ldrb	r7, [r1, #6]
20026c8c:	3108      	adds	r1, #8
20026c8e:	ea42 2207 	orr.w	r2, r2, r7, lsl #8
20026c92:	4333      	orrs	r3, r6
20026c94:	428d      	cmp	r5, r1
20026c96:	e9c4 2300 	strd	r2, r3, [r4]
20026c9a:	f104 0408 	add.w	r4, r4, #8
20026c9e:	d1e4      	bne.n	20026c6a <mbedtls_sha512_process+0x12>
20026ca0:	4601      	mov	r1, r0
20026ca2:	2610      	movs	r6, #16
20026ca4:	e9d1 4c1c 	ldrd	r4, ip, [r1, #112]	@ 0x70
20026ca8:	e9d1 2502 	ldrd	r2, r5, [r1, #8]
20026cac:	468e      	mov	lr, r1
20026cae:	0ce3      	lsrs	r3, r4, #19
20026cb0:	ea4f 47dc 	mov.w	r7, ip, lsr #19
20026cb4:	ea4f 09c4 	mov.w	r9, r4, lsl #3
20026cb8:	ea4f 08cc 	mov.w	r8, ip, lsl #3
20026cbc:	ea48 7854 	orr.w	r8, r8, r4, lsr #29
20026cc0:	ea43 334c 	orr.w	r3, r3, ip, lsl #13
20026cc4:	ea47 3744 	orr.w	r7, r7, r4, lsl #13
20026cc8:	ea49 795c 	orr.w	r9, r9, ip, lsr #29
20026ccc:	09a4      	lsrs	r4, r4, #6
20026cce:	ea87 0708 	eor.w	r7, r7, r8
20026cd2:	ea44 648c 	orr.w	r4, r4, ip, lsl #26
20026cd6:	ea83 0309 	eor.w	r3, r3, r9
20026cda:	4063      	eors	r3, r4
20026cdc:	ea87 179c 	eor.w	r7, r7, ip, lsr #6
20026ce0:	e9de 4c12 	ldrd	r4, ip, [lr, #72]	@ 0x48
20026ce4:	e9de 8e00 	ldrd	r8, lr, [lr]
20026ce8:	eb14 0408 	adds.w	r4, r4, r8
20026cec:	eb4c 0c0e 	adc.w	ip, ip, lr
20026cf0:	191b      	adds	r3, r3, r4
20026cf2:	eb47 070c 	adc.w	r7, r7, ip
20026cf6:	0854      	lsrs	r4, r2, #1
20026cf8:	ea4f 2812 	mov.w	r8, r2, lsr #8
20026cfc:	ea4f 0c55 	mov.w	ip, r5, lsr #1
20026d00:	ea4f 2e15 	mov.w	lr, r5, lsr #8
20026d04:	ea4c 7cc2 	orr.w	ip, ip, r2, lsl #31
20026d08:	ea4e 6e02 	orr.w	lr, lr, r2, lsl #24
20026d0c:	ea44 74c5 	orr.w	r4, r4, r5, lsl #31
20026d10:	ea48 6805 	orr.w	r8, r8, r5, lsl #24
20026d14:	09d2      	lsrs	r2, r2, #7
20026d16:	ea84 0408 	eor.w	r4, r4, r8
20026d1a:	ea42 6245 	orr.w	r2, r2, r5, lsl #25
20026d1e:	4062      	eors	r2, r4
20026d20:	ea8c 0c0e 	eor.w	ip, ip, lr
20026d24:	189b      	adds	r3, r3, r2
20026d26:	ea8c 14d5 	eor.w	r4, ip, r5, lsr #7
20026d2a:	f106 0601 	add.w	r6, r6, #1
20026d2e:	eb47 0704 	adc.w	r7, r7, r4
20026d32:	3108      	adds	r1, #8
20026d34:	2e50      	cmp	r6, #80	@ 0x50
20026d36:	e9c1 371e 	strd	r3, r7, [r1, #120]	@ 0x78
20026d3a:	d1b3      	bne.n	20026ca4 <mbedtls_sha512_process+0x4c>
20026d3c:	f8da 3010 	ldr.w	r3, [sl, #16]
20026d40:	930e      	str	r3, [sp, #56]	@ 0x38
20026d42:	f8da 3014 	ldr.w	r3, [sl, #20]
20026d46:	930f      	str	r3, [sp, #60]	@ 0x3c
20026d48:	f8da 3018 	ldr.w	r3, [sl, #24]
20026d4c:	9310      	str	r3, [sp, #64]	@ 0x40
20026d4e:	f8da 301c 	ldr.w	r3, [sl, #28]
20026d52:	9311      	str	r3, [sp, #68]	@ 0x44
20026d54:	f8da 3020 	ldr.w	r3, [sl, #32]
20026d58:	9312      	str	r3, [sp, #72]	@ 0x48
20026d5a:	f8da 3024 	ldr.w	r3, [sl, #36]	@ 0x24
20026d5e:	9313      	str	r3, [sp, #76]	@ 0x4c
20026d60:	f8da 3028 	ldr.w	r3, [sl, #40]	@ 0x28
20026d64:	9314      	str	r3, [sp, #80]	@ 0x50
20026d66:	f8da 302c 	ldr.w	r3, [sl, #44]	@ 0x2c
20026d6a:	9315      	str	r3, [sp, #84]	@ 0x54
20026d6c:	f8da 3030 	ldr.w	r3, [sl, #48]	@ 0x30
20026d70:	9316      	str	r3, [sp, #88]	@ 0x58
20026d72:	f8da 3034 	ldr.w	r3, [sl, #52]	@ 0x34
20026d76:	9317      	str	r3, [sp, #92]	@ 0x5c
20026d78:	f8da 3038 	ldr.w	r3, [sl, #56]	@ 0x38
20026d7c:	9318      	str	r3, [sp, #96]	@ 0x60
20026d7e:	f8da 303c 	ldr.w	r3, [sl, #60]	@ 0x3c
20026d82:	9319      	str	r3, [sp, #100]	@ 0x64
20026d84:	f8da 3040 	ldr.w	r3, [sl, #64]	@ 0x40
20026d88:	931a      	str	r3, [sp, #104]	@ 0x68
20026d8a:	f8da 3044 	ldr.w	r3, [sl, #68]	@ 0x44
20026d8e:	931b      	str	r3, [sp, #108]	@ 0x6c
20026d90:	f8da 3048 	ldr.w	r3, [sl, #72]	@ 0x48
20026d94:	931c      	str	r3, [sp, #112]	@ 0x70
20026d96:	f8da 304c 	ldr.w	r3, [sl, #76]	@ 0x4c
20026d9a:	931d      	str	r3, [sp, #116]	@ 0x74
20026d9c:	4b0f      	ldr	r3, [pc, #60]	@ (20026ddc <mbedtls_sha512_process+0x184>)
20026d9e:	9300      	str	r3, [sp, #0]
20026da0:	9b1c      	ldr	r3, [sp, #112]	@ 0x70
20026da2:	f8dd b054 	ldr.w	fp, [sp, #84]	@ 0x54
20026da6:	930a      	str	r3, [sp, #40]	@ 0x28
20026da8:	9b1d      	ldr	r3, [sp, #116]	@ 0x74
20026daa:	e9dd ce10 	ldrd	ip, lr, [sp, #64]	@ 0x40
20026dae:	930b      	str	r3, [sp, #44]	@ 0x2c
20026db0:	9b1a      	ldr	r3, [sp, #104]	@ 0x68
20026db2:	9308      	str	r3, [sp, #32]
20026db4:	9b1b      	ldr	r3, [sp, #108]	@ 0x6c
20026db6:	9309      	str	r3, [sp, #36]	@ 0x24
20026db8:	9b18      	ldr	r3, [sp, #96]	@ 0x60
20026dba:	9306      	str	r3, [sp, #24]
20026dbc:	9b19      	ldr	r3, [sp, #100]	@ 0x64
20026dbe:	9307      	str	r3, [sp, #28]
20026dc0:	9b16      	ldr	r3, [sp, #88]	@ 0x58
20026dc2:	9304      	str	r3, [sp, #16]
20026dc4:	9b17      	ldr	r3, [sp, #92]	@ 0x5c
20026dc6:	9305      	str	r3, [sp, #20]
20026dc8:	9b14      	ldr	r3, [sp, #80]	@ 0x50
20026dca:	9303      	str	r3, [sp, #12]
20026dcc:	9b12      	ldr	r3, [sp, #72]	@ 0x48
20026dce:	9301      	str	r3, [sp, #4]
20026dd0:	9b13      	ldr	r3, [sp, #76]	@ 0x4c
20026dd2:	9302      	str	r3, [sp, #8]
20026dd4:	e9dd 320e 	ldrd	r3, r2, [sp, #56]	@ 0x38
20026dd8:	e002      	b.n	20026de0 <mbedtls_sha512_process+0x188>
20026dda:	bf00      	nop
20026ddc:	2002c1c0 	.word	0x2002c1c0
20026de0:	9c04      	ldr	r4, [sp, #16]
20026de2:	9e04      	ldr	r6, [sp, #16]
20026de4:	ea4f 3894 	mov.w	r8, r4, lsr #14
20026de8:	9c05      	ldr	r4, [sp, #20]
20026dea:	9900      	ldr	r1, [sp, #0]
20026dec:	ea48 4884 	orr.w	r8, r8, r4, lsl #18
20026df0:	ea4f 3994 	mov.w	r9, r4, lsr #14
20026df4:	9c04      	ldr	r4, [sp, #16]
20026df6:	ea49 4984 	orr.w	r9, r9, r4, lsl #18
20026dfa:	0ca5      	lsrs	r5, r4, #18
20026dfc:	9c05      	ldr	r4, [sp, #20]
20026dfe:	ea45 3584 	orr.w	r5, r5, r4, lsl #14
20026e02:	0ca4      	lsrs	r4, r4, #18
20026e04:	ea44 3486 	orr.w	r4, r4, r6, lsl #14
20026e08:	ea89 0904 	eor.w	r9, r9, r4
20026e0c:	9c05      	ldr	r4, [sp, #20]
20026e0e:	ea88 0805 	eor.w	r8, r8, r5
20026e12:	05f5      	lsls	r5, r6, #23
20026e14:	ea45 2554 	orr.w	r5, r5, r4, lsr #9
20026e18:	05e4      	lsls	r4, r4, #23
20026e1a:	ea44 2456 	orr.w	r4, r4, r6, lsr #9
20026e1e:	ea88 0805 	eor.w	r8, r8, r5
20026e22:	ea89 0904 	eor.w	r9, r9, r4
20026e26:	e9d1 5700 	ldrd	r5, r7, [r1]
20026e2a:	e9d0 6400 	ldrd	r6, r4, [r0]
20026e2e:	19ad      	adds	r5, r5, r6
20026e30:	eb47 0404 	adc.w	r4, r7, r4
20026e34:	9e06      	ldr	r6, [sp, #24]
20026e36:	9f08      	ldr	r7, [sp, #32]
20026e38:	9909      	ldr	r1, [sp, #36]	@ 0x24
20026e3a:	407e      	eors	r6, r7
20026e3c:	9f07      	ldr	r7, [sp, #28]
20026e3e:	eb18 0505 	adds.w	r5, r8, r5
20026e42:	ea87 0701 	eor.w	r7, r7, r1
20026e46:	9904      	ldr	r1, [sp, #16]
20026e48:	eb49 0404 	adc.w	r4, r9, r4
20026e4c:	400e      	ands	r6, r1
20026e4e:	9905      	ldr	r1, [sp, #20]
20026e50:	ea4f 7813 	mov.w	r8, r3, lsr #28
20026e54:	400f      	ands	r7, r1
20026e56:	9908      	ldr	r1, [sp, #32]
20026e58:	ea4f 7983 	mov.w	r9, r3, lsl #30
20026e5c:	404e      	eors	r6, r1
20026e5e:	9909      	ldr	r1, [sp, #36]	@ 0x24
20026e60:	19ad      	adds	r5, r5, r6
20026e62:	ea87 0701 	eor.w	r7, r7, r1
20026e66:	990a      	ldr	r1, [sp, #40]	@ 0x28
20026e68:	eb44 0407 	adc.w	r4, r4, r7
20026e6c:	186d      	adds	r5, r5, r1
20026e6e:	990b      	ldr	r1, [sp, #44]	@ 0x2c
20026e70:	ea4f 7712 	mov.w	r7, r2, lsr #28
20026e74:	eb41 0404 	adc.w	r4, r1, r4
20026e78:	9903      	ldr	r1, [sp, #12]
20026e7a:	0796      	lsls	r6, r2, #30
20026e7c:	1949      	adds	r1, r1, r5
20026e7e:	ea46 0693 	orr.w	r6, r6, r3, lsr #2
20026e82:	ea47 1703 	orr.w	r7, r7, r3, lsl #4
20026e86:	910a      	str	r1, [sp, #40]	@ 0x28
20026e88:	ea87 0706 	eor.w	r7, r7, r6
20026e8c:	eb4b 0104 	adc.w	r1, fp, r4
20026e90:	0656      	lsls	r6, r2, #25
20026e92:	ea49 0992 	orr.w	r9, r9, r2, lsr #2
20026e96:	ea46 16d3 	orr.w	r6, r6, r3, lsr #7
20026e9a:	910b      	str	r1, [sp, #44]	@ 0x2c
20026e9c:	ea48 1802 	orr.w	r8, r8, r2, lsl #4
20026ea0:	9901      	ldr	r1, [sp, #4]
20026ea2:	ea88 0809 	eor.w	r8, r8, r9
20026ea6:	4077      	eors	r7, r6
20026ea8:	ea4f 6943 	mov.w	r9, r3, lsl #25
20026eac:	ea43 060c 	orr.w	r6, r3, ip
20026eb0:	ea49 19d2 	orr.w	r9, r9, r2, lsr #7
20026eb4:	400e      	ands	r6, r1
20026eb6:	9902      	ldr	r1, [sp, #8]
20026eb8:	ea03 0b0c 	and.w	fp, r3, ip
20026ebc:	ea88 0809 	eor.w	r8, r8, r9
20026ec0:	ea42 090e 	orr.w	r9, r2, lr
20026ec4:	ea09 0901 	and.w	r9, r9, r1
20026ec8:	ea46 060b 	orr.w	r6, r6, fp
20026ecc:	ea02 010e 	and.w	r1, r2, lr
20026ed0:	eb18 0606 	adds.w	r6, r8, r6
20026ed4:	ea49 0901 	orr.w	r9, r9, r1
20026ed8:	eb47 0709 	adc.w	r7, r7, r9
20026edc:	1971      	adds	r1, r6, r5
20026ede:	9103      	str	r1, [sp, #12]
20026ee0:	9900      	ldr	r1, [sp, #0]
20026ee2:	eb44 0b07 	adc.w	fp, r4, r7
20026ee6:	e9d0 6702 	ldrd	r6, r7, [r0, #8]
20026eea:	e9d1 4502 	ldrd	r4, r5, [r1, #8]
20026eee:	9908      	ldr	r1, [sp, #32]
20026ef0:	19a4      	adds	r4, r4, r6
20026ef2:	eb45 0507 	adc.w	r5, r5, r7
20026ef6:	1864      	adds	r4, r4, r1
20026ef8:	9909      	ldr	r1, [sp, #36]	@ 0x24
20026efa:	9e06      	ldr	r6, [sp, #24]
20026efc:	eb41 0505 	adc.w	r5, r1, r5
20026f00:	9904      	ldr	r1, [sp, #16]
20026f02:	ea81 0706 	eor.w	r7, r1, r6
20026f06:	9905      	ldr	r1, [sp, #20]
20026f08:	9e07      	ldr	r6, [sp, #28]
20026f0a:	404e      	eors	r6, r1
20026f0c:	990a      	ldr	r1, [sp, #40]	@ 0x28
20026f0e:	400f      	ands	r7, r1
20026f10:	990b      	ldr	r1, [sp, #44]	@ 0x2c
20026f12:	400e      	ands	r6, r1
20026f14:	9906      	ldr	r1, [sp, #24]
20026f16:	404f      	eors	r7, r1
20026f18:	9907      	ldr	r1, [sp, #28]
20026f1a:	19e4      	adds	r4, r4, r7
20026f1c:	ea86 0601 	eor.w	r6, r6, r1
20026f20:	990a      	ldr	r1, [sp, #40]	@ 0x28
20026f22:	eb45 0506 	adc.w	r5, r5, r6
20026f26:	0b8f      	lsrs	r7, r1, #14
20026f28:	990b      	ldr	r1, [sp, #44]	@ 0x2c
20026f2a:	ea47 4781 	orr.w	r7, r7, r1, lsl #18
20026f2e:	ea4f 3891 	mov.w	r8, r1, lsr #14
20026f32:	990a      	ldr	r1, [sp, #40]	@ 0x28
20026f34:	ea48 4881 	orr.w	r8, r8, r1, lsl #18
20026f38:	ea4f 4991 	mov.w	r9, r1, lsr #18
20026f3c:	990b      	ldr	r1, [sp, #44]	@ 0x2c
20026f3e:	ea49 3981 	orr.w	r9, r9, r1, lsl #14
20026f42:	0c8e      	lsrs	r6, r1, #18
20026f44:	990a      	ldr	r1, [sp, #40]	@ 0x28
20026f46:	ea87 0709 	eor.w	r7, r7, r9
20026f4a:	ea46 3681 	orr.w	r6, r6, r1, lsl #14
20026f4e:	ea88 0806 	eor.w	r8, r8, r6
20026f52:	05ce      	lsls	r6, r1, #23
20026f54:	990b      	ldr	r1, [sp, #44]	@ 0x2c
20026f56:	ea46 2651 	orr.w	r6, r6, r1, lsr #9
20026f5a:	ea4f 59c1 	mov.w	r9, r1, lsl #23
20026f5e:	990a      	ldr	r1, [sp, #40]	@ 0x28
20026f60:	407e      	eors	r6, r7
20026f62:	ea49 2951 	orr.w	r9, r9, r1, lsr #9
20026f66:	9901      	ldr	r1, [sp, #4]
20026f68:	19a4      	adds	r4, r4, r6
20026f6a:	ea88 0809 	eor.w	r8, r8, r9
20026f6e:	eb45 0808 	adc.w	r8, r5, r8
20026f72:	1909      	adds	r1, r1, r4
20026f74:	9108      	str	r1, [sp, #32]
20026f76:	9902      	ldr	r1, [sp, #8]
20026f78:	ea4f 761b 	mov.w	r6, fp, lsr #28
20026f7c:	eb41 0108 	adc.w	r1, r1, r8
20026f80:	9109      	str	r1, [sp, #36]	@ 0x24
20026f82:	9903      	ldr	r1, [sp, #12]
20026f84:	ea4f 758b 	mov.w	r5, fp, lsl #30
20026f88:	ea45 0591 	orr.w	r5, r5, r1, lsr #2
20026f8c:	0f0f      	lsrs	r7, r1, #28
20026f8e:	ea46 1601 	orr.w	r6, r6, r1, lsl #4
20026f92:	ea4f 7981 	mov.w	r9, r1, lsl #30
20026f96:	ea49 099b 	orr.w	r9, r9, fp, lsr #2
20026f9a:	ea47 170b 	orr.w	r7, r7, fp, lsl #4
20026f9e:	406e      	eors	r6, r5
20026fa0:	ea4f 654b 	mov.w	r5, fp, lsl #25
20026fa4:	ea45 15d1 	orr.w	r5, r5, r1, lsr #7
20026fa8:	ea87 0709 	eor.w	r7, r7, r9
20026fac:	ea4f 6941 	mov.w	r9, r1, lsl #25
20026fb0:	ea49 19db 	orr.w	r9, r9, fp, lsr #7
20026fb4:	406e      	eors	r6, r5
20026fb6:	ea43 0501 	orr.w	r5, r3, r1
20026fba:	ea87 0709 	eor.w	r7, r7, r9
20026fbe:	4019      	ands	r1, r3
20026fc0:	ea42 090b 	orr.w	r9, r2, fp
20026fc4:	ea05 050c 	and.w	r5, r5, ip
20026fc8:	ea09 090e 	and.w	r9, r9, lr
20026fcc:	430d      	orrs	r5, r1
20026fce:	ea02 010b 	and.w	r1, r2, fp
20026fd2:	197d      	adds	r5, r7, r5
20026fd4:	ea49 0901 	orr.w	r9, r9, r1
20026fd8:	eb46 0609 	adc.w	r6, r6, r9
20026fdc:	1929      	adds	r1, r5, r4
20026fde:	9101      	str	r1, [sp, #4]
20026fe0:	eb48 0106 	adc.w	r1, r8, r6
20026fe4:	9102      	str	r1, [sp, #8]
20026fe6:	9900      	ldr	r1, [sp, #0]
20026fe8:	e9d0 6704 	ldrd	r6, r7, [r0, #16]
20026fec:	e9d1 4504 	ldrd	r4, r5, [r1, #16]
20026ff0:	9906      	ldr	r1, [sp, #24]
20026ff2:	19a4      	adds	r4, r4, r6
20026ff4:	eb45 0507 	adc.w	r5, r5, r7
20026ff8:	1864      	adds	r4, r4, r1
20026ffa:	9907      	ldr	r1, [sp, #28]
20026ffc:	eb41 0505 	adc.w	r5, r1, r5
20027000:	9904      	ldr	r1, [sp, #16]
20027002:	9e0a      	ldr	r6, [sp, #40]	@ 0x28
20027004:	ea81 0706 	eor.w	r7, r1, r6
20027008:	9905      	ldr	r1, [sp, #20]
2002700a:	9e0b      	ldr	r6, [sp, #44]	@ 0x2c
2002700c:	404e      	eors	r6, r1
2002700e:	9908      	ldr	r1, [sp, #32]
20027010:	400f      	ands	r7, r1
20027012:	9909      	ldr	r1, [sp, #36]	@ 0x24
20027014:	400e      	ands	r6, r1
20027016:	9904      	ldr	r1, [sp, #16]
20027018:	404f      	eors	r7, r1
2002701a:	9905      	ldr	r1, [sp, #20]
2002701c:	19e4      	adds	r4, r4, r7
2002701e:	ea86 0601 	eor.w	r6, r6, r1
20027022:	9908      	ldr	r1, [sp, #32]
20027024:	eb45 0506 	adc.w	r5, r5, r6
20027028:	0b8f      	lsrs	r7, r1, #14
2002702a:	9909      	ldr	r1, [sp, #36]	@ 0x24
2002702c:	ea47 4781 	orr.w	r7, r7, r1, lsl #18
20027030:	ea4f 3891 	mov.w	r8, r1, lsr #14
20027034:	9908      	ldr	r1, [sp, #32]
20027036:	ea48 4881 	orr.w	r8, r8, r1, lsl #18
2002703a:	ea4f 4991 	mov.w	r9, r1, lsr #18
2002703e:	9909      	ldr	r1, [sp, #36]	@ 0x24
20027040:	ea49 3981 	orr.w	r9, r9, r1, lsl #14
20027044:	0c8e      	lsrs	r6, r1, #18
20027046:	9908      	ldr	r1, [sp, #32]
20027048:	ea87 0709 	eor.w	r7, r7, r9
2002704c:	ea46 3681 	orr.w	r6, r6, r1, lsl #14
20027050:	ea88 0806 	eor.w	r8, r8, r6
20027054:	05ce      	lsls	r6, r1, #23
20027056:	9909      	ldr	r1, [sp, #36]	@ 0x24
20027058:	ea46 2651 	orr.w	r6, r6, r1, lsr #9
2002705c:	ea4f 59c1 	mov.w	r9, r1, lsl #23
20027060:	9908      	ldr	r1, [sp, #32]
20027062:	407e      	eors	r6, r7
20027064:	ea49 2951 	orr.w	r9, r9, r1, lsr #9
20027068:	19a4      	adds	r4, r4, r6
2002706a:	ea88 0809 	eor.w	r8, r8, r9
2002706e:	eb45 0808 	adc.w	r8, r5, r8
20027072:	eb1c 0104 	adds.w	r1, ip, r4
20027076:	9106      	str	r1, [sp, #24]
20027078:	eb4e 0108 	adc.w	r1, lr, r8
2002707c:	9107      	str	r1, [sp, #28]
2002707e:	9901      	ldr	r1, [sp, #4]
20027080:	0f0f      	lsrs	r7, r1, #28
20027082:	9902      	ldr	r1, [sp, #8]
20027084:	ea47 1701 	orr.w	r7, r7, r1, lsl #4
20027088:	0f0e      	lsrs	r6, r1, #28
2002708a:	9901      	ldr	r1, [sp, #4]
2002708c:	ea46 1601 	orr.w	r6, r6, r1, lsl #4
20027090:	ea4f 7c81 	mov.w	ip, r1, lsl #30
20027094:	9902      	ldr	r1, [sp, #8]
20027096:	ea4c 0c91 	orr.w	ip, ip, r1, lsr #2
2002709a:	078d      	lsls	r5, r1, #30
2002709c:	9901      	ldr	r1, [sp, #4]
2002709e:	ea87 070c 	eor.w	r7, r7, ip
200270a2:	ea45 0591 	orr.w	r5, r5, r1, lsr #2
200270a6:	ea4f 6c41 	mov.w	ip, r1, lsl #25
200270aa:	9902      	ldr	r1, [sp, #8]
200270ac:	406e      	eors	r6, r5
200270ae:	ea4c 1cd1 	orr.w	ip, ip, r1, lsr #7
200270b2:	064d      	lsls	r5, r1, #25
200270b4:	9901      	ldr	r1, [sp, #4]
200270b6:	ea87 070c 	eor.w	r7, r7, ip
200270ba:	ea45 15d1 	orr.w	r5, r5, r1, lsr #7
200270be:	406e      	eors	r6, r5
200270c0:	9903      	ldr	r1, [sp, #12]
200270c2:	9d01      	ldr	r5, [sp, #4]
200270c4:	430d      	orrs	r5, r1
200270c6:	9902      	ldr	r1, [sp, #8]
200270c8:	ea4b 0c01 	orr.w	ip, fp, r1
200270cc:	ea05 0103 	and.w	r1, r5, r3
200270d0:	910c      	str	r1, [sp, #48]	@ 0x30
200270d2:	9d01      	ldr	r5, [sp, #4]
200270d4:	9903      	ldr	r1, [sp, #12]
200270d6:	ea0c 0c02 	and.w	ip, ip, r2
200270da:	ea01 0905 	and.w	r9, r1, r5
200270de:	9902      	ldr	r1, [sp, #8]
200270e0:	ea0b 0e01 	and.w	lr, fp, r1
200270e4:	990c      	ldr	r1, [sp, #48]	@ 0x30
200270e6:	ea4c 0c0e 	orr.w	ip, ip, lr
200270ea:	ea41 0509 	orr.w	r5, r1, r9
200270ee:	9900      	ldr	r1, [sp, #0]
200270f0:	197d      	adds	r5, r7, r5
200270f2:	eb46 060c 	adc.w	r6, r6, ip
200270f6:	eb15 0904 	adds.w	r9, r5, r4
200270fa:	e9d1 4506 	ldrd	r4, r5, [r1, #24]
200270fe:	9904      	ldr	r1, [sp, #16]
20027100:	eb48 0806 	adc.w	r8, r8, r6
20027104:	e9d0 6706 	ldrd	r6, r7, [r0, #24]
20027108:	19a4      	adds	r4, r4, r6
2002710a:	eb45 0507 	adc.w	r5, r5, r7
2002710e:	1864      	adds	r4, r4, r1
20027110:	9905      	ldr	r1, [sp, #20]
20027112:	9e08      	ldr	r6, [sp, #32]
20027114:	eb41 0505 	adc.w	r5, r1, r5
20027118:	990a      	ldr	r1, [sp, #40]	@ 0x28
2002711a:	ea81 0706 	eor.w	r7, r1, r6
2002711e:	990b      	ldr	r1, [sp, #44]	@ 0x2c
20027120:	9e09      	ldr	r6, [sp, #36]	@ 0x24
20027122:	404e      	eors	r6, r1
20027124:	9906      	ldr	r1, [sp, #24]
20027126:	400f      	ands	r7, r1
20027128:	9907      	ldr	r1, [sp, #28]
2002712a:	400e      	ands	r6, r1
2002712c:	990a      	ldr	r1, [sp, #40]	@ 0x28
2002712e:	404f      	eors	r7, r1
20027130:	990b      	ldr	r1, [sp, #44]	@ 0x2c
20027132:	19e4      	adds	r4, r4, r7
20027134:	ea86 0601 	eor.w	r6, r6, r1
20027138:	9906      	ldr	r1, [sp, #24]
2002713a:	eb45 0506 	adc.w	r5, r5, r6
2002713e:	ea4f 3c91 	mov.w	ip, r1, lsr #14
20027142:	9907      	ldr	r1, [sp, #28]
20027144:	ea4c 4c81 	orr.w	ip, ip, r1, lsl #18
20027148:	0b8e      	lsrs	r6, r1, #14
2002714a:	9906      	ldr	r1, [sp, #24]
2002714c:	ea46 4681 	orr.w	r6, r6, r1, lsl #18
20027150:	ea4f 4e91 	mov.w	lr, r1, lsr #18
20027154:	9907      	ldr	r1, [sp, #28]
20027156:	ea4e 3e81 	orr.w	lr, lr, r1, lsl #14
2002715a:	0c8f      	lsrs	r7, r1, #18
2002715c:	9906      	ldr	r1, [sp, #24]
2002715e:	ea8c 0c0e 	eor.w	ip, ip, lr
20027162:	ea47 3781 	orr.w	r7, r7, r1, lsl #14
20027166:	407e      	eors	r6, r7
20027168:	05cf      	lsls	r7, r1, #23
2002716a:	9907      	ldr	r1, [sp, #28]
2002716c:	ea47 2751 	orr.w	r7, r7, r1, lsr #9
20027170:	ea4f 5ec1 	mov.w	lr, r1, lsl #23
20027174:	9906      	ldr	r1, [sp, #24]
20027176:	ea8c 0707 	eor.w	r7, ip, r7
2002717a:	ea4e 2e51 	orr.w	lr, lr, r1, lsr #9
2002717e:	19e4      	adds	r4, r4, r7
20027180:	ea86 060e 	eor.w	r6, r6, lr
20027184:	eb45 0606 	adc.w	r6, r5, r6
20027188:	191b      	adds	r3, r3, r4
2002718a:	930c      	str	r3, [sp, #48]	@ 0x30
2002718c:	eb42 0306 	adc.w	r3, r2, r6
20027190:	930d      	str	r3, [sp, #52]	@ 0x34
20027192:	ea4f 7218 	mov.w	r2, r8, lsr #28
20027196:	ea4f 7388 	mov.w	r3, r8, lsl #30
2002719a:	ea43 0399 	orr.w	r3, r3, r9, lsr #2
2002719e:	ea4f 7519 	mov.w	r5, r9, lsr #28
200271a2:	ea42 1209 	orr.w	r2, r2, r9, lsl #4
200271a6:	ea4f 7789 	mov.w	r7, r9, lsl #30
200271aa:	ea47 0798 	orr.w	r7, r7, r8, lsr #2
200271ae:	ea45 1508 	orr.w	r5, r5, r8, lsl #4
200271b2:	405a      	eors	r2, r3
200271b4:	ea4f 6348 	mov.w	r3, r8, lsl #25
200271b8:	9902      	ldr	r1, [sp, #8]
200271ba:	ea43 13d9 	orr.w	r3, r3, r9, lsr #7
200271be:	407d      	eors	r5, r7
200271c0:	ea4f 6749 	mov.w	r7, r9, lsl #25
200271c4:	ea47 17d8 	orr.w	r7, r7, r8, lsr #7
200271c8:	405a      	eors	r2, r3
200271ca:	9b01      	ldr	r3, [sp, #4]
200271cc:	407d      	eors	r5, r7
200271ce:	ea41 0708 	orr.w	r7, r1, r8
200271d2:	9903      	ldr	r1, [sp, #12]
200271d4:	ea43 0309 	orr.w	r3, r3, r9
200271d8:	400b      	ands	r3, r1
200271da:	9901      	ldr	r1, [sp, #4]
200271dc:	ea07 070b 	and.w	r7, r7, fp
200271e0:	ea01 0e09 	and.w	lr, r1, r9
200271e4:	9902      	ldr	r1, [sp, #8]
200271e6:	ea43 030e 	orr.w	r3, r3, lr
200271ea:	ea01 0c08 	and.w	ip, r1, r8
200271ee:	ea47 070c 	orr.w	r7, r7, ip
200271f2:	18eb      	adds	r3, r5, r3
200271f4:	eb42 0207 	adc.w	r2, r2, r7
200271f8:	191b      	adds	r3, r3, r4
200271fa:	9304      	str	r3, [sp, #16]
200271fc:	eb46 0302 	adc.w	r3, r6, r2
20027200:	9305      	str	r3, [sp, #20]
20027202:	9b00      	ldr	r3, [sp, #0]
20027204:	6a1b      	ldr	r3, [r3, #32]
20027206:	9a00      	ldr	r2, [sp, #0]
20027208:	990a      	ldr	r1, [sp, #40]	@ 0x28
2002720a:	6a52      	ldr	r2, [r2, #36]	@ 0x24
2002720c:	e9d0 4508 	ldrd	r4, r5, [r0, #32]
20027210:	191b      	adds	r3, r3, r4
20027212:	eb42 0205 	adc.w	r2, r2, r5
20027216:	185b      	adds	r3, r3, r1
20027218:	990b      	ldr	r1, [sp, #44]	@ 0x2c
2002721a:	9c06      	ldr	r4, [sp, #24]
2002721c:	eb41 0202 	adc.w	r2, r1, r2
20027220:	9908      	ldr	r1, [sp, #32]
20027222:	ea81 0504 	eor.w	r5, r1, r4
20027226:	9909      	ldr	r1, [sp, #36]	@ 0x24
20027228:	9c07      	ldr	r4, [sp, #28]
2002722a:	404c      	eors	r4, r1
2002722c:	990c      	ldr	r1, [sp, #48]	@ 0x30
2002722e:	400d      	ands	r5, r1
20027230:	990d      	ldr	r1, [sp, #52]	@ 0x34
20027232:	400c      	ands	r4, r1
20027234:	9908      	ldr	r1, [sp, #32]
20027236:	404d      	eors	r5, r1
20027238:	9909      	ldr	r1, [sp, #36]	@ 0x24
2002723a:	195b      	adds	r3, r3, r5
2002723c:	ea84 0401 	eor.w	r4, r4, r1
20027240:	990c      	ldr	r1, [sp, #48]	@ 0x30
20027242:	eb42 0204 	adc.w	r2, r2, r4
20027246:	0b8e      	lsrs	r6, r1, #14
20027248:	990d      	ldr	r1, [sp, #52]	@ 0x34
2002724a:	ea46 4681 	orr.w	r6, r6, r1, lsl #18
2002724e:	0b8c      	lsrs	r4, r1, #14
20027250:	990c      	ldr	r1, [sp, #48]	@ 0x30
20027252:	ea44 4481 	orr.w	r4, r4, r1, lsl #18
20027256:	0c8f      	lsrs	r7, r1, #18
20027258:	990d      	ldr	r1, [sp, #52]	@ 0x34
2002725a:	ea47 3781 	orr.w	r7, r7, r1, lsl #14
2002725e:	0c8d      	lsrs	r5, r1, #18
20027260:	990c      	ldr	r1, [sp, #48]	@ 0x30
20027262:	407e      	eors	r6, r7
20027264:	ea45 3581 	orr.w	r5, r5, r1, lsl #14
20027268:	406c      	eors	r4, r5
2002726a:	05cd      	lsls	r5, r1, #23
2002726c:	990d      	ldr	r1, [sp, #52]	@ 0x34
2002726e:	ea45 2551 	orr.w	r5, r5, r1, lsr #9
20027272:	05cf      	lsls	r7, r1, #23
20027274:	990c      	ldr	r1, [sp, #48]	@ 0x30
20027276:	4075      	eors	r5, r6
20027278:	ea47 2751 	orr.w	r7, r7, r1, lsr #9
2002727c:	9903      	ldr	r1, [sp, #12]
2002727e:	195b      	adds	r3, r3, r5
20027280:	ea84 0407 	eor.w	r4, r4, r7
20027284:	eb42 0204 	adc.w	r2, r2, r4
20027288:	18c9      	adds	r1, r1, r3
2002728a:	910a      	str	r1, [sp, #40]	@ 0x28
2002728c:	eb4b 0102 	adc.w	r1, fp, r2
20027290:	910b      	str	r1, [sp, #44]	@ 0x2c
20027292:	9904      	ldr	r1, [sp, #16]
20027294:	0f0e      	lsrs	r6, r1, #28
20027296:	9905      	ldr	r1, [sp, #20]
20027298:	ea46 1601 	orr.w	r6, r6, r1, lsl #4
2002729c:	0f0d      	lsrs	r5, r1, #28
2002729e:	9904      	ldr	r1, [sp, #16]
200272a0:	ea45 1501 	orr.w	r5, r5, r1, lsl #4
200272a4:	078f      	lsls	r7, r1, #30
200272a6:	9905      	ldr	r1, [sp, #20]
200272a8:	ea47 0791 	orr.w	r7, r7, r1, lsr #2
200272ac:	078c      	lsls	r4, r1, #30
200272ae:	9904      	ldr	r1, [sp, #16]
200272b0:	407e      	eors	r6, r7
200272b2:	ea44 0491 	orr.w	r4, r4, r1, lsr #2
200272b6:	064f      	lsls	r7, r1, #25
200272b8:	9905      	ldr	r1, [sp, #20]
200272ba:	4065      	eors	r5, r4
200272bc:	ea47 17d1 	orr.w	r7, r7, r1, lsr #7
200272c0:	064c      	lsls	r4, r1, #25
200272c2:	9904      	ldr	r1, [sp, #16]
200272c4:	407e      	eors	r6, r7
200272c6:	ea44 14d1 	orr.w	r4, r4, r1, lsr #7
200272ca:	4065      	eors	r5, r4
200272cc:	ea49 0401 	orr.w	r4, r9, r1
200272d0:	9905      	ldr	r1, [sp, #20]
200272d2:	ea48 0701 	orr.w	r7, r8, r1
200272d6:	9901      	ldr	r1, [sp, #4]
200272d8:	400c      	ands	r4, r1
200272da:	9902      	ldr	r1, [sp, #8]
200272dc:	400f      	ands	r7, r1
200272de:	9904      	ldr	r1, [sp, #16]
200272e0:	ea09 0e01 	and.w	lr, r9, r1
200272e4:	9905      	ldr	r1, [sp, #20]
200272e6:	ea44 040e 	orr.w	r4, r4, lr
200272ea:	ea08 0c01 	and.w	ip, r8, r1
200272ee:	1934      	adds	r4, r6, r4
200272f0:	ea47 070c 	orr.w	r7, r7, ip
200272f4:	eb45 0507 	adc.w	r5, r5, r7
200272f8:	18e3      	adds	r3, r4, r3
200272fa:	9303      	str	r3, [sp, #12]
200272fc:	9b00      	ldr	r3, [sp, #0]
200272fe:	eb42 0b05 	adc.w	fp, r2, r5
20027302:	9a00      	ldr	r2, [sp, #0]
20027304:	6a9b      	ldr	r3, [r3, #40]	@ 0x28
20027306:	9908      	ldr	r1, [sp, #32]
20027308:	6ad2      	ldr	r2, [r2, #44]	@ 0x2c
2002730a:	e9d0 450a 	ldrd	r4, r5, [r0, #40]	@ 0x28
2002730e:	191b      	adds	r3, r3, r4
20027310:	eb42 0205 	adc.w	r2, r2, r5
20027314:	185b      	adds	r3, r3, r1
20027316:	9909      	ldr	r1, [sp, #36]	@ 0x24
20027318:	9c0c      	ldr	r4, [sp, #48]	@ 0x30
2002731a:	eb41 0202 	adc.w	r2, r1, r2
2002731e:	9906      	ldr	r1, [sp, #24]
20027320:	ea81 0504 	eor.w	r5, r1, r4
20027324:	9907      	ldr	r1, [sp, #28]
20027326:	9c0d      	ldr	r4, [sp, #52]	@ 0x34
20027328:	404c      	eors	r4, r1
2002732a:	990a      	ldr	r1, [sp, #40]	@ 0x28
2002732c:	400d      	ands	r5, r1
2002732e:	990b      	ldr	r1, [sp, #44]	@ 0x2c
20027330:	400c      	ands	r4, r1
20027332:	9906      	ldr	r1, [sp, #24]
20027334:	404d      	eors	r5, r1
20027336:	9907      	ldr	r1, [sp, #28]
20027338:	195b      	adds	r3, r3, r5
2002733a:	ea84 0401 	eor.w	r4, r4, r1
2002733e:	990a      	ldr	r1, [sp, #40]	@ 0x28
20027340:	eb42 0204 	adc.w	r2, r2, r4
20027344:	0b8e      	lsrs	r6, r1, #14
20027346:	990b      	ldr	r1, [sp, #44]	@ 0x2c
20027348:	ea46 4681 	orr.w	r6, r6, r1, lsl #18
2002734c:	0b8c      	lsrs	r4, r1, #14
2002734e:	990a      	ldr	r1, [sp, #40]	@ 0x28
20027350:	ea44 4481 	orr.w	r4, r4, r1, lsl #18
20027354:	0c8f      	lsrs	r7, r1, #18
20027356:	990b      	ldr	r1, [sp, #44]	@ 0x2c
20027358:	ea47 3781 	orr.w	r7, r7, r1, lsl #14
2002735c:	0c8d      	lsrs	r5, r1, #18
2002735e:	990a      	ldr	r1, [sp, #40]	@ 0x28
20027360:	407e      	eors	r6, r7
20027362:	ea45 3581 	orr.w	r5, r5, r1, lsl #14
20027366:	406c      	eors	r4, r5
20027368:	05cd      	lsls	r5, r1, #23
2002736a:	990b      	ldr	r1, [sp, #44]	@ 0x2c
2002736c:	ea45 2551 	orr.w	r5, r5, r1, lsr #9
20027370:	05cf      	lsls	r7, r1, #23
20027372:	990a      	ldr	r1, [sp, #40]	@ 0x28
20027374:	4075      	eors	r5, r6
20027376:	ea47 2751 	orr.w	r7, r7, r1, lsr #9
2002737a:	9901      	ldr	r1, [sp, #4]
2002737c:	195b      	adds	r3, r3, r5
2002737e:	ea84 0407 	eor.w	r4, r4, r7
20027382:	eb42 0204 	adc.w	r2, r2, r4
20027386:	18c9      	adds	r1, r1, r3
20027388:	9108      	str	r1, [sp, #32]
2002738a:	9902      	ldr	r1, [sp, #8]
2002738c:	ea4f 751b 	mov.w	r5, fp, lsr #28
20027390:	eb41 0102 	adc.w	r1, r1, r2
20027394:	9109      	str	r1, [sp, #36]	@ 0x24
20027396:	9903      	ldr	r1, [sp, #12]
20027398:	ea4f 748b 	mov.w	r4, fp, lsl #30
2002739c:	ea44 0491 	orr.w	r4, r4, r1, lsr #2
200273a0:	ea45 1501 	orr.w	r5, r5, r1, lsl #4
200273a4:	0f0e      	lsrs	r6, r1, #28
200273a6:	078f      	lsls	r7, r1, #30
200273a8:	4065      	eors	r5, r4
200273aa:	ea4f 644b 	mov.w	r4, fp, lsl #25
200273ae:	ea47 079b 	orr.w	r7, r7, fp, lsr #2
200273b2:	ea44 14d1 	orr.w	r4, r4, r1, lsr #7
200273b6:	ea46 160b 	orr.w	r6, r6, fp, lsl #4
200273ba:	407e      	eors	r6, r7
200273bc:	4065      	eors	r5, r4
200273be:	064f      	lsls	r7, r1, #25
200273c0:	e9dd 4103 	ldrd	r4, r1, [sp, #12]
200273c4:	430c      	orrs	r4, r1
200273c6:	9905      	ldr	r1, [sp, #20]
200273c8:	ea47 17db 	orr.w	r7, r7, fp, lsr #7
200273cc:	407e      	eors	r6, r7
200273ce:	ea41 070b 	orr.w	r7, r1, fp
200273d2:	ea04 0109 	and.w	r1, r4, r9
200273d6:	9101      	str	r1, [sp, #4]
200273d8:	e9dd 4103 	ldrd	r4, r1, [sp, #12]
200273dc:	ea01 0e04 	and.w	lr, r1, r4
200273e0:	9905      	ldr	r1, [sp, #20]
200273e2:	ea07 0708 	and.w	r7, r7, r8
200273e6:	ea01 0c0b 	and.w	ip, r1, fp
200273ea:	9901      	ldr	r1, [sp, #4]
200273ec:	ea47 070c 	orr.w	r7, r7, ip
200273f0:	ea41 040e 	orr.w	r4, r1, lr
200273f4:	1934      	adds	r4, r6, r4
200273f6:	eb45 0507 	adc.w	r5, r5, r7
200273fa:	18e3      	adds	r3, r4, r3
200273fc:	9301      	str	r3, [sp, #4]
200273fe:	eb42 0305 	adc.w	r3, r2, r5
20027402:	9302      	str	r3, [sp, #8]
20027404:	9b00      	ldr	r3, [sp, #0]
20027406:	9a00      	ldr	r2, [sp, #0]
20027408:	6b1b      	ldr	r3, [r3, #48]	@ 0x30
2002740a:	9906      	ldr	r1, [sp, #24]
2002740c:	6b52      	ldr	r2, [r2, #52]	@ 0x34
2002740e:	e9d0 450c 	ldrd	r4, r5, [r0, #48]	@ 0x30
20027412:	191b      	adds	r3, r3, r4
20027414:	eb42 0205 	adc.w	r2, r2, r5
20027418:	185b      	adds	r3, r3, r1
2002741a:	9907      	ldr	r1, [sp, #28]
2002741c:	9c0a      	ldr	r4, [sp, #40]	@ 0x28
2002741e:	eb41 0202 	adc.w	r2, r1, r2
20027422:	990c      	ldr	r1, [sp, #48]	@ 0x30
20027424:	ea81 0504 	eor.w	r5, r1, r4
20027428:	990d      	ldr	r1, [sp, #52]	@ 0x34
2002742a:	9c0b      	ldr	r4, [sp, #44]	@ 0x2c
2002742c:	404c      	eors	r4, r1
2002742e:	9908      	ldr	r1, [sp, #32]
20027430:	400d      	ands	r5, r1
20027432:	9909      	ldr	r1, [sp, #36]	@ 0x24
20027434:	400c      	ands	r4, r1
20027436:	990c      	ldr	r1, [sp, #48]	@ 0x30
20027438:	404d      	eors	r5, r1
2002743a:	990d      	ldr	r1, [sp, #52]	@ 0x34
2002743c:	195b      	adds	r3, r3, r5
2002743e:	ea84 0401 	eor.w	r4, r4, r1
20027442:	9908      	ldr	r1, [sp, #32]
20027444:	eb42 0204 	adc.w	r2, r2, r4
20027448:	0b8e      	lsrs	r6, r1, #14
2002744a:	9909      	ldr	r1, [sp, #36]	@ 0x24
2002744c:	ea46 4681 	orr.w	r6, r6, r1, lsl #18
20027450:	0b8c      	lsrs	r4, r1, #14
20027452:	9908      	ldr	r1, [sp, #32]
20027454:	ea44 4481 	orr.w	r4, r4, r1, lsl #18
20027458:	0c8f      	lsrs	r7, r1, #18
2002745a:	9909      	ldr	r1, [sp, #36]	@ 0x24
2002745c:	ea47 3781 	orr.w	r7, r7, r1, lsl #14
20027460:	0c8d      	lsrs	r5, r1, #18
20027462:	9908      	ldr	r1, [sp, #32]
20027464:	407e      	eors	r6, r7
20027466:	ea45 3581 	orr.w	r5, r5, r1, lsl #14
2002746a:	406c      	eors	r4, r5
2002746c:	05cd      	lsls	r5, r1, #23
2002746e:	9909      	ldr	r1, [sp, #36]	@ 0x24
20027470:	ea45 2551 	orr.w	r5, r5, r1, lsr #9
20027474:	05cf      	lsls	r7, r1, #23
20027476:	9908      	ldr	r1, [sp, #32]
20027478:	4075      	eors	r5, r6
2002747a:	ea47 2751 	orr.w	r7, r7, r1, lsr #9
2002747e:	195b      	adds	r3, r3, r5
20027480:	ea84 0407 	eor.w	r4, r4, r7
20027484:	eb42 0204 	adc.w	r2, r2, r4
20027488:	eb19 0103 	adds.w	r1, r9, r3
2002748c:	9106      	str	r1, [sp, #24]
2002748e:	eb48 0102 	adc.w	r1, r8, r2
20027492:	9107      	str	r1, [sp, #28]
20027494:	9901      	ldr	r1, [sp, #4]
20027496:	0f0e      	lsrs	r6, r1, #28
20027498:	9902      	ldr	r1, [sp, #8]
2002749a:	ea46 1601 	orr.w	r6, r6, r1, lsl #4
2002749e:	0f0d      	lsrs	r5, r1, #28
200274a0:	9901      	ldr	r1, [sp, #4]
200274a2:	ea45 1501 	orr.w	r5, r5, r1, lsl #4
200274a6:	078f      	lsls	r7, r1, #30
200274a8:	9902      	ldr	r1, [sp, #8]
200274aa:	ea47 0791 	orr.w	r7, r7, r1, lsr #2
200274ae:	078c      	lsls	r4, r1, #30
200274b0:	9901      	ldr	r1, [sp, #4]
200274b2:	407e      	eors	r6, r7
200274b4:	ea44 0491 	orr.w	r4, r4, r1, lsr #2
200274b8:	064f      	lsls	r7, r1, #25
200274ba:	9902      	ldr	r1, [sp, #8]
200274bc:	4065      	eors	r5, r4
200274be:	ea47 17d1 	orr.w	r7, r7, r1, lsr #7
200274c2:	064c      	lsls	r4, r1, #25
200274c4:	9901      	ldr	r1, [sp, #4]
200274c6:	407e      	eors	r6, r7
200274c8:	ea44 14d1 	orr.w	r4, r4, r1, lsr #7
200274cc:	4065      	eors	r5, r4
200274ce:	9903      	ldr	r1, [sp, #12]
200274d0:	9c01      	ldr	r4, [sp, #4]
200274d2:	430c      	orrs	r4, r1
200274d4:	9902      	ldr	r1, [sp, #8]
200274d6:	ea4b 0701 	orr.w	r7, fp, r1
200274da:	9904      	ldr	r1, [sp, #16]
200274dc:	ea04 0801 	and.w	r8, r4, r1
200274e0:	9905      	ldr	r1, [sp, #20]
200274e2:	9c01      	ldr	r4, [sp, #4]
200274e4:	400f      	ands	r7, r1
200274e6:	9903      	ldr	r1, [sp, #12]
200274e8:	ea01 0e04 	and.w	lr, r1, r4
200274ec:	9902      	ldr	r1, [sp, #8]
200274ee:	ea48 040e 	orr.w	r4, r8, lr
200274f2:	ea0b 0c01 	and.w	ip, fp, r1
200274f6:	1934      	adds	r4, r6, r4
200274f8:	ea47 070c 	orr.w	r7, r7, ip
200274fc:	eb45 0507 	adc.w	r5, r5, r7
20027500:	eb14 0c03 	adds.w	ip, r4, r3
20027504:	9b00      	ldr	r3, [sp, #0]
20027506:	eb42 0e05 	adc.w	lr, r2, r5
2002750a:	6b9b      	ldr	r3, [r3, #56]	@ 0x38
2002750c:	9a00      	ldr	r2, [sp, #0]
2002750e:	e9d0 450e 	ldrd	r4, r5, [r0, #56]	@ 0x38
20027512:	6bd2      	ldr	r2, [r2, #60]	@ 0x3c
20027514:	191c      	adds	r4, r3, r4
20027516:	9b0c      	ldr	r3, [sp, #48]	@ 0x30
20027518:	eb42 0205 	adc.w	r2, r2, r5
2002751c:	18e4      	adds	r4, r4, r3
2002751e:	9b0d      	ldr	r3, [sp, #52]	@ 0x34
20027520:	9908      	ldr	r1, [sp, #32]
20027522:	eb43 0202 	adc.w	r2, r3, r2
20027526:	9b0a      	ldr	r3, [sp, #40]	@ 0x28
20027528:	3040      	adds	r0, #64	@ 0x40
2002752a:	ea83 0501 	eor.w	r5, r3, r1
2002752e:	9909      	ldr	r1, [sp, #36]	@ 0x24
20027530:	9b0b      	ldr	r3, [sp, #44]	@ 0x2c
20027532:	404b      	eors	r3, r1
20027534:	9906      	ldr	r1, [sp, #24]
20027536:	400d      	ands	r5, r1
20027538:	9907      	ldr	r1, [sp, #28]
2002753a:	400b      	ands	r3, r1
2002753c:	990a      	ldr	r1, [sp, #40]	@ 0x28
2002753e:	404d      	eors	r5, r1
20027540:	990b      	ldr	r1, [sp, #44]	@ 0x2c
20027542:	1964      	adds	r4, r4, r5
20027544:	ea83 0301 	eor.w	r3, r3, r1
20027548:	eb42 0203 	adc.w	r2, r2, r3
2002754c:	9b06      	ldr	r3, [sp, #24]
2002754e:	9906      	ldr	r1, [sp, #24]
20027550:	0b9e      	lsrs	r6, r3, #14
20027552:	9b07      	ldr	r3, [sp, #28]
20027554:	0c8f      	lsrs	r7, r1, #18
20027556:	ea46 4683 	orr.w	r6, r6, r3, lsl #18
2002755a:	0b9b      	lsrs	r3, r3, #14
2002755c:	ea43 4381 	orr.w	r3, r3, r1, lsl #18
20027560:	9907      	ldr	r1, [sp, #28]
20027562:	ea47 3781 	orr.w	r7, r7, r1, lsl #14
20027566:	0c8d      	lsrs	r5, r1, #18
20027568:	9906      	ldr	r1, [sp, #24]
2002756a:	407e      	eors	r6, r7
2002756c:	ea45 3581 	orr.w	r5, r5, r1, lsl #14
20027570:	406b      	eors	r3, r5
20027572:	05cd      	lsls	r5, r1, #23
20027574:	9907      	ldr	r1, [sp, #28]
20027576:	ea45 2551 	orr.w	r5, r5, r1, lsr #9
2002757a:	05cf      	lsls	r7, r1, #23
2002757c:	9906      	ldr	r1, [sp, #24]
2002757e:	4075      	eors	r5, r6
20027580:	ea47 2751 	orr.w	r7, r7, r1, lsr #9
20027584:	1964      	adds	r4, r4, r5
20027586:	ea83 0307 	eor.w	r3, r3, r7
2002758a:	eb42 0203 	adc.w	r2, r2, r3
2002758e:	9b04      	ldr	r3, [sp, #16]
20027590:	ea4f 751e 	mov.w	r5, lr, lsr #28
20027594:	191b      	adds	r3, r3, r4
20027596:	9304      	str	r3, [sp, #16]
20027598:	9b05      	ldr	r3, [sp, #20]
2002759a:	ea4f 761c 	mov.w	r6, ip, lsr #28
2002759e:	eb43 0302 	adc.w	r3, r3, r2
200275a2:	9305      	str	r3, [sp, #20]
200275a4:	ea4f 738e 	mov.w	r3, lr, lsl #30
200275a8:	ea43 039c 	orr.w	r3, r3, ip, lsr #2
200275ac:	ea45 150c 	orr.w	r5, r5, ip, lsl #4
200275b0:	ea4f 778c 	mov.w	r7, ip, lsl #30
200275b4:	ea47 079e 	orr.w	r7, r7, lr, lsr #2
200275b8:	405d      	eors	r5, r3
200275ba:	ea46 160e 	orr.w	r6, r6, lr, lsl #4
200275be:	ea4f 634e 	mov.w	r3, lr, lsl #25
200275c2:	9902      	ldr	r1, [sp, #8]
200275c4:	407e      	eors	r6, r7
200275c6:	ea43 13dc 	orr.w	r3, r3, ip, lsr #7
200275ca:	ea4f 674c 	mov.w	r7, ip, lsl #25
200275ce:	ea47 17de 	orr.w	r7, r7, lr, lsr #7
200275d2:	405d      	eors	r5, r3
200275d4:	9b01      	ldr	r3, [sp, #4]
200275d6:	407e      	eors	r6, r7
200275d8:	ea41 070e 	orr.w	r7, r1, lr
200275dc:	9903      	ldr	r1, [sp, #12]
200275de:	ea43 030c 	orr.w	r3, r3, ip
200275e2:	400b      	ands	r3, r1
200275e4:	9901      	ldr	r1, [sp, #4]
200275e6:	ea07 070b 	and.w	r7, r7, fp
200275ea:	ea01 090c 	and.w	r9, r1, ip
200275ee:	9902      	ldr	r1, [sp, #8]
200275f0:	ea43 0309 	orr.w	r3, r3, r9
200275f4:	ea01 080e 	and.w	r8, r1, lr
200275f8:	9900      	ldr	r1, [sp, #0]
200275fa:	18f3      	adds	r3, r6, r3
200275fc:	f101 0140 	add.w	r1, r1, #64	@ 0x40
20027600:	9100      	str	r1, [sp, #0]
20027602:	ea47 0708 	orr.w	r7, r7, r8
20027606:	eb45 0507 	adc.w	r5, r5, r7
2002760a:	4928      	ldr	r1, [pc, #160]	@ (200276ac <mbedtls_sha512_process+0xa54>)
2002760c:	191b      	adds	r3, r3, r4
2002760e:	9c00      	ldr	r4, [sp, #0]
20027610:	eb42 0205 	adc.w	r2, r2, r5
20027614:	42a1      	cmp	r1, r4
20027616:	f47f abe3 	bne.w	20026de0 <mbedtls_sha512_process+0x188>
2002761a:	990e      	ldr	r1, [sp, #56]	@ 0x38
2002761c:	18cb      	adds	r3, r1, r3
2002761e:	990f      	ldr	r1, [sp, #60]	@ 0x3c
20027620:	eb42 0201 	adc.w	r2, r2, r1
20027624:	e9ca 3204 	strd	r3, r2, [sl, #16]
20027628:	9b10      	ldr	r3, [sp, #64]	@ 0x40
2002762a:	9a11      	ldr	r2, [sp, #68]	@ 0x44
2002762c:	eb13 030c 	adds.w	r3, r3, ip
20027630:	eb4e 0202 	adc.w	r2, lr, r2
20027634:	e9ca 3206 	strd	r3, r2, [sl, #24]
20027638:	9a01      	ldr	r2, [sp, #4]
2002763a:	9b12      	ldr	r3, [sp, #72]	@ 0x48
2002763c:	9913      	ldr	r1, [sp, #76]	@ 0x4c
2002763e:	189b      	adds	r3, r3, r2
20027640:	9a02      	ldr	r2, [sp, #8]
20027642:	eb42 0201 	adc.w	r2, r2, r1
20027646:	e9ca 3208 	strd	r3, r2, [sl, #32]
2002764a:	9a03      	ldr	r2, [sp, #12]
2002764c:	9b14      	ldr	r3, [sp, #80]	@ 0x50
2002764e:	9917      	ldr	r1, [sp, #92]	@ 0x5c
20027650:	189b      	adds	r3, r3, r2
20027652:	9a15      	ldr	r2, [sp, #84]	@ 0x54
20027654:	eb4b 0202 	adc.w	r2, fp, r2
20027658:	e9ca 320a 	strd	r3, r2, [sl, #40]	@ 0x28
2002765c:	9a04      	ldr	r2, [sp, #16]
2002765e:	9b16      	ldr	r3, [sp, #88]	@ 0x58
20027660:	189b      	adds	r3, r3, r2
20027662:	9a05      	ldr	r2, [sp, #20]
20027664:	eb42 0201 	adc.w	r2, r2, r1
20027668:	e9ca 320c 	strd	r3, r2, [sl, #48]	@ 0x30
2002766c:	9b18      	ldr	r3, [sp, #96]	@ 0x60
2002766e:	9a06      	ldr	r2, [sp, #24]
20027670:	9919      	ldr	r1, [sp, #100]	@ 0x64
20027672:	189a      	adds	r2, r3, r2
20027674:	9b07      	ldr	r3, [sp, #28]
20027676:	eb43 0301 	adc.w	r3, r3, r1
2002767a:	e9ca 230e 	strd	r2, r3, [sl, #56]	@ 0x38
2002767e:	9b1a      	ldr	r3, [sp, #104]	@ 0x68
20027680:	9a08      	ldr	r2, [sp, #32]
20027682:	991b      	ldr	r1, [sp, #108]	@ 0x6c
20027684:	189a      	adds	r2, r3, r2
20027686:	9b09      	ldr	r3, [sp, #36]	@ 0x24
20027688:	eb43 0301 	adc.w	r3, r3, r1
2002768c:	e9ca 2310 	strd	r2, r3, [sl, #64]	@ 0x40
20027690:	9b1c      	ldr	r3, [sp, #112]	@ 0x70
20027692:	9a0a      	ldr	r2, [sp, #40]	@ 0x28
20027694:	991d      	ldr	r1, [sp, #116]	@ 0x74
20027696:	189a      	adds	r2, r3, r2
20027698:	9b0b      	ldr	r3, [sp, #44]	@ 0x2c
2002769a:	eb43 0301 	adc.w	r3, r3, r1
2002769e:	e9ca 2312 	strd	r2, r3, [sl, #72]	@ 0x48
200276a2:	f50d 7d3f 	add.w	sp, sp, #764	@ 0x2fc
200276a6:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
200276aa:	bf00      	nop
200276ac:	2002c440 	.word	0x2002c440

200276b0 <mbedtls_sha512_update.part.0>:
200276b0:	e92d 43f8 	stmdb	sp!, {r3, r4, r5, r6, r7, r8, r9, lr}
200276b4:	4615      	mov	r5, r2
200276b6:	e9d0 3200 	ldrd	r3, r2, [r0]
200276ba:	f003 077f 	and.w	r7, r3, #127	@ 0x7f
200276be:	195b      	adds	r3, r3, r5
200276c0:	f152 0200 	adcs.w	r2, r2, #0
200276c4:	460e      	mov	r6, r1
200276c6:	f04f 0100 	mov.w	r1, #0
200276ca:	bf28      	it	cs
200276cc:	2101      	movcs	r1, #1
200276ce:	4604      	mov	r4, r0
200276d0:	e9c0 3200 	strd	r3, r2, [r0]
200276d4:	b131      	cbz	r1, 200276e4 <mbedtls_sha512_update.part.0+0x34>
200276d6:	e9d0 3202 	ldrd	r3, r2, [r0, #8]
200276da:	3301      	adds	r3, #1
200276dc:	f142 0200 	adc.w	r2, r2, #0
200276e0:	e9c0 3202 	strd	r3, r2, [r0, #8]
200276e4:	b19f      	cbz	r7, 2002770e <mbedtls_sha512_update.part.0+0x5e>
200276e6:	f1c7 0980 	rsb	r9, r7, #128	@ 0x80
200276ea:	45a9      	cmp	r9, r5
200276ec:	d80f      	bhi.n	2002770e <mbedtls_sha512_update.part.0+0x5e>
200276ee:	f104 0850 	add.w	r8, r4, #80	@ 0x50
200276f2:	4631      	mov	r1, r6
200276f4:	464a      	mov	r2, r9
200276f6:	eb08 0007 	add.w	r0, r8, r7
200276fa:	f003 fa05 	bl	2002ab08 <memcpy>
200276fe:	3d80      	subs	r5, #128	@ 0x80
20027700:	4641      	mov	r1, r8
20027702:	4620      	mov	r0, r4
20027704:	443d      	add	r5, r7
20027706:	f7ff faa7 	bl	20026c58 <mbedtls_sha512_process>
2002770a:	2700      	movs	r7, #0
2002770c:	444e      	add	r6, r9
2002770e:	46a8      	mov	r8, r5
20027710:	eb05 0906 	add.w	r9, r5, r6
20027714:	e004      	b.n	20027720 <mbedtls_sha512_update.part.0+0x70>
20027716:	4620      	mov	r0, r4
20027718:	f7ff fa9e 	bl	20026c58 <mbedtls_sha512_process>
2002771c:	f1a8 0880 	sub.w	r8, r8, #128	@ 0x80
20027720:	f1b8 0f7f 	cmp.w	r8, #127	@ 0x7f
20027724:	eba9 0108 	sub.w	r1, r9, r8
20027728:	d8f5      	bhi.n	20027716 <mbedtls_sha512_update.part.0+0x66>
2002772a:	f06f 037f 	mvn.w	r3, #127	@ 0x7f
2002772e:	09e9      	lsrs	r1, r5, #7
20027730:	4359      	muls	r1, r3
20027732:	186a      	adds	r2, r5, r1
20027734:	d007      	beq.n	20027746 <mbedtls_sha512_update.part.0+0x96>
20027736:	f104 0050 	add.w	r0, r4, #80	@ 0x50
2002773a:	1a71      	subs	r1, r6, r1
2002773c:	4438      	add	r0, r7
2002773e:	e8bd 43f8 	ldmia.w	sp!, {r3, r4, r5, r6, r7, r8, r9, lr}
20027742:	f003 b9e1 	b.w	2002ab08 <memcpy>
20027746:	e8bd 83f8 	ldmia.w	sp!, {r3, r4, r5, r6, r7, r8, r9, pc}

2002774a <mbedtls_sha512_update>:
2002774a:	b10a      	cbz	r2, 20027750 <mbedtls_sha512_update+0x6>
2002774c:	f7ff bfb0 	b.w	200276b0 <mbedtls_sha512_update.part.0>
20027750:	4770      	bx	lr
	...

20027754 <mbedtls_sha512_finish>:
20027754:	b5f0      	push	{r4, r5, r6, r7, lr}
20027756:	4604      	mov	r4, r0
20027758:	e9d0 2300 	ldrd	r2, r3, [r0]
2002775c:	460d      	mov	r5, r1
2002775e:	e9d0 6102 	ldrd	r6, r1, [r0, #8]
20027762:	00c9      	lsls	r1, r1, #3
20027764:	ea41 7156 	orr.w	r1, r1, r6, lsr #29
20027768:	b085      	sub	sp, #20
2002776a:	0e0f      	lsrs	r7, r1, #24
2002776c:	0f58      	lsrs	r0, r3, #29
2002776e:	00db      	lsls	r3, r3, #3
20027770:	ea43 7352 	orr.w	r3, r3, r2, lsr #29
20027774:	f88d 7000 	strb.w	r7, [sp]
20027778:	0c0f      	lsrs	r7, r1, #16
2002777a:	f88d 7001 	strb.w	r7, [sp, #1]
2002777e:	f88d 1003 	strb.w	r1, [sp, #3]
20027782:	0a0f      	lsrs	r7, r1, #8
20027784:	0e19      	lsrs	r1, r3, #24
20027786:	ea40 00c6 	orr.w	r0, r0, r6, lsl #3
2002778a:	f88d 1008 	strb.w	r1, [sp, #8]
2002778e:	00d6      	lsls	r6, r2, #3
20027790:	0c19      	lsrs	r1, r3, #16
20027792:	f002 027f 	and.w	r2, r2, #127	@ 0x7f
20027796:	2a6f      	cmp	r2, #111	@ 0x6f
20027798:	ba00      	rev	r0, r0
2002779a:	f88d 1009 	strb.w	r1, [sp, #9]
2002779e:	ea4f 2113 	mov.w	r1, r3, lsr #8
200277a2:	bf94      	ite	ls
200277a4:	f1c2 0270 	rsbls	r2, r2, #112	@ 0x70
200277a8:	f1c2 02f0 	rsbhi	r2, r2, #240	@ 0xf0
200277ac:	9001      	str	r0, [sp, #4]
200277ae:	f88d 100a 	strb.w	r1, [sp, #10]
200277b2:	4620      	mov	r0, r4
200277b4:	4969      	ldr	r1, [pc, #420]	@ (2002795c <mbedtls_sha512_finish+0x208>)
200277b6:	ba36      	rev	r6, r6
200277b8:	f88d 300b 	strb.w	r3, [sp, #11]
200277bc:	f88d 7002 	strb.w	r7, [sp, #2]
200277c0:	9603      	str	r6, [sp, #12]
200277c2:	f7ff ffc2 	bl	2002774a <mbedtls_sha512_update>
200277c6:	2210      	movs	r2, #16
200277c8:	4669      	mov	r1, sp
200277ca:	4620      	mov	r0, r4
200277cc:	f7ff ff70 	bl	200276b0 <mbedtls_sha512_update.part.0>
200277d0:	7de3      	ldrb	r3, [r4, #23]
200277d2:	702b      	strb	r3, [r5, #0]
200277d4:	8ae3      	ldrh	r3, [r4, #22]
200277d6:	706b      	strb	r3, [r5, #1]
200277d8:	6963      	ldr	r3, [r4, #20]
200277da:	0a1b      	lsrs	r3, r3, #8
200277dc:	70ab      	strb	r3, [r5, #2]
200277de:	6963      	ldr	r3, [r4, #20]
200277e0:	70eb      	strb	r3, [r5, #3]
200277e2:	7ce3      	ldrb	r3, [r4, #19]
200277e4:	712b      	strb	r3, [r5, #4]
200277e6:	8a63      	ldrh	r3, [r4, #18]
200277e8:	716b      	strb	r3, [r5, #5]
200277ea:	6923      	ldr	r3, [r4, #16]
200277ec:	0a1b      	lsrs	r3, r3, #8
200277ee:	71ab      	strb	r3, [r5, #6]
200277f0:	6923      	ldr	r3, [r4, #16]
200277f2:	71eb      	strb	r3, [r5, #7]
200277f4:	7fe3      	ldrb	r3, [r4, #31]
200277f6:	722b      	strb	r3, [r5, #8]
200277f8:	8be3      	ldrh	r3, [r4, #30]
200277fa:	726b      	strb	r3, [r5, #9]
200277fc:	69e3      	ldr	r3, [r4, #28]
200277fe:	0a1b      	lsrs	r3, r3, #8
20027800:	72ab      	strb	r3, [r5, #10]
20027802:	69e3      	ldr	r3, [r4, #28]
20027804:	72eb      	strb	r3, [r5, #11]
20027806:	7ee3      	ldrb	r3, [r4, #27]
20027808:	732b      	strb	r3, [r5, #12]
2002780a:	8b63      	ldrh	r3, [r4, #26]
2002780c:	736b      	strb	r3, [r5, #13]
2002780e:	69a3      	ldr	r3, [r4, #24]
20027810:	0a1b      	lsrs	r3, r3, #8
20027812:	73ab      	strb	r3, [r5, #14]
20027814:	69a3      	ldr	r3, [r4, #24]
20027816:	73eb      	strb	r3, [r5, #15]
20027818:	f894 3027 	ldrb.w	r3, [r4, #39]	@ 0x27
2002781c:	742b      	strb	r3, [r5, #16]
2002781e:	8ce3      	ldrh	r3, [r4, #38]	@ 0x26
20027820:	746b      	strb	r3, [r5, #17]
20027822:	6a63      	ldr	r3, [r4, #36]	@ 0x24
20027824:	0a1b      	lsrs	r3, r3, #8
20027826:	74ab      	strb	r3, [r5, #18]
20027828:	6a63      	ldr	r3, [r4, #36]	@ 0x24
2002782a:	74eb      	strb	r3, [r5, #19]
2002782c:	f894 3023 	ldrb.w	r3, [r4, #35]	@ 0x23
20027830:	752b      	strb	r3, [r5, #20]
20027832:	8c63      	ldrh	r3, [r4, #34]	@ 0x22
20027834:	756b      	strb	r3, [r5, #21]
20027836:	6a23      	ldr	r3, [r4, #32]
20027838:	0a1b      	lsrs	r3, r3, #8
2002783a:	75ab      	strb	r3, [r5, #22]
2002783c:	6a23      	ldr	r3, [r4, #32]
2002783e:	75eb      	strb	r3, [r5, #23]
20027840:	f894 302f 	ldrb.w	r3, [r4, #47]	@ 0x2f
20027844:	762b      	strb	r3, [r5, #24]
20027846:	8de3      	ldrh	r3, [r4, #46]	@ 0x2e
20027848:	766b      	strb	r3, [r5, #25]
2002784a:	6ae3      	ldr	r3, [r4, #44]	@ 0x2c
2002784c:	0a1b      	lsrs	r3, r3, #8
2002784e:	76ab      	strb	r3, [r5, #26]
20027850:	6ae3      	ldr	r3, [r4, #44]	@ 0x2c
20027852:	76eb      	strb	r3, [r5, #27]
20027854:	f894 302b 	ldrb.w	r3, [r4, #43]	@ 0x2b
20027858:	772b      	strb	r3, [r5, #28]
2002785a:	8d63      	ldrh	r3, [r4, #42]	@ 0x2a
2002785c:	776b      	strb	r3, [r5, #29]
2002785e:	6aa3      	ldr	r3, [r4, #40]	@ 0x28
20027860:	0a1b      	lsrs	r3, r3, #8
20027862:	77ab      	strb	r3, [r5, #30]
20027864:	6aa3      	ldr	r3, [r4, #40]	@ 0x28
20027866:	77eb      	strb	r3, [r5, #31]
20027868:	f894 3037 	ldrb.w	r3, [r4, #55]	@ 0x37
2002786c:	f885 3020 	strb.w	r3, [r5, #32]
20027870:	8ee3      	ldrh	r3, [r4, #54]	@ 0x36
20027872:	f885 3021 	strb.w	r3, [r5, #33]	@ 0x21
20027876:	6b63      	ldr	r3, [r4, #52]	@ 0x34
20027878:	0a1b      	lsrs	r3, r3, #8
2002787a:	f885 3022 	strb.w	r3, [r5, #34]	@ 0x22
2002787e:	6b63      	ldr	r3, [r4, #52]	@ 0x34
20027880:	f885 3023 	strb.w	r3, [r5, #35]	@ 0x23
20027884:	f894 3033 	ldrb.w	r3, [r4, #51]	@ 0x33
20027888:	f885 3024 	strb.w	r3, [r5, #36]	@ 0x24
2002788c:	8e63      	ldrh	r3, [r4, #50]	@ 0x32
2002788e:	f885 3025 	strb.w	r3, [r5, #37]	@ 0x25
20027892:	6b23      	ldr	r3, [r4, #48]	@ 0x30
20027894:	0a1b      	lsrs	r3, r3, #8
20027896:	f885 3026 	strb.w	r3, [r5, #38]	@ 0x26
2002789a:	6b23      	ldr	r3, [r4, #48]	@ 0x30
2002789c:	f885 3027 	strb.w	r3, [r5, #39]	@ 0x27
200278a0:	f894 303f 	ldrb.w	r3, [r4, #63]	@ 0x3f
200278a4:	f885 3028 	strb.w	r3, [r5, #40]	@ 0x28
200278a8:	8fe3      	ldrh	r3, [r4, #62]	@ 0x3e
200278aa:	f885 3029 	strb.w	r3, [r5, #41]	@ 0x29
200278ae:	6be3      	ldr	r3, [r4, #60]	@ 0x3c
200278b0:	0a1b      	lsrs	r3, r3, #8
200278b2:	f885 302a 	strb.w	r3, [r5, #42]	@ 0x2a
200278b6:	6be3      	ldr	r3, [r4, #60]	@ 0x3c
200278b8:	f885 302b 	strb.w	r3, [r5, #43]	@ 0x2b
200278bc:	f894 303b 	ldrb.w	r3, [r4, #59]	@ 0x3b
200278c0:	f885 302c 	strb.w	r3, [r5, #44]	@ 0x2c
200278c4:	8f63      	ldrh	r3, [r4, #58]	@ 0x3a
200278c6:	f885 302d 	strb.w	r3, [r5, #45]	@ 0x2d
200278ca:	6ba3      	ldr	r3, [r4, #56]	@ 0x38
200278cc:	0a1b      	lsrs	r3, r3, #8
200278ce:	f885 302e 	strb.w	r3, [r5, #46]	@ 0x2e
200278d2:	6ba3      	ldr	r3, [r4, #56]	@ 0x38
200278d4:	f885 302f 	strb.w	r3, [r5, #47]	@ 0x2f
200278d8:	f8d4 30d0 	ldr.w	r3, [r4, #208]	@ 0xd0
200278dc:	2b00      	cmp	r3, #0
200278de:	d13b      	bne.n	20027958 <mbedtls_sha512_finish+0x204>
200278e0:	f894 3047 	ldrb.w	r3, [r4, #71]	@ 0x47
200278e4:	f885 3030 	strb.w	r3, [r5, #48]	@ 0x30
200278e8:	f8b4 3046 	ldrh.w	r3, [r4, #70]	@ 0x46
200278ec:	f885 3031 	strb.w	r3, [r5, #49]	@ 0x31
200278f0:	6c63      	ldr	r3, [r4, #68]	@ 0x44
200278f2:	0a1b      	lsrs	r3, r3, #8
200278f4:	f885 3032 	strb.w	r3, [r5, #50]	@ 0x32
200278f8:	6c63      	ldr	r3, [r4, #68]	@ 0x44
200278fa:	f885 3033 	strb.w	r3, [r5, #51]	@ 0x33
200278fe:	f894 3043 	ldrb.w	r3, [r4, #67]	@ 0x43
20027902:	f885 3034 	strb.w	r3, [r5, #52]	@ 0x34
20027906:	f8b4 3042 	ldrh.w	r3, [r4, #66]	@ 0x42
2002790a:	f885 3035 	strb.w	r3, [r5, #53]	@ 0x35
2002790e:	6c23      	ldr	r3, [r4, #64]	@ 0x40
20027910:	0a1b      	lsrs	r3, r3, #8
20027912:	f885 3036 	strb.w	r3, [r5, #54]	@ 0x36
20027916:	6c23      	ldr	r3, [r4, #64]	@ 0x40
20027918:	f885 3037 	strb.w	r3, [r5, #55]	@ 0x37
2002791c:	f894 304f 	ldrb.w	r3, [r4, #79]	@ 0x4f
20027920:	f885 3038 	strb.w	r3, [r5, #56]	@ 0x38
20027924:	f8b4 304e 	ldrh.w	r3, [r4, #78]	@ 0x4e
20027928:	f885 3039 	strb.w	r3, [r5, #57]	@ 0x39
2002792c:	6ce3      	ldr	r3, [r4, #76]	@ 0x4c
2002792e:	0a1b      	lsrs	r3, r3, #8
20027930:	f885 303a 	strb.w	r3, [r5, #58]	@ 0x3a
20027934:	6ce3      	ldr	r3, [r4, #76]	@ 0x4c
20027936:	f885 303b 	strb.w	r3, [r5, #59]	@ 0x3b
2002793a:	f894 304b 	ldrb.w	r3, [r4, #75]	@ 0x4b
2002793e:	f885 303c 	strb.w	r3, [r5, #60]	@ 0x3c
20027942:	f8b4 304a 	ldrh.w	r3, [r4, #74]	@ 0x4a
20027946:	f885 303d 	strb.w	r3, [r5, #61]	@ 0x3d
2002794a:	6ca3      	ldr	r3, [r4, #72]	@ 0x48
2002794c:	0a1b      	lsrs	r3, r3, #8
2002794e:	f885 303e 	strb.w	r3, [r5, #62]	@ 0x3e
20027952:	6ca3      	ldr	r3, [r4, #72]	@ 0x48
20027954:	f885 303f 	strb.w	r3, [r5, #63]	@ 0x3f
20027958:	b005      	add	sp, #20
2002795a:	bdf0      	pop	{r4, r5, r6, r7, pc}
2002795c:	2002c13c 	.word	0x2002c13c

20027960 <mbedtls_sha512>:
20027960:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
20027964:	461c      	mov	r4, r3
20027966:	b0b7      	sub	sp, #220	@ 0xdc
20027968:	4606      	mov	r6, r0
2002796a:	4668      	mov	r0, sp
2002796c:	460f      	mov	r7, r1
2002796e:	4615      	mov	r5, r2
20027970:	f7ff f8cc 	bl	20026b0c <mbedtls_sha512_init>
20027974:	2c00      	cmp	r4, #0
20027976:	d03f      	beq.n	200279f8 <mbedtls_sha512+0x98>
20027978:	f20f 0bf4 	addw	fp, pc, #244	@ 0xf4
2002797c:	e9db ab00 	ldrd	sl, fp, [fp]
20027980:	f20f 09f4 	addw	r9, pc, #244	@ 0xf4
20027984:	e9d9 8900 	ldrd	r8, r9, [r9]
20027988:	a13d      	add	r1, pc, #244	@ (adr r1, 20027a80 <mbedtls_sha512+0x120>)
2002798a:	e9d1 0100 	ldrd	r0, r1, [r1]
2002798e:	a33e      	add	r3, pc, #248	@ (adr r3, 20027a88 <mbedtls_sha512+0x128>)
20027990:	e9d3 2300 	ldrd	r2, r3, [r3]
20027994:	ed9f 4b24 	vldr	d4, [pc, #144]	@ 20027a28 <mbedtls_sha512+0xc8>
20027998:	ed9f 5b25 	vldr	d5, [pc, #148]	@ 20027a30 <mbedtls_sha512+0xd0>
2002799c:	ed9f 6b26 	vldr	d6, [pc, #152]	@ 20027a38 <mbedtls_sha512+0xd8>
200279a0:	ed9f 7b27 	vldr	d7, [pc, #156]	@ 20027a40 <mbedtls_sha512+0xe0>
200279a4:	ed9f 3b28 	vldr	d3, [pc, #160]	@ 20027a48 <mbedtls_sha512+0xe8>
200279a8:	e9cd 2312 	strd	r2, r3, [sp, #72]	@ 0x48
200279ac:	e9cd 0110 	strd	r0, r1, [sp, #64]	@ 0x40
200279b0:	463a      	mov	r2, r7
200279b2:	4631      	mov	r1, r6
200279b4:	4668      	mov	r0, sp
200279b6:	ed8d 3b00 	vstr	d3, [sp]
200279ba:	ed8d 3b02 	vstr	d3, [sp, #8]
200279be:	ed8d 4b04 	vstr	d4, [sp, #16]
200279c2:	ed8d 5b06 	vstr	d5, [sp, #24]
200279c6:	ed8d 6b08 	vstr	d6, [sp, #32]
200279ca:	ed8d 7b0a 	vstr	d7, [sp, #40]	@ 0x28
200279ce:	e9cd ab0c 	strd	sl, fp, [sp, #48]	@ 0x30
200279d2:	e9cd 890e 	strd	r8, r9, [sp, #56]	@ 0x38
200279d6:	9434      	str	r4, [sp, #208]	@ 0xd0
200279d8:	f7ff feb7 	bl	2002774a <mbedtls_sha512_update>
200279dc:	4629      	mov	r1, r5
200279de:	4668      	mov	r0, sp
200279e0:	f7ff feb8 	bl	20027754 <mbedtls_sha512_finish>
200279e4:	2300      	movs	r3, #0
200279e6:	461a      	mov	r2, r3
200279e8:	f80d 2003 	strb.w	r2, [sp, r3]
200279ec:	3301      	adds	r3, #1
200279ee:	2bd8      	cmp	r3, #216	@ 0xd8
200279f0:	d1fa      	bne.n	200279e8 <mbedtls_sha512+0x88>
200279f2:	b037      	add	sp, #220	@ 0xdc
200279f4:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
200279f8:	ed9f 4b15 	vldr	d4, [pc, #84]	@ 20027a50 <mbedtls_sha512+0xf0>
200279fc:	f20f 0b90 	addw	fp, pc, #144	@ 0x90
20027a00:	e9db ab00 	ldrd	sl, fp, [fp]
20027a04:	f20f 0990 	addw	r9, pc, #144	@ 0x90
20027a08:	e9d9 8900 	ldrd	r8, r9, [r9]
20027a0c:	a124      	add	r1, pc, #144	@ (adr r1, 20027aa0 <mbedtls_sha512+0x140>)
20027a0e:	e9d1 0100 	ldrd	r0, r1, [r1]
20027a12:	a325      	add	r3, pc, #148	@ (adr r3, 20027aa8 <mbedtls_sha512+0x148>)
20027a14:	e9d3 2300 	ldrd	r2, r3, [r3]
20027a18:	ed9f 5b0f 	vldr	d5, [pc, #60]	@ 20027a58 <mbedtls_sha512+0xf8>
20027a1c:	ed9f 6b10 	vldr	d6, [pc, #64]	@ 20027a60 <mbedtls_sha512+0x100>
20027a20:	ed9f 7b11 	vldr	d7, [pc, #68]	@ 20027a68 <mbedtls_sha512+0x108>
20027a24:	e7be      	b.n	200279a4 <mbedtls_sha512+0x44>
20027a26:	bf00      	nop
20027a28:	c1059ed8 	.word	0xc1059ed8
20027a2c:	cbbb9d5d 	.word	0xcbbb9d5d
20027a30:	367cd507 	.word	0x367cd507
20027a34:	629a292a 	.word	0x629a292a
20027a38:	3070dd17 	.word	0x3070dd17
20027a3c:	9159015a 	.word	0x9159015a
20027a40:	f70e5939 	.word	0xf70e5939
20027a44:	152fecd8 	.word	0x152fecd8
	...
20027a50:	f3bcc908 	.word	0xf3bcc908
20027a54:	6a09e667 	.word	0x6a09e667
20027a58:	84caa73b 	.word	0x84caa73b
20027a5c:	bb67ae85 	.word	0xbb67ae85
20027a60:	fe94f82b 	.word	0xfe94f82b
20027a64:	3c6ef372 	.word	0x3c6ef372
20027a68:	5f1d36f1 	.word	0x5f1d36f1
20027a6c:	a54ff53a 	.word	0xa54ff53a
20027a70:	ffc00b31 	.word	0xffc00b31
20027a74:	67332667 	.word	0x67332667
20027a78:	68581511 	.word	0x68581511
20027a7c:	8eb44a87 	.word	0x8eb44a87
20027a80:	64f98fa7 	.word	0x64f98fa7
20027a84:	db0c2e0d 	.word	0xdb0c2e0d
20027a88:	befa4fa4 	.word	0xbefa4fa4
20027a8c:	47b5481d 	.word	0x47b5481d
20027a90:	ade682d1 	.word	0xade682d1
20027a94:	510e527f 	.word	0x510e527f
20027a98:	2b3e6c1f 	.word	0x2b3e6c1f
20027a9c:	9b05688c 	.word	0x9b05688c
20027aa0:	fb41bd6b 	.word	0xfb41bd6b
20027aa4:	1f83d9ab 	.word	0x1f83d9ab
20027aa8:	137e2179 	.word	0x137e2179
20027aac:	5be0cd19 	.word	0x5be0cd19

20027ab0 <mbedtls_asn1_get_len>:
20027ab0:	b570      	push	{r4, r5, r6, lr}
20027ab2:	6803      	ldr	r3, [r0, #0]
20027ab4:	1acd      	subs	r5, r1, r3
20027ab6:	2d00      	cmp	r5, #0
20027ab8:	dc02      	bgt.n	20027ac0 <mbedtls_asn1_get_len+0x10>
20027aba:	f06f 005f 	mvn.w	r0, #95	@ 0x5f
20027abe:	bd70      	pop	{r4, r5, r6, pc}
20027ac0:	f993 6000 	ldrsb.w	r6, [r3]
20027ac4:	781c      	ldrb	r4, [r3, #0]
20027ac6:	2e00      	cmp	r6, #0
20027ac8:	db0a      	blt.n	20027ae0 <mbedtls_asn1_get_len+0x30>
20027aca:	1c5c      	adds	r4, r3, #1
20027acc:	6004      	str	r4, [r0, #0]
20027ace:	781b      	ldrb	r3, [r3, #0]
20027ad0:	6013      	str	r3, [r2, #0]
20027ad2:	6803      	ldr	r3, [r0, #0]
20027ad4:	1ac9      	subs	r1, r1, r3
20027ad6:	6813      	ldr	r3, [r2, #0]
20027ad8:	428b      	cmp	r3, r1
20027ada:	d8ee      	bhi.n	20027aba <mbedtls_asn1_get_len+0xa>
20027adc:	2000      	movs	r0, #0
20027ade:	e7ee      	b.n	20027abe <mbedtls_asn1_get_len+0xe>
20027ae0:	f004 047f 	and.w	r4, r4, #127	@ 0x7f
20027ae4:	3c01      	subs	r4, #1
20027ae6:	2c03      	cmp	r4, #3
20027ae8:	d82b      	bhi.n	20027b42 <mbedtls_asn1_get_len+0x92>
20027aea:	e8df f004 	tbb	[pc, r4]
20027aee:	0a02      	.short	0x0a02
20027af0:	2114      	.short	0x2114
20027af2:	2d01      	cmp	r5, #1
20027af4:	d0e1      	beq.n	20027aba <mbedtls_asn1_get_len+0xa>
20027af6:	785b      	ldrb	r3, [r3, #1]
20027af8:	6013      	str	r3, [r2, #0]
20027afa:	6803      	ldr	r3, [r0, #0]
20027afc:	3302      	adds	r3, #2
20027afe:	6003      	str	r3, [r0, #0]
20027b00:	e7e7      	b.n	20027ad2 <mbedtls_asn1_get_len+0x22>
20027b02:	2d02      	cmp	r5, #2
20027b04:	ddd9      	ble.n	20027aba <mbedtls_asn1_get_len+0xa>
20027b06:	f8b3 3001 	ldrh.w	r3, [r3, #1]
20027b0a:	ba5b      	rev16	r3, r3
20027b0c:	b29b      	uxth	r3, r3
20027b0e:	6013      	str	r3, [r2, #0]
20027b10:	6803      	ldr	r3, [r0, #0]
20027b12:	3303      	adds	r3, #3
20027b14:	e7f3      	b.n	20027afe <mbedtls_asn1_get_len+0x4e>
20027b16:	2d03      	cmp	r5, #3
20027b18:	ddcf      	ble.n	20027aba <mbedtls_asn1_get_len+0xa>
20027b1a:	789c      	ldrb	r4, [r3, #2]
20027b1c:	785d      	ldrb	r5, [r3, #1]
20027b1e:	0224      	lsls	r4, r4, #8
20027b20:	78db      	ldrb	r3, [r3, #3]
20027b22:	ea44 4405 	orr.w	r4, r4, r5, lsl #16
20027b26:	4323      	orrs	r3, r4
20027b28:	6013      	str	r3, [r2, #0]
20027b2a:	6803      	ldr	r3, [r0, #0]
20027b2c:	3304      	adds	r3, #4
20027b2e:	e7e6      	b.n	20027afe <mbedtls_asn1_get_len+0x4e>
20027b30:	2d04      	cmp	r5, #4
20027b32:	ddc2      	ble.n	20027aba <mbedtls_asn1_get_len+0xa>
20027b34:	f8d3 3001 	ldr.w	r3, [r3, #1]
20027b38:	ba1b      	rev	r3, r3
20027b3a:	6013      	str	r3, [r2, #0]
20027b3c:	6803      	ldr	r3, [r0, #0]
20027b3e:	3305      	adds	r3, #5
20027b40:	e7dd      	b.n	20027afe <mbedtls_asn1_get_len+0x4e>
20027b42:	f06f 0063 	mvn.w	r0, #99	@ 0x63
20027b46:	e7ba      	b.n	20027abe <mbedtls_asn1_get_len+0xe>

20027b48 <mbedtls_asn1_get_tag>:
20027b48:	b470      	push	{r4, r5, r6}
20027b4a:	6804      	ldr	r4, [r0, #0]
20027b4c:	1b0e      	subs	r6, r1, r4
20027b4e:	2e00      	cmp	r6, #0
20027b50:	dd07      	ble.n	20027b62 <mbedtls_asn1_get_tag+0x1a>
20027b52:	7826      	ldrb	r6, [r4, #0]
20027b54:	429e      	cmp	r6, r3
20027b56:	d108      	bne.n	20027b6a <mbedtls_asn1_get_tag+0x22>
20027b58:	3401      	adds	r4, #1
20027b5a:	6004      	str	r4, [r0, #0]
20027b5c:	bc70      	pop	{r4, r5, r6}
20027b5e:	f7ff bfa7 	b.w	20027ab0 <mbedtls_asn1_get_len>
20027b62:	f06f 005f 	mvn.w	r0, #95	@ 0x5f
20027b66:	bc70      	pop	{r4, r5, r6}
20027b68:	4770      	bx	lr
20027b6a:	f06f 0061 	mvn.w	r0, #97	@ 0x61
20027b6e:	e7fa      	b.n	20027b66 <mbedtls_asn1_get_tag+0x1e>

20027b70 <mbedtls_asn1_get_mpi>:
20027b70:	b573      	push	{r0, r1, r4, r5, r6, lr}
20027b72:	2302      	movs	r3, #2
20027b74:	4615      	mov	r5, r2
20027b76:	aa01      	add	r2, sp, #4
20027b78:	4604      	mov	r4, r0
20027b7a:	f7ff ffe5 	bl	20027b48 <mbedtls_asn1_get_tag>
20027b7e:	b940      	cbnz	r0, 20027b92 <mbedtls_asn1_get_mpi+0x22>
20027b80:	9e01      	ldr	r6, [sp, #4]
20027b82:	4628      	mov	r0, r5
20027b84:	4632      	mov	r2, r6
20027b86:	6821      	ldr	r1, [r4, #0]
20027b88:	f000 fad4 	bl	20028134 <mbedtls_mpi_read_binary>
20027b8c:	6823      	ldr	r3, [r4, #0]
20027b8e:	4433      	add	r3, r6
20027b90:	6023      	str	r3, [r4, #0]
20027b92:	b002      	add	sp, #8
20027b94:	bd70      	pop	{r4, r5, r6, pc}

20027b96 <mbedtls_asn1_get_bitstring_null>:
20027b96:	b538      	push	{r3, r4, r5, lr}
20027b98:	2303      	movs	r3, #3
20027b9a:	4604      	mov	r4, r0
20027b9c:	4615      	mov	r5, r2
20027b9e:	f7ff ffd3 	bl	20027b48 <mbedtls_asn1_get_tag>
20027ba2:	b958      	cbnz	r0, 20027bbc <mbedtls_asn1_get_bitstring_null+0x26>
20027ba4:	6813      	ldr	r3, [r2, #0]
20027ba6:	1e5a      	subs	r2, r3, #1
20027ba8:	2b01      	cmp	r3, #1
20027baa:	602a      	str	r2, [r5, #0]
20027bac:	d904      	bls.n	20027bb8 <mbedtls_asn1_get_bitstring_null+0x22>
20027bae:	6823      	ldr	r3, [r4, #0]
20027bb0:	1c5a      	adds	r2, r3, #1
20027bb2:	6022      	str	r2, [r4, #0]
20027bb4:	781b      	ldrb	r3, [r3, #0]
20027bb6:	b10b      	cbz	r3, 20027bbc <mbedtls_asn1_get_bitstring_null+0x26>
20027bb8:	f06f 0067 	mvn.w	r0, #103	@ 0x67
20027bbc:	bd38      	pop	{r3, r4, r5, pc}

20027bbe <mbedtls_asn1_get_alg>:
20027bbe:	e92d 41f3 	stmdb	sp!, {r0, r1, r4, r5, r6, r7, r8, lr}
20027bc2:	4690      	mov	r8, r2
20027bc4:	461e      	mov	r6, r3
20027bc6:	aa01      	add	r2, sp, #4
20027bc8:	2330      	movs	r3, #48	@ 0x30
20027bca:	4605      	mov	r5, r0
20027bcc:	460f      	mov	r7, r1
20027bce:	f7ff ffbb 	bl	20027b48 <mbedtls_asn1_get_tag>
20027bd2:	4604      	mov	r4, r0
20027bd4:	bb10      	cbnz	r0, 20027c1c <mbedtls_asn1_get_alg+0x5e>
20027bd6:	682b      	ldr	r3, [r5, #0]
20027bd8:	1aff      	subs	r7, r7, r3
20027bda:	2f00      	cmp	r7, #0
20027bdc:	dd38      	ble.n	20027c50 <mbedtls_asn1_get_alg+0x92>
20027bde:	4642      	mov	r2, r8
20027be0:	781b      	ldrb	r3, [r3, #0]
20027be2:	4628      	mov	r0, r5
20027be4:	f842 3b04 	str.w	r3, [r2], #4
20027be8:	682f      	ldr	r7, [r5, #0]
20027bea:	9b01      	ldr	r3, [sp, #4]
20027bec:	441f      	add	r7, r3
20027bee:	4639      	mov	r1, r7
20027bf0:	2306      	movs	r3, #6
20027bf2:	f7ff ffa9 	bl	20027b48 <mbedtls_asn1_get_tag>
20027bf6:	4604      	mov	r4, r0
20027bf8:	b980      	cbnz	r0, 20027c1c <mbedtls_asn1_get_alg+0x5e>
20027bfa:	682b      	ldr	r3, [r5, #0]
20027bfc:	f8d8 2004 	ldr.w	r2, [r8, #4]
20027c00:	f8c8 3008 	str.w	r3, [r8, #8]
20027c04:	1899      	adds	r1, r3, r2
20027c06:	42b9      	cmp	r1, r7
20027c08:	6029      	str	r1, [r5, #0]
20027c0a:	d10b      	bne.n	20027c24 <mbedtls_asn1_get_alg+0x66>
20027c0c:	4601      	mov	r1, r0
20027c0e:	f106 030c 	add.w	r3, r6, #12
20027c12:	4632      	mov	r2, r6
20027c14:	3601      	adds	r6, #1
20027c16:	42b3      	cmp	r3, r6
20027c18:	7011      	strb	r1, [r2, #0]
20027c1a:	d1fa      	bne.n	20027c12 <mbedtls_asn1_get_alg+0x54>
20027c1c:	4620      	mov	r0, r4
20027c1e:	b002      	add	sp, #8
20027c20:	e8bd 81f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, pc}
20027c24:	5c9b      	ldrb	r3, [r3, r2]
20027c26:	4632      	mov	r2, r6
20027c28:	f842 3b04 	str.w	r3, [r2], #4
20027c2c:	682b      	ldr	r3, [r5, #0]
20027c2e:	4639      	mov	r1, r7
20027c30:	3301      	adds	r3, #1
20027c32:	4628      	mov	r0, r5
20027c34:	602b      	str	r3, [r5, #0]
20027c36:	f7ff ff3b 	bl	20027ab0 <mbedtls_asn1_get_len>
20027c3a:	b960      	cbnz	r0, 20027c56 <mbedtls_asn1_get_alg+0x98>
20027c3c:	682b      	ldr	r3, [r5, #0]
20027c3e:	6872      	ldr	r2, [r6, #4]
20027c40:	60b3      	str	r3, [r6, #8]
20027c42:	4413      	add	r3, r2
20027c44:	42bb      	cmp	r3, r7
20027c46:	bf18      	it	ne
20027c48:	f06f 0465 	mvnne.w	r4, #101	@ 0x65
20027c4c:	602b      	str	r3, [r5, #0]
20027c4e:	e7e5      	b.n	20027c1c <mbedtls_asn1_get_alg+0x5e>
20027c50:	f06f 045f 	mvn.w	r4, #95	@ 0x5f
20027c54:	e7e2      	b.n	20027c1c <mbedtls_asn1_get_alg+0x5e>
20027c56:	4604      	mov	r4, r0
20027c58:	e7e0      	b.n	20027c1c <mbedtls_asn1_get_alg+0x5e>

20027c5a <mpi_sub_hlp>:
20027c5a:	2300      	movs	r3, #0
20027c5c:	b5f0      	push	{r4, r5, r6, r7, lr}
20027c5e:	461c      	mov	r4, r3
20027c60:	1f16      	subs	r6, r2, #4
20027c62:	4284      	cmp	r4, r0
20027c64:	d103      	bne.n	20027c6e <mpi_sub_hlp+0x14>
20027c66:	eb02 0284 	add.w	r2, r2, r4, lsl #2
20027c6a:	b9b3      	cbnz	r3, 20027c9a <mpi_sub_hlp+0x40>
20027c6c:	bdf0      	pop	{r4, r5, r6, r7, pc}
20027c6e:	f856 cf04 	ldr.w	ip, [r6, #4]!
20027c72:	ebac 0503 	sub.w	r5, ip, r3
20027c76:	6035      	str	r5, [r6, #0]
20027c78:	f851 7024 	ldr.w	r7, [r1, r4, lsl #2]
20027c7c:	3401      	adds	r4, #1
20027c7e:	42bd      	cmp	r5, r7
20027c80:	bf2c      	ite	cs
20027c82:	f04f 0e00 	movcs.w	lr, #0
20027c86:	f04f 0e01 	movcc.w	lr, #1
20027c8a:	1bed      	subs	r5, r5, r7
20027c8c:	459c      	cmp	ip, r3
20027c8e:	bf2c      	ite	cs
20027c90:	4673      	movcs	r3, lr
20027c92:	f10e 0301 	addcc.w	r3, lr, #1
20027c96:	6035      	str	r5, [r6, #0]
20027c98:	e7e3      	b.n	20027c62 <mpi_sub_hlp+0x8>
20027c9a:	6811      	ldr	r1, [r2, #0]
20027c9c:	1ac8      	subs	r0, r1, r3
20027c9e:	4299      	cmp	r1, r3
20027ca0:	bf2c      	ite	cs
20027ca2:	2300      	movcs	r3, #0
20027ca4:	2301      	movcc	r3, #1
20027ca6:	f842 0b04 	str.w	r0, [r2], #4
20027caa:	e7de      	b.n	20027c6a <mpi_sub_hlp+0x10>

20027cac <mpi_mul_hlp>:
20027cac:	e92d 41f0 	stmdb	sp!, {r4, r5, r6, r7, r8, lr}
20027cb0:	4694      	mov	ip, r2
20027cb2:	460e      	mov	r6, r1
20027cb4:	4686      	mov	lr, r0
20027cb6:	2500      	movs	r5, #0
20027cb8:	f102 0440 	add.w	r4, r2, #64	@ 0x40
20027cbc:	f1be 0f0f 	cmp.w	lr, #15
20027cc0:	f854 7c40 	ldr.w	r7, [r4, #-64]
20027cc4:	f106 0640 	add.w	r6, r6, #64	@ 0x40
20027cc8:	f104 0440 	add.w	r4, r4, #64	@ 0x40
20027ccc:	d87c      	bhi.n	20027dc8 <mpi_mul_hlp+0x11c>
20027cce:	f06f 080f 	mvn.w	r8, #15
20027cd2:	0902      	lsrs	r2, r0, #4
20027cd4:	fb08 0002 	mla	r0, r8, r2, r0
20027cd8:	2807      	cmp	r0, #7
20027cda:	ea4f 1e82 	mov.w	lr, r2, lsl #6
20027cde:	eb0c 1482 	add.w	r4, ip, r2, lsl #6
20027ce2:	eb01 1682 	add.w	r6, r1, r2, lsl #6
20027ce6:	d95b      	bls.n	20027da0 <mpi_mul_hlp+0xf4>
20027ce8:	f851 100e 	ldr.w	r1, [r1, lr]
20027cec:	3808      	subs	r0, #8
20027cee:	fba1 1203 	umull	r1, r2, r1, r3
20027cf2:	1869      	adds	r1, r5, r1
20027cf4:	f142 0200 	adc.w	r2, r2, #0
20027cf8:	187f      	adds	r7, r7, r1
20027cfa:	f84c 700e 	str.w	r7, [ip, lr]
20027cfe:	6871      	ldr	r1, [r6, #4]
20027d00:	f142 0200 	adc.w	r2, r2, #0
20027d04:	fba1 5103 	umull	r5, r1, r1, r3
20027d08:	1952      	adds	r2, r2, r5
20027d0a:	6865      	ldr	r5, [r4, #4]
20027d0c:	f141 0100 	adc.w	r1, r1, #0
20027d10:	1952      	adds	r2, r2, r5
20027d12:	6062      	str	r2, [r4, #4]
20027d14:	68b2      	ldr	r2, [r6, #8]
20027d16:	f141 0100 	adc.w	r1, r1, #0
20027d1a:	fba2 5203 	umull	r5, r2, r2, r3
20027d1e:	1949      	adds	r1, r1, r5
20027d20:	68a5      	ldr	r5, [r4, #8]
20027d22:	f142 0200 	adc.w	r2, r2, #0
20027d26:	1949      	adds	r1, r1, r5
20027d28:	60a1      	str	r1, [r4, #8]
20027d2a:	68f1      	ldr	r1, [r6, #12]
20027d2c:	f142 0200 	adc.w	r2, r2, #0
20027d30:	fba1 5103 	umull	r5, r1, r1, r3
20027d34:	1952      	adds	r2, r2, r5
20027d36:	68e5      	ldr	r5, [r4, #12]
20027d38:	f141 0100 	adc.w	r1, r1, #0
20027d3c:	1952      	adds	r2, r2, r5
20027d3e:	60e2      	str	r2, [r4, #12]
20027d40:	6932      	ldr	r2, [r6, #16]
20027d42:	f141 0100 	adc.w	r1, r1, #0
20027d46:	fba2 5203 	umull	r5, r2, r2, r3
20027d4a:	1949      	adds	r1, r1, r5
20027d4c:	6925      	ldr	r5, [r4, #16]
20027d4e:	f142 0200 	adc.w	r2, r2, #0
20027d52:	1949      	adds	r1, r1, r5
20027d54:	6121      	str	r1, [r4, #16]
20027d56:	6971      	ldr	r1, [r6, #20]
20027d58:	f142 0200 	adc.w	r2, r2, #0
20027d5c:	fba1 5103 	umull	r5, r1, r1, r3
20027d60:	1952      	adds	r2, r2, r5
20027d62:	6965      	ldr	r5, [r4, #20]
20027d64:	f141 0100 	adc.w	r1, r1, #0
20027d68:	1952      	adds	r2, r2, r5
20027d6a:	6162      	str	r2, [r4, #20]
20027d6c:	69b2      	ldr	r2, [r6, #24]
20027d6e:	f141 0100 	adc.w	r1, r1, #0
20027d72:	fba2 5203 	umull	r5, r2, r2, r3
20027d76:	1949      	adds	r1, r1, r5
20027d78:	69a5      	ldr	r5, [r4, #24]
20027d7a:	f142 0200 	adc.w	r2, r2, #0
20027d7e:	1949      	adds	r1, r1, r5
20027d80:	61a1      	str	r1, [r4, #24]
20027d82:	69f1      	ldr	r1, [r6, #28]
20027d84:	f142 0200 	adc.w	r2, r2, #0
20027d88:	fba1 1503 	umull	r1, r5, r1, r3
20027d8c:	1852      	adds	r2, r2, r1
20027d8e:	69e1      	ldr	r1, [r4, #28]
20027d90:	f145 0500 	adc.w	r5, r5, #0
20027d94:	1852      	adds	r2, r2, r1
20027d96:	61e2      	str	r2, [r4, #28]
20027d98:	f145 0500 	adc.w	r5, r5, #0
20027d9c:	3420      	adds	r4, #32
20027d9e:	3620      	adds	r6, #32
20027da0:	4627      	mov	r7, r4
20027da2:	ea4f 0c80 	mov.w	ip, r0, lsl #2
20027da6:	eb06 0080 	add.w	r0, r6, r0, lsl #2
20027daa:	42b0      	cmp	r0, r6
20027dac:	f857 1b04 	ldr.w	r1, [r7], #4
20027db0:	f040 80eb 	bne.w	20027f8a <mpi_mul_hlp+0x2de>
20027db4:	4464      	add	r4, ip
20027db6:	6823      	ldr	r3, [r4, #0]
20027db8:	195b      	adds	r3, r3, r5
20027dba:	f844 3b04 	str.w	r3, [r4], #4
20027dbe:	f04f 0501 	mov.w	r5, #1
20027dc2:	d2f8      	bcs.n	20027db6 <mpi_mul_hlp+0x10a>
20027dc4:	e8bd 81f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, pc}
20027dc8:	f856 2c40 	ldr.w	r2, [r6, #-64]
20027dcc:	f1ae 0e10 	sub.w	lr, lr, #16
20027dd0:	fba2 2803 	umull	r2, r8, r2, r3
20027dd4:	18aa      	adds	r2, r5, r2
20027dd6:	f148 0500 	adc.w	r5, r8, #0
20027dda:	18ba      	adds	r2, r7, r2
20027ddc:	f844 2c80 	str.w	r2, [r4, #-128]
20027de0:	f856 2c3c 	ldr.w	r2, [r6, #-60]
20027de4:	f145 0500 	adc.w	r5, r5, #0
20027de8:	fba2 7203 	umull	r7, r2, r2, r3
20027dec:	19ef      	adds	r7, r5, r7
20027dee:	f854 5c7c 	ldr.w	r5, [r4, #-124]
20027df2:	f142 0200 	adc.w	r2, r2, #0
20027df6:	19ed      	adds	r5, r5, r7
20027df8:	f844 5c7c 	str.w	r5, [r4, #-124]
20027dfc:	f856 5c38 	ldr.w	r5, [r6, #-56]
20027e00:	f142 0200 	adc.w	r2, r2, #0
20027e04:	fba5 7503 	umull	r7, r5, r5, r3
20027e08:	19d7      	adds	r7, r2, r7
20027e0a:	f854 2c78 	ldr.w	r2, [r4, #-120]
20027e0e:	f145 0500 	adc.w	r5, r5, #0
20027e12:	19d2      	adds	r2, r2, r7
20027e14:	f844 2c78 	str.w	r2, [r4, #-120]
20027e18:	f856 2c34 	ldr.w	r2, [r6, #-52]
20027e1c:	f145 0500 	adc.w	r5, r5, #0
20027e20:	fba2 7203 	umull	r7, r2, r2, r3
20027e24:	19ef      	adds	r7, r5, r7
20027e26:	f854 5c74 	ldr.w	r5, [r4, #-116]
20027e2a:	f142 0200 	adc.w	r2, r2, #0
20027e2e:	19ed      	adds	r5, r5, r7
20027e30:	f844 5c74 	str.w	r5, [r4, #-116]
20027e34:	f856 5c30 	ldr.w	r5, [r6, #-48]
20027e38:	f142 0200 	adc.w	r2, r2, #0
20027e3c:	fba5 7503 	umull	r7, r5, r5, r3
20027e40:	19d7      	adds	r7, r2, r7
20027e42:	f854 2c70 	ldr.w	r2, [r4, #-112]
20027e46:	f145 0500 	adc.w	r5, r5, #0
20027e4a:	19d2      	adds	r2, r2, r7
20027e4c:	f844 2c70 	str.w	r2, [r4, #-112]
20027e50:	f856 2c2c 	ldr.w	r2, [r6, #-44]
20027e54:	f145 0500 	adc.w	r5, r5, #0
20027e58:	fba2 7203 	umull	r7, r2, r2, r3
20027e5c:	19ef      	adds	r7, r5, r7
20027e5e:	f854 5c6c 	ldr.w	r5, [r4, #-108]
20027e62:	f142 0200 	adc.w	r2, r2, #0
20027e66:	19ed      	adds	r5, r5, r7
20027e68:	f844 5c6c 	str.w	r5, [r4, #-108]
20027e6c:	f856 5c28 	ldr.w	r5, [r6, #-40]
20027e70:	f142 0200 	adc.w	r2, r2, #0
20027e74:	fba5 7503 	umull	r7, r5, r5, r3
20027e78:	19d7      	adds	r7, r2, r7
20027e7a:	f854 2c68 	ldr.w	r2, [r4, #-104]
20027e7e:	f145 0500 	adc.w	r5, r5, #0
20027e82:	19d2      	adds	r2, r2, r7
20027e84:	f844 2c68 	str.w	r2, [r4, #-104]
20027e88:	f856 2c24 	ldr.w	r2, [r6, #-36]
20027e8c:	f145 0500 	adc.w	r5, r5, #0
20027e90:	fba2 7203 	umull	r7, r2, r2, r3
20027e94:	19ef      	adds	r7, r5, r7
20027e96:	f854 5c64 	ldr.w	r5, [r4, #-100]
20027e9a:	f142 0200 	adc.w	r2, r2, #0
20027e9e:	19ed      	adds	r5, r5, r7
20027ea0:	f844 5c64 	str.w	r5, [r4, #-100]
20027ea4:	f856 5c20 	ldr.w	r5, [r6, #-32]
20027ea8:	f142 0200 	adc.w	r2, r2, #0
20027eac:	fba5 7503 	umull	r7, r5, r5, r3
20027eb0:	19d7      	adds	r7, r2, r7
20027eb2:	f854 2c60 	ldr.w	r2, [r4, #-96]
20027eb6:	f145 0500 	adc.w	r5, r5, #0
20027eba:	19d2      	adds	r2, r2, r7
20027ebc:	f844 2c60 	str.w	r2, [r4, #-96]
20027ec0:	f856 2c1c 	ldr.w	r2, [r6, #-28]
20027ec4:	f145 0500 	adc.w	r5, r5, #0
20027ec8:	fba2 7203 	umull	r7, r2, r2, r3
20027ecc:	19ef      	adds	r7, r5, r7
20027ece:	f854 5c5c 	ldr.w	r5, [r4, #-92]
20027ed2:	f142 0200 	adc.w	r2, r2, #0
20027ed6:	19ed      	adds	r5, r5, r7
20027ed8:	f844 5c5c 	str.w	r5, [r4, #-92]
20027edc:	f856 5c18 	ldr.w	r5, [r6, #-24]
20027ee0:	f142 0200 	adc.w	r2, r2, #0
20027ee4:	fba5 7503 	umull	r7, r5, r5, r3
20027ee8:	19d7      	adds	r7, r2, r7
20027eea:	f854 2c58 	ldr.w	r2, [r4, #-88]
20027eee:	f145 0500 	adc.w	r5, r5, #0
20027ef2:	19d2      	adds	r2, r2, r7
20027ef4:	f844 2c58 	str.w	r2, [r4, #-88]
20027ef8:	f856 2c14 	ldr.w	r2, [r6, #-20]
20027efc:	f145 0500 	adc.w	r5, r5, #0
20027f00:	fba2 7203 	umull	r7, r2, r2, r3
20027f04:	19ef      	adds	r7, r5, r7
20027f06:	f854 5c54 	ldr.w	r5, [r4, #-84]
20027f0a:	f142 0200 	adc.w	r2, r2, #0
20027f0e:	19ed      	adds	r5, r5, r7
20027f10:	f844 5c54 	str.w	r5, [r4, #-84]
20027f14:	f856 5c10 	ldr.w	r5, [r6, #-16]
20027f18:	f142 0200 	adc.w	r2, r2, #0
20027f1c:	fba5 7503 	umull	r7, r5, r5, r3
20027f20:	19d7      	adds	r7, r2, r7
20027f22:	f854 2c50 	ldr.w	r2, [r4, #-80]
20027f26:	f145 0500 	adc.w	r5, r5, #0
20027f2a:	19d2      	adds	r2, r2, r7
20027f2c:	f844 2c50 	str.w	r2, [r4, #-80]
20027f30:	f856 2c0c 	ldr.w	r2, [r6, #-12]
20027f34:	f145 0500 	adc.w	r5, r5, #0
20027f38:	fba2 7203 	umull	r7, r2, r2, r3
20027f3c:	19ef      	adds	r7, r5, r7
20027f3e:	f854 5c4c 	ldr.w	r5, [r4, #-76]
20027f42:	f142 0200 	adc.w	r2, r2, #0
20027f46:	19ed      	adds	r5, r5, r7
20027f48:	f844 5c4c 	str.w	r5, [r4, #-76]
20027f4c:	f856 5c08 	ldr.w	r5, [r6, #-8]
20027f50:	f142 0200 	adc.w	r2, r2, #0
20027f54:	fba5 5703 	umull	r5, r7, r5, r3
20027f58:	1955      	adds	r5, r2, r5
20027f5a:	f854 2c48 	ldr.w	r2, [r4, #-72]
20027f5e:	f147 0700 	adc.w	r7, r7, #0
20027f62:	1952      	adds	r2, r2, r5
20027f64:	f844 2c48 	str.w	r2, [r4, #-72]
20027f68:	f856 2c04 	ldr.w	r2, [r6, #-4]
20027f6c:	f147 0700 	adc.w	r7, r7, #0
20027f70:	fba2 2503 	umull	r2, r5, r2, r3
20027f74:	18bf      	adds	r7, r7, r2
20027f76:	f854 2c44 	ldr.w	r2, [r4, #-68]
20027f7a:	f145 0500 	adc.w	r5, r5, #0
20027f7e:	19d2      	adds	r2, r2, r7
20027f80:	f145 0500 	adc.w	r5, r5, #0
20027f84:	f844 2c44 	str.w	r2, [r4, #-68]
20027f88:	e698      	b.n	20027cbc <mpi_mul_hlp+0x10>
20027f8a:	f856 2b04 	ldr.w	r2, [r6], #4
20027f8e:	fba2 2e03 	umull	r2, lr, r2, r3
20027f92:	18aa      	adds	r2, r5, r2
20027f94:	f14e 0500 	adc.w	r5, lr, #0
20027f98:	1889      	adds	r1, r1, r2
20027f9a:	f145 0500 	adc.w	r5, r5, #0
20027f9e:	f847 1c04 	str.w	r1, [r7, #-4]
20027fa2:	e702      	b.n	20027daa <mpi_mul_hlp+0xfe>

20027fa4 <mbedtls_mpi_init>:
20027fa4:	b120      	cbz	r0, 20027fb0 <mbedtls_mpi_init+0xc>
20027fa6:	2300      	movs	r3, #0
20027fa8:	2201      	movs	r2, #1
20027faa:	e9c0 2300 	strd	r2, r3, [r0]
20027fae:	6083      	str	r3, [r0, #8]
20027fb0:	4770      	bx	lr

20027fb2 <mbedtls_mpi_free>:
20027fb2:	b510      	push	{r4, lr}
20027fb4:	4604      	mov	r4, r0
20027fb6:	b168      	cbz	r0, 20027fd4 <mbedtls_mpi_free+0x22>
20027fb8:	6883      	ldr	r3, [r0, #8]
20027fba:	b133      	cbz	r3, 20027fca <mbedtls_mpi_free+0x18>
20027fbc:	2100      	movs	r1, #0
20027fbe:	6842      	ldr	r2, [r0, #4]
20027fc0:	3a01      	subs	r2, #1
20027fc2:	d208      	bcs.n	20027fd6 <mbedtls_mpi_free+0x24>
20027fc4:	68a0      	ldr	r0, [r4, #8]
20027fc6:	f002 fcbf 	bl	2002a948 <free>
20027fca:	2300      	movs	r3, #0
20027fcc:	2201      	movs	r2, #1
20027fce:	e9c4 2300 	strd	r2, r3, [r4]
20027fd2:	60a3      	str	r3, [r4, #8]
20027fd4:	bd10      	pop	{r4, pc}
20027fd6:	f843 1b04 	str.w	r1, [r3], #4
20027fda:	e7f1      	b.n	20027fc0 <mbedtls_mpi_free+0xe>

20027fdc <mbedtls_mpi_grow>:
20027fdc:	f242 7310 	movw	r3, #10000	@ 0x2710
20027fe0:	4299      	cmp	r1, r3
20027fe2:	e92d 41f0 	stmdb	sp!, {r4, r5, r6, r7, r8, lr}
20027fe6:	4605      	mov	r5, r0
20027fe8:	460f      	mov	r7, r1
20027fea:	d903      	bls.n	20027ff4 <mbedtls_mpi_grow+0x18>
20027fec:	f06f 000f 	mvn.w	r0, #15
20027ff0:	e8bd 81f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, pc}
20027ff4:	6846      	ldr	r6, [r0, #4]
20027ff6:	428e      	cmp	r6, r1
20027ff8:	d301      	bcc.n	20027ffe <mbedtls_mpi_grow+0x22>
20027ffa:	2000      	movs	r0, #0
20027ffc:	e7f8      	b.n	20027ff0 <mbedtls_mpi_grow+0x14>
20027ffe:	2104      	movs	r1, #4
20028000:	4638      	mov	r0, r7
20028002:	f002 fc85 	bl	2002a910 <calloc>
20028006:	4680      	mov	r8, r0
20028008:	2800      	cmp	r0, #0
2002800a:	d0ef      	beq.n	20027fec <mbedtls_mpi_grow+0x10>
2002800c:	68ac      	ldr	r4, [r5, #8]
2002800e:	b15c      	cbz	r4, 20028028 <mbedtls_mpi_grow+0x4c>
20028010:	00b6      	lsls	r6, r6, #2
20028012:	4632      	mov	r2, r6
20028014:	4621      	mov	r1, r4
20028016:	f002 fd77 	bl	2002ab08 <memcpy>
2002801a:	2300      	movs	r3, #0
2002801c:	4426      	add	r6, r4
2002801e:	42b4      	cmp	r4, r6
20028020:	d105      	bne.n	2002802e <mbedtls_mpi_grow+0x52>
20028022:	68a8      	ldr	r0, [r5, #8]
20028024:	f002 fc90 	bl	2002a948 <free>
20028028:	e9c5 7801 	strd	r7, r8, [r5, #4]
2002802c:	e7e5      	b.n	20027ffa <mbedtls_mpi_grow+0x1e>
2002802e:	f844 3b04 	str.w	r3, [r4], #4
20028032:	e7f4      	b.n	2002801e <mbedtls_mpi_grow+0x42>

20028034 <mbedtls_mpi_copy>:
20028034:	4288      	cmp	r0, r1
20028036:	b570      	push	{r4, r5, r6, lr}
20028038:	4605      	mov	r5, r0
2002803a:	460e      	mov	r6, r1
2002803c:	d003      	beq.n	20028046 <mbedtls_mpi_copy+0x12>
2002803e:	688b      	ldr	r3, [r1, #8]
20028040:	b91b      	cbnz	r3, 2002804a <mbedtls_mpi_copy+0x16>
20028042:	f7ff ffb6 	bl	20027fb2 <mbedtls_mpi_free>
20028046:	2000      	movs	r0, #0
20028048:	bd70      	pop	{r4, r5, r6, pc}
2002804a:	684a      	ldr	r2, [r1, #4]
2002804c:	3a01      	subs	r2, #1
2002804e:	b11a      	cbz	r2, 20028058 <mbedtls_mpi_copy+0x24>
20028050:	f853 1022 	ldr.w	r1, [r3, r2, lsl #2]
20028054:	2900      	cmp	r1, #0
20028056:	d0f9      	beq.n	2002804c <mbedtls_mpi_copy+0x18>
20028058:	6833      	ldr	r3, [r6, #0]
2002805a:	1c54      	adds	r4, r2, #1
2002805c:	4621      	mov	r1, r4
2002805e:	4628      	mov	r0, r5
20028060:	602b      	str	r3, [r5, #0]
20028062:	f7ff ffbb 	bl	20027fdc <mbedtls_mpi_grow>
20028066:	4601      	mov	r1, r0
20028068:	b950      	cbnz	r0, 20028080 <mbedtls_mpi_copy+0x4c>
2002806a:	686a      	ldr	r2, [r5, #4]
2002806c:	68a8      	ldr	r0, [r5, #8]
2002806e:	0092      	lsls	r2, r2, #2
20028070:	f002 fd30 	bl	2002aad4 <memset>
20028074:	68b1      	ldr	r1, [r6, #8]
20028076:	68a8      	ldr	r0, [r5, #8]
20028078:	00a2      	lsls	r2, r4, #2
2002807a:	f002 fd45 	bl	2002ab08 <memcpy>
2002807e:	e7e2      	b.n	20028046 <mbedtls_mpi_copy+0x12>
20028080:	f06f 000f 	mvn.w	r0, #15
20028084:	e7e0      	b.n	20028048 <mbedtls_mpi_copy+0x14>

20028086 <mbedtls_mpi_lset>:
20028086:	b570      	push	{r4, r5, r6, lr}
20028088:	460e      	mov	r6, r1
2002808a:	2101      	movs	r1, #1
2002808c:	4604      	mov	r4, r0
2002808e:	f7ff ffa5 	bl	20027fdc <mbedtls_mpi_grow>
20028092:	4605      	mov	r5, r0
20028094:	b988      	cbnz	r0, 200280ba <mbedtls_mpi_lset+0x34>
20028096:	6862      	ldr	r2, [r4, #4]
20028098:	4601      	mov	r1, r0
2002809a:	0092      	lsls	r2, r2, #2
2002809c:	68a0      	ldr	r0, [r4, #8]
2002809e:	f002 fd19 	bl	2002aad4 <memset>
200280a2:	68a3      	ldr	r3, [r4, #8]
200280a4:	ea86 72e6 	eor.w	r2, r6, r6, asr #31
200280a8:	2e00      	cmp	r6, #0
200280aa:	eba2 72e6 	sub.w	r2, r2, r6, asr #31
200280ae:	601a      	str	r2, [r3, #0]
200280b0:	bfac      	ite	ge
200280b2:	2301      	movge	r3, #1
200280b4:	f04f 33ff 	movlt.w	r3, #4294967295
200280b8:	6023      	str	r3, [r4, #0]
200280ba:	4628      	mov	r0, r5
200280bc:	bd70      	pop	{r4, r5, r6, pc}

200280be <mbedtls_mpi_lsb>:
200280be:	2300      	movs	r3, #0
200280c0:	4619      	mov	r1, r3
200280c2:	b570      	push	{r4, r5, r6, lr}
200280c4:	6844      	ldr	r4, [r0, #4]
200280c6:	428c      	cmp	r4, r1
200280c8:	d101      	bne.n	200280ce <mbedtls_mpi_lsb+0x10>
200280ca:	2000      	movs	r0, #0
200280cc:	e008      	b.n	200280e0 <mbedtls_mpi_lsb+0x22>
200280ce:	6882      	ldr	r2, [r0, #8]
200280d0:	f852 5021 	ldr.w	r5, [r2, r1, lsl #2]
200280d4:	2200      	movs	r2, #0
200280d6:	fa25 f602 	lsr.w	r6, r5, r2
200280da:	07f6      	lsls	r6, r6, #31
200280dc:	d501      	bpl.n	200280e2 <mbedtls_mpi_lsb+0x24>
200280de:	1898      	adds	r0, r3, r2
200280e0:	bd70      	pop	{r4, r5, r6, pc}
200280e2:	3201      	adds	r2, #1
200280e4:	2a20      	cmp	r2, #32
200280e6:	d1f6      	bne.n	200280d6 <mbedtls_mpi_lsb+0x18>
200280e8:	3320      	adds	r3, #32
200280ea:	3101      	adds	r1, #1
200280ec:	e7eb      	b.n	200280c6 <mbedtls_mpi_lsb+0x8>

200280ee <mbedtls_mpi_bitlen>:
200280ee:	4602      	mov	r2, r0
200280f0:	6840      	ldr	r0, [r0, #4]
200280f2:	b188      	cbz	r0, 20028118 <mbedtls_mpi_bitlen+0x2a>
200280f4:	6891      	ldr	r1, [r2, #8]
200280f6:	1e43      	subs	r3, r0, #1
200280f8:	b97b      	cbnz	r3, 2002811a <mbedtls_mpi_bitlen+0x2c>
200280fa:	461a      	mov	r2, r3
200280fc:	5889      	ldr	r1, [r1, r2]
200280fe:	2000      	movs	r0, #0
20028100:	f04f 4200 	mov.w	r2, #2147483648	@ 0x80000000
20028104:	4211      	tst	r1, r2
20028106:	d104      	bne.n	20028112 <mbedtls_mpi_bitlen+0x24>
20028108:	3001      	adds	r0, #1
2002810a:	2820      	cmp	r0, #32
2002810c:	ea4f 0252 	mov.w	r2, r2, lsr #1
20028110:	d1f8      	bne.n	20028104 <mbedtls_mpi_bitlen+0x16>
20028112:	3301      	adds	r3, #1
20028114:	ebc0 1043 	rsb	r0, r0, r3, lsl #5
20028118:	4770      	bx	lr
2002811a:	f851 0023 	ldr.w	r0, [r1, r3, lsl #2]
2002811e:	009a      	lsls	r2, r3, #2
20028120:	2800      	cmp	r0, #0
20028122:	d1eb      	bne.n	200280fc <mbedtls_mpi_bitlen+0xe>
20028124:	3b01      	subs	r3, #1
20028126:	e7e7      	b.n	200280f8 <mbedtls_mpi_bitlen+0xa>

20028128 <mbedtls_mpi_size>:
20028128:	b508      	push	{r3, lr}
2002812a:	f7ff ffe0 	bl	200280ee <mbedtls_mpi_bitlen>
2002812e:	3007      	adds	r0, #7
20028130:	08c0      	lsrs	r0, r0, #3
20028132:	bd08      	pop	{r3, pc}

20028134 <mbedtls_mpi_read_binary>:
20028134:	b5f8      	push	{r3, r4, r5, r6, r7, lr}
20028136:	4607      	mov	r7, r0
20028138:	460c      	mov	r4, r1
2002813a:	4616      	mov	r6, r2
2002813c:	2500      	movs	r5, #0
2002813e:	42b5      	cmp	r5, r6
20028140:	d001      	beq.n	20028146 <mbedtls_mpi_read_binary+0x12>
20028142:	5d63      	ldrb	r3, [r4, r5]
20028144:	b173      	cbz	r3, 20028164 <mbedtls_mpi_read_binary+0x30>
20028146:	1b71      	subs	r1, r6, r5
20028148:	f011 0303 	ands.w	r3, r1, #3
2002814c:	bf18      	it	ne
2002814e:	2301      	movne	r3, #1
20028150:	4638      	mov	r0, r7
20028152:	eb03 0191 	add.w	r1, r3, r1, lsr #2
20028156:	f7ff ff41 	bl	20027fdc <mbedtls_mpi_grow>
2002815a:	4601      	mov	r1, r0
2002815c:	b120      	cbz	r0, 20028168 <mbedtls_mpi_read_binary+0x34>
2002815e:	f06f 000f 	mvn.w	r0, #15
20028162:	bdf8      	pop	{r3, r4, r5, r6, r7, pc}
20028164:	3501      	adds	r5, #1
20028166:	e7ea      	b.n	2002813e <mbedtls_mpi_read_binary+0xa>
20028168:	4638      	mov	r0, r7
2002816a:	f7ff ff8c 	bl	20028086 <mbedtls_mpi_lset>
2002816e:	2800      	cmp	r0, #0
20028170:	d1f5      	bne.n	2002815e <mbedtls_mpi_read_binary+0x2a>
20028172:	4603      	mov	r3, r0
20028174:	4434      	add	r4, r6
20028176:	1af2      	subs	r2, r6, r3
20028178:	4295      	cmp	r5, r2
2002817a:	d2f2      	bcs.n	20028162 <mbedtls_mpi_read_binary+0x2e>
2002817c:	f8d7 e008 	ldr.w	lr, [r7, #8]
20028180:	f814 1d01 	ldrb.w	r1, [r4, #-1]!
20028184:	00da      	lsls	r2, r3, #3
20028186:	f023 0c03 	bic.w	ip, r3, #3
2002818a:	f002 0218 	and.w	r2, r2, #24
2002818e:	4091      	lsls	r1, r2
20028190:	f85e 200c 	ldr.w	r2, [lr, ip]
20028194:	3301      	adds	r3, #1
20028196:	430a      	orrs	r2, r1
20028198:	f84e 200c 	str.w	r2, [lr, ip]
2002819c:	e7eb      	b.n	20028176 <mbedtls_mpi_read_binary+0x42>

2002819e <mbedtls_mpi_write_binary>:
2002819e:	b5f8      	push	{r3, r4, r5, r6, r7, lr}
200281a0:	4615      	mov	r5, r2
200281a2:	4607      	mov	r7, r0
200281a4:	460c      	mov	r4, r1
200281a6:	f7ff ffbf 	bl	20028128 <mbedtls_mpi_size>
200281aa:	42a8      	cmp	r0, r5
200281ac:	4606      	mov	r6, r0
200281ae:	d816      	bhi.n	200281de <mbedtls_mpi_write_binary+0x40>
200281b0:	4620      	mov	r0, r4
200281b2:	462a      	mov	r2, r5
200281b4:	2100      	movs	r1, #0
200281b6:	f002 fc8d 	bl	2002aad4 <memset>
200281ba:	2300      	movs	r3, #0
200281bc:	442c      	add	r4, r5
200281be:	42b3      	cmp	r3, r6
200281c0:	d101      	bne.n	200281c6 <mbedtls_mpi_write_binary+0x28>
200281c2:	2000      	movs	r0, #0
200281c4:	bdf8      	pop	{r3, r4, r5, r6, r7, pc}
200281c6:	68b8      	ldr	r0, [r7, #8]
200281c8:	f023 0203 	bic.w	r2, r3, #3
200281cc:	5882      	ldr	r2, [r0, r2]
200281ce:	00d9      	lsls	r1, r3, #3
200281d0:	f001 0118 	and.w	r1, r1, #24
200281d4:	40ca      	lsrs	r2, r1
200281d6:	f804 2d01 	strb.w	r2, [r4, #-1]!
200281da:	3301      	adds	r3, #1
200281dc:	e7ef      	b.n	200281be <mbedtls_mpi_write_binary+0x20>
200281de:	f06f 0007 	mvn.w	r0, #7
200281e2:	e7ef      	b.n	200281c4 <mbedtls_mpi_write_binary+0x26>

200281e4 <mbedtls_mpi_shift_l>:
200281e4:	b5f8      	push	{r3, r4, r5, r6, r7, lr}
200281e6:	4605      	mov	r5, r0
200281e8:	460e      	mov	r6, r1
200281ea:	094c      	lsrs	r4, r1, #5
200281ec:	f001 071f 	and.w	r7, r1, #31
200281f0:	f7ff ff7d 	bl	200280ee <mbedtls_mpi_bitlen>
200281f4:	686b      	ldr	r3, [r5, #4]
200281f6:	4430      	add	r0, r6
200281f8:	ebb0 1f43 	cmp.w	r0, r3, lsl #5
200281fc:	d805      	bhi.n	2002820a <mbedtls_mpi_shift_l+0x26>
200281fe:	2e1f      	cmp	r6, #31
20028200:	d811      	bhi.n	20028226 <mbedtls_mpi_shift_l+0x42>
20028202:	2f00      	cmp	r7, #0
20028204:	d143      	bne.n	2002828e <mbedtls_mpi_shift_l+0xaa>
20028206:	2000      	movs	r0, #0
20028208:	bdf8      	pop	{r3, r4, r5, r6, r7, pc}
2002820a:	f010 011f 	ands.w	r1, r0, #31
2002820e:	bf18      	it	ne
20028210:	2101      	movne	r1, #1
20028212:	eb01 1150 	add.w	r1, r1, r0, lsr #5
20028216:	4628      	mov	r0, r5
20028218:	f7ff fee0 	bl	20027fdc <mbedtls_mpi_grow>
2002821c:	2800      	cmp	r0, #0
2002821e:	d0ee      	beq.n	200281fe <mbedtls_mpi_shift_l+0x1a>
20028220:	f06f 000f 	mvn.w	r0, #15
20028224:	e7f0      	b.n	20028208 <mbedtls_mpi_shift_l+0x24>
20028226:	f06f 0003 	mvn.w	r0, #3
2002822a:	686a      	ldr	r2, [r5, #4]
2002822c:	4360      	muls	r0, r4
2002822e:	4611      	mov	r1, r2
20028230:	0093      	lsls	r3, r2, #2
20028232:	42a1      	cmp	r1, r4
20028234:	f1a3 0304 	sub.w	r3, r3, #4
20028238:	d80c      	bhi.n	20028254 <mbedtls_mpi_shift_l+0x70>
2002823a:	1aa3      	subs	r3, r4, r2
2002823c:	4294      	cmp	r4, r2
2002823e:	bf88      	it	hi
20028240:	2300      	movhi	r3, #0
20028242:	4413      	add	r3, r2
20028244:	2200      	movs	r2, #0
20028246:	009b      	lsls	r3, r3, #2
20028248:	3b04      	subs	r3, #4
2002824a:	1d19      	adds	r1, r3, #4
2002824c:	d0d9      	beq.n	20028202 <mbedtls_mpi_shift_l+0x1e>
2002824e:	68a9      	ldr	r1, [r5, #8]
20028250:	50ca      	str	r2, [r1, r3]
20028252:	e7f9      	b.n	20028248 <mbedtls_mpi_shift_l+0x64>
20028254:	68ae      	ldr	r6, [r5, #8]
20028256:	3901      	subs	r1, #1
20028258:	eb06 0c03 	add.w	ip, r6, r3
2002825c:	f85c c000 	ldr.w	ip, [ip, r0]
20028260:	f846 c003 	str.w	ip, [r6, r3]
20028264:	e7e5      	b.n	20028232 <mbedtls_mpi_shift_l+0x4e>
20028266:	68ab      	ldr	r3, [r5, #8]
20028268:	f853 1024 	ldr.w	r1, [r3, r4, lsl #2]
2002826c:	fa01 f007 	lsl.w	r0, r1, r7
20028270:	f843 0024 	str.w	r0, [r3, r4, lsl #2]
20028274:	68a8      	ldr	r0, [r5, #8]
20028276:	f850 3024 	ldr.w	r3, [r0, r4, lsl #2]
2002827a:	4313      	orrs	r3, r2
2002827c:	f840 3024 	str.w	r3, [r0, r4, lsl #2]
20028280:	fa21 f206 	lsr.w	r2, r1, r6
20028284:	3401      	adds	r4, #1
20028286:	686b      	ldr	r3, [r5, #4]
20028288:	42a3      	cmp	r3, r4
2002828a:	d8ec      	bhi.n	20028266 <mbedtls_mpi_shift_l+0x82>
2002828c:	e7bb      	b.n	20028206 <mbedtls_mpi_shift_l+0x22>
2002828e:	2200      	movs	r2, #0
20028290:	f1c7 0620 	rsb	r6, r7, #32
20028294:	e7f7      	b.n	20028286 <mbedtls_mpi_shift_l+0xa2>

20028296 <mbedtls_mpi_shift_r>:
20028296:	b4f0      	push	{r4, r5, r6, r7}
20028298:	6843      	ldr	r3, [r0, #4]
2002829a:	094c      	lsrs	r4, r1, #5
2002829c:	42a3      	cmp	r3, r4
2002829e:	f001 021f 	and.w	r2, r1, #31
200282a2:	d301      	bcc.n	200282a8 <mbedtls_mpi_shift_r+0x12>
200282a4:	d104      	bne.n	200282b0 <mbedtls_mpi_shift_r+0x1a>
200282a6:	b392      	cbz	r2, 2002830e <mbedtls_mpi_shift_r+0x78>
200282a8:	bcf0      	pop	{r4, r5, r6, r7}
200282aa:	2100      	movs	r1, #0
200282ac:	f7ff beeb 	b.w	20028086 <mbedtls_mpi_lset>
200282b0:	291f      	cmp	r1, #31
200282b2:	d82e      	bhi.n	20028312 <mbedtls_mpi_shift_r+0x7c>
200282b4:	b9aa      	cbnz	r2, 200282e2 <mbedtls_mpi_shift_r+0x4c>
200282b6:	bcf0      	pop	{r4, r5, r6, r7}
200282b8:	2000      	movs	r0, #0
200282ba:	4770      	bx	lr
200282bc:	6885      	ldr	r5, [r0, #8]
200282be:	586e      	ldr	r6, [r5, r1]
200282c0:	3104      	adds	r1, #4
200282c2:	f845 6023 	str.w	r6, [r5, r3, lsl #2]
200282c6:	3301      	adds	r3, #1
200282c8:	6845      	ldr	r5, [r0, #4]
200282ca:	1b2d      	subs	r5, r5, r4
200282cc:	429d      	cmp	r5, r3
200282ce:	d8f5      	bhi.n	200282bc <mbedtls_mpi_shift_r+0x26>
200282d0:	2400      	movs	r4, #0
200282d2:	6841      	ldr	r1, [r0, #4]
200282d4:	4299      	cmp	r1, r3
200282d6:	d9ed      	bls.n	200282b4 <mbedtls_mpi_shift_r+0x1e>
200282d8:	6881      	ldr	r1, [r0, #8]
200282da:	f841 4023 	str.w	r4, [r1, r3, lsl #2]
200282de:	3301      	adds	r3, #1
200282e0:	e7f7      	b.n	200282d2 <mbedtls_mpi_shift_r+0x3c>
200282e2:	2400      	movs	r4, #0
200282e4:	6843      	ldr	r3, [r0, #4]
200282e6:	f1c2 0720 	rsb	r7, r2, #32
200282ea:	3b01      	subs	r3, #1
200282ec:	d3e3      	bcc.n	200282b6 <mbedtls_mpi_shift_r+0x20>
200282ee:	6881      	ldr	r1, [r0, #8]
200282f0:	f851 5023 	ldr.w	r5, [r1, r3, lsl #2]
200282f4:	fa25 f602 	lsr.w	r6, r5, r2
200282f8:	f841 6023 	str.w	r6, [r1, r3, lsl #2]
200282fc:	6886      	ldr	r6, [r0, #8]
200282fe:	f856 1023 	ldr.w	r1, [r6, r3, lsl #2]
20028302:	4321      	orrs	r1, r4
20028304:	f846 1023 	str.w	r1, [r6, r3, lsl #2]
20028308:	fa05 f407 	lsl.w	r4, r5, r7
2002830c:	e7ed      	b.n	200282ea <mbedtls_mpi_shift_r+0x54>
2002830e:	291f      	cmp	r1, #31
20028310:	d9d1      	bls.n	200282b6 <mbedtls_mpi_shift_r+0x20>
20028312:	2300      	movs	r3, #0
20028314:	00a1      	lsls	r1, r4, #2
20028316:	e7d7      	b.n	200282c8 <mbedtls_mpi_shift_r+0x32>

20028318 <mbedtls_mpi_cmp_abs>:
20028318:	b530      	push	{r4, r5, lr}
2002831a:	6842      	ldr	r2, [r0, #4]
2002831c:	b922      	cbnz	r2, 20028328 <mbedtls_mpi_cmp_abs+0x10>
2002831e:	684b      	ldr	r3, [r1, #4]
20028320:	b95b      	cbnz	r3, 2002833a <mbedtls_mpi_cmp_abs+0x22>
20028322:	b19a      	cbz	r2, 2002834c <mbedtls_mpi_cmp_abs+0x34>
20028324:	2001      	movs	r0, #1
20028326:	e015      	b.n	20028354 <mbedtls_mpi_cmp_abs+0x3c>
20028328:	6883      	ldr	r3, [r0, #8]
2002832a:	eb03 0382 	add.w	r3, r3, r2, lsl #2
2002832e:	f853 3c04 	ldr.w	r3, [r3, #-4]
20028332:	2b00      	cmp	r3, #0
20028334:	d1f3      	bne.n	2002831e <mbedtls_mpi_cmp_abs+0x6>
20028336:	3a01      	subs	r2, #1
20028338:	e7f0      	b.n	2002831c <mbedtls_mpi_cmp_abs+0x4>
2002833a:	688c      	ldr	r4, [r1, #8]
2002833c:	eb04 0583 	add.w	r5, r4, r3, lsl #2
20028340:	f855 5c04 	ldr.w	r5, [r5, #-4]
20028344:	b90d      	cbnz	r5, 2002834a <mbedtls_mpi_cmp_abs+0x32>
20028346:	3b01      	subs	r3, #1
20028348:	e7ea      	b.n	20028320 <mbedtls_mpi_cmp_abs+0x8>
2002834a:	b922      	cbnz	r2, 20028356 <mbedtls_mpi_cmp_abs+0x3e>
2002834c:	1e18      	subs	r0, r3, #0
2002834e:	bf18      	it	ne
20028350:	2001      	movne	r0, #1
20028352:	4240      	negs	r0, r0
20028354:	bd30      	pop	{r4, r5, pc}
20028356:	4293      	cmp	r3, r2
20028358:	d3e4      	bcc.n	20028324 <mbedtls_mpi_cmp_abs+0xc>
2002835a:	d80e      	bhi.n	2002837a <mbedtls_mpi_cmp_abs+0x62>
2002835c:	3a01      	subs	r2, #1
2002835e:	6883      	ldr	r3, [r0, #8]
20028360:	f853 1022 	ldr.w	r1, [r3, r2, lsl #2]
20028364:	f854 3022 	ldr.w	r3, [r4, r2, lsl #2]
20028368:	4299      	cmp	r1, r3
2002836a:	d8db      	bhi.n	20028324 <mbedtls_mpi_cmp_abs+0xc>
2002836c:	f102 32ff 	add.w	r2, r2, #4294967295
20028370:	d303      	bcc.n	2002837a <mbedtls_mpi_cmp_abs+0x62>
20028372:	1c53      	adds	r3, r2, #1
20028374:	d1f3      	bne.n	2002835e <mbedtls_mpi_cmp_abs+0x46>
20028376:	2000      	movs	r0, #0
20028378:	e7ec      	b.n	20028354 <mbedtls_mpi_cmp_abs+0x3c>
2002837a:	f04f 30ff 	mov.w	r0, #4294967295
2002837e:	e7e9      	b.n	20028354 <mbedtls_mpi_cmp_abs+0x3c>

20028380 <mpi_montmul>:
20028380:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
20028384:	4615      	mov	r5, r2
20028386:	b087      	sub	sp, #28
20028388:	9305      	str	r3, [sp, #20]
2002838a:	9b10      	ldr	r3, [sp, #64]	@ 0x40
2002838c:	4606      	mov	r6, r0
2002838e:	685a      	ldr	r2, [r3, #4]
20028390:	686b      	ldr	r3, [r5, #4]
20028392:	4689      	mov	r9, r1
20028394:	3301      	adds	r3, #1
20028396:	429a      	cmp	r2, r3
20028398:	d359      	bcc.n	2002844e <mpi_montmul+0xce>
2002839a:	9b10      	ldr	r3, [sp, #64]	@ 0x40
2002839c:	6898      	ldr	r0, [r3, #8]
2002839e:	2800      	cmp	r0, #0
200283a0:	d055      	beq.n	2002844e <mpi_montmul+0xce>
200283a2:	0092      	lsls	r2, r2, #2
200283a4:	2100      	movs	r1, #0
200283a6:	f002 fb95 	bl	2002aad4 <memset>
200283aa:	9b10      	ldr	r3, [sp, #64]	@ 0x40
200283ac:	f8d5 8004 	ldr.w	r8, [r5, #4]
200283b0:	f8d3 a008 	ldr.w	sl, [r3, #8]
200283b4:	f8d9 3004 	ldr.w	r3, [r9, #4]
200283b8:	46d3      	mov	fp, sl
200283ba:	4543      	cmp	r3, r8
200283bc:	bf28      	it	cs
200283be:	4643      	movcs	r3, r8
200283c0:	2400      	movs	r4, #0
200283c2:	9304      	str	r3, [sp, #16]
200283c4:	f108 0301 	add.w	r3, r8, #1
200283c8:	009a      	lsls	r2, r3, #2
200283ca:	eb0a 0383 	add.w	r3, sl, r3, lsl #2
200283ce:	9202      	str	r2, [sp, #8]
200283d0:	9303      	str	r3, [sp, #12]
200283d2:	4544      	cmp	r4, r8
200283d4:	68b0      	ldr	r0, [r6, #8]
200283d6:	d118      	bne.n	2002840a <mpi_montmul+0x8a>
200283d8:	9b02      	ldr	r3, [sp, #8]
200283da:	1f19      	subs	r1, r3, #4
200283dc:	461a      	mov	r2, r3
200283de:	4451      	add	r1, sl
200283e0:	f002 fb92 	bl	2002ab08 <memcpy>
200283e4:	4629      	mov	r1, r5
200283e6:	4630      	mov	r0, r6
200283e8:	f7ff ff96 	bl	20028318 <mbedtls_mpi_cmp_abs>
200283ec:	3001      	adds	r0, #1
200283ee:	68b1      	ldr	r1, [r6, #8]
200283f0:	bf0c      	ite	eq
200283f2:	9b10      	ldreq	r3, [sp, #64]	@ 0x40
200283f4:	460a      	movne	r2, r1
200283f6:	4620      	mov	r0, r4
200283f8:	bf14      	ite	ne
200283fa:	68a9      	ldrne	r1, [r5, #8]
200283fc:	689a      	ldreq	r2, [r3, #8]
200283fe:	f7ff fc2c 	bl	20027c5a <mpi_sub_hlp>
20028402:	2000      	movs	r0, #0
20028404:	b007      	add	sp, #28
20028406:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
2002840a:	f850 3024 	ldr.w	r3, [r0, r4, lsl #2]
2002840e:	f8d9 1008 	ldr.w	r1, [r9, #8]
20028412:	9301      	str	r3, [sp, #4]
20028414:	9a01      	ldr	r2, [sp, #4]
20028416:	680b      	ldr	r3, [r1, #0]
20028418:	f8db 7000 	ldr.w	r7, [fp]
2002841c:	9804      	ldr	r0, [sp, #16]
2002841e:	fb03 7702 	mla	r7, r3, r2, r7
20028422:	9b05      	ldr	r3, [sp, #20]
20028424:	3401      	adds	r4, #1
20028426:	435f      	muls	r7, r3
20028428:	4613      	mov	r3, r2
2002842a:	465a      	mov	r2, fp
2002842c:	f7ff fc3e 	bl	20027cac <mpi_mul_hlp>
20028430:	465a      	mov	r2, fp
20028432:	463b      	mov	r3, r7
20028434:	4640      	mov	r0, r8
20028436:	68a9      	ldr	r1, [r5, #8]
20028438:	f7ff fc38 	bl	20027cac <mpi_mul_hlp>
2002843c:	2200      	movs	r2, #0
2002843e:	9b01      	ldr	r3, [sp, #4]
20028440:	f84b 3b04 	str.w	r3, [fp], #4
20028444:	9b03      	ldr	r3, [sp, #12]
20028446:	f843 2f04 	str.w	r2, [r3, #4]!
2002844a:	9303      	str	r3, [sp, #12]
2002844c:	e7c1      	b.n	200283d2 <mpi_montmul+0x52>
2002844e:	f06f 0003 	mvn.w	r0, #3
20028452:	e7d7      	b.n	20028404 <mpi_montmul+0x84>

20028454 <mbedtls_mpi_cmp_mpi>:
20028454:	4602      	mov	r2, r0
20028456:	b530      	push	{r4, r5, lr}
20028458:	6843      	ldr	r3, [r0, #4]
2002845a:	b923      	cbnz	r3, 20028466 <mbedtls_mpi_cmp_mpi+0x12>
2002845c:	6848      	ldr	r0, [r1, #4]
2002845e:	b958      	cbnz	r0, 20028478 <mbedtls_mpi_cmp_mpi+0x24>
20028460:	2b00      	cmp	r3, #0
20028462:	d136      	bne.n	200284d2 <mbedtls_mpi_cmp_mpi+0x7e>
20028464:	e02f      	b.n	200284c6 <mbedtls_mpi_cmp_mpi+0x72>
20028466:	6890      	ldr	r0, [r2, #8]
20028468:	eb00 0083 	add.w	r0, r0, r3, lsl #2
2002846c:	f850 0c04 	ldr.w	r0, [r0, #-4]
20028470:	2800      	cmp	r0, #0
20028472:	d1f3      	bne.n	2002845c <mbedtls_mpi_cmp_mpi+0x8>
20028474:	3b01      	subs	r3, #1
20028476:	e7f0      	b.n	2002845a <mbedtls_mpi_cmp_mpi+0x6>
20028478:	688c      	ldr	r4, [r1, #8]
2002847a:	eb04 0580 	add.w	r5, r4, r0, lsl #2
2002847e:	f855 5c04 	ldr.w	r5, [r5, #-4]
20028482:	bb15      	cbnz	r5, 200284ca <mbedtls_mpi_cmp_mpi+0x76>
20028484:	3801      	subs	r0, #1
20028486:	e7ea      	b.n	2002845e <mbedtls_mpi_cmp_mpi+0xa>
20028488:	680d      	ldr	r5, [r1, #0]
2002848a:	d202      	bcs.n	20028492 <mbedtls_mpi_cmp_mpi+0x3e>
2002848c:	6808      	ldr	r0, [r1, #0]
2002848e:	4240      	negs	r0, r0
20028490:	e020      	b.n	200284d4 <mbedtls_mpi_cmp_mpi+0x80>
20028492:	6810      	ldr	r0, [r2, #0]
20028494:	2800      	cmp	r0, #0
20028496:	dd03      	ble.n	200284a0 <mbedtls_mpi_cmp_mpi+0x4c>
20028498:	2d00      	cmp	r5, #0
2002849a:	da07      	bge.n	200284ac <mbedtls_mpi_cmp_mpi+0x58>
2002849c:	2001      	movs	r0, #1
2002849e:	e019      	b.n	200284d4 <mbedtls_mpi_cmp_mpi+0x80>
200284a0:	2d00      	cmp	r5, #0
200284a2:	dd03      	ble.n	200284ac <mbedtls_mpi_cmp_mpi+0x58>
200284a4:	b110      	cbz	r0, 200284ac <mbedtls_mpi_cmp_mpi+0x58>
200284a6:	f04f 30ff 	mov.w	r0, #4294967295
200284aa:	e013      	b.n	200284d4 <mbedtls_mpi_cmp_mpi+0x80>
200284ac:	3b01      	subs	r3, #1
200284ae:	6891      	ldr	r1, [r2, #8]
200284b0:	f851 5023 	ldr.w	r5, [r1, r3, lsl #2]
200284b4:	f854 1023 	ldr.w	r1, [r4, r3, lsl #2]
200284b8:	428d      	cmp	r5, r1
200284ba:	d80b      	bhi.n	200284d4 <mbedtls_mpi_cmp_mpi+0x80>
200284bc:	f103 33ff 	add.w	r3, r3, #4294967295
200284c0:	d3e5      	bcc.n	2002848e <mbedtls_mpi_cmp_mpi+0x3a>
200284c2:	1c59      	adds	r1, r3, #1
200284c4:	d1f3      	bne.n	200284ae <mbedtls_mpi_cmp_mpi+0x5a>
200284c6:	2000      	movs	r0, #0
200284c8:	e004      	b.n	200284d4 <mbedtls_mpi_cmp_mpi+0x80>
200284ca:	2b00      	cmp	r3, #0
200284cc:	d0de      	beq.n	2002848c <mbedtls_mpi_cmp_mpi+0x38>
200284ce:	4283      	cmp	r3, r0
200284d0:	d9da      	bls.n	20028488 <mbedtls_mpi_cmp_mpi+0x34>
200284d2:	6810      	ldr	r0, [r2, #0]
200284d4:	bd30      	pop	{r4, r5, pc}

200284d6 <mbedtls_mpi_cmp_int>:
200284d6:	b51f      	push	{r0, r1, r2, r3, r4, lr}
200284d8:	ea81 73e1 	eor.w	r3, r1, r1, asr #31
200284dc:	eba3 73e1 	sub.w	r3, r3, r1, asr #31
200284e0:	2900      	cmp	r1, #0
200284e2:	9300      	str	r3, [sp, #0]
200284e4:	bfac      	ite	ge
200284e6:	2301      	movge	r3, #1
200284e8:	f04f 33ff 	movlt.w	r3, #4294967295
200284ec:	9301      	str	r3, [sp, #4]
200284ee:	2301      	movs	r3, #1
200284f0:	a901      	add	r1, sp, #4
200284f2:	9302      	str	r3, [sp, #8]
200284f4:	f8cd d00c 	str.w	sp, [sp, #12]
200284f8:	f7ff ffac 	bl	20028454 <mbedtls_mpi_cmp_mpi>
200284fc:	b005      	add	sp, #20
200284fe:	f85d fb04 	ldr.w	pc, [sp], #4

20028502 <mbedtls_mpi_add_abs>:
20028502:	4290      	cmp	r0, r2
20028504:	e92d 41f0 	stmdb	sp!, {r4, r5, r6, r7, r8, lr}
20028508:	4606      	mov	r6, r0
2002850a:	460c      	mov	r4, r1
2002850c:	4615      	mov	r5, r2
2002850e:	d002      	beq.n	20028516 <mbedtls_mpi_add_abs+0x14>
20028510:	4288      	cmp	r0, r1
20028512:	d12c      	bne.n	2002856e <mbedtls_mpi_add_abs+0x6c>
20028514:	462c      	mov	r4, r5
20028516:	2301      	movs	r3, #1
20028518:	6033      	str	r3, [r6, #0]
2002851a:	6865      	ldr	r5, [r4, #4]
2002851c:	bb85      	cbnz	r5, 20028580 <mbedtls_mpi_add_abs+0x7e>
2002851e:	4629      	mov	r1, r5
20028520:	4630      	mov	r0, r6
20028522:	f7ff fd5b 	bl	20027fdc <mbedtls_mpi_grow>
20028526:	4607      	mov	r7, r0
20028528:	bb28      	cbnz	r0, 20028576 <mbedtls_mpi_add_abs+0x74>
2002852a:	68b3      	ldr	r3, [r6, #8]
2002852c:	68a1      	ldr	r1, [r4, #8]
2002852e:	469c      	mov	ip, r3
20028530:	4604      	mov	r4, r0
20028532:	42a8      	cmp	r0, r5
20028534:	d12d      	bne.n	20028592 <mbedtls_mpi_add_abs+0x90>
20028536:	eb03 0385 	add.w	r3, r3, r5, lsl #2
2002853a:	b1f4      	cbz	r4, 2002857a <mbedtls_mpi_add_abs+0x78>
2002853c:	6872      	ldr	r2, [r6, #4]
2002853e:	f105 0801 	add.w	r8, r5, #1
20028542:	42aa      	cmp	r2, r5
20028544:	d807      	bhi.n	20028556 <mbedtls_mpi_add_abs+0x54>
20028546:	4641      	mov	r1, r8
20028548:	4630      	mov	r0, r6
2002854a:	f7ff fd47 	bl	20027fdc <mbedtls_mpi_grow>
2002854e:	b990      	cbnz	r0, 20028576 <mbedtls_mpi_add_abs+0x74>
20028550:	68b3      	ldr	r3, [r6, #8]
20028552:	eb03 0385 	add.w	r3, r3, r5, lsl #2
20028556:	681a      	ldr	r2, [r3, #0]
20028558:	4645      	mov	r5, r8
2002855a:	1912      	adds	r2, r2, r4
2002855c:	bf2c      	ite	cs
2002855e:	2401      	movcs	r4, #1
20028560:	2400      	movcc	r4, #0
20028562:	3c00      	subs	r4, #0
20028564:	bf18      	it	ne
20028566:	2401      	movne	r4, #1
20028568:	f843 2b04 	str.w	r2, [r3], #4
2002856c:	e7e5      	b.n	2002853a <mbedtls_mpi_add_abs+0x38>
2002856e:	f7ff fd61 	bl	20028034 <mbedtls_mpi_copy>
20028572:	2800      	cmp	r0, #0
20028574:	d0ce      	beq.n	20028514 <mbedtls_mpi_add_abs+0x12>
20028576:	f06f 070f 	mvn.w	r7, #15
2002857a:	4638      	mov	r0, r7
2002857c:	e8bd 81f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, pc}
20028580:	68a3      	ldr	r3, [r4, #8]
20028582:	eb03 0385 	add.w	r3, r3, r5, lsl #2
20028586:	f853 3c04 	ldr.w	r3, [r3, #-4]
2002858a:	2b00      	cmp	r3, #0
2002858c:	d1c7      	bne.n	2002851e <mbedtls_mpi_add_abs+0x1c>
2002858e:	3d01      	subs	r5, #1
20028590:	e7c4      	b.n	2002851c <mbedtls_mpi_add_abs+0x1a>
20028592:	f8dc 2000 	ldr.w	r2, [ip]
20028596:	1912      	adds	r2, r2, r4
20028598:	bf2c      	ite	cs
2002859a:	f04f 0e01 	movcs.w	lr, #1
2002859e:	f04f 0e00 	movcc.w	lr, #0
200285a2:	f851 4020 	ldr.w	r4, [r1, r0, lsl #2]
200285a6:	3001      	adds	r0, #1
200285a8:	1912      	adds	r2, r2, r4
200285aa:	f84c 2b04 	str.w	r2, [ip], #4
200285ae:	f14e 0400 	adc.w	r4, lr, #0
200285b2:	e7be      	b.n	20028532 <mbedtls_mpi_add_abs+0x30>

200285b4 <mbedtls_mpi_sub_abs>:
200285b4:	b57f      	push	{r0, r1, r2, r3, r4, r5, r6, lr}
200285b6:	460e      	mov	r6, r1
200285b8:	4605      	mov	r5, r0
200285ba:	4611      	mov	r1, r2
200285bc:	4630      	mov	r0, r6
200285be:	4614      	mov	r4, r2
200285c0:	f7ff feaa 	bl	20028318 <mbedtls_mpi_cmp_abs>
200285c4:	3001      	adds	r0, #1
200285c6:	d02f      	beq.n	20028628 <mbedtls_mpi_sub_abs+0x74>
200285c8:	2300      	movs	r3, #0
200285ca:	2201      	movs	r2, #1
200285cc:	42ac      	cmp	r4, r5
200285ce:	e9cd 2301 	strd	r2, r3, [sp, #4]
200285d2:	9303      	str	r3, [sp, #12]
200285d4:	d10d      	bne.n	200285f2 <mbedtls_mpi_sub_abs+0x3e>
200285d6:	4621      	mov	r1, r4
200285d8:	a801      	add	r0, sp, #4
200285da:	f7ff fd2b 	bl	20028034 <mbedtls_mpi_copy>
200285de:	b138      	cbz	r0, 200285f0 <mbedtls_mpi_sub_abs+0x3c>
200285e0:	f06f 040f 	mvn.w	r4, #15
200285e4:	a801      	add	r0, sp, #4
200285e6:	f7ff fce4 	bl	20027fb2 <mbedtls_mpi_free>
200285ea:	4620      	mov	r0, r4
200285ec:	b004      	add	sp, #16
200285ee:	bd70      	pop	{r4, r5, r6, pc}
200285f0:	ac01      	add	r4, sp, #4
200285f2:	42ae      	cmp	r6, r5
200285f4:	d109      	bne.n	2002860a <mbedtls_mpi_sub_abs+0x56>
200285f6:	2301      	movs	r3, #1
200285f8:	602b      	str	r3, [r5, #0]
200285fa:	e9d4 0101 	ldrd	r0, r1, [r4, #4]
200285fe:	b958      	cbnz	r0, 20028618 <mbedtls_mpi_sub_abs+0x64>
20028600:	68aa      	ldr	r2, [r5, #8]
20028602:	f7ff fb2a 	bl	20027c5a <mpi_sub_hlp>
20028606:	2400      	movs	r4, #0
20028608:	e7ec      	b.n	200285e4 <mbedtls_mpi_sub_abs+0x30>
2002860a:	4631      	mov	r1, r6
2002860c:	4628      	mov	r0, r5
2002860e:	f7ff fd11 	bl	20028034 <mbedtls_mpi_copy>
20028612:	2800      	cmp	r0, #0
20028614:	d0ef      	beq.n	200285f6 <mbedtls_mpi_sub_abs+0x42>
20028616:	e7e3      	b.n	200285e0 <mbedtls_mpi_sub_abs+0x2c>
20028618:	eb01 0380 	add.w	r3, r1, r0, lsl #2
2002861c:	f853 3c04 	ldr.w	r3, [r3, #-4]
20028620:	2b00      	cmp	r3, #0
20028622:	d1ed      	bne.n	20028600 <mbedtls_mpi_sub_abs+0x4c>
20028624:	3801      	subs	r0, #1
20028626:	e7ea      	b.n	200285fe <mbedtls_mpi_sub_abs+0x4a>
20028628:	f06f 0409 	mvn.w	r4, #9
2002862c:	e7dd      	b.n	200285ea <mbedtls_mpi_sub_abs+0x36>

2002862e <mbedtls_mpi_add_mpi>:
2002862e:	b5f8      	push	{r3, r4, r5, r6, r7, lr}
20028630:	680d      	ldr	r5, [r1, #0]
20028632:	6813      	ldr	r3, [r2, #0]
20028634:	4604      	mov	r4, r0
20028636:	436b      	muls	r3, r5
20028638:	460f      	mov	r7, r1
2002863a:	4616      	mov	r6, r2
2002863c:	d516      	bpl.n	2002866c <mbedtls_mpi_add_mpi+0x3e>
2002863e:	4611      	mov	r1, r2
20028640:	4638      	mov	r0, r7
20028642:	f7ff fe69 	bl	20028318 <mbedtls_mpi_cmp_abs>
20028646:	3001      	adds	r0, #1
20028648:	d007      	beq.n	2002865a <mbedtls_mpi_add_mpi+0x2c>
2002864a:	4632      	mov	r2, r6
2002864c:	4639      	mov	r1, r7
2002864e:	4620      	mov	r0, r4
20028650:	f7ff ffb0 	bl	200285b4 <mbedtls_mpi_sub_abs>
20028654:	b900      	cbnz	r0, 20028658 <mbedtls_mpi_add_mpi+0x2a>
20028656:	6025      	str	r5, [r4, #0]
20028658:	bdf8      	pop	{r3, r4, r5, r6, r7, pc}
2002865a:	463a      	mov	r2, r7
2002865c:	4631      	mov	r1, r6
2002865e:	4620      	mov	r0, r4
20028660:	f7ff ffa8 	bl	200285b4 <mbedtls_mpi_sub_abs>
20028664:	2800      	cmp	r0, #0
20028666:	d1f7      	bne.n	20028658 <mbedtls_mpi_add_mpi+0x2a>
20028668:	426d      	negs	r5, r5
2002866a:	e7f4      	b.n	20028656 <mbedtls_mpi_add_mpi+0x28>
2002866c:	f7ff ff49 	bl	20028502 <mbedtls_mpi_add_abs>
20028670:	2800      	cmp	r0, #0
20028672:	d0f0      	beq.n	20028656 <mbedtls_mpi_add_mpi+0x28>
20028674:	f06f 000f 	mvn.w	r0, #15
20028678:	e7ee      	b.n	20028658 <mbedtls_mpi_add_mpi+0x2a>

2002867a <mbedtls_mpi_sub_mpi>:
2002867a:	b5f8      	push	{r3, r4, r5, r6, r7, lr}
2002867c:	680d      	ldr	r5, [r1, #0]
2002867e:	6813      	ldr	r3, [r2, #0]
20028680:	4604      	mov	r4, r0
20028682:	436b      	muls	r3, r5
20028684:	2b00      	cmp	r3, #0
20028686:	460f      	mov	r7, r1
20028688:	4616      	mov	r6, r2
2002868a:	dd16      	ble.n	200286ba <mbedtls_mpi_sub_mpi+0x40>
2002868c:	4611      	mov	r1, r2
2002868e:	4638      	mov	r0, r7
20028690:	f7ff fe42 	bl	20028318 <mbedtls_mpi_cmp_abs>
20028694:	3001      	adds	r0, #1
20028696:	d007      	beq.n	200286a8 <mbedtls_mpi_sub_mpi+0x2e>
20028698:	4632      	mov	r2, r6
2002869a:	4639      	mov	r1, r7
2002869c:	4620      	mov	r0, r4
2002869e:	f7ff ff89 	bl	200285b4 <mbedtls_mpi_sub_abs>
200286a2:	b900      	cbnz	r0, 200286a6 <mbedtls_mpi_sub_mpi+0x2c>
200286a4:	6025      	str	r5, [r4, #0]
200286a6:	bdf8      	pop	{r3, r4, r5, r6, r7, pc}
200286a8:	463a      	mov	r2, r7
200286aa:	4631      	mov	r1, r6
200286ac:	4620      	mov	r0, r4
200286ae:	f7ff ff81 	bl	200285b4 <mbedtls_mpi_sub_abs>
200286b2:	2800      	cmp	r0, #0
200286b4:	d1f7      	bne.n	200286a6 <mbedtls_mpi_sub_mpi+0x2c>
200286b6:	426d      	negs	r5, r5
200286b8:	e7f4      	b.n	200286a4 <mbedtls_mpi_sub_mpi+0x2a>
200286ba:	f7ff ff22 	bl	20028502 <mbedtls_mpi_add_abs>
200286be:	2800      	cmp	r0, #0
200286c0:	d0f0      	beq.n	200286a4 <mbedtls_mpi_sub_mpi+0x2a>
200286c2:	f06f 000f 	mvn.w	r0, #15
200286c6:	e7ee      	b.n	200286a6 <mbedtls_mpi_sub_mpi+0x2c>

200286c8 <mbedtls_mpi_sub_int>:
200286c8:	b51f      	push	{r0, r1, r2, r3, r4, lr}
200286ca:	ea82 73e2 	eor.w	r3, r2, r2, asr #31
200286ce:	eba3 73e2 	sub.w	r3, r3, r2, asr #31
200286d2:	2a00      	cmp	r2, #0
200286d4:	9300      	str	r3, [sp, #0]
200286d6:	bfac      	ite	ge
200286d8:	2301      	movge	r3, #1
200286da:	f04f 33ff 	movlt.w	r3, #4294967295
200286de:	9301      	str	r3, [sp, #4]
200286e0:	2301      	movs	r3, #1
200286e2:	aa01      	add	r2, sp, #4
200286e4:	9302      	str	r3, [sp, #8]
200286e6:	f8cd d00c 	str.w	sp, [sp, #12]
200286ea:	f7ff ffc6 	bl	2002867a <mbedtls_mpi_sub_mpi>
200286ee:	b005      	add	sp, #20
200286f0:	f85d fb04 	ldr.w	pc, [sp], #4

200286f4 <mbedtls_mpi_mul_mpi>:
200286f4:	e92d 43f0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, lr}
200286f8:	2300      	movs	r3, #0
200286fa:	4615      	mov	r5, r2
200286fc:	2201      	movs	r2, #1
200286fe:	b087      	sub	sp, #28
20028700:	4288      	cmp	r0, r1
20028702:	4607      	mov	r7, r0
20028704:	460e      	mov	r6, r1
20028706:	e9cd 2300 	strd	r2, r3, [sp]
2002870a:	e9cd 3202 	strd	r3, r2, [sp, #8]
2002870e:	e9cd 3304 	strd	r3, r3, [sp, #16]
20028712:	d110      	bne.n	20028736 <mbedtls_mpi_mul_mpi+0x42>
20028714:	4668      	mov	r0, sp
20028716:	f7ff fc8d 	bl	20028034 <mbedtls_mpi_copy>
2002871a:	b158      	cbz	r0, 20028734 <mbedtls_mpi_mul_mpi+0x40>
2002871c:	f06f 090f 	mvn.w	r9, #15
20028720:	a803      	add	r0, sp, #12
20028722:	f7ff fc46 	bl	20027fb2 <mbedtls_mpi_free>
20028726:	4668      	mov	r0, sp
20028728:	f7ff fc43 	bl	20027fb2 <mbedtls_mpi_free>
2002872c:	4648      	mov	r0, r9
2002872e:	b007      	add	sp, #28
20028730:	e8bd 83f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, pc}
20028734:	466e      	mov	r6, sp
20028736:	42af      	cmp	r7, r5
20028738:	d106      	bne.n	20028748 <mbedtls_mpi_mul_mpi+0x54>
2002873a:	4639      	mov	r1, r7
2002873c:	a803      	add	r0, sp, #12
2002873e:	f7ff fc79 	bl	20028034 <mbedtls_mpi_copy>
20028742:	2800      	cmp	r0, #0
20028744:	d1ea      	bne.n	2002871c <mbedtls_mpi_mul_mpi+0x28>
20028746:	ad03      	add	r5, sp, #12
20028748:	f8d6 8004 	ldr.w	r8, [r6, #4]
2002874c:	f1b8 0f00 	cmp.w	r8, #0
20028750:	d116      	bne.n	20028780 <mbedtls_mpi_mul_mpi+0x8c>
20028752:	686c      	ldr	r4, [r5, #4]
20028754:	b9f4      	cbnz	r4, 20028794 <mbedtls_mpi_mul_mpi+0xa0>
20028756:	eb08 0104 	add.w	r1, r8, r4
2002875a:	4638      	mov	r0, r7
2002875c:	f7ff fc3e 	bl	20027fdc <mbedtls_mpi_grow>
20028760:	4601      	mov	r1, r0
20028762:	2800      	cmp	r0, #0
20028764:	d1da      	bne.n	2002871c <mbedtls_mpi_mul_mpi+0x28>
20028766:	4638      	mov	r0, r7
20028768:	f7ff fc8d 	bl	20028086 <mbedtls_mpi_lset>
2002876c:	4681      	mov	r9, r0
2002876e:	2800      	cmp	r0, #0
20028770:	d1d4      	bne.n	2002871c <mbedtls_mpi_mul_mpi+0x28>
20028772:	3c01      	subs	r4, #1
20028774:	d217      	bcs.n	200287a6 <mbedtls_mpi_mul_mpi+0xb2>
20028776:	6833      	ldr	r3, [r6, #0]
20028778:	682a      	ldr	r2, [r5, #0]
2002877a:	4353      	muls	r3, r2
2002877c:	603b      	str	r3, [r7, #0]
2002877e:	e7cf      	b.n	20028720 <mbedtls_mpi_mul_mpi+0x2c>
20028780:	68b3      	ldr	r3, [r6, #8]
20028782:	eb03 0388 	add.w	r3, r3, r8, lsl #2
20028786:	f853 3c04 	ldr.w	r3, [r3, #-4]
2002878a:	2b00      	cmp	r3, #0
2002878c:	d1e1      	bne.n	20028752 <mbedtls_mpi_mul_mpi+0x5e>
2002878e:	f108 38ff 	add.w	r8, r8, #4294967295
20028792:	e7db      	b.n	2002874c <mbedtls_mpi_mul_mpi+0x58>
20028794:	68ab      	ldr	r3, [r5, #8]
20028796:	eb03 0384 	add.w	r3, r3, r4, lsl #2
2002879a:	f853 3c04 	ldr.w	r3, [r3, #-4]
2002879e:	2b00      	cmp	r3, #0
200287a0:	d1d9      	bne.n	20028756 <mbedtls_mpi_mul_mpi+0x62>
200287a2:	3c01      	subs	r4, #1
200287a4:	e7d6      	b.n	20028754 <mbedtls_mpi_mul_mpi+0x60>
200287a6:	68ab      	ldr	r3, [r5, #8]
200287a8:	68ba      	ldr	r2, [r7, #8]
200287aa:	4640      	mov	r0, r8
200287ac:	f853 3024 	ldr.w	r3, [r3, r4, lsl #2]
200287b0:	68b1      	ldr	r1, [r6, #8]
200287b2:	eb02 0284 	add.w	r2, r2, r4, lsl #2
200287b6:	f7ff fa79 	bl	20027cac <mpi_mul_hlp>
200287ba:	e7da      	b.n	20028772 <mbedtls_mpi_mul_mpi+0x7e>

200287bc <mbedtls_mpi_mul_int>:
200287bc:	b51f      	push	{r0, r1, r2, r3, r4, lr}
200287be:	2301      	movs	r3, #1
200287c0:	9200      	str	r2, [sp, #0]
200287c2:	aa01      	add	r2, sp, #4
200287c4:	e9cd 3301 	strd	r3, r3, [sp, #4]
200287c8:	f8cd d00c 	str.w	sp, [sp, #12]
200287cc:	f7ff ff92 	bl	200286f4 <mbedtls_mpi_mul_mpi>
200287d0:	b005      	add	sp, #20
200287d2:	f85d fb04 	ldr.w	pc, [sp], #4

200287d6 <mbedtls_mpi_div_mpi>:
200287d6:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
200287da:	b09f      	sub	sp, #124	@ 0x7c
200287dc:	e9cd 1203 	strd	r1, r2, [sp, #12]
200287e0:	9005      	str	r0, [sp, #20]
200287e2:	2100      	movs	r1, #0
200287e4:	4618      	mov	r0, r3
200287e6:	9309      	str	r3, [sp, #36]	@ 0x24
200287e8:	f7ff fe75 	bl	200284d6 <mbedtls_mpi_cmp_int>
200287ec:	2800      	cmp	r0, #0
200287ee:	f000 81f3 	beq.w	20028bd8 <mbedtls_mpi_div_mpi+0x402>
200287f2:	2501      	movs	r5, #1
200287f4:	2400      	movs	r4, #0
200287f6:	9909      	ldr	r1, [sp, #36]	@ 0x24
200287f8:	9804      	ldr	r0, [sp, #16]
200287fa:	e9cd 5418 	strd	r5, r4, [sp, #96]	@ 0x60
200287fe:	e9cd 541b 	strd	r5, r4, [sp, #108]	@ 0x6c
20028802:	950f      	str	r5, [sp, #60]	@ 0x3c
20028804:	9512      	str	r5, [sp, #72]	@ 0x48
20028806:	9515      	str	r5, [sp, #84]	@ 0x54
20028808:	9416      	str	r4, [sp, #88]	@ 0x58
2002880a:	f7ff fd85 	bl	20028318 <mbedtls_mpi_cmp_abs>
2002880e:	3001      	adds	r0, #1
20028810:	d11f      	bne.n	20028852 <mbedtls_mpi_div_mpi+0x7c>
20028812:	9b05      	ldr	r3, [sp, #20]
20028814:	b933      	cbnz	r3, 20028824 <mbedtls_mpi_div_mpi+0x4e>
20028816:	9b03      	ldr	r3, [sp, #12]
20028818:	b9a3      	cbnz	r3, 20028844 <mbedtls_mpi_div_mpi+0x6e>
2002881a:	2100      	movs	r1, #0
2002881c:	4608      	mov	r0, r1
2002881e:	b01f      	add	sp, #124	@ 0x7c
20028820:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
20028824:	4621      	mov	r1, r4
20028826:	9805      	ldr	r0, [sp, #20]
20028828:	f7ff fc2d 	bl	20028086 <mbedtls_mpi_lset>
2002882c:	2800      	cmp	r0, #0
2002882e:	d0f2      	beq.n	20028816 <mbedtls_mpi_div_mpi+0x40>
20028830:	2400      	movs	r4, #0
20028832:	4625      	mov	r5, r4
20028834:	46a1      	mov	r9, r4
20028836:	46a0      	mov	r8, r4
20028838:	4626      	mov	r6, r4
2002883a:	4627      	mov	r7, r4
2002883c:	9402      	str	r4, [sp, #8]
2002883e:	f06f 010f 	mvn.w	r1, #15
20028842:	e0ef      	b.n	20028a24 <mbedtls_mpi_div_mpi+0x24e>
20028844:	e9dd 0103 	ldrd	r0, r1, [sp, #12]
20028848:	f7ff fbf4 	bl	20028034 <mbedtls_mpi_copy>
2002884c:	2800      	cmp	r0, #0
2002884e:	d1ef      	bne.n	20028830 <mbedtls_mpi_div_mpi+0x5a>
20028850:	e7e3      	b.n	2002881a <mbedtls_mpi_div_mpi+0x44>
20028852:	9904      	ldr	r1, [sp, #16]
20028854:	a80f      	add	r0, sp, #60	@ 0x3c
20028856:	e9cd 4410 	strd	r4, r4, [sp, #64]	@ 0x40
2002885a:	f7ff fbeb 	bl	20028034 <mbedtls_mpi_copy>
2002885e:	e9dd 7610 	ldrd	r7, r6, [sp, #64]	@ 0x40
20028862:	4682      	mov	sl, r0
20028864:	2800      	cmp	r0, #0
20028866:	f040 81a9 	bne.w	20028bbc <mbedtls_mpi_div_mpi+0x3e6>
2002886a:	e9cd 0013 	strd	r0, r0, [sp, #76]	@ 0x4c
2002886e:	9909      	ldr	r1, [sp, #36]	@ 0x24
20028870:	a812      	add	r0, sp, #72	@ 0x48
20028872:	f7ff fbdf 	bl	20028034 <mbedtls_mpi_copy>
20028876:	e9dd 8913 	ldrd	r8, r9, [sp, #76]	@ 0x4c
2002887a:	4604      	mov	r4, r0
2002887c:	2800      	cmp	r0, #0
2002887e:	f040 81a2 	bne.w	20028bc6 <mbedtls_mpi_div_mpi+0x3f0>
20028882:	9b04      	ldr	r3, [sp, #16]
20028884:	9017      	str	r0, [sp, #92]	@ 0x5c
20028886:	6859      	ldr	r1, [r3, #4]
20028888:	a815      	add	r0, sp, #84	@ 0x54
2002888a:	3102      	adds	r1, #2
2002888c:	9512      	str	r5, [sp, #72]	@ 0x48
2002888e:	950f      	str	r5, [sp, #60]	@ 0x3c
20028890:	f7ff fba4 	bl	20027fdc <mbedtls_mpi_grow>
20028894:	4605      	mov	r5, r0
20028896:	b118      	cbz	r0, 200288a0 <mbedtls_mpi_div_mpi+0xca>
20028898:	9b17      	ldr	r3, [sp, #92]	@ 0x5c
2002889a:	9302      	str	r3, [sp, #8]
2002889c:	4625      	mov	r5, r4
2002889e:	e7ce      	b.n	2002883e <mbedtls_mpi_div_mpi+0x68>
200288a0:	4601      	mov	r1, r0
200288a2:	a815      	add	r0, sp, #84	@ 0x54
200288a4:	f7ff fbef 	bl	20028086 <mbedtls_mpi_lset>
200288a8:	9b17      	ldr	r3, [sp, #92]	@ 0x5c
200288aa:	4604      	mov	r4, r0
200288ac:	9302      	str	r3, [sp, #8]
200288ae:	2800      	cmp	r0, #0
200288b0:	f040 818e 	bne.w	20028bd0 <mbedtls_mpi_div_mpi+0x3fa>
200288b4:	901a      	str	r0, [sp, #104]	@ 0x68
200288b6:	2102      	movs	r1, #2
200288b8:	a818      	add	r0, sp, #96	@ 0x60
200288ba:	f7ff fb8f 	bl	20027fdc <mbedtls_mpi_grow>
200288be:	9d1a      	ldr	r5, [sp, #104]	@ 0x68
200288c0:	2800      	cmp	r0, #0
200288c2:	d1bc      	bne.n	2002883e <mbedtls_mpi_div_mpi+0x68>
200288c4:	901d      	str	r0, [sp, #116]	@ 0x74
200288c6:	2103      	movs	r1, #3
200288c8:	a81b      	add	r0, sp, #108	@ 0x6c
200288ca:	f7ff fb87 	bl	20027fdc <mbedtls_mpi_grow>
200288ce:	9c1d      	ldr	r4, [sp, #116]	@ 0x74
200288d0:	4683      	mov	fp, r0
200288d2:	2800      	cmp	r0, #0
200288d4:	d1b3      	bne.n	2002883e <mbedtls_mpi_div_mpi+0x68>
200288d6:	a812      	add	r0, sp, #72	@ 0x48
200288d8:	f7ff fc09 	bl	200280ee <mbedtls_mpi_bitlen>
200288dc:	f000 001f 	and.w	r0, r0, #31
200288e0:	281f      	cmp	r0, #31
200288e2:	f000 808a 	beq.w	200289fa <mbedtls_mpi_div_mpi+0x224>
200288e6:	f1c0 031f 	rsb	r3, r0, #31
200288ea:	4619      	mov	r1, r3
200288ec:	a80f      	add	r0, sp, #60	@ 0x3c
200288ee:	9306      	str	r3, [sp, #24]
200288f0:	f7ff fc78 	bl	200281e4 <mbedtls_mpi_shift_l>
200288f4:	e9dd 7610 	ldrd	r7, r6, [sp, #64]	@ 0x40
200288f8:	2800      	cmp	r0, #0
200288fa:	d1a0      	bne.n	2002883e <mbedtls_mpi_div_mpi+0x68>
200288fc:	9906      	ldr	r1, [sp, #24]
200288fe:	a812      	add	r0, sp, #72	@ 0x48
20028900:	f7ff fc70 	bl	200281e4 <mbedtls_mpi_shift_l>
20028904:	e9dd 8913 	ldrd	r8, r9, [sp, #76]	@ 0x4c
20028908:	2800      	cmp	r0, #0
2002890a:	d198      	bne.n	2002883e <mbedtls_mpi_div_mpi+0x68>
2002890c:	46ba      	mov	sl, r7
2002890e:	f8cd 8020 	str.w	r8, [sp, #32]
20028912:	eba7 0b08 	sub.w	fp, r7, r8
20028916:	ea4f 134b 	mov.w	r3, fp, lsl #5
2002891a:	4619      	mov	r1, r3
2002891c:	a812      	add	r0, sp, #72	@ 0x48
2002891e:	e9cd 8913 	strd	r8, r9, [sp, #76]	@ 0x4c
20028922:	9301      	str	r3, [sp, #4]
20028924:	f7ff fc5e 	bl	200281e4 <mbedtls_mpi_shift_l>
20028928:	e9dd 8913 	ldrd	r8, r9, [sp, #76]	@ 0x4c
2002892c:	2800      	cmp	r0, #0
2002892e:	d186      	bne.n	2002883e <mbedtls_mpi_div_mpi+0x68>
20028930:	ea4f 038b 	mov.w	r3, fp, lsl #2
20028934:	930b      	str	r3, [sp, #44]	@ 0x2c
20028936:	9b02      	ldr	r3, [sp, #8]
20028938:	eb03 0b8b 	add.w	fp, r3, fp, lsl #2
2002893c:	a912      	add	r1, sp, #72	@ 0x48
2002893e:	a80f      	add	r0, sp, #60	@ 0x3c
20028940:	e9cd 7610 	strd	r7, r6, [sp, #64]	@ 0x40
20028944:	e9cd 8913 	strd	r8, r9, [sp, #76]	@ 0x4c
20028948:	f7ff fd84 	bl	20028454 <mbedtls_mpi_cmp_mpi>
2002894c:	2800      	cmp	r0, #0
2002894e:	da5a      	bge.n	20028a06 <mbedtls_mpi_div_mpi+0x230>
20028950:	9901      	ldr	r1, [sp, #4]
20028952:	a812      	add	r0, sp, #72	@ 0x48
20028954:	f7ff fc9f 	bl	20028296 <mbedtls_mpi_shift_r>
20028958:	e9dd 8913 	ldrd	r8, r9, [sp, #76]	@ 0x4c
2002895c:	2800      	cmp	r0, #0
2002895e:	f47f af6e 	bne.w	2002883e <mbedtls_mpi_div_mpi+0x68>
20028962:	f10a 33ff 	add.w	r3, sl, #4294967295
20028966:	9301      	str	r3, [sp, #4]
20028968:	9b08      	ldr	r3, [sp, #32]
2002896a:	9a02      	ldr	r2, [sp, #8]
2002896c:	3b01      	subs	r3, #1
2002896e:	9307      	str	r3, [sp, #28]
20028970:	eb09 0383 	add.w	r3, r9, r3, lsl #2
20028974:	930a      	str	r3, [sp, #40]	@ 0x28
20028976:	9b08      	ldr	r3, [sp, #32]
20028978:	f103 4380 	add.w	r3, r3, #1073741824	@ 0x40000000
2002897c:	3b02      	subs	r3, #2
2002897e:	eb09 0383 	add.w	r3, r9, r3, lsl #2
20028982:	930c      	str	r3, [sp, #48]	@ 0x30
20028984:	9b0b      	ldr	r3, [sp, #44]	@ 0x2c
20028986:	4413      	add	r3, r2
20028988:	469a      	mov	sl, r3
2002898a:	9b01      	ldr	r3, [sp, #4]
2002898c:	9a07      	ldr	r2, [sp, #28]
2002898e:	4293      	cmp	r3, r2
20028990:	d862      	bhi.n	20028a58 <mbedtls_mpi_div_mpi+0x282>
20028992:	9b05      	ldr	r3, [sp, #20]
20028994:	b16b      	cbz	r3, 200289b2 <mbedtls_mpi_div_mpi+0x1dc>
20028996:	4618      	mov	r0, r3
20028998:	a915      	add	r1, sp, #84	@ 0x54
2002899a:	f7ff fb4b 	bl	20028034 <mbedtls_mpi_copy>
2002899e:	2800      	cmp	r0, #0
200289a0:	f47f af4d 	bne.w	2002883e <mbedtls_mpi_div_mpi+0x68>
200289a4:	9b04      	ldr	r3, [sp, #16]
200289a6:	9a09      	ldr	r2, [sp, #36]	@ 0x24
200289a8:	681b      	ldr	r3, [r3, #0]
200289aa:	6812      	ldr	r2, [r2, #0]
200289ac:	4353      	muls	r3, r2
200289ae:	9a05      	ldr	r2, [sp, #20]
200289b0:	6013      	str	r3, [r2, #0]
200289b2:	9b03      	ldr	r3, [sp, #12]
200289b4:	2b00      	cmp	r3, #0
200289b6:	f000 810d 	beq.w	20028bd4 <mbedtls_mpi_div_mpi+0x3fe>
200289ba:	9906      	ldr	r1, [sp, #24]
200289bc:	a80f      	add	r0, sp, #60	@ 0x3c
200289be:	e9cd 7610 	strd	r7, r6, [sp, #64]	@ 0x40
200289c2:	f7ff fc68 	bl	20028296 <mbedtls_mpi_shift_r>
200289c6:	e9dd 7610 	ldrd	r7, r6, [sp, #64]	@ 0x40
200289ca:	2800      	cmp	r0, #0
200289cc:	f47f af37 	bne.w	2002883e <mbedtls_mpi_div_mpi+0x68>
200289d0:	9b04      	ldr	r3, [sp, #16]
200289d2:	a90f      	add	r1, sp, #60	@ 0x3c
200289d4:	681b      	ldr	r3, [r3, #0]
200289d6:	9803      	ldr	r0, [sp, #12]
200289d8:	930f      	str	r3, [sp, #60]	@ 0x3c
200289da:	f7ff fb2b 	bl	20028034 <mbedtls_mpi_copy>
200289de:	4601      	mov	r1, r0
200289e0:	2800      	cmp	r0, #0
200289e2:	f47f af2c 	bne.w	2002883e <mbedtls_mpi_div_mpi+0x68>
200289e6:	9001      	str	r0, [sp, #4]
200289e8:	9803      	ldr	r0, [sp, #12]
200289ea:	f7ff fd74 	bl	200284d6 <mbedtls_mpi_cmp_int>
200289ee:	9901      	ldr	r1, [sp, #4]
200289f0:	b9c0      	cbnz	r0, 20028a24 <mbedtls_mpi_div_mpi+0x24e>
200289f2:	2301      	movs	r3, #1
200289f4:	9a03      	ldr	r2, [sp, #12]
200289f6:	6013      	str	r3, [r2, #0]
200289f8:	e014      	b.n	20028a24 <mbedtls_mpi_div_mpi+0x24e>
200289fa:	46ba      	mov	sl, r7
200289fc:	f8cd 8020 	str.w	r8, [sp, #32]
20028a00:	f8cd b018 	str.w	fp, [sp, #24]
20028a04:	e785      	b.n	20028912 <mbedtls_mpi_div_mpi+0x13c>
20028a06:	f8db 2000 	ldr.w	r2, [fp]
20028a0a:	a90f      	add	r1, sp, #60	@ 0x3c
20028a0c:	3201      	adds	r2, #1
20028a0e:	4608      	mov	r0, r1
20028a10:	f8cb 2000 	str.w	r2, [fp]
20028a14:	aa12      	add	r2, sp, #72	@ 0x48
20028a16:	f7ff fe30 	bl	2002867a <mbedtls_mpi_sub_mpi>
20028a1a:	e9dd 7610 	ldrd	r7, r6, [sp, #64]	@ 0x40
20028a1e:	4601      	mov	r1, r0
20028a20:	2800      	cmp	r0, #0
20028a22:	d08b      	beq.n	2002893c <mbedtls_mpi_div_mpi+0x166>
20028a24:	a80f      	add	r0, sp, #60	@ 0x3c
20028a26:	9101      	str	r1, [sp, #4]
20028a28:	e9cd 7610 	strd	r7, r6, [sp, #64]	@ 0x40
20028a2c:	f7ff fac1 	bl	20027fb2 <mbedtls_mpi_free>
20028a30:	a812      	add	r0, sp, #72	@ 0x48
20028a32:	e9cd 8913 	strd	r8, r9, [sp, #76]	@ 0x4c
20028a36:	f7ff fabc 	bl	20027fb2 <mbedtls_mpi_free>
20028a3a:	9b02      	ldr	r3, [sp, #8]
20028a3c:	a815      	add	r0, sp, #84	@ 0x54
20028a3e:	9317      	str	r3, [sp, #92]	@ 0x5c
20028a40:	f7ff fab7 	bl	20027fb2 <mbedtls_mpi_free>
20028a44:	a818      	add	r0, sp, #96	@ 0x60
20028a46:	951a      	str	r5, [sp, #104]	@ 0x68
20028a48:	f7ff fab3 	bl	20027fb2 <mbedtls_mpi_free>
20028a4c:	a81b      	add	r0, sp, #108	@ 0x6c
20028a4e:	941d      	str	r4, [sp, #116]	@ 0x74
20028a50:	f7ff faaf 	bl	20027fb2 <mbedtls_mpi_free>
20028a54:	9901      	ldr	r1, [sp, #4]
20028a56:	e6e1      	b.n	2002881c <mbedtls_mpi_div_mpi+0x46>
20028a58:	9b01      	ldr	r3, [sp, #4]
20028a5a:	ea4f 0b83 	mov.w	fp, r3, lsl #2
20028a5e:	eb06 0383 	add.w	r3, r6, r3, lsl #2
20028a62:	930b      	str	r3, [sp, #44]	@ 0x2c
20028a64:	9b01      	ldr	r3, [sp, #4]
20028a66:	f1ab 0004 	sub.w	r0, fp, #4
20028a6a:	f856 1023 	ldr.w	r1, [r6, r3, lsl #2]
20028a6e:	9b0a      	ldr	r3, [sp, #40]	@ 0x28
20028a70:	681a      	ldr	r2, [r3, #0]
20028a72:	1833      	adds	r3, r6, r0
20028a74:	4291      	cmp	r1, r2
20028a76:	930d      	str	r3, [sp, #52]	@ 0x34
20028a78:	d255      	bcs.n	20028b26 <mbedtls_mpi_div_mpi+0x350>
20028a7a:	2300      	movs	r3, #0
20028a7c:	5830      	ldr	r0, [r6, r0]
20028a7e:	f001 fd87 	bl	2002a590 <__aeabi_uldivmod>
20028a82:	2900      	cmp	r1, #0
20028a84:	bf14      	ite	ne
20028a86:	f04f 33ff 	movne.w	r3, #4294967295
20028a8a:	4603      	moveq	r3, r0
20028a8c:	3301      	adds	r3, #1
20028a8e:	f1ab 0b08 	sub.w	fp, fp, #8
20028a92:	f84a 3c04 	str.w	r3, [sl, #-4]
20028a96:	44b3      	add	fp, r6
20028a98:	f85a 3c04 	ldr.w	r3, [sl, #-4]
20028a9c:	2100      	movs	r1, #0
20028a9e:	3b01      	subs	r3, #1
20028aa0:	f84a 3c04 	str.w	r3, [sl, #-4]
20028aa4:	a818      	add	r0, sp, #96	@ 0x60
20028aa6:	951a      	str	r5, [sp, #104]	@ 0x68
20028aa8:	f7ff faed 	bl	20028086 <mbedtls_mpi_lset>
20028aac:	9d1a      	ldr	r5, [sp, #104]	@ 0x68
20028aae:	2800      	cmp	r0, #0
20028ab0:	f47f aec5 	bne.w	2002883e <mbedtls_mpi_div_mpi+0x68>
20028ab4:	9b07      	ldr	r3, [sp, #28]
20028ab6:	2b00      	cmp	r3, #0
20028ab8:	d038      	beq.n	20028b2c <mbedtls_mpi_div_mpi+0x356>
20028aba:	9b0c      	ldr	r3, [sp, #48]	@ 0x30
20028abc:	681b      	ldr	r3, [r3, #0]
20028abe:	602b      	str	r3, [r5, #0]
20028ac0:	9b0a      	ldr	r3, [sp, #40]	@ 0x28
20028ac2:	a918      	add	r1, sp, #96	@ 0x60
20028ac4:	681b      	ldr	r3, [r3, #0]
20028ac6:	4608      	mov	r0, r1
20028ac8:	606b      	str	r3, [r5, #4]
20028aca:	f85a 2c04 	ldr.w	r2, [sl, #-4]
20028ace:	f7ff fe75 	bl	200287bc <mbedtls_mpi_mul_int>
20028ad2:	9d1a      	ldr	r5, [sp, #104]	@ 0x68
20028ad4:	4601      	mov	r1, r0
20028ad6:	2800      	cmp	r0, #0
20028ad8:	f47f aeb1 	bne.w	2002883e <mbedtls_mpi_div_mpi+0x68>
20028adc:	a81b      	add	r0, sp, #108	@ 0x6c
20028ade:	941d      	str	r4, [sp, #116]	@ 0x74
20028ae0:	f7ff fad1 	bl	20028086 <mbedtls_mpi_lset>
20028ae4:	9c1d      	ldr	r4, [sp, #116]	@ 0x74
20028ae6:	2800      	cmp	r0, #0
20028ae8:	f47f aea9 	bne.w	2002883e <mbedtls_mpi_div_mpi+0x68>
20028aec:	9b01      	ldr	r3, [sp, #4]
20028aee:	a91b      	add	r1, sp, #108	@ 0x6c
20028af0:	2b01      	cmp	r3, #1
20028af2:	bf18      	it	ne
20028af4:	f8db 0000 	ldrne.w	r0, [fp]
20028af8:	9b0d      	ldr	r3, [sp, #52]	@ 0x34
20028afa:	6020      	str	r0, [r4, #0]
20028afc:	681b      	ldr	r3, [r3, #0]
20028afe:	a818      	add	r0, sp, #96	@ 0x60
20028b00:	6063      	str	r3, [r4, #4]
20028b02:	9b0b      	ldr	r3, [sp, #44]	@ 0x2c
20028b04:	681b      	ldr	r3, [r3, #0]
20028b06:	60a3      	str	r3, [r4, #8]
20028b08:	f7ff fca4 	bl	20028454 <mbedtls_mpi_cmp_mpi>
20028b0c:	2800      	cmp	r0, #0
20028b0e:	dcc3      	bgt.n	20028a98 <mbedtls_mpi_div_mpi+0x2c2>
20028b10:	f85a 2c04 	ldr.w	r2, [sl, #-4]
20028b14:	a912      	add	r1, sp, #72	@ 0x48
20028b16:	a818      	add	r0, sp, #96	@ 0x60
20028b18:	e9cd 8913 	strd	r8, r9, [sp, #76]	@ 0x4c
20028b1c:	f7ff fe4e 	bl	200287bc <mbedtls_mpi_mul_int>
20028b20:	b130      	cbz	r0, 20028b30 <mbedtls_mpi_div_mpi+0x35a>
20028b22:	9d1a      	ldr	r5, [sp, #104]	@ 0x68
20028b24:	e68b      	b.n	2002883e <mbedtls_mpi_div_mpi+0x68>
20028b26:	f04f 33ff 	mov.w	r3, #4294967295
20028b2a:	e7af      	b.n	20028a8c <mbedtls_mpi_div_mpi+0x2b6>
20028b2c:	9b07      	ldr	r3, [sp, #28]
20028b2e:	e7c6      	b.n	20028abe <mbedtls_mpi_div_mpi+0x2e8>
20028b30:	f06f 0b1f 	mvn.w	fp, #31
20028b34:	9b08      	ldr	r3, [sp, #32]
20028b36:	a818      	add	r0, sp, #96	@ 0x60
20028b38:	fb0b fb03 	mul.w	fp, fp, r3
20028b3c:	9b01      	ldr	r3, [sp, #4]
20028b3e:	eb0b 1b43 	add.w	fp, fp, r3, lsl #5
20028b42:	4659      	mov	r1, fp
20028b44:	f7ff fb4e 	bl	200281e4 <mbedtls_mpi_shift_l>
20028b48:	9d1a      	ldr	r5, [sp, #104]	@ 0x68
20028b4a:	2800      	cmp	r0, #0
20028b4c:	f47f ae77 	bne.w	2002883e <mbedtls_mpi_div_mpi+0x68>
20028b50:	a90f      	add	r1, sp, #60	@ 0x3c
20028b52:	4608      	mov	r0, r1
20028b54:	aa18      	add	r2, sp, #96	@ 0x60
20028b56:	e9cd 7610 	strd	r7, r6, [sp, #64]	@ 0x40
20028b5a:	f7ff fd8e 	bl	2002867a <mbedtls_mpi_sub_mpi>
20028b5e:	e9dd 7610 	ldrd	r7, r6, [sp, #64]	@ 0x40
20028b62:	4601      	mov	r1, r0
20028b64:	2800      	cmp	r0, #0
20028b66:	f47f af5d 	bne.w	20028a24 <mbedtls_mpi_div_mpi+0x24e>
20028b6a:	a80f      	add	r0, sp, #60	@ 0x3c
20028b6c:	f7ff fcb3 	bl	200284d6 <mbedtls_mpi_cmp_int>
20028b70:	2800      	cmp	r0, #0
20028b72:	da1d      	bge.n	20028bb0 <mbedtls_mpi_div_mpi+0x3da>
20028b74:	a912      	add	r1, sp, #72	@ 0x48
20028b76:	a818      	add	r0, sp, #96	@ 0x60
20028b78:	f7ff fa5c 	bl	20028034 <mbedtls_mpi_copy>
20028b7c:	2800      	cmp	r0, #0
20028b7e:	d1d0      	bne.n	20028b22 <mbedtls_mpi_div_mpi+0x34c>
20028b80:	4659      	mov	r1, fp
20028b82:	a818      	add	r0, sp, #96	@ 0x60
20028b84:	f7ff fb2e 	bl	200281e4 <mbedtls_mpi_shift_l>
20028b88:	9d1a      	ldr	r5, [sp, #104]	@ 0x68
20028b8a:	2800      	cmp	r0, #0
20028b8c:	f47f ae57 	bne.w	2002883e <mbedtls_mpi_div_mpi+0x68>
20028b90:	a90f      	add	r1, sp, #60	@ 0x3c
20028b92:	4608      	mov	r0, r1
20028b94:	aa18      	add	r2, sp, #96	@ 0x60
20028b96:	f7ff fd4a 	bl	2002862e <mbedtls_mpi_add_mpi>
20028b9a:	e9dd 7610 	ldrd	r7, r6, [sp, #64]	@ 0x40
20028b9e:	4601      	mov	r1, r0
20028ba0:	2800      	cmp	r0, #0
20028ba2:	f47f af3f 	bne.w	20028a24 <mbedtls_mpi_div_mpi+0x24e>
20028ba6:	f85a 3c04 	ldr.w	r3, [sl, #-4]
20028baa:	3b01      	subs	r3, #1
20028bac:	f84a 3c04 	str.w	r3, [sl, #-4]
20028bb0:	9b01      	ldr	r3, [sp, #4]
20028bb2:	f1aa 0a04 	sub.w	sl, sl, #4
20028bb6:	3b01      	subs	r3, #1
20028bb8:	9301      	str	r3, [sp, #4]
20028bba:	e6e6      	b.n	2002898a <mbedtls_mpi_div_mpi+0x1b4>
20028bbc:	4625      	mov	r5, r4
20028bbe:	46a1      	mov	r9, r4
20028bc0:	46a0      	mov	r8, r4
20028bc2:	9402      	str	r4, [sp, #8]
20028bc4:	e63b      	b.n	2002883e <mbedtls_mpi_div_mpi+0x68>
20028bc6:	4654      	mov	r4, sl
20028bc8:	4655      	mov	r5, sl
20028bca:	f8cd a008 	str.w	sl, [sp, #8]
20028bce:	e636      	b.n	2002883e <mbedtls_mpi_div_mpi+0x68>
20028bd0:	462c      	mov	r4, r5
20028bd2:	e663      	b.n	2002889c <mbedtls_mpi_div_mpi+0xc6>
20028bd4:	9903      	ldr	r1, [sp, #12]
20028bd6:	e725      	b.n	20028a24 <mbedtls_mpi_div_mpi+0x24e>
20028bd8:	f06f 010b 	mvn.w	r1, #11
20028bdc:	e61e      	b.n	2002881c <mbedtls_mpi_div_mpi+0x46>

20028bde <mbedtls_mpi_mod_mpi>:
20028bde:	b570      	push	{r4, r5, r6, lr}
20028be0:	4604      	mov	r4, r0
20028be2:	460d      	mov	r5, r1
20028be4:	4610      	mov	r0, r2
20028be6:	2100      	movs	r1, #0
20028be8:	4616      	mov	r6, r2
20028bea:	f7ff fc74 	bl	200284d6 <mbedtls_mpi_cmp_int>
20028bee:	2800      	cmp	r0, #0
20028bf0:	db24      	blt.n	20028c3c <mbedtls_mpi_mod_mpi+0x5e>
20028bf2:	462a      	mov	r2, r5
20028bf4:	4633      	mov	r3, r6
20028bf6:	4621      	mov	r1, r4
20028bf8:	2000      	movs	r0, #0
20028bfa:	f7ff fdec 	bl	200287d6 <mbedtls_mpi_div_mpi>
20028bfe:	4605      	mov	r5, r0
20028c00:	b138      	cbz	r0, 20028c12 <mbedtls_mpi_mod_mpi+0x34>
20028c02:	4628      	mov	r0, r5
20028c04:	bd70      	pop	{r4, r5, r6, pc}
20028c06:	4632      	mov	r2, r6
20028c08:	4621      	mov	r1, r4
20028c0a:	4620      	mov	r0, r4
20028c0c:	f7ff fd0f 	bl	2002862e <mbedtls_mpi_add_mpi>
20028c10:	b990      	cbnz	r0, 20028c38 <mbedtls_mpi_mod_mpi+0x5a>
20028c12:	2100      	movs	r1, #0
20028c14:	4620      	mov	r0, r4
20028c16:	f7ff fc5e 	bl	200284d6 <mbedtls_mpi_cmp_int>
20028c1a:	2800      	cmp	r0, #0
20028c1c:	dbf3      	blt.n	20028c06 <mbedtls_mpi_mod_mpi+0x28>
20028c1e:	4631      	mov	r1, r6
20028c20:	4620      	mov	r0, r4
20028c22:	f7ff fc17 	bl	20028454 <mbedtls_mpi_cmp_mpi>
20028c26:	2800      	cmp	r0, #0
20028c28:	dbeb      	blt.n	20028c02 <mbedtls_mpi_mod_mpi+0x24>
20028c2a:	4632      	mov	r2, r6
20028c2c:	4621      	mov	r1, r4
20028c2e:	4620      	mov	r0, r4
20028c30:	f7ff fd23 	bl	2002867a <mbedtls_mpi_sub_mpi>
20028c34:	2800      	cmp	r0, #0
20028c36:	d0f2      	beq.n	20028c1e <mbedtls_mpi_mod_mpi+0x40>
20028c38:	4605      	mov	r5, r0
20028c3a:	e7e2      	b.n	20028c02 <mbedtls_mpi_mod_mpi+0x24>
20028c3c:	f06f 0509 	mvn.w	r5, #9
20028c40:	e7df      	b.n	20028c02 <mbedtls_mpi_mod_mpi+0x24>

20028c42 <mbedtls_mpi_exp_mod>:
20028c42:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
20028c46:	4605      	mov	r5, r0
20028c48:	f2ad 6d54 	subw	sp, sp, #1620	@ 0x654
20028c4c:	4688      	mov	r8, r1
20028c4e:	4618      	mov	r0, r3
20028c50:	2100      	movs	r1, #0
20028c52:	461c      	mov	r4, r3
20028c54:	9203      	str	r2, [sp, #12]
20028c56:	f7ff fc3e 	bl	200284d6 <mbedtls_mpi_cmp_int>
20028c5a:	2800      	cmp	r0, #0
20028c5c:	f2c0 8202 	blt.w	20029064 <mbedtls_mpi_exp_mod+0x422>
20028c60:	68a3      	ldr	r3, [r4, #8]
20028c62:	681f      	ldr	r7, [r3, #0]
20028c64:	f017 0301 	ands.w	r3, r7, #1
20028c68:	9305      	str	r3, [sp, #20]
20028c6a:	f000 81fb 	beq.w	20029064 <mbedtls_mpi_exp_mod+0x422>
20028c6e:	2100      	movs	r1, #0
20028c70:	9803      	ldr	r0, [sp, #12]
20028c72:	f7ff fc30 	bl	200284d6 <mbedtls_mpi_cmp_int>
20028c76:	2800      	cmp	r0, #0
20028c78:	f2c0 81f4 	blt.w	20029064 <mbedtls_mpi_exp_mod+0x422>
20028c7c:	2100      	movs	r1, #0
20028c7e:	2301      	movs	r3, #1
20028c80:	f44f 62c0 	mov.w	r2, #1536	@ 0x600
20028c84:	a814      	add	r0, sp, #80	@ 0x50
20028c86:	e9cd 3108 	strd	r3, r1, [sp, #32]
20028c8a:	e9cd 130a 	strd	r1, r3, [sp, #40]	@ 0x28
20028c8e:	e9cd 110c 	strd	r1, r1, [sp, #48]	@ 0x30
20028c92:	e9cd 310e 	strd	r3, r1, [sp, #56]	@ 0x38
20028c96:	9110      	str	r1, [sp, #64]	@ 0x40
20028c98:	f001 ff1c 	bl	2002aad4 <memset>
20028c9c:	9803      	ldr	r0, [sp, #12]
20028c9e:	f7ff fa26 	bl	200280ee <mbedtls_mpi_bitlen>
20028ca2:	f5b0 7f28 	cmp.w	r0, #672	@ 0x2a0
20028ca6:	d233      	bcs.n	20028d10 <mbedtls_mpi_exp_mod+0xce>
20028ca8:	28ef      	cmp	r0, #239	@ 0xef
20028caa:	d833      	bhi.n	20028d14 <mbedtls_mpi_exp_mod+0xd2>
20028cac:	284f      	cmp	r0, #79	@ 0x4f
20028cae:	d833      	bhi.n	20028d18 <mbedtls_mpi_exp_mod+0xd6>
20028cb0:	9b05      	ldr	r3, [sp, #20]
20028cb2:	2818      	cmp	r0, #24
20028cb4:	bf34      	ite	cc
20028cb6:	461e      	movcc	r6, r3
20028cb8:	2603      	movcs	r6, #3
20028cba:	6863      	ldr	r3, [r4, #4]
20028cbc:	4628      	mov	r0, r5
20028cbe:	f103 0901 	add.w	r9, r3, #1
20028cc2:	4649      	mov	r1, r9
20028cc4:	f7ff f98a 	bl	20027fdc <mbedtls_mpi_grow>
20028cc8:	b340      	cbz	r0, 20028d1c <mbedtls_mpi_exp_mod+0xda>
20028cca:	f06f 090f 	mvn.w	r9, #15
20028cce:	2301      	movs	r3, #1
20028cd0:	1e74      	subs	r4, r6, #1
20028cd2:	fa03 f506 	lsl.w	r5, r3, r6
20028cd6:	260c      	movs	r6, #12
20028cd8:	fa03 f404 	lsl.w	r4, r3, r4
20028cdc:	af14      	add	r7, sp, #80	@ 0x50
20028cde:	42a5      	cmp	r5, r4
20028ce0:	f200 81ba 	bhi.w	20029058 <mbedtls_mpi_exp_mod+0x416>
20028ce4:	a817      	add	r0, sp, #92	@ 0x5c
20028ce6:	f7ff f964 	bl	20027fb2 <mbedtls_mpi_free>
20028cea:	a80b      	add	r0, sp, #44	@ 0x2c
20028cec:	f7ff f961 	bl	20027fb2 <mbedtls_mpi_free>
20028cf0:	a80e      	add	r0, sp, #56	@ 0x38
20028cf2:	f7ff f95e 	bl	20027fb2 <mbedtls_mpi_free>
20028cf6:	f8dd 3678 	ldr.w	r3, [sp, #1656]	@ 0x678
20028cfa:	b10b      	cbz	r3, 20028d00 <mbedtls_mpi_exp_mod+0xbe>
20028cfc:	689b      	ldr	r3, [r3, #8]
20028cfe:	b913      	cbnz	r3, 20028d06 <mbedtls_mpi_exp_mod+0xc4>
20028d00:	a808      	add	r0, sp, #32
20028d02:	f7ff f956 	bl	20027fb2 <mbedtls_mpi_free>
20028d06:	4648      	mov	r0, r9
20028d08:	f20d 6d54 	addw	sp, sp, #1620	@ 0x654
20028d0c:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
20028d10:	2606      	movs	r6, #6
20028d12:	e7d2      	b.n	20028cba <mbedtls_mpi_exp_mod+0x78>
20028d14:	2605      	movs	r6, #5
20028d16:	e7d0      	b.n	20028cba <mbedtls_mpi_exp_mod+0x78>
20028d18:	2604      	movs	r6, #4
20028d1a:	e7ce      	b.n	20028cba <mbedtls_mpi_exp_mod+0x78>
20028d1c:	4649      	mov	r1, r9
20028d1e:	a817      	add	r0, sp, #92	@ 0x5c
20028d20:	f7ff f95c 	bl	20027fdc <mbedtls_mpi_grow>
20028d24:	2800      	cmp	r0, #0
20028d26:	d1d0      	bne.n	20028cca <mbedtls_mpi_exp_mod+0x88>
20028d28:	ea4f 0149 	mov.w	r1, r9, lsl #1
20028d2c:	a80b      	add	r0, sp, #44	@ 0x2c
20028d2e:	f7ff f955 	bl	20027fdc <mbedtls_mpi_grow>
20028d32:	2800      	cmp	r0, #0
20028d34:	d1c9      	bne.n	20028cca <mbedtls_mpi_exp_mod+0x88>
20028d36:	f8d8 3000 	ldr.w	r3, [r8]
20028d3a:	9304      	str	r3, [sp, #16]
20028d3c:	3301      	adds	r3, #1
20028d3e:	d109      	bne.n	20028d54 <mbedtls_mpi_exp_mod+0x112>
20028d40:	4641      	mov	r1, r8
20028d42:	a80e      	add	r0, sp, #56	@ 0x38
20028d44:	f7ff f976 	bl	20028034 <mbedtls_mpi_copy>
20028d48:	2800      	cmp	r0, #0
20028d4a:	d1be      	bne.n	20028cca <mbedtls_mpi_exp_mod+0x88>
20028d4c:	2301      	movs	r3, #1
20028d4e:	f10d 0838 	add.w	r8, sp, #56	@ 0x38
20028d52:	930e      	str	r3, [sp, #56]	@ 0x38
20028d54:	f8dd 3678 	ldr.w	r3, [sp, #1656]	@ 0x678
20028d58:	b11b      	cbz	r3, 20028d62 <mbedtls_mpi_exp_mod+0x120>
20028d5a:	689b      	ldr	r3, [r3, #8]
20028d5c:	2b00      	cmp	r3, #0
20028d5e:	f040 80ab 	bne.w	20028eb8 <mbedtls_mpi_exp_mod+0x276>
20028d62:	2101      	movs	r1, #1
20028d64:	a808      	add	r0, sp, #32
20028d66:	f7ff f98e 	bl	20028086 <mbedtls_mpi_lset>
20028d6a:	2800      	cmp	r0, #0
20028d6c:	d1ad      	bne.n	20028cca <mbedtls_mpi_exp_mod+0x88>
20028d6e:	6861      	ldr	r1, [r4, #4]
20028d70:	a808      	add	r0, sp, #32
20028d72:	0189      	lsls	r1, r1, #6
20028d74:	f7ff fa36 	bl	200281e4 <mbedtls_mpi_shift_l>
20028d78:	2800      	cmp	r0, #0
20028d7a:	d1a6      	bne.n	20028cca <mbedtls_mpi_exp_mod+0x88>
20028d7c:	a908      	add	r1, sp, #32
20028d7e:	4622      	mov	r2, r4
20028d80:	4608      	mov	r0, r1
20028d82:	f7ff ff2c 	bl	20028bde <mbedtls_mpi_mod_mpi>
20028d86:	4681      	mov	r9, r0
20028d88:	2800      	cmp	r0, #0
20028d8a:	d1a0      	bne.n	20028cce <mbedtls_mpi_exp_mod+0x8c>
20028d8c:	f8dd 3678 	ldr.w	r3, [sp, #1656]	@ 0x678
20028d90:	b13b      	cbz	r3, 20028da2 <mbedtls_mpi_exp_mod+0x160>
20028d92:	f8dd 2678 	ldr.w	r2, [sp, #1656]	@ 0x678
20028d96:	ab08      	add	r3, sp, #32
20028d98:	cb03      	ldmia	r3!, {r0, r1}
20028d9a:	6010      	str	r0, [r2, #0]
20028d9c:	6818      	ldr	r0, [r3, #0]
20028d9e:	6051      	str	r1, [r2, #4]
20028da0:	6090      	str	r0, [r2, #8]
20028da2:	4621      	mov	r1, r4
20028da4:	4640      	mov	r0, r8
20028da6:	f7ff fb55 	bl	20028454 <mbedtls_mpi_cmp_mpi>
20028daa:	2800      	cmp	r0, #0
20028dac:	f2c0 808d 	blt.w	20028eca <mbedtls_mpi_exp_mod+0x288>
20028db0:	4622      	mov	r2, r4
20028db2:	4641      	mov	r1, r8
20028db4:	a817      	add	r0, sp, #92	@ 0x5c
20028db6:	f7ff ff12 	bl	20028bde <mbedtls_mpi_mod_mpi>
20028dba:	4681      	mov	r9, r0
20028dbc:	2800      	cmp	r0, #0
20028dbe:	d186      	bne.n	20028cce <mbedtls_mpi_exp_mod+0x8c>
20028dc0:	1cba      	adds	r2, r7, #2
20028dc2:	0052      	lsls	r2, r2, #1
20028dc4:	f002 0208 	and.w	r2, r2, #8
20028dc8:	443a      	add	r2, r7
20028dca:	fb02 f307 	mul.w	r3, r2, r7
20028dce:	f1c3 0302 	rsb	r3, r3, #2
20028dd2:	4353      	muls	r3, r2
20028dd4:	fb03 f207 	mul.w	r2, r3, r7
20028dd8:	f1c2 0202 	rsb	r2, r2, #2
20028ddc:	4353      	muls	r3, r2
20028dde:	435f      	muls	r7, r3
20028de0:	3f02      	subs	r7, #2
20028de2:	437b      	muls	r3, r7
20028de4:	f10d 0b2c 	add.w	fp, sp, #44	@ 0x2c
20028de8:	4622      	mov	r2, r4
20028dea:	f8cd b000 	str.w	fp, [sp]
20028dee:	a908      	add	r1, sp, #32
20028df0:	a817      	add	r0, sp, #92	@ 0x5c
20028df2:	9302      	str	r3, [sp, #8]
20028df4:	f7ff fac4 	bl	20028380 <mpi_montmul>
20028df8:	2800      	cmp	r0, #0
20028dfa:	f040 80e4 	bne.w	20028fc6 <mbedtls_mpi_exp_mod+0x384>
20028dfe:	4628      	mov	r0, r5
20028e00:	a908      	add	r1, sp, #32
20028e02:	f7ff f917 	bl	20028034 <mbedtls_mpi_copy>
20028e06:	2800      	cmp	r0, #0
20028e08:	f47f af5f 	bne.w	20028cca <mbedtls_mpi_exp_mod+0x88>
20028e0c:	2301      	movs	r3, #1
20028e0e:	aa07      	add	r2, sp, #28
20028e10:	e9cd 3311 	strd	r3, r3, [sp, #68]	@ 0x44
20028e14:	9307      	str	r3, [sp, #28]
20028e16:	9213      	str	r2, [sp, #76]	@ 0x4c
20028e18:	4628      	mov	r0, r5
20028e1a:	4622      	mov	r2, r4
20028e1c:	9b02      	ldr	r3, [sp, #8]
20028e1e:	f8cd b000 	str.w	fp, [sp]
20028e22:	a911      	add	r1, sp, #68	@ 0x44
20028e24:	f7ff faac 	bl	20028380 <mpi_montmul>
20028e28:	2800      	cmp	r0, #0
20028e2a:	f040 80cc 	bne.w	20028fc6 <mbedtls_mpi_exp_mod+0x384>
20028e2e:	2e01      	cmp	r6, #1
20028e30:	d153      	bne.n	20028eda <mbedtls_mpi_exp_mod+0x298>
20028e32:	f04f 0900 	mov.w	r9, #0
20028e36:	464f      	mov	r7, r9
20028e38:	46ca      	mov	sl, r9
20028e3a:	46c8      	mov	r8, r9
20028e3c:	9b03      	ldr	r3, [sp, #12]
20028e3e:	f8d3 b004 	ldr.w	fp, [r3, #4]
20028e42:	f1ba 0f00 	cmp.w	sl, #0
20028e46:	f040 80a1 	bne.w	20028f8c <mbedtls_mpi_exp_mod+0x34a>
20028e4a:	f1bb 0f00 	cmp.w	fp, #0
20028e4e:	f040 8099 	bne.w	20028f84 <mbedtls_mpi_exp_mod+0x342>
20028e52:	f04f 0a01 	mov.w	sl, #1
20028e56:	f10d 092c 	add.w	r9, sp, #44	@ 0x2c
20028e5a:	fa0a fa06 	lsl.w	sl, sl, r6
20028e5e:	45bb      	cmp	fp, r7
20028e60:	f040 80dd 	bne.w	2002901e <mbedtls_mpi_exp_mod+0x3dc>
20028e64:	2301      	movs	r3, #1
20028e66:	aa07      	add	r2, sp, #28
20028e68:	e9cd 3311 	strd	r3, r3, [sp, #68]	@ 0x44
20028e6c:	9307      	str	r3, [sp, #28]
20028e6e:	9213      	str	r2, [sp, #76]	@ 0x4c
20028e70:	f8cd 9000 	str.w	r9, [sp]
20028e74:	4622      	mov	r2, r4
20028e76:	4628      	mov	r0, r5
20028e78:	9b02      	ldr	r3, [sp, #8]
20028e7a:	a911      	add	r1, sp, #68	@ 0x44
20028e7c:	f7ff fa80 	bl	20028380 <mpi_montmul>
20028e80:	4681      	mov	r9, r0
20028e82:	2800      	cmp	r0, #0
20028e84:	f040 809f 	bne.w	20028fc6 <mbedtls_mpi_exp_mod+0x384>
20028e88:	9b04      	ldr	r3, [sp, #16]
20028e8a:	3301      	adds	r3, #1
20028e8c:	f47f af1f 	bne.w	20028cce <mbedtls_mpi_exp_mod+0x8c>
20028e90:	9b03      	ldr	r3, [sp, #12]
20028e92:	685b      	ldr	r3, [r3, #4]
20028e94:	2b00      	cmp	r3, #0
20028e96:	f43f af1a 	beq.w	20028cce <mbedtls_mpi_exp_mod+0x8c>
20028e9a:	9b03      	ldr	r3, [sp, #12]
20028e9c:	689b      	ldr	r3, [r3, #8]
20028e9e:	681b      	ldr	r3, [r3, #0]
20028ea0:	07db      	lsls	r3, r3, #31
20028ea2:	f57f af14 	bpl.w	20028cce <mbedtls_mpi_exp_mod+0x8c>
20028ea6:	9b04      	ldr	r3, [sp, #16]
20028ea8:	462a      	mov	r2, r5
20028eaa:	4621      	mov	r1, r4
20028eac:	4628      	mov	r0, r5
20028eae:	602b      	str	r3, [r5, #0]
20028eb0:	f7ff fbbd 	bl	2002862e <mbedtls_mpi_add_mpi>
20028eb4:	4681      	mov	r9, r0
20028eb6:	e70a      	b.n	20028cce <mbedtls_mpi_exp_mod+0x8c>
20028eb8:	f8dd 2678 	ldr.w	r2, [sp, #1656]	@ 0x678
20028ebc:	ab08      	add	r3, sp, #32
20028ebe:	6810      	ldr	r0, [r2, #0]
20028ec0:	6851      	ldr	r1, [r2, #4]
20028ec2:	c303      	stmia	r3!, {r0, r1}
20028ec4:	6890      	ldr	r0, [r2, #8]
20028ec6:	6018      	str	r0, [r3, #0]
20028ec8:	e76b      	b.n	20028da2 <mbedtls_mpi_exp_mod+0x160>
20028eca:	4641      	mov	r1, r8
20028ecc:	a817      	add	r0, sp, #92	@ 0x5c
20028ece:	f7ff f8b1 	bl	20028034 <mbedtls_mpi_copy>
20028ed2:	2800      	cmp	r0, #0
20028ed4:	f43f af74 	beq.w	20028dc0 <mbedtls_mpi_exp_mod+0x17e>
20028ed8:	e6f7      	b.n	20028cca <mbedtls_mpi_exp_mod+0x88>
20028eda:	f04f 0a0c 	mov.w	sl, #12
20028ede:	1e77      	subs	r7, r6, #1
20028ee0:	6861      	ldr	r1, [r4, #4]
20028ee2:	fa0a fa07 	lsl.w	sl, sl, r7
20028ee6:	f10d 0950 	add.w	r9, sp, #80	@ 0x50
20028eea:	44d1      	add	r9, sl
20028eec:	4648      	mov	r0, r9
20028eee:	3101      	adds	r1, #1
20028ef0:	f7ff f874 	bl	20027fdc <mbedtls_mpi_grow>
20028ef4:	2800      	cmp	r0, #0
20028ef6:	f47f aee8 	bne.w	20028cca <mbedtls_mpi_exp_mod+0x88>
20028efa:	4648      	mov	r0, r9
20028efc:	a917      	add	r1, sp, #92	@ 0x5c
20028efe:	f7ff f899 	bl	20028034 <mbedtls_mpi_copy>
20028f02:	2800      	cmp	r0, #0
20028f04:	f47f aee1 	bne.w	20028cca <mbedtls_mpi_exp_mod+0x88>
20028f08:	4680      	mov	r8, r0
20028f0a:	4622      	mov	r2, r4
20028f0c:	4649      	mov	r1, r9
20028f0e:	4648      	mov	r0, r9
20028f10:	9b02      	ldr	r3, [sp, #8]
20028f12:	f8cd b000 	str.w	fp, [sp]
20028f16:	f7ff fa33 	bl	20028380 <mpi_montmul>
20028f1a:	2800      	cmp	r0, #0
20028f1c:	d153      	bne.n	20028fc6 <mbedtls_mpi_exp_mod+0x384>
20028f1e:	f108 0801 	add.w	r8, r8, #1
20028f22:	45b8      	cmp	r8, r7
20028f24:	d3f1      	bcc.n	20028f0a <mbedtls_mpi_exp_mod+0x2c8>
20028f26:	f04f 0801 	mov.w	r8, #1
20028f2a:	f10d 0b50 	add.w	fp, sp, #80	@ 0x50
20028f2e:	fa08 f707 	lsl.w	r7, r8, r7
20028f32:	4447      	add	r7, r8
20028f34:	44d3      	add	fp, sl
20028f36:	fa08 f806 	lsl.w	r8, r8, r6
20028f3a:	f10d 0a2c 	add.w	sl, sp, #44	@ 0x2c
20028f3e:	45b8      	cmp	r8, r7
20028f40:	f67f af77 	bls.w	20028e32 <mbedtls_mpi_exp_mod+0x1f0>
20028f44:	6861      	ldr	r1, [r4, #4]
20028f46:	f10b 090c 	add.w	r9, fp, #12
20028f4a:	4648      	mov	r0, r9
20028f4c:	3101      	adds	r1, #1
20028f4e:	f7ff f845 	bl	20027fdc <mbedtls_mpi_grow>
20028f52:	2800      	cmp	r0, #0
20028f54:	f47f aeb9 	bne.w	20028cca <mbedtls_mpi_exp_mod+0x88>
20028f58:	4659      	mov	r1, fp
20028f5a:	4648      	mov	r0, r9
20028f5c:	f7ff f86a 	bl	20028034 <mbedtls_mpi_copy>
20028f60:	2800      	cmp	r0, #0
20028f62:	f47f aeb2 	bne.w	20028cca <mbedtls_mpi_exp_mod+0x88>
20028f66:	4622      	mov	r2, r4
20028f68:	4648      	mov	r0, r9
20028f6a:	9b02      	ldr	r3, [sp, #8]
20028f6c:	f8cd a000 	str.w	sl, [sp]
20028f70:	a917      	add	r1, sp, #92	@ 0x5c
20028f72:	f7ff fa05 	bl	20028380 <mpi_montmul>
20028f76:	bb30      	cbnz	r0, 20028fc6 <mbedtls_mpi_exp_mod+0x384>
20028f78:	46cb      	mov	fp, r9
20028f7a:	3701      	adds	r7, #1
20028f7c:	e7df      	b.n	20028f3e <mbedtls_mpi_exp_mod+0x2fc>
20028f7e:	f04f 0902 	mov.w	r9, #2
20028f82:	e75e      	b.n	20028e42 <mbedtls_mpi_exp_mod+0x200>
20028f84:	f04f 0a20 	mov.w	sl, #32
20028f88:	f10b 3bff 	add.w	fp, fp, #4294967295
20028f8c:	9b03      	ldr	r3, [sp, #12]
20028f8e:	f10a 3aff 	add.w	sl, sl, #4294967295
20028f92:	689b      	ldr	r3, [r3, #8]
20028f94:	f853 302b 	ldr.w	r3, [r3, fp, lsl #2]
20028f98:	fa23 f30a 	lsr.w	r3, r3, sl
20028f9c:	f013 0301 	ands.w	r3, r3, #1
20028fa0:	d114      	bne.n	20028fcc <mbedtls_mpi_exp_mod+0x38a>
20028fa2:	f1b9 0f00 	cmp.w	r9, #0
20028fa6:	f43f af4c 	beq.w	20028e42 <mbedtls_mpi_exp_mod+0x200>
20028faa:	f1b9 0f01 	cmp.w	r9, #1
20028fae:	d10d      	bne.n	20028fcc <mbedtls_mpi_exp_mod+0x38a>
20028fb0:	ab0b      	add	r3, sp, #44	@ 0x2c
20028fb2:	9300      	str	r3, [sp, #0]
20028fb4:	4622      	mov	r2, r4
20028fb6:	4629      	mov	r1, r5
20028fb8:	4628      	mov	r0, r5
20028fba:	9b02      	ldr	r3, [sp, #8]
20028fbc:	f7ff f9e0 	bl	20028380 <mpi_montmul>
20028fc0:	2800      	cmp	r0, #0
20028fc2:	f43f af3e 	beq.w	20028e42 <mbedtls_mpi_exp_mod+0x200>
20028fc6:	f06f 0903 	mvn.w	r9, #3
20028fca:	e680      	b.n	20028cce <mbedtls_mpi_exp_mod+0x8c>
20028fcc:	3701      	adds	r7, #1
20028fce:	1bf2      	subs	r2, r6, r7
20028fd0:	4093      	lsls	r3, r2
20028fd2:	42be      	cmp	r6, r7
20028fd4:	ea48 0803 	orr.w	r8, r8, r3
20028fd8:	d1d1      	bne.n	20028f7e <mbedtls_mpi_exp_mod+0x33c>
20028fda:	f04f 0900 	mov.w	r9, #0
20028fde:	ab0b      	add	r3, sp, #44	@ 0x2c
20028fe0:	9300      	str	r3, [sp, #0]
20028fe2:	4622      	mov	r2, r4
20028fe4:	4629      	mov	r1, r5
20028fe6:	4628      	mov	r0, r5
20028fe8:	9b02      	ldr	r3, [sp, #8]
20028fea:	f7ff f9c9 	bl	20028380 <mpi_montmul>
20028fee:	2800      	cmp	r0, #0
20028ff0:	d1e9      	bne.n	20028fc6 <mbedtls_mpi_exp_mod+0x384>
20028ff2:	f109 0901 	add.w	r9, r9, #1
20028ff6:	454f      	cmp	r7, r9
20028ff8:	d8f1      	bhi.n	20028fde <mbedtls_mpi_exp_mod+0x39c>
20028ffa:	200c      	movs	r0, #12
20028ffc:	ab0b      	add	r3, sp, #44	@ 0x2c
20028ffe:	a914      	add	r1, sp, #80	@ 0x50
20029000:	fb00 1108 	mla	r1, r0, r8, r1
20029004:	9300      	str	r3, [sp, #0]
20029006:	4622      	mov	r2, r4
20029008:	4628      	mov	r0, r5
2002900a:	9b02      	ldr	r3, [sp, #8]
2002900c:	f7ff f9b8 	bl	20028380 <mpi_montmul>
20029010:	4607      	mov	r7, r0
20029012:	2800      	cmp	r0, #0
20029014:	d1d7      	bne.n	20028fc6 <mbedtls_mpi_exp_mod+0x384>
20029016:	4680      	mov	r8, r0
20029018:	f8dd 9014 	ldr.w	r9, [sp, #20]
2002901c:	e711      	b.n	20028e42 <mbedtls_mpi_exp_mod+0x200>
2002901e:	4622      	mov	r2, r4
20029020:	4629      	mov	r1, r5
20029022:	4628      	mov	r0, r5
20029024:	9b02      	ldr	r3, [sp, #8]
20029026:	f8cd 9000 	str.w	r9, [sp]
2002902a:	f7ff f9a9 	bl	20028380 <mpi_montmul>
2002902e:	2800      	cmp	r0, #0
20029030:	d1c9      	bne.n	20028fc6 <mbedtls_mpi_exp_mod+0x384>
20029032:	ea4f 0848 	mov.w	r8, r8, lsl #1
20029036:	ea18 0f0a 	tst.w	r8, sl
2002903a:	d102      	bne.n	20029042 <mbedtls_mpi_exp_mod+0x400>
2002903c:	f10b 0b01 	add.w	fp, fp, #1
20029040:	e70d      	b.n	20028e5e <mbedtls_mpi_exp_mod+0x21c>
20029042:	4622      	mov	r2, r4
20029044:	4628      	mov	r0, r5
20029046:	9b02      	ldr	r3, [sp, #8]
20029048:	f8cd 9000 	str.w	r9, [sp]
2002904c:	a917      	add	r1, sp, #92	@ 0x5c
2002904e:	f7ff f997 	bl	20028380 <mpi_montmul>
20029052:	2800      	cmp	r0, #0
20029054:	d0f2      	beq.n	2002903c <mbedtls_mpi_exp_mod+0x3fa>
20029056:	e7b6      	b.n	20028fc6 <mbedtls_mpi_exp_mod+0x384>
20029058:	fb06 7004 	mla	r0, r6, r4, r7
2002905c:	f7fe ffa9 	bl	20027fb2 <mbedtls_mpi_free>
20029060:	3401      	adds	r4, #1
20029062:	e63c      	b.n	20028cde <mbedtls_mpi_exp_mod+0x9c>
20029064:	f06f 0903 	mvn.w	r9, #3
20029068:	e64d      	b.n	20028d06 <mbedtls_mpi_exp_mod+0xc4>

2002906a <mbedtls_mpi_gcd>:
2002906a:	b570      	push	{r4, r5, r6, lr}
2002906c:	2300      	movs	r3, #0
2002906e:	2401      	movs	r4, #1
20029070:	b086      	sub	sp, #24
20029072:	4606      	mov	r6, r0
20029074:	4668      	mov	r0, sp
20029076:	4615      	mov	r5, r2
20029078:	e9cd 4300 	strd	r4, r3, [sp]
2002907c:	e9cd 3402 	strd	r3, r4, [sp, #8]
20029080:	e9cd 3304 	strd	r3, r3, [sp, #16]
20029084:	f7fe ffd6 	bl	20028034 <mbedtls_mpi_copy>
20029088:	b150      	cbz	r0, 200290a0 <mbedtls_mpi_gcd+0x36>
2002908a:	f06f 040f 	mvn.w	r4, #15
2002908e:	4668      	mov	r0, sp
20029090:	f7fe ff8f 	bl	20027fb2 <mbedtls_mpi_free>
20029094:	a803      	add	r0, sp, #12
20029096:	f7fe ff8c 	bl	20027fb2 <mbedtls_mpi_free>
2002909a:	4620      	mov	r0, r4
2002909c:	b006      	add	sp, #24
2002909e:	bd70      	pop	{r4, r5, r6, pc}
200290a0:	4629      	mov	r1, r5
200290a2:	a803      	add	r0, sp, #12
200290a4:	f7fe ffc6 	bl	20028034 <mbedtls_mpi_copy>
200290a8:	2800      	cmp	r0, #0
200290aa:	d1ee      	bne.n	2002908a <mbedtls_mpi_gcd+0x20>
200290ac:	4668      	mov	r0, sp
200290ae:	f7ff f806 	bl	200280be <mbedtls_mpi_lsb>
200290b2:	4605      	mov	r5, r0
200290b4:	a803      	add	r0, sp, #12
200290b6:	f7ff f802 	bl	200280be <mbedtls_mpi_lsb>
200290ba:	4285      	cmp	r5, r0
200290bc:	bf28      	it	cs
200290be:	4605      	movcs	r5, r0
200290c0:	4668      	mov	r0, sp
200290c2:	4629      	mov	r1, r5
200290c4:	f7ff f8e7 	bl	20028296 <mbedtls_mpi_shift_r>
200290c8:	2800      	cmp	r0, #0
200290ca:	d1de      	bne.n	2002908a <mbedtls_mpi_gcd+0x20>
200290cc:	4629      	mov	r1, r5
200290ce:	a803      	add	r0, sp, #12
200290d0:	f7ff f8e1 	bl	20028296 <mbedtls_mpi_shift_r>
200290d4:	2800      	cmp	r0, #0
200290d6:	d1d8      	bne.n	2002908a <mbedtls_mpi_gcd+0x20>
200290d8:	9403      	str	r4, [sp, #12]
200290da:	9400      	str	r4, [sp, #0]
200290dc:	2100      	movs	r1, #0
200290de:	4668      	mov	r0, sp
200290e0:	f7ff f9f9 	bl	200284d6 <mbedtls_mpi_cmp_int>
200290e4:	b968      	cbnz	r0, 20029102 <mbedtls_mpi_gcd+0x98>
200290e6:	4629      	mov	r1, r5
200290e8:	a803      	add	r0, sp, #12
200290ea:	f7ff f87b 	bl	200281e4 <mbedtls_mpi_shift_l>
200290ee:	2800      	cmp	r0, #0
200290f0:	d1cb      	bne.n	2002908a <mbedtls_mpi_gcd+0x20>
200290f2:	4630      	mov	r0, r6
200290f4:	a903      	add	r1, sp, #12
200290f6:	f7fe ff9d 	bl	20028034 <mbedtls_mpi_copy>
200290fa:	4604      	mov	r4, r0
200290fc:	2800      	cmp	r0, #0
200290fe:	d0c6      	beq.n	2002908e <mbedtls_mpi_gcd+0x24>
20029100:	e7c3      	b.n	2002908a <mbedtls_mpi_gcd+0x20>
20029102:	4668      	mov	r0, sp
20029104:	f7fe ffdb 	bl	200280be <mbedtls_mpi_lsb>
20029108:	4601      	mov	r1, r0
2002910a:	4668      	mov	r0, sp
2002910c:	f7ff f8c3 	bl	20028296 <mbedtls_mpi_shift_r>
20029110:	2800      	cmp	r0, #0
20029112:	d1ba      	bne.n	2002908a <mbedtls_mpi_gcd+0x20>
20029114:	a803      	add	r0, sp, #12
20029116:	f7fe ffd2 	bl	200280be <mbedtls_mpi_lsb>
2002911a:	4601      	mov	r1, r0
2002911c:	a803      	add	r0, sp, #12
2002911e:	f7ff f8ba 	bl	20028296 <mbedtls_mpi_shift_r>
20029122:	2800      	cmp	r0, #0
20029124:	d1b1      	bne.n	2002908a <mbedtls_mpi_gcd+0x20>
20029126:	4668      	mov	r0, sp
20029128:	a903      	add	r1, sp, #12
2002912a:	f7ff f993 	bl	20028454 <mbedtls_mpi_cmp_mpi>
2002912e:	2800      	cmp	r0, #0
20029130:	db0e      	blt.n	20029150 <mbedtls_mpi_gcd+0xe6>
20029132:	4669      	mov	r1, sp
20029134:	4668      	mov	r0, sp
20029136:	aa03      	add	r2, sp, #12
20029138:	f7ff fa3c 	bl	200285b4 <mbedtls_mpi_sub_abs>
2002913c:	4604      	mov	r4, r0
2002913e:	2800      	cmp	r0, #0
20029140:	d1a5      	bne.n	2002908e <mbedtls_mpi_gcd+0x24>
20029142:	2101      	movs	r1, #1
20029144:	4668      	mov	r0, sp
20029146:	f7ff f8a6 	bl	20028296 <mbedtls_mpi_shift_r>
2002914a:	2800      	cmp	r0, #0
2002914c:	d0c6      	beq.n	200290dc <mbedtls_mpi_gcd+0x72>
2002914e:	e79c      	b.n	2002908a <mbedtls_mpi_gcd+0x20>
20029150:	a903      	add	r1, sp, #12
20029152:	466a      	mov	r2, sp
20029154:	4608      	mov	r0, r1
20029156:	f7ff fa2d 	bl	200285b4 <mbedtls_mpi_sub_abs>
2002915a:	4604      	mov	r4, r0
2002915c:	2800      	cmp	r0, #0
2002915e:	d196      	bne.n	2002908e <mbedtls_mpi_gcd+0x24>
20029160:	2101      	movs	r1, #1
20029162:	a803      	add	r0, sp, #12
20029164:	e7ef      	b.n	20029146 <mbedtls_mpi_gcd+0xdc>

20029166 <mbedtls_mpi_fill_random>:
20029166:	b570      	push	{r4, r5, r6, lr}
20029168:	f5b1 6f80 	cmp.w	r1, #1024	@ 0x400
2002916c:	4605      	mov	r5, r0
2002916e:	460c      	mov	r4, r1
20029170:	4616      	mov	r6, r2
20029172:	4618      	mov	r0, r3
20029174:	f5ad 6d80 	sub.w	sp, sp, #1024	@ 0x400
20029178:	d80f      	bhi.n	2002919a <mbedtls_mpi_fill_random+0x34>
2002917a:	460a      	mov	r2, r1
2002917c:	4669      	mov	r1, sp
2002917e:	47b0      	blx	r6
20029180:	b940      	cbnz	r0, 20029194 <mbedtls_mpi_fill_random+0x2e>
20029182:	4622      	mov	r2, r4
20029184:	4669      	mov	r1, sp
20029186:	4628      	mov	r0, r5
20029188:	f7fe ffd4 	bl	20028134 <mbedtls_mpi_read_binary>
2002918c:	2800      	cmp	r0, #0
2002918e:	bf18      	it	ne
20029190:	f06f 000f 	mvnne.w	r0, #15
20029194:	f50d 6d80 	add.w	sp, sp, #1024	@ 0x400
20029198:	bd70      	pop	{r4, r5, r6, pc}
2002919a:	f06f 0003 	mvn.w	r0, #3
2002919e:	e7f9      	b.n	20029194 <mbedtls_mpi_fill_random+0x2e>

200291a0 <mbedtls_mpi_inv_mod>:
200291a0:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
200291a4:	b09f      	sub	sp, #124	@ 0x7c
200291a6:	9001      	str	r0, [sp, #4]
200291a8:	460f      	mov	r7, r1
200291aa:	4610      	mov	r0, r2
200291ac:	2101      	movs	r1, #1
200291ae:	4692      	mov	sl, r2
200291b0:	f7ff f991 	bl	200284d6 <mbedtls_mpi_cmp_int>
200291b4:	2800      	cmp	r0, #0
200291b6:	f340 81b5 	ble.w	20029524 <mbedtls_mpi_inv_mod+0x384>
200291ba:	2500      	movs	r5, #0
200291bc:	2601      	movs	r6, #1
200291be:	4652      	mov	r2, sl
200291c0:	4639      	mov	r1, r7
200291c2:	a803      	add	r0, sp, #12
200291c4:	e9cd 6506 	strd	r6, r5, [sp, #24]
200291c8:	e9cd 5608 	strd	r5, r6, [sp, #32]
200291cc:	e9cd 650c 	strd	r6, r5, [sp, #48]	@ 0x30
200291d0:	e9cd 650f 	strd	r6, r5, [sp, #60]	@ 0x3c
200291d4:	e9cd 6503 	strd	r6, r5, [sp, #12]
200291d8:	e9cd 6512 	strd	r6, r5, [sp, #72]	@ 0x48
200291dc:	e9cd 5614 	strd	r5, r6, [sp, #80]	@ 0x50
200291e0:	e9cd 6518 	strd	r6, r5, [sp, #96]	@ 0x60
200291e4:	e9cd 651b 	strd	r6, r5, [sp, #108]	@ 0x6c
200291e8:	950a      	str	r5, [sp, #40]	@ 0x28
200291ea:	9505      	str	r5, [sp, #20]
200291ec:	9516      	str	r5, [sp, #88]	@ 0x58
200291ee:	f7ff ff3c 	bl	2002906a <mbedtls_mpi_gcd>
200291f2:	4604      	mov	r4, r0
200291f4:	2800      	cmp	r0, #0
200291f6:	f040 8182 	bne.w	200294fe <mbedtls_mpi_inv_mod+0x35e>
200291fa:	4631      	mov	r1, r6
200291fc:	a803      	add	r0, sp, #12
200291fe:	f7ff f96a 	bl	200284d6 <mbedtls_mpi_cmp_int>
20029202:	4605      	mov	r5, r0
20029204:	2800      	cmp	r0, #0
20029206:	f040 8171 	bne.w	200294ec <mbedtls_mpi_inv_mod+0x34c>
2002920a:	4652      	mov	r2, sl
2002920c:	4639      	mov	r1, r7
2002920e:	a806      	add	r0, sp, #24
20029210:	f7ff fce5 	bl	20028bde <mbedtls_mpi_mod_mpi>
20029214:	4604      	mov	r4, r0
20029216:	2800      	cmp	r0, #0
20029218:	f040 8171 	bne.w	200294fe <mbedtls_mpi_inv_mod+0x35e>
2002921c:	900b      	str	r0, [sp, #44]	@ 0x2c
2002921e:	a906      	add	r1, sp, #24
20029220:	a809      	add	r0, sp, #36	@ 0x24
20029222:	f7fe ff07 	bl	20028034 <mbedtls_mpi_copy>
20029226:	f8dd 902c 	ldr.w	r9, [sp, #44]	@ 0x2c
2002922a:	b920      	cbnz	r0, 20029236 <mbedtls_mpi_inv_mod+0x96>
2002922c:	4651      	mov	r1, sl
2002922e:	a812      	add	r0, sp, #72	@ 0x48
20029230:	f7fe ff00 	bl	20028034 <mbedtls_mpi_copy>
20029234:	b130      	cbz	r0, 20029244 <mbedtls_mpi_inv_mod+0xa4>
20029236:	f04f 0b00 	mov.w	fp, #0
2002923a:	465d      	mov	r5, fp
2002923c:	46d8      	mov	r8, fp
2002923e:	465e      	mov	r6, fp
20029240:	465f      	mov	r7, fp
20029242:	e0f5      	b.n	20029430 <mbedtls_mpi_inv_mod+0x290>
20029244:	9017      	str	r0, [sp, #92]	@ 0x5c
20029246:	4651      	mov	r1, sl
20029248:	a815      	add	r0, sp, #84	@ 0x54
2002924a:	f7fe fef3 	bl	20028034 <mbedtls_mpi_copy>
2002924e:	f8dd 805c 	ldr.w	r8, [sp, #92]	@ 0x5c
20029252:	2800      	cmp	r0, #0
20029254:	f040 8159 	bne.w	2002950a <mbedtls_mpi_inv_mod+0x36a>
20029258:	4631      	mov	r1, r6
2002925a:	900e      	str	r0, [sp, #56]	@ 0x38
2002925c:	a80c      	add	r0, sp, #48	@ 0x30
2002925e:	f7fe ff12 	bl	20028086 <mbedtls_mpi_lset>
20029262:	9f0e      	ldr	r7, [sp, #56]	@ 0x38
20029264:	4601      	mov	r1, r0
20029266:	2800      	cmp	r0, #0
20029268:	f040 8152 	bne.w	20029510 <mbedtls_mpi_inv_mod+0x370>
2002926c:	9011      	str	r0, [sp, #68]	@ 0x44
2002926e:	a80f      	add	r0, sp, #60	@ 0x3c
20029270:	f7fe ff09 	bl	20028086 <mbedtls_mpi_lset>
20029274:	9e11      	ldr	r6, [sp, #68]	@ 0x44
20029276:	4683      	mov	fp, r0
20029278:	2800      	cmp	r0, #0
2002927a:	f040 814d 	bne.w	20029518 <mbedtls_mpi_inv_mod+0x378>
2002927e:	4601      	mov	r1, r0
20029280:	901a      	str	r0, [sp, #104]	@ 0x68
20029282:	a818      	add	r0, sp, #96	@ 0x60
20029284:	f7fe feff 	bl	20028086 <mbedtls_mpi_lset>
20029288:	9d1a      	ldr	r5, [sp, #104]	@ 0x68
2002928a:	2800      	cmp	r0, #0
2002928c:	f040 8147 	bne.w	2002951e <mbedtls_mpi_inv_mod+0x37e>
20029290:	2101      	movs	r1, #1
20029292:	a81b      	add	r0, sp, #108	@ 0x6c
20029294:	f8cd b074 	str.w	fp, [sp, #116]	@ 0x74
20029298:	f7fe fef5 	bl	20028086 <mbedtls_mpi_lset>
2002929c:	f8dd b074 	ldr.w	fp, [sp, #116]	@ 0x74
200292a0:	2800      	cmp	r0, #0
200292a2:	f040 80c5 	bne.w	20029430 <mbedtls_mpi_inv_mod+0x290>
200292a6:	f8d9 2000 	ldr.w	r2, [r9]
200292aa:	07d0      	lsls	r0, r2, #31
200292ac:	d554      	bpl.n	20029358 <mbedtls_mpi_inv_mod+0x1b8>
200292ae:	f8d8 2000 	ldr.w	r2, [r8]
200292b2:	07d3      	lsls	r3, r2, #31
200292b4:	f140 8083 	bpl.w	200293be <mbedtls_mpi_inv_mod+0x21e>
200292b8:	a915      	add	r1, sp, #84	@ 0x54
200292ba:	a809      	add	r0, sp, #36	@ 0x24
200292bc:	f8cd 902c 	str.w	r9, [sp, #44]	@ 0x2c
200292c0:	f8cd 805c 	str.w	r8, [sp, #92]	@ 0x5c
200292c4:	f7ff f8c6 	bl	20028454 <mbedtls_mpi_cmp_mpi>
200292c8:	2800      	cmp	r0, #0
200292ca:	f2c0 80b4 	blt.w	20029436 <mbedtls_mpi_inv_mod+0x296>
200292ce:	a909      	add	r1, sp, #36	@ 0x24
200292d0:	4608      	mov	r0, r1
200292d2:	aa15      	add	r2, sp, #84	@ 0x54
200292d4:	f7ff f9d1 	bl	2002867a <mbedtls_mpi_sub_mpi>
200292d8:	f8dd 902c 	ldr.w	r9, [sp, #44]	@ 0x2c
200292dc:	4604      	mov	r4, r0
200292de:	2800      	cmp	r0, #0
200292e0:	f040 80d1 	bne.w	20029486 <mbedtls_mpi_inv_mod+0x2e6>
200292e4:	a90c      	add	r1, sp, #48	@ 0x30
200292e6:	4608      	mov	r0, r1
200292e8:	aa18      	add	r2, sp, #96	@ 0x60
200292ea:	970e      	str	r7, [sp, #56]	@ 0x38
200292ec:	951a      	str	r5, [sp, #104]	@ 0x68
200292ee:	f7ff f9c4 	bl	2002867a <mbedtls_mpi_sub_mpi>
200292f2:	9f0e      	ldr	r7, [sp, #56]	@ 0x38
200292f4:	4604      	mov	r4, r0
200292f6:	2800      	cmp	r0, #0
200292f8:	f040 80c5 	bne.w	20029486 <mbedtls_mpi_inv_mod+0x2e6>
200292fc:	a90f      	add	r1, sp, #60	@ 0x3c
200292fe:	4608      	mov	r0, r1
20029300:	aa1b      	add	r2, sp, #108	@ 0x6c
20029302:	9611      	str	r6, [sp, #68]	@ 0x44
20029304:	f8cd b074 	str.w	fp, [sp, #116]	@ 0x74
20029308:	f7ff f9b7 	bl	2002867a <mbedtls_mpi_sub_mpi>
2002930c:	9e11      	ldr	r6, [sp, #68]	@ 0x44
2002930e:	4604      	mov	r4, r0
20029310:	2800      	cmp	r0, #0
20029312:	f040 80b8 	bne.w	20029486 <mbedtls_mpi_inv_mod+0x2e6>
20029316:	2100      	movs	r1, #0
20029318:	a809      	add	r0, sp, #36	@ 0x24
2002931a:	f8cd 902c 	str.w	r9, [sp, #44]	@ 0x2c
2002931e:	f7ff f8da 	bl	200284d6 <mbedtls_mpi_cmp_int>
20029322:	2800      	cmp	r0, #0
20029324:	d1bf      	bne.n	200292a6 <mbedtls_mpi_inv_mod+0x106>
20029326:	2100      	movs	r1, #0
20029328:	a818      	add	r0, sp, #96	@ 0x60
2002932a:	951a      	str	r5, [sp, #104]	@ 0x68
2002932c:	f7ff f8d3 	bl	200284d6 <mbedtls_mpi_cmp_int>
20029330:	2800      	cmp	r0, #0
20029332:	f2c0 809e 	blt.w	20029472 <mbedtls_mpi_inv_mod+0x2d2>
20029336:	4651      	mov	r1, sl
20029338:	a818      	add	r0, sp, #96	@ 0x60
2002933a:	951a      	str	r5, [sp, #104]	@ 0x68
2002933c:	f7ff f88a 	bl	20028454 <mbedtls_mpi_cmp_mpi>
20029340:	2800      	cmp	r0, #0
20029342:	f280 80c8 	bge.w	200294d6 <mbedtls_mpi_inv_mod+0x336>
20029346:	9801      	ldr	r0, [sp, #4]
20029348:	a918      	add	r1, sp, #96	@ 0x60
2002934a:	f7fe fe73 	bl	20028034 <mbedtls_mpi_copy>
2002934e:	1e04      	subs	r4, r0, #0
20029350:	bf18      	it	ne
20029352:	f06f 040f 	mvnne.w	r4, #15
20029356:	e096      	b.n	20029486 <mbedtls_mpi_inv_mod+0x2e6>
20029358:	2101      	movs	r1, #1
2002935a:	a809      	add	r0, sp, #36	@ 0x24
2002935c:	f8cd 902c 	str.w	r9, [sp, #44]	@ 0x2c
20029360:	f7fe ff99 	bl	20028296 <mbedtls_mpi_shift_r>
20029364:	f8dd 902c 	ldr.w	r9, [sp, #44]	@ 0x2c
20029368:	2800      	cmp	r0, #0
2002936a:	d161      	bne.n	20029430 <mbedtls_mpi_inv_mod+0x290>
2002936c:	683a      	ldr	r2, [r7, #0]
2002936e:	07d3      	lsls	r3, r2, #31
20029370:	d402      	bmi.n	20029378 <mbedtls_mpi_inv_mod+0x1d8>
20029372:	6832      	ldr	r2, [r6, #0]
20029374:	07d4      	lsls	r4, r2, #31
20029376:	d513      	bpl.n	200293a0 <mbedtls_mpi_inv_mod+0x200>
20029378:	a90c      	add	r1, sp, #48	@ 0x30
2002937a:	4608      	mov	r0, r1
2002937c:	aa12      	add	r2, sp, #72	@ 0x48
2002937e:	970e      	str	r7, [sp, #56]	@ 0x38
20029380:	f7ff f955 	bl	2002862e <mbedtls_mpi_add_mpi>
20029384:	9f0e      	ldr	r7, [sp, #56]	@ 0x38
20029386:	4604      	mov	r4, r0
20029388:	2800      	cmp	r0, #0
2002938a:	d17c      	bne.n	20029486 <mbedtls_mpi_inv_mod+0x2e6>
2002938c:	a90f      	add	r1, sp, #60	@ 0x3c
2002938e:	4608      	mov	r0, r1
20029390:	aa06      	add	r2, sp, #24
20029392:	9611      	str	r6, [sp, #68]	@ 0x44
20029394:	f7ff f971 	bl	2002867a <mbedtls_mpi_sub_mpi>
20029398:	9e11      	ldr	r6, [sp, #68]	@ 0x44
2002939a:	4604      	mov	r4, r0
2002939c:	2800      	cmp	r0, #0
2002939e:	d172      	bne.n	20029486 <mbedtls_mpi_inv_mod+0x2e6>
200293a0:	2101      	movs	r1, #1
200293a2:	a80c      	add	r0, sp, #48	@ 0x30
200293a4:	970e      	str	r7, [sp, #56]	@ 0x38
200293a6:	f7fe ff76 	bl	20028296 <mbedtls_mpi_shift_r>
200293aa:	9f0e      	ldr	r7, [sp, #56]	@ 0x38
200293ac:	2800      	cmp	r0, #0
200293ae:	d13f      	bne.n	20029430 <mbedtls_mpi_inv_mod+0x290>
200293b0:	2101      	movs	r1, #1
200293b2:	a80f      	add	r0, sp, #60	@ 0x3c
200293b4:	9611      	str	r6, [sp, #68]	@ 0x44
200293b6:	f7fe ff6e 	bl	20028296 <mbedtls_mpi_shift_r>
200293ba:	9e11      	ldr	r6, [sp, #68]	@ 0x44
200293bc:	e770      	b.n	200292a0 <mbedtls_mpi_inv_mod+0x100>
200293be:	2101      	movs	r1, #1
200293c0:	a815      	add	r0, sp, #84	@ 0x54
200293c2:	f8cd 805c 	str.w	r8, [sp, #92]	@ 0x5c
200293c6:	f7fe ff66 	bl	20028296 <mbedtls_mpi_shift_r>
200293ca:	f8dd 805c 	ldr.w	r8, [sp, #92]	@ 0x5c
200293ce:	2800      	cmp	r0, #0
200293d0:	d12e      	bne.n	20029430 <mbedtls_mpi_inv_mod+0x290>
200293d2:	682a      	ldr	r2, [r5, #0]
200293d4:	07d1      	lsls	r1, r2, #31
200293d6:	d403      	bmi.n	200293e0 <mbedtls_mpi_inv_mod+0x240>
200293d8:	f8db 2000 	ldr.w	r2, [fp]
200293dc:	07d2      	lsls	r2, r2, #31
200293de:	d515      	bpl.n	2002940c <mbedtls_mpi_inv_mod+0x26c>
200293e0:	a918      	add	r1, sp, #96	@ 0x60
200293e2:	4608      	mov	r0, r1
200293e4:	aa12      	add	r2, sp, #72	@ 0x48
200293e6:	951a      	str	r5, [sp, #104]	@ 0x68
200293e8:	f7ff f921 	bl	2002862e <mbedtls_mpi_add_mpi>
200293ec:	9d1a      	ldr	r5, [sp, #104]	@ 0x68
200293ee:	4604      	mov	r4, r0
200293f0:	2800      	cmp	r0, #0
200293f2:	d148      	bne.n	20029486 <mbedtls_mpi_inv_mod+0x2e6>
200293f4:	a91b      	add	r1, sp, #108	@ 0x6c
200293f6:	4608      	mov	r0, r1
200293f8:	aa06      	add	r2, sp, #24
200293fa:	f8cd b074 	str.w	fp, [sp, #116]	@ 0x74
200293fe:	f7ff f93c 	bl	2002867a <mbedtls_mpi_sub_mpi>
20029402:	f8dd b074 	ldr.w	fp, [sp, #116]	@ 0x74
20029406:	4604      	mov	r4, r0
20029408:	2800      	cmp	r0, #0
2002940a:	d13c      	bne.n	20029486 <mbedtls_mpi_inv_mod+0x2e6>
2002940c:	2101      	movs	r1, #1
2002940e:	a818      	add	r0, sp, #96	@ 0x60
20029410:	951a      	str	r5, [sp, #104]	@ 0x68
20029412:	f7fe ff40 	bl	20028296 <mbedtls_mpi_shift_r>
20029416:	9d1a      	ldr	r5, [sp, #104]	@ 0x68
20029418:	b950      	cbnz	r0, 20029430 <mbedtls_mpi_inv_mod+0x290>
2002941a:	2101      	movs	r1, #1
2002941c:	a81b      	add	r0, sp, #108	@ 0x6c
2002941e:	f8cd b074 	str.w	fp, [sp, #116]	@ 0x74
20029422:	f7fe ff38 	bl	20028296 <mbedtls_mpi_shift_r>
20029426:	f8dd b074 	ldr.w	fp, [sp, #116]	@ 0x74
2002942a:	2800      	cmp	r0, #0
2002942c:	f43f af3f 	beq.w	200292ae <mbedtls_mpi_inv_mod+0x10e>
20029430:	f06f 040f 	mvn.w	r4, #15
20029434:	e027      	b.n	20029486 <mbedtls_mpi_inv_mod+0x2e6>
20029436:	a915      	add	r1, sp, #84	@ 0x54
20029438:	4608      	mov	r0, r1
2002943a:	aa09      	add	r2, sp, #36	@ 0x24
2002943c:	f7ff f91d 	bl	2002867a <mbedtls_mpi_sub_mpi>
20029440:	f8dd 805c 	ldr.w	r8, [sp, #92]	@ 0x5c
20029444:	4604      	mov	r4, r0
20029446:	b9f0      	cbnz	r0, 20029486 <mbedtls_mpi_inv_mod+0x2e6>
20029448:	a918      	add	r1, sp, #96	@ 0x60
2002944a:	4608      	mov	r0, r1
2002944c:	aa0c      	add	r2, sp, #48	@ 0x30
2002944e:	951a      	str	r5, [sp, #104]	@ 0x68
20029450:	970e      	str	r7, [sp, #56]	@ 0x38
20029452:	f7ff f912 	bl	2002867a <mbedtls_mpi_sub_mpi>
20029456:	9d1a      	ldr	r5, [sp, #104]	@ 0x68
20029458:	4604      	mov	r4, r0
2002945a:	b9a0      	cbnz	r0, 20029486 <mbedtls_mpi_inv_mod+0x2e6>
2002945c:	a91b      	add	r1, sp, #108	@ 0x6c
2002945e:	4608      	mov	r0, r1
20029460:	aa0f      	add	r2, sp, #60	@ 0x3c
20029462:	f8cd b074 	str.w	fp, [sp, #116]	@ 0x74
20029466:	9611      	str	r6, [sp, #68]	@ 0x44
20029468:	f7ff f907 	bl	2002867a <mbedtls_mpi_sub_mpi>
2002946c:	f8dd b074 	ldr.w	fp, [sp, #116]	@ 0x74
20029470:	e74d      	b.n	2002930e <mbedtls_mpi_inv_mod+0x16e>
20029472:	a918      	add	r1, sp, #96	@ 0x60
20029474:	4652      	mov	r2, sl
20029476:	4608      	mov	r0, r1
20029478:	f7ff f8d9 	bl	2002862e <mbedtls_mpi_add_mpi>
2002947c:	9d1a      	ldr	r5, [sp, #104]	@ 0x68
2002947e:	4604      	mov	r4, r0
20029480:	2800      	cmp	r0, #0
20029482:	f43f af50 	beq.w	20029326 <mbedtls_mpi_inv_mod+0x186>
20029486:	a806      	add	r0, sp, #24
20029488:	f7fe fd93 	bl	20027fb2 <mbedtls_mpi_free>
2002948c:	a809      	add	r0, sp, #36	@ 0x24
2002948e:	f8cd 902c 	str.w	r9, [sp, #44]	@ 0x2c
20029492:	f7fe fd8e 	bl	20027fb2 <mbedtls_mpi_free>
20029496:	a80c      	add	r0, sp, #48	@ 0x30
20029498:	970e      	str	r7, [sp, #56]	@ 0x38
2002949a:	f7fe fd8a 	bl	20027fb2 <mbedtls_mpi_free>
2002949e:	a80f      	add	r0, sp, #60	@ 0x3c
200294a0:	9611      	str	r6, [sp, #68]	@ 0x44
200294a2:	f7fe fd86 	bl	20027fb2 <mbedtls_mpi_free>
200294a6:	a803      	add	r0, sp, #12
200294a8:	f7fe fd83 	bl	20027fb2 <mbedtls_mpi_free>
200294ac:	a812      	add	r0, sp, #72	@ 0x48
200294ae:	f7fe fd80 	bl	20027fb2 <mbedtls_mpi_free>
200294b2:	a815      	add	r0, sp, #84	@ 0x54
200294b4:	f8cd 805c 	str.w	r8, [sp, #92]	@ 0x5c
200294b8:	f7fe fd7b 	bl	20027fb2 <mbedtls_mpi_free>
200294bc:	a818      	add	r0, sp, #96	@ 0x60
200294be:	951a      	str	r5, [sp, #104]	@ 0x68
200294c0:	f7fe fd77 	bl	20027fb2 <mbedtls_mpi_free>
200294c4:	a81b      	add	r0, sp, #108	@ 0x6c
200294c6:	f8cd b074 	str.w	fp, [sp, #116]	@ 0x74
200294ca:	f7fe fd72 	bl	20027fb2 <mbedtls_mpi_free>
200294ce:	4620      	mov	r0, r4
200294d0:	b01f      	add	sp, #124	@ 0x7c
200294d2:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
200294d6:	a918      	add	r1, sp, #96	@ 0x60
200294d8:	4652      	mov	r2, sl
200294da:	4608      	mov	r0, r1
200294dc:	f7ff f8cd 	bl	2002867a <mbedtls_mpi_sub_mpi>
200294e0:	9d1a      	ldr	r5, [sp, #104]	@ 0x68
200294e2:	4604      	mov	r4, r0
200294e4:	2800      	cmp	r0, #0
200294e6:	f43f af26 	beq.w	20029336 <mbedtls_mpi_inv_mod+0x196>
200294ea:	e7cc      	b.n	20029486 <mbedtls_mpi_inv_mod+0x2e6>
200294ec:	46a3      	mov	fp, r4
200294ee:	4625      	mov	r5, r4
200294f0:	46a0      	mov	r8, r4
200294f2:	4626      	mov	r6, r4
200294f4:	4627      	mov	r7, r4
200294f6:	46a1      	mov	r9, r4
200294f8:	f06f 040d 	mvn.w	r4, #13
200294fc:	e7c3      	b.n	20029486 <mbedtls_mpi_inv_mod+0x2e6>
200294fe:	46ab      	mov	fp, r5
20029500:	46a8      	mov	r8, r5
20029502:	462e      	mov	r6, r5
20029504:	462f      	mov	r7, r5
20029506:	46a9      	mov	r9, r5
20029508:	e7bd      	b.n	20029486 <mbedtls_mpi_inv_mod+0x2e6>
2002950a:	46a3      	mov	fp, r4
2002950c:	4625      	mov	r5, r4
2002950e:	e696      	b.n	2002923e <mbedtls_mpi_inv_mod+0x9e>
20029510:	46a3      	mov	fp, r4
20029512:	4625      	mov	r5, r4
20029514:	4626      	mov	r6, r4
20029516:	e78b      	b.n	20029430 <mbedtls_mpi_inv_mod+0x290>
20029518:	46a3      	mov	fp, r4
2002951a:	4625      	mov	r5, r4
2002951c:	e788      	b.n	20029430 <mbedtls_mpi_inv_mod+0x290>
2002951e:	f04f 0b00 	mov.w	fp, #0
20029522:	e785      	b.n	20029430 <mbedtls_mpi_inv_mod+0x290>
20029524:	f06f 0403 	mvn.w	r4, #3
20029528:	e7d1      	b.n	200294ce <mbedtls_mpi_inv_mod+0x32e>
	...

2002952c <mbedtls_oid_get_pk_alg>:
2002952c:	b570      	push	{r4, r5, r6, lr}
2002952e:	460e      	mov	r6, r1
20029530:	4605      	mov	r5, r0
20029532:	b110      	cbz	r0, 2002953a <mbedtls_oid_get_pk_alg+0xe>
20029534:	4c09      	ldr	r4, [pc, #36]	@ (2002955c <mbedtls_oid_get_pk_alg+0x30>)
20029536:	6820      	ldr	r0, [r4, #0]
20029538:	b910      	cbnz	r0, 20029540 <mbedtls_oid_get_pk_alg+0x14>
2002953a:	f06f 002d 	mvn.w	r0, #45	@ 0x2d
2002953e:	bd70      	pop	{r4, r5, r6, pc}
20029540:	686b      	ldr	r3, [r5, #4]
20029542:	6862      	ldr	r2, [r4, #4]
20029544:	429a      	cmp	r2, r3
20029546:	d103      	bne.n	20029550 <mbedtls_oid_get_pk_alg+0x24>
20029548:	68a9      	ldr	r1, [r5, #8]
2002954a:	f001 fab3 	bl	2002aab4 <memcmp>
2002954e:	b108      	cbz	r0, 20029554 <mbedtls_oid_get_pk_alg+0x28>
20029550:	3414      	adds	r4, #20
20029552:	e7f0      	b.n	20029536 <mbedtls_oid_get_pk_alg+0xa>
20029554:	7c23      	ldrb	r3, [r4, #16]
20029556:	7033      	strb	r3, [r6, #0]
20029558:	e7f1      	b.n	2002953e <mbedtls_oid_get_pk_alg+0x12>
2002955a:	bf00      	nop
2002955c:	2002c4a4 	.word	0x2002c4a4

20029560 <mbedtls_oid_get_md_alg>:
20029560:	b570      	push	{r4, r5, r6, lr}
20029562:	460e      	mov	r6, r1
20029564:	4605      	mov	r5, r0
20029566:	b110      	cbz	r0, 2002956e <mbedtls_oid_get_md_alg+0xe>
20029568:	4c09      	ldr	r4, [pc, #36]	@ (20029590 <mbedtls_oid_get_md_alg+0x30>)
2002956a:	6820      	ldr	r0, [r4, #0]
2002956c:	b910      	cbnz	r0, 20029574 <mbedtls_oid_get_md_alg+0x14>
2002956e:	f06f 002d 	mvn.w	r0, #45	@ 0x2d
20029572:	bd70      	pop	{r4, r5, r6, pc}
20029574:	686b      	ldr	r3, [r5, #4]
20029576:	6862      	ldr	r2, [r4, #4]
20029578:	429a      	cmp	r2, r3
2002957a:	d103      	bne.n	20029584 <mbedtls_oid_get_md_alg+0x24>
2002957c:	68a9      	ldr	r1, [r5, #8]
2002957e:	f001 fa99 	bl	2002aab4 <memcmp>
20029582:	b108      	cbz	r0, 20029588 <mbedtls_oid_get_md_alg+0x28>
20029584:	3414      	adds	r4, #20
20029586:	e7f0      	b.n	2002956a <mbedtls_oid_get_md_alg+0xa>
20029588:	7c23      	ldrb	r3, [r4, #16]
2002958a:	7033      	strb	r3, [r6, #0]
2002958c:	e7f1      	b.n	20029572 <mbedtls_oid_get_md_alg+0x12>
2002958e:	bf00      	nop
20029590:	2002c440 	.word	0x2002c440

20029594 <mbedtls_oid_get_oid_by_md>:
20029594:	b530      	push	{r4, r5, lr}
20029596:	4b08      	ldr	r3, [pc, #32]	@ (200295b8 <mbedtls_oid_get_oid_by_md+0x24>)
20029598:	681c      	ldr	r4, [r3, #0]
2002959a:	b914      	cbnz	r4, 200295a2 <mbedtls_oid_get_oid_by_md+0xe>
2002959c:	f06f 002d 	mvn.w	r0, #45	@ 0x2d
200295a0:	e006      	b.n	200295b0 <mbedtls_oid_get_oid_by_md+0x1c>
200295a2:	7c1d      	ldrb	r5, [r3, #16]
200295a4:	4285      	cmp	r5, r0
200295a6:	d104      	bne.n	200295b2 <mbedtls_oid_get_oid_by_md+0x1e>
200295a8:	2000      	movs	r0, #0
200295aa:	600c      	str	r4, [r1, #0]
200295ac:	685b      	ldr	r3, [r3, #4]
200295ae:	6013      	str	r3, [r2, #0]
200295b0:	bd30      	pop	{r4, r5, pc}
200295b2:	3314      	adds	r3, #20
200295b4:	e7f0      	b.n	20029598 <mbedtls_oid_get_oid_by_md+0x4>
200295b6:	bf00      	nop
200295b8:	2002c440 	.word	0x2002c440

200295bc <mbedtls_pk_init>:
200295bc:	b110      	cbz	r0, 200295c4 <mbedtls_pk_init+0x8>
200295be:	2300      	movs	r3, #0
200295c0:	e9c0 3300 	strd	r3, r3, [r0]
200295c4:	4770      	bx	lr

200295c6 <mbedtls_pk_free>:
200295c6:	b510      	push	{r4, lr}
200295c8:	4604      	mov	r4, r0
200295ca:	b160      	cbz	r0, 200295e6 <mbedtls_pk_free+0x20>
200295cc:	6803      	ldr	r3, [r0, #0]
200295ce:	b153      	cbz	r3, 200295e6 <mbedtls_pk_free+0x20>
200295d0:	6a9b      	ldr	r3, [r3, #40]	@ 0x28
200295d2:	6840      	ldr	r0, [r0, #4]
200295d4:	4798      	blx	r3
200295d6:	2100      	movs	r1, #0
200295d8:	f104 0308 	add.w	r3, r4, #8
200295dc:	4622      	mov	r2, r4
200295de:	3401      	adds	r4, #1
200295e0:	429c      	cmp	r4, r3
200295e2:	7011      	strb	r1, [r2, #0]
200295e4:	d1fa      	bne.n	200295dc <mbedtls_pk_free+0x16>
200295e6:	bd10      	pop	{r4, pc}

200295e8 <mbedtls_pk_info_from_type>:
200295e8:	2801      	cmp	r0, #1
200295ea:	4802      	ldr	r0, [pc, #8]	@ (200295f4 <mbedtls_pk_info_from_type+0xc>)
200295ec:	bf18      	it	ne
200295ee:	2000      	movne	r0, #0
200295f0:	4770      	bx	lr
200295f2:	bf00      	nop
200295f4:	2002c4f4 	.word	0x2002c4f4

200295f8 <mbedtls_pk_setup>:
200295f8:	b570      	push	{r4, r5, r6, lr}
200295fa:	460e      	mov	r6, r1
200295fc:	4605      	mov	r5, r0
200295fe:	b148      	cbz	r0, 20029614 <mbedtls_pk_setup+0x1c>
20029600:	b141      	cbz	r1, 20029614 <mbedtls_pk_setup+0x1c>
20029602:	6804      	ldr	r4, [r0, #0]
20029604:	b934      	cbnz	r4, 20029614 <mbedtls_pk_setup+0x1c>
20029606:	6a4b      	ldr	r3, [r1, #36]	@ 0x24
20029608:	4798      	blx	r3
2002960a:	6068      	str	r0, [r5, #4]
2002960c:	b120      	cbz	r0, 20029618 <mbedtls_pk_setup+0x20>
2002960e:	4620      	mov	r0, r4
20029610:	602e      	str	r6, [r5, #0]
20029612:	bd70      	pop	{r4, r5, r6, pc}
20029614:	4801      	ldr	r0, [pc, #4]	@ (2002961c <mbedtls_pk_setup+0x24>)
20029616:	e7fc      	b.n	20029612 <mbedtls_pk_setup+0x1a>
20029618:	4801      	ldr	r0, [pc, #4]	@ (20029620 <mbedtls_pk_setup+0x28>)
2002961a:	e7fa      	b.n	20029612 <mbedtls_pk_setup+0x1a>
2002961c:	ffffc180 	.word	0xffffc180
20029620:	ffffc080 	.word	0xffffc080

20029624 <mbedtls_pk_verify>:
20029624:	e92d 47f0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, lr}
20029628:	460d      	mov	r5, r1
2002962a:	e9dd 8908 	ldrd	r8, r9, [sp, #32]
2002962e:	4616      	mov	r6, r2
20029630:	4604      	mov	r4, r0
20029632:	b910      	cbnz	r0, 2002963a <mbedtls_pk_verify+0x16>
20029634:	480e      	ldr	r0, [pc, #56]	@ (20029670 <mbedtls_pk_verify+0x4c>)
20029636:	e8bd 87f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, pc}
2002963a:	6802      	ldr	r2, [r0, #0]
2002963c:	2a00      	cmp	r2, #0
2002963e:	d0f9      	beq.n	20029634 <mbedtls_pk_verify+0x10>
20029640:	b93b      	cbnz	r3, 20029652 <mbedtls_pk_verify+0x2e>
20029642:	4608      	mov	r0, r1
20029644:	f7fc fd40 	bl	200260c8 <mbedtls_md_info_from_type>
20029648:	2800      	cmp	r0, #0
2002964a:	d0f3      	beq.n	20029634 <mbedtls_pk_verify+0x10>
2002964c:	f7fc fd48 	bl	200260e0 <mbedtls_md_get_size>
20029650:	4603      	mov	r3, r0
20029652:	6822      	ldr	r2, [r4, #0]
20029654:	6917      	ldr	r7, [r2, #16]
20029656:	b147      	cbz	r7, 2002966a <mbedtls_pk_verify+0x46>
20029658:	e9cd 8908 	strd	r8, r9, [sp, #32]
2002965c:	4632      	mov	r2, r6
2002965e:	4629      	mov	r1, r5
20029660:	46bc      	mov	ip, r7
20029662:	6860      	ldr	r0, [r4, #4]
20029664:	e8bd 47f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, lr}
20029668:	4760      	bx	ip
2002966a:	4802      	ldr	r0, [pc, #8]	@ (20029674 <mbedtls_pk_verify+0x50>)
2002966c:	e7e3      	b.n	20029636 <mbedtls_pk_verify+0x12>
2002966e:	bf00      	nop
20029670:	ffffc180 	.word	0xffffc180
20029674:	ffffc100 	.word	0xffffc100

20029678 <pk_get_pk_alg>:
20029678:	b530      	push	{r4, r5, lr}
2002967a:	4615      	mov	r5, r2
2002967c:	2200      	movs	r2, #0
2002967e:	b085      	sub	sp, #20
20029680:	e9c3 2200 	strd	r2, r2, [r3]
20029684:	609a      	str	r2, [r3, #8]
20029686:	aa01      	add	r2, sp, #4
20029688:	461c      	mov	r4, r3
2002968a:	f7fe fa98 	bl	20027bbe <mbedtls_asn1_get_alg>
2002968e:	b118      	cbz	r0, 20029698 <pk_get_pk_alg+0x20>
20029690:	f5a0 506a 	sub.w	r0, r0, #14976	@ 0x3a80
20029694:	b005      	add	sp, #20
20029696:	bd30      	pop	{r4, r5, pc}
20029698:	4629      	mov	r1, r5
2002969a:	a801      	add	r0, sp, #4
2002969c:	f7ff ff46 	bl	2002952c <mbedtls_oid_get_pk_alg>
200296a0:	b960      	cbnz	r0, 200296bc <pk_get_pk_alg+0x44>
200296a2:	782b      	ldrb	r3, [r5, #0]
200296a4:	2b01      	cmp	r3, #1
200296a6:	d1f5      	bne.n	20029694 <pk_get_pk_alg+0x1c>
200296a8:	6823      	ldr	r3, [r4, #0]
200296aa:	2b05      	cmp	r3, #5
200296ac:	d000      	beq.n	200296b0 <pk_get_pk_alg+0x38>
200296ae:	b93b      	cbnz	r3, 200296c0 <pk_get_pk_alg+0x48>
200296b0:	6862      	ldr	r2, [r4, #4]
200296b2:	4b04      	ldr	r3, [pc, #16]	@ (200296c4 <pk_get_pk_alg+0x4c>)
200296b4:	2a00      	cmp	r2, #0
200296b6:	bf18      	it	ne
200296b8:	4618      	movne	r0, r3
200296ba:	e7eb      	b.n	20029694 <pk_get_pk_alg+0x1c>
200296bc:	4802      	ldr	r0, [pc, #8]	@ (200296c8 <pk_get_pk_alg+0x50>)
200296be:	e7e9      	b.n	20029694 <pk_get_pk_alg+0x1c>
200296c0:	4800      	ldr	r0, [pc, #0]	@ (200296c4 <pk_get_pk_alg+0x4c>)
200296c2:	e7e7      	b.n	20029694 <pk_get_pk_alg+0x1c>
200296c4:	ffffc580 	.word	0xffffc580
200296c8:	ffffc380 	.word	0xffffc380

200296cc <mbedtls_pk_parse_subpubkey>:
200296cc:	2300      	movs	r3, #0
200296ce:	e92d 45f0 	stmdb	sp!, {r4, r5, r6, r7, r8, sl, lr}
200296d2:	b087      	sub	sp, #28
200296d4:	4690      	mov	r8, r2
200296d6:	f88d 3003 	strb.w	r3, [sp, #3]
200296da:	aa01      	add	r2, sp, #4
200296dc:	2330      	movs	r3, #48	@ 0x30
200296de:	4606      	mov	r6, r0
200296e0:	f7fe fa32 	bl	20027b48 <mbedtls_asn1_get_tag>
200296e4:	b128      	cbz	r0, 200296f2 <mbedtls_pk_parse_subpubkey+0x26>
200296e6:	f5a0 5474 	sub.w	r4, r0, #15616	@ 0x3d00
200296ea:	4620      	mov	r0, r4
200296ec:	b007      	add	sp, #28
200296ee:	e8bd 85f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, sl, pc}
200296f2:	9b01      	ldr	r3, [sp, #4]
200296f4:	6837      	ldr	r7, [r6, #0]
200296f6:	4630      	mov	r0, r6
200296f8:	441f      	add	r7, r3
200296fa:	4639      	mov	r1, r7
200296fc:	ab03      	add	r3, sp, #12
200296fe:	f10d 0203 	add.w	r2, sp, #3
20029702:	f7ff ffb9 	bl	20029678 <pk_get_pk_alg>
20029706:	4604      	mov	r4, r0
20029708:	2800      	cmp	r0, #0
2002970a:	d1ee      	bne.n	200296ea <mbedtls_pk_parse_subpubkey+0x1e>
2002970c:	4639      	mov	r1, r7
2002970e:	4630      	mov	r0, r6
20029710:	aa01      	add	r2, sp, #4
20029712:	f7fe fa40 	bl	20027b96 <mbedtls_asn1_get_bitstring_null>
20029716:	b110      	cbz	r0, 2002971e <mbedtls_pk_parse_subpubkey+0x52>
20029718:	f5a0 546c 	sub.w	r4, r0, #15104	@ 0x3b00
2002971c:	e7e5      	b.n	200296ea <mbedtls_pk_parse_subpubkey+0x1e>
2002971e:	6833      	ldr	r3, [r6, #0]
20029720:	9a01      	ldr	r2, [sp, #4]
20029722:	4413      	add	r3, r2
20029724:	429f      	cmp	r7, r3
20029726:	d14b      	bne.n	200297c0 <mbedtls_pk_parse_subpubkey+0xf4>
20029728:	f89d 0003 	ldrb.w	r0, [sp, #3]
2002972c:	f7ff ff5c 	bl	200295e8 <mbedtls_pk_info_from_type>
20029730:	4601      	mov	r1, r0
20029732:	2800      	cmp	r0, #0
20029734:	d046      	beq.n	200297c4 <mbedtls_pk_parse_subpubkey+0xf8>
20029736:	4640      	mov	r0, r8
20029738:	f7ff ff5e 	bl	200295f8 <mbedtls_pk_setup>
2002973c:	4604      	mov	r4, r0
2002973e:	2800      	cmp	r0, #0
20029740:	d1d3      	bne.n	200296ea <mbedtls_pk_parse_subpubkey+0x1e>
20029742:	f89d 3003 	ldrb.w	r3, [sp, #3]
20029746:	2b01      	cmp	r3, #1
20029748:	d138      	bne.n	200297bc <mbedtls_pk_parse_subpubkey+0xf0>
2002974a:	2330      	movs	r3, #48	@ 0x30
2002974c:	4639      	mov	r1, r7
2002974e:	4630      	mov	r0, r6
20029750:	aa02      	add	r2, sp, #8
20029752:	f8d8 5004 	ldr.w	r5, [r8, #4]
20029756:	f7fe f9f7 	bl	20027b48 <mbedtls_asn1_get_tag>
2002975a:	b138      	cbz	r0, 2002976c <mbedtls_pk_parse_subpubkey+0xa0>
2002975c:	f5a0 556c 	sub.w	r5, r0, #15104	@ 0x3b00
20029760:	bb3d      	cbnz	r5, 200297b2 <mbedtls_pk_parse_subpubkey+0xe6>
20029762:	6833      	ldr	r3, [r6, #0]
20029764:	42bb      	cmp	r3, r7
20029766:	d0c0      	beq.n	200296ea <mbedtls_pk_parse_subpubkey+0x1e>
20029768:	4d17      	ldr	r5, [pc, #92]	@ (200297c8 <mbedtls_pk_parse_subpubkey+0xfc>)
2002976a:	e022      	b.n	200297b2 <mbedtls_pk_parse_subpubkey+0xe6>
2002976c:	6833      	ldr	r3, [r6, #0]
2002976e:	9a02      	ldr	r2, [sp, #8]
20029770:	4413      	add	r3, r2
20029772:	429f      	cmp	r7, r3
20029774:	d1f8      	bne.n	20029768 <mbedtls_pk_parse_subpubkey+0x9c>
20029776:	f105 0a08 	add.w	sl, r5, #8
2002977a:	4652      	mov	r2, sl
2002977c:	4639      	mov	r1, r7
2002977e:	4630      	mov	r0, r6
20029780:	f7fe f9f6 	bl	20027b70 <mbedtls_asn1_get_mpi>
20029784:	2800      	cmp	r0, #0
20029786:	d1e9      	bne.n	2002975c <mbedtls_pk_parse_subpubkey+0x90>
20029788:	4639      	mov	r1, r7
2002978a:	4630      	mov	r0, r6
2002978c:	f105 0214 	add.w	r2, r5, #20
20029790:	f7fe f9ee 	bl	20027b70 <mbedtls_asn1_get_mpi>
20029794:	2800      	cmp	r0, #0
20029796:	d1e1      	bne.n	2002975c <mbedtls_pk_parse_subpubkey+0x90>
20029798:	6833      	ldr	r3, [r6, #0]
2002979a:	429f      	cmp	r7, r3
2002979c:	d1e4      	bne.n	20029768 <mbedtls_pk_parse_subpubkey+0x9c>
2002979e:	4628      	mov	r0, r5
200297a0:	f000 f8c2 	bl	20029928 <mbedtls_rsa_check_pubkey>
200297a4:	b920      	cbnz	r0, 200297b0 <mbedtls_pk_parse_subpubkey+0xe4>
200297a6:	4650      	mov	r0, sl
200297a8:	f7fe fcbe 	bl	20028128 <mbedtls_mpi_size>
200297ac:	6068      	str	r0, [r5, #4]
200297ae:	e7d8      	b.n	20029762 <mbedtls_pk_parse_subpubkey+0x96>
200297b0:	4d06      	ldr	r5, [pc, #24]	@ (200297cc <mbedtls_pk_parse_subpubkey+0x100>)
200297b2:	4640      	mov	r0, r8
200297b4:	f7ff ff07 	bl	200295c6 <mbedtls_pk_free>
200297b8:	462c      	mov	r4, r5
200297ba:	e796      	b.n	200296ea <mbedtls_pk_parse_subpubkey+0x1e>
200297bc:	4d04      	ldr	r5, [pc, #16]	@ (200297d0 <mbedtls_pk_parse_subpubkey+0x104>)
200297be:	e7f8      	b.n	200297b2 <mbedtls_pk_parse_subpubkey+0xe6>
200297c0:	4c01      	ldr	r4, [pc, #4]	@ (200297c8 <mbedtls_pk_parse_subpubkey+0xfc>)
200297c2:	e792      	b.n	200296ea <mbedtls_pk_parse_subpubkey+0x1e>
200297c4:	4c02      	ldr	r4, [pc, #8]	@ (200297d0 <mbedtls_pk_parse_subpubkey+0x104>)
200297c6:	e790      	b.n	200296ea <mbedtls_pk_parse_subpubkey+0x1e>
200297c8:	ffffc49a 	.word	0xffffc49a
200297cc:	ffffc500 	.word	0xffffc500
200297d0:	ffffc380 	.word	0xffffc380

200297d4 <mbedtls_pk_parse_public_key>:
200297d4:	4613      	mov	r3, r2
200297d6:	b507      	push	{r0, r1, r2, lr}
200297d8:	4602      	mov	r2, r0
200297da:	9101      	str	r1, [sp, #4]
200297dc:	a801      	add	r0, sp, #4
200297de:	4419      	add	r1, r3
200297e0:	f7ff ff74 	bl	200296cc <mbedtls_pk_parse_subpubkey>
200297e4:	b003      	add	sp, #12
200297e6:	f85d fb04 	ldr.w	pc, [sp], #4

200297ea <rsa_can_do>:
200297ea:	2801      	cmp	r0, #1
200297ec:	d002      	beq.n	200297f4 <rsa_can_do+0xa>
200297ee:	1f83      	subs	r3, r0, #6
200297f0:	4258      	negs	r0, r3
200297f2:	4158      	adcs	r0, r3
200297f4:	4770      	bx	lr

200297f6 <rsa_get_bitlen>:
200297f6:	6840      	ldr	r0, [r0, #4]
200297f8:	00c0      	lsls	r0, r0, #3
200297fa:	4770      	bx	lr

200297fc <rsa_debug>:
200297fc:	2301      	movs	r3, #1
200297fe:	4a06      	ldr	r2, [pc, #24]	@ (20029818 <rsa_debug+0x1c>)
20029800:	700b      	strb	r3, [r1, #0]
20029802:	730b      	strb	r3, [r1, #12]
20029804:	4b05      	ldr	r3, [pc, #20]	@ (2002981c <rsa_debug+0x20>)
20029806:	604a      	str	r2, [r1, #4]
20029808:	f100 0208 	add.w	r2, r0, #8
2002980c:	3014      	adds	r0, #20
2002980e:	608a      	str	r2, [r1, #8]
20029810:	610b      	str	r3, [r1, #16]
20029812:	6148      	str	r0, [r1, #20]
20029814:	4770      	bx	lr
20029816:	bf00      	nop
20029818:	2002b2d0 	.word	0x2002b2d0
2002981c:	2002b2d6 	.word	0x2002b2d6

20029820 <rsa_free_wrap>:
20029820:	b510      	push	{r4, lr}
20029822:	4604      	mov	r4, r0
20029824:	f000 fe7c 	bl	2002a520 <mbedtls_rsa_free>
20029828:	4620      	mov	r0, r4
2002982a:	e8bd 4010 	ldmia.w	sp!, {r4, lr}
2002982e:	f001 b88b 	b.w	2002a948 <free>

20029832 <rsa_alloc_wrap>:
20029832:	b510      	push	{r4, lr}
20029834:	21ac      	movs	r1, #172	@ 0xac
20029836:	2001      	movs	r0, #1
20029838:	f001 f86a 	bl	2002a910 <calloc>
2002983c:	4604      	mov	r4, r0
2002983e:	b118      	cbz	r0, 20029848 <rsa_alloc_wrap+0x16>
20029840:	2200      	movs	r2, #0
20029842:	4611      	mov	r1, r2
20029844:	f000 f862 	bl	2002990c <mbedtls_rsa_init>
20029848:	4620      	mov	r0, r4
2002984a:	bd10      	pop	{r4, pc}

2002984c <rsa_check_pair_wrap>:
2002984c:	f000 b99c 	b.w	20029b88 <mbedtls_rsa_check_pub_priv>

20029850 <rsa_encrypt_wrap>:
20029850:	b4f0      	push	{r4, r5, r6, r7}
20029852:	9f04      	ldr	r7, [sp, #16]
20029854:	6846      	ldr	r6, [r0, #4]
20029856:	460d      	mov	r5, r1
20029858:	603e      	str	r6, [r7, #0]
2002985a:	9f05      	ldr	r7, [sp, #20]
2002985c:	4614      	mov	r4, r2
2002985e:	e9dd 1206 	ldrd	r1, r2, [sp, #24]
20029862:	42be      	cmp	r6, r7
20029864:	d806      	bhi.n	20029874 <rsa_encrypt_wrap+0x24>
20029866:	e9cd 5305 	strd	r5, r3, [sp, #20]
2002986a:	9404      	str	r4, [sp, #16]
2002986c:	2300      	movs	r3, #0
2002986e:	bcf0      	pop	{r4, r5, r6, r7}
20029870:	f000 bbe2 	b.w	2002a038 <mbedtls_rsa_pkcs1_encrypt>
20029874:	4801      	ldr	r0, [pc, #4]	@ (2002987c <rsa_encrypt_wrap+0x2c>)
20029876:	bcf0      	pop	{r4, r5, r6, r7}
20029878:	4770      	bx	lr
2002987a:	bf00      	nop
2002987c:	ffffbc00 	.word	0xffffbc00

20029880 <rsa_decrypt_wrap>:
20029880:	b4f0      	push	{r4, r5, r6, r7}
20029882:	4616      	mov	r6, r2
20029884:	6847      	ldr	r7, [r0, #4]
20029886:	460c      	mov	r4, r1
20029888:	e9dd 5105 	ldrd	r5, r1, [sp, #20]
2002988c:	42b7      	cmp	r7, r6
2002988e:	9a07      	ldr	r2, [sp, #28]
20029890:	d106      	bne.n	200298a0 <rsa_decrypt_wrap+0x20>
20029892:	e9cd 3506 	strd	r3, r5, [sp, #24]
20029896:	9405      	str	r4, [sp, #20]
20029898:	2301      	movs	r3, #1
2002989a:	bcf0      	pop	{r4, r5, r6, r7}
2002989c:	f000 bc6e 	b.w	2002a17c <mbedtls_rsa_pkcs1_decrypt>
200298a0:	4801      	ldr	r0, [pc, #4]	@ (200298a8 <rsa_decrypt_wrap+0x28>)
200298a2:	bcf0      	pop	{r4, r5, r6, r7}
200298a4:	4770      	bx	lr
200298a6:	bf00      	nop
200298a8:	ffffbf80 	.word	0xffffbf80

200298ac <rsa_sign_wrap>:
200298ac:	b4f0      	push	{r4, r5, r6, r7}
200298ae:	460c      	mov	r4, r1
200298b0:	4615      	mov	r5, r2
200298b2:	e9dd 1206 	ldrd	r1, r2, [sp, #24]
200298b6:	6847      	ldr	r7, [r0, #4]
200298b8:	9e05      	ldr	r6, [sp, #20]
200298ba:	6037      	str	r7, [r6, #0]
200298bc:	9e04      	ldr	r6, [sp, #16]
200298be:	e9cd 4304 	strd	r4, r3, [sp, #16]
200298c2:	e9cd 5606 	strd	r5, r6, [sp, #24]
200298c6:	bcf0      	pop	{r4, r5, r6, r7}
200298c8:	2301      	movs	r3, #1
200298ca:	f000 bd31 	b.w	2002a330 <mbedtls_rsa_pkcs1_sign>
	...

200298d0 <rsa_verify_wrap>:
200298d0:	b57f      	push	{r0, r1, r2, r3, r4, r5, r6, lr}
200298d2:	9d09      	ldr	r5, [sp, #36]	@ 0x24
200298d4:	6846      	ldr	r6, [r0, #4]
200298d6:	4604      	mov	r4, r0
200298d8:	42ae      	cmp	r6, r5
200298da:	d811      	bhi.n	20029900 <rsa_verify_wrap+0x30>
200298dc:	e9cd 1300 	strd	r1, r3, [sp]
200298e0:	2300      	movs	r3, #0
200298e2:	9e08      	ldr	r6, [sp, #32]
200298e4:	4619      	mov	r1, r3
200298e6:	e9cd 2602 	strd	r2, r6, [sp, #8]
200298ea:	461a      	mov	r2, r3
200298ec:	f000 fe08 	bl	2002a500 <mbedtls_rsa_pkcs1_verify>
200298f0:	b920      	cbnz	r0, 200298fc <rsa_verify_wrap+0x2c>
200298f2:	6862      	ldr	r2, [r4, #4]
200298f4:	4b03      	ldr	r3, [pc, #12]	@ (20029904 <rsa_verify_wrap+0x34>)
200298f6:	42aa      	cmp	r2, r5
200298f8:	bf38      	it	cc
200298fa:	4618      	movcc	r0, r3
200298fc:	b004      	add	sp, #16
200298fe:	bd70      	pop	{r4, r5, r6, pc}
20029900:	4801      	ldr	r0, [pc, #4]	@ (20029908 <rsa_verify_wrap+0x38>)
20029902:	e7fb      	b.n	200298fc <rsa_verify_wrap+0x2c>
20029904:	ffffc700 	.word	0xffffc700
20029908:	ffffbc80 	.word	0xffffbc80

2002990c <mbedtls_rsa_init>:
2002990c:	b570      	push	{r4, r5, r6, lr}
2002990e:	4604      	mov	r4, r0
20029910:	460e      	mov	r6, r1
20029912:	4615      	mov	r5, r2
20029914:	2100      	movs	r1, #0
20029916:	22ac      	movs	r2, #172	@ 0xac
20029918:	f001 f8dc 	bl	2002aad4 <memset>
2002991c:	e9c4 6529 	strd	r6, r5, [r4, #164]	@ 0xa4
20029920:	bd70      	pop	{r4, r5, r6, pc}

20029922 <mbedtls_rsa_set_padding>:
20029922:	e9c0 1229 	strd	r1, r2, [r0, #164]	@ 0xa4
20029926:	4770      	bx	lr

20029928 <mbedtls_rsa_check_pubkey>:
20029928:	b538      	push	{r3, r4, r5, lr}
2002992a:	6902      	ldr	r2, [r0, #16]
2002992c:	4604      	mov	r4, r0
2002992e:	b10a      	cbz	r2, 20029934 <mbedtls_rsa_check_pubkey+0xc>
20029930:	69c3      	ldr	r3, [r0, #28]
20029932:	b90b      	cbnz	r3, 20029938 <mbedtls_rsa_check_pubkey+0x10>
20029934:	4811      	ldr	r0, [pc, #68]	@ (2002997c <mbedtls_rsa_check_pubkey+0x54>)
20029936:	bd38      	pop	{r3, r4, r5, pc}
20029938:	6812      	ldr	r2, [r2, #0]
2002993a:	07d2      	lsls	r2, r2, #31
2002993c:	d5fa      	bpl.n	20029934 <mbedtls_rsa_check_pubkey+0xc>
2002993e:	681b      	ldr	r3, [r3, #0]
20029940:	07db      	lsls	r3, r3, #31
20029942:	d5f7      	bpl.n	20029934 <mbedtls_rsa_check_pubkey+0xc>
20029944:	f100 0508 	add.w	r5, r0, #8
20029948:	4628      	mov	r0, r5
2002994a:	f7fe fbd0 	bl	200280ee <mbedtls_mpi_bitlen>
2002994e:	287f      	cmp	r0, #127	@ 0x7f
20029950:	d9f0      	bls.n	20029934 <mbedtls_rsa_check_pubkey+0xc>
20029952:	4628      	mov	r0, r5
20029954:	f7fe fbcb 	bl	200280ee <mbedtls_mpi_bitlen>
20029958:	f5b0 5f00 	cmp.w	r0, #8192	@ 0x2000
2002995c:	d8ea      	bhi.n	20029934 <mbedtls_rsa_check_pubkey+0xc>
2002995e:	3414      	adds	r4, #20
20029960:	4620      	mov	r0, r4
20029962:	f7fe fbc4 	bl	200280ee <mbedtls_mpi_bitlen>
20029966:	2801      	cmp	r0, #1
20029968:	d9e4      	bls.n	20029934 <mbedtls_rsa_check_pubkey+0xc>
2002996a:	4629      	mov	r1, r5
2002996c:	4620      	mov	r0, r4
2002996e:	f7fe fd71 	bl	20028454 <mbedtls_mpi_cmp_mpi>
20029972:	2800      	cmp	r0, #0
20029974:	dade      	bge.n	20029934 <mbedtls_rsa_check_pubkey+0xc>
20029976:	2000      	movs	r0, #0
20029978:	e7dd      	b.n	20029936 <mbedtls_rsa_check_pubkey+0xe>
2002997a:	bf00      	nop
2002997c:	ffffbe00 	.word	0xffffbe00

20029980 <mbedtls_rsa_check_privkey>:
20029980:	e92d 43f0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, lr}
20029984:	b0a9      	sub	sp, #164	@ 0xa4
20029986:	4605      	mov	r5, r0
20029988:	f7ff ffce 	bl	20029928 <mbedtls_rsa_check_pubkey>
2002998c:	b120      	cbz	r0, 20029998 <mbedtls_rsa_check_privkey+0x18>
2002998e:	4c7d      	ldr	r4, [pc, #500]	@ (20029b84 <mbedtls_rsa_check_privkey+0x204>)
20029990:	4620      	mov	r0, r4
20029992:	b029      	add	sp, #164	@ 0xa4
20029994:	e8bd 83f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, pc}
20029998:	6b6b      	ldr	r3, [r5, #52]	@ 0x34
2002999a:	2b00      	cmp	r3, #0
2002999c:	d0f7      	beq.n	2002998e <mbedtls_rsa_check_privkey+0xe>
2002999e:	6c2b      	ldr	r3, [r5, #64]	@ 0x40
200299a0:	2b00      	cmp	r3, #0
200299a2:	d0f4      	beq.n	2002998e <mbedtls_rsa_check_privkey+0xe>
200299a4:	6aab      	ldr	r3, [r5, #40]	@ 0x28
200299a6:	2b00      	cmp	r3, #0
200299a8:	d0f1      	beq.n	2002998e <mbedtls_rsa_check_privkey+0xe>
200299aa:	a801      	add	r0, sp, #4
200299ac:	f7fe fafa 	bl	20027fa4 <mbedtls_mpi_init>
200299b0:	a804      	add	r0, sp, #16
200299b2:	f7fe faf7 	bl	20027fa4 <mbedtls_mpi_init>
200299b6:	a807      	add	r0, sp, #28
200299b8:	f7fe faf4 	bl	20027fa4 <mbedtls_mpi_init>
200299bc:	a80a      	add	r0, sp, #40	@ 0x28
200299be:	f7fe faf1 	bl	20027fa4 <mbedtls_mpi_init>
200299c2:	a80d      	add	r0, sp, #52	@ 0x34
200299c4:	f7fe faee 	bl	20027fa4 <mbedtls_mpi_init>
200299c8:	a810      	add	r0, sp, #64	@ 0x40
200299ca:	f7fe faeb 	bl	20027fa4 <mbedtls_mpi_init>
200299ce:	a813      	add	r0, sp, #76	@ 0x4c
200299d0:	f7fe fae8 	bl	20027fa4 <mbedtls_mpi_init>
200299d4:	a816      	add	r0, sp, #88	@ 0x58
200299d6:	f7fe fae5 	bl	20027fa4 <mbedtls_mpi_init>
200299da:	a819      	add	r0, sp, #100	@ 0x64
200299dc:	f7fe fae2 	bl	20027fa4 <mbedtls_mpi_init>
200299e0:	a81c      	add	r0, sp, #112	@ 0x70
200299e2:	f7fe fadf 	bl	20027fa4 <mbedtls_mpi_init>
200299e6:	a81f      	add	r0, sp, #124	@ 0x7c
200299e8:	f7fe fadc 	bl	20027fa4 <mbedtls_mpi_init>
200299ec:	a822      	add	r0, sp, #136	@ 0x88
200299ee:	f7fe fad9 	bl	20027fa4 <mbedtls_mpi_init>
200299f2:	f105 072c 	add.w	r7, r5, #44	@ 0x2c
200299f6:	a825      	add	r0, sp, #148	@ 0x94
200299f8:	f105 0638 	add.w	r6, r5, #56	@ 0x38
200299fc:	f7fe fad2 	bl	20027fa4 <mbedtls_mpi_init>
20029a00:	4632      	mov	r2, r6
20029a02:	4639      	mov	r1, r7
20029a04:	a801      	add	r0, sp, #4
20029a06:	f7fe fe75 	bl	200286f4 <mbedtls_mpi_mul_mpi>
20029a0a:	4604      	mov	r4, r0
20029a0c:	2800      	cmp	r0, #0
20029a0e:	d15e      	bne.n	20029ace <mbedtls_rsa_check_privkey+0x14e>
20029a10:	f105 0820 	add.w	r8, r5, #32
20029a14:	f105 0914 	add.w	r9, r5, #20
20029a18:	464a      	mov	r2, r9
20029a1a:	4641      	mov	r1, r8
20029a1c:	a804      	add	r0, sp, #16
20029a1e:	f7fe fe69 	bl	200286f4 <mbedtls_mpi_mul_mpi>
20029a22:	4604      	mov	r4, r0
20029a24:	2800      	cmp	r0, #0
20029a26:	d152      	bne.n	20029ace <mbedtls_rsa_check_privkey+0x14e>
20029a28:	2201      	movs	r2, #1
20029a2a:	4639      	mov	r1, r7
20029a2c:	a807      	add	r0, sp, #28
20029a2e:	f7fe fe4b 	bl	200286c8 <mbedtls_mpi_sub_int>
20029a32:	4604      	mov	r4, r0
20029a34:	2800      	cmp	r0, #0
20029a36:	d14a      	bne.n	20029ace <mbedtls_rsa_check_privkey+0x14e>
20029a38:	2201      	movs	r2, #1
20029a3a:	4631      	mov	r1, r6
20029a3c:	a80a      	add	r0, sp, #40	@ 0x28
20029a3e:	f7fe fe43 	bl	200286c8 <mbedtls_mpi_sub_int>
20029a42:	4604      	mov	r4, r0
20029a44:	2800      	cmp	r0, #0
20029a46:	d142      	bne.n	20029ace <mbedtls_rsa_check_privkey+0x14e>
20029a48:	aa0a      	add	r2, sp, #40	@ 0x28
20029a4a:	a907      	add	r1, sp, #28
20029a4c:	a80d      	add	r0, sp, #52	@ 0x34
20029a4e:	f7fe fe51 	bl	200286f4 <mbedtls_mpi_mul_mpi>
20029a52:	4604      	mov	r4, r0
20029a54:	2800      	cmp	r0, #0
20029a56:	d13a      	bne.n	20029ace <mbedtls_rsa_check_privkey+0x14e>
20029a58:	4649      	mov	r1, r9
20029a5a:	aa0d      	add	r2, sp, #52	@ 0x34
20029a5c:	a813      	add	r0, sp, #76	@ 0x4c
20029a5e:	f7ff fb04 	bl	2002906a <mbedtls_mpi_gcd>
20029a62:	4604      	mov	r4, r0
20029a64:	2800      	cmp	r0, #0
20029a66:	d132      	bne.n	20029ace <mbedtls_rsa_check_privkey+0x14e>
20029a68:	aa0a      	add	r2, sp, #40	@ 0x28
20029a6a:	a907      	add	r1, sp, #28
20029a6c:	a816      	add	r0, sp, #88	@ 0x58
20029a6e:	f7ff fafc 	bl	2002906a <mbedtls_mpi_gcd>
20029a72:	4604      	mov	r4, r0
20029a74:	bb58      	cbnz	r0, 20029ace <mbedtls_rsa_check_privkey+0x14e>
20029a76:	ab16      	add	r3, sp, #88	@ 0x58
20029a78:	aa0d      	add	r2, sp, #52	@ 0x34
20029a7a:	a91c      	add	r1, sp, #112	@ 0x70
20029a7c:	a819      	add	r0, sp, #100	@ 0x64
20029a7e:	f7fe feaa 	bl	200287d6 <mbedtls_mpi_div_mpi>
20029a82:	4604      	mov	r4, r0
20029a84:	bb18      	cbnz	r0, 20029ace <mbedtls_rsa_check_privkey+0x14e>
20029a86:	aa19      	add	r2, sp, #100	@ 0x64
20029a88:	a904      	add	r1, sp, #16
20029a8a:	a810      	add	r0, sp, #64	@ 0x40
20029a8c:	f7ff f8a7 	bl	20028bde <mbedtls_mpi_mod_mpi>
20029a90:	4604      	mov	r4, r0
20029a92:	b9e0      	cbnz	r0, 20029ace <mbedtls_rsa_check_privkey+0x14e>
20029a94:	4641      	mov	r1, r8
20029a96:	aa07      	add	r2, sp, #28
20029a98:	a81f      	add	r0, sp, #124	@ 0x7c
20029a9a:	f7ff f8a0 	bl	20028bde <mbedtls_mpi_mod_mpi>
20029a9e:	4604      	mov	r4, r0
20029aa0:	b9a8      	cbnz	r0, 20029ace <mbedtls_rsa_check_privkey+0x14e>
20029aa2:	4641      	mov	r1, r8
20029aa4:	aa0a      	add	r2, sp, #40	@ 0x28
20029aa6:	a822      	add	r0, sp, #136	@ 0x88
20029aa8:	f7ff f899 	bl	20028bde <mbedtls_mpi_mod_mpi>
20029aac:	4604      	mov	r4, r0
20029aae:	b970      	cbnz	r0, 20029ace <mbedtls_rsa_check_privkey+0x14e>
20029ab0:	463a      	mov	r2, r7
20029ab2:	4631      	mov	r1, r6
20029ab4:	a825      	add	r0, sp, #148	@ 0x94
20029ab6:	f7ff fb73 	bl	200291a0 <mbedtls_mpi_inv_mod>
20029aba:	4604      	mov	r4, r0
20029abc:	b938      	cbnz	r0, 20029ace <mbedtls_rsa_check_privkey+0x14e>
20029abe:	f105 0108 	add.w	r1, r5, #8
20029ac2:	a801      	add	r0, sp, #4
20029ac4:	f7fe fcc6 	bl	20028454 <mbedtls_mpi_cmp_mpi>
20029ac8:	2800      	cmp	r0, #0
20029aca:	d031      	beq.n	20029b30 <mbedtls_rsa_check_privkey+0x1b0>
20029acc:	4c2d      	ldr	r4, [pc, #180]	@ (20029b84 <mbedtls_rsa_check_privkey+0x204>)
20029ace:	a801      	add	r0, sp, #4
20029ad0:	f7fe fa6f 	bl	20027fb2 <mbedtls_mpi_free>
20029ad4:	a804      	add	r0, sp, #16
20029ad6:	f7fe fa6c 	bl	20027fb2 <mbedtls_mpi_free>
20029ada:	a807      	add	r0, sp, #28
20029adc:	f7fe fa69 	bl	20027fb2 <mbedtls_mpi_free>
20029ae0:	a80a      	add	r0, sp, #40	@ 0x28
20029ae2:	f7fe fa66 	bl	20027fb2 <mbedtls_mpi_free>
20029ae6:	a80d      	add	r0, sp, #52	@ 0x34
20029ae8:	f7fe fa63 	bl	20027fb2 <mbedtls_mpi_free>
20029aec:	a810      	add	r0, sp, #64	@ 0x40
20029aee:	f7fe fa60 	bl	20027fb2 <mbedtls_mpi_free>
20029af2:	a813      	add	r0, sp, #76	@ 0x4c
20029af4:	f7fe fa5d 	bl	20027fb2 <mbedtls_mpi_free>
20029af8:	a816      	add	r0, sp, #88	@ 0x58
20029afa:	f7fe fa5a 	bl	20027fb2 <mbedtls_mpi_free>
20029afe:	a819      	add	r0, sp, #100	@ 0x64
20029b00:	f7fe fa57 	bl	20027fb2 <mbedtls_mpi_free>
20029b04:	a81c      	add	r0, sp, #112	@ 0x70
20029b06:	f7fe fa54 	bl	20027fb2 <mbedtls_mpi_free>
20029b0a:	a81f      	add	r0, sp, #124	@ 0x7c
20029b0c:	f7fe fa51 	bl	20027fb2 <mbedtls_mpi_free>
20029b10:	a822      	add	r0, sp, #136	@ 0x88
20029b12:	f7fe fa4e 	bl	20027fb2 <mbedtls_mpi_free>
20029b16:	a825      	add	r0, sp, #148	@ 0x94
20029b18:	f7fe fa4b 	bl	20027fb2 <mbedtls_mpi_free>
20029b1c:	f514 4f84 	cmn.w	r4, #16896	@ 0x4200
20029b20:	f43f af35 	beq.w	2002998e <mbedtls_rsa_check_privkey+0xe>
20029b24:	2c00      	cmp	r4, #0
20029b26:	f43f af33 	beq.w	20029990 <mbedtls_rsa_check_privkey+0x10>
20029b2a:	f5a4 4484 	sub.w	r4, r4, #16896	@ 0x4200
20029b2e:	e72f      	b.n	20029990 <mbedtls_rsa_check_privkey+0x10>
20029b30:	f105 0144 	add.w	r1, r5, #68	@ 0x44
20029b34:	a81f      	add	r0, sp, #124	@ 0x7c
20029b36:	f7fe fc8d 	bl	20028454 <mbedtls_mpi_cmp_mpi>
20029b3a:	2800      	cmp	r0, #0
20029b3c:	d1c6      	bne.n	20029acc <mbedtls_rsa_check_privkey+0x14c>
20029b3e:	f105 0150 	add.w	r1, r5, #80	@ 0x50
20029b42:	a822      	add	r0, sp, #136	@ 0x88
20029b44:	f7fe fc86 	bl	20028454 <mbedtls_mpi_cmp_mpi>
20029b48:	2800      	cmp	r0, #0
20029b4a:	d1bf      	bne.n	20029acc <mbedtls_rsa_check_privkey+0x14c>
20029b4c:	f105 015c 	add.w	r1, r5, #92	@ 0x5c
20029b50:	a825      	add	r0, sp, #148	@ 0x94
20029b52:	f7fe fc7f 	bl	20028454 <mbedtls_mpi_cmp_mpi>
20029b56:	2800      	cmp	r0, #0
20029b58:	d1b8      	bne.n	20029acc <mbedtls_rsa_check_privkey+0x14c>
20029b5a:	2100      	movs	r1, #0
20029b5c:	a81c      	add	r0, sp, #112	@ 0x70
20029b5e:	f7fe fcba 	bl	200284d6 <mbedtls_mpi_cmp_int>
20029b62:	2800      	cmp	r0, #0
20029b64:	d1b2      	bne.n	20029acc <mbedtls_rsa_check_privkey+0x14c>
20029b66:	2101      	movs	r1, #1
20029b68:	a810      	add	r0, sp, #64	@ 0x40
20029b6a:	f7fe fcb4 	bl	200284d6 <mbedtls_mpi_cmp_int>
20029b6e:	2800      	cmp	r0, #0
20029b70:	d1ac      	bne.n	20029acc <mbedtls_rsa_check_privkey+0x14c>
20029b72:	2101      	movs	r1, #1
20029b74:	a813      	add	r0, sp, #76	@ 0x4c
20029b76:	f7fe fcae 	bl	200284d6 <mbedtls_mpi_cmp_int>
20029b7a:	4604      	mov	r4, r0
20029b7c:	2800      	cmp	r0, #0
20029b7e:	d1a5      	bne.n	20029acc <mbedtls_rsa_check_privkey+0x14c>
20029b80:	e7a5      	b.n	20029ace <mbedtls_rsa_check_privkey+0x14e>
20029b82:	bf00      	nop
20029b84:	ffffbe00 	.word	0xffffbe00

20029b88 <mbedtls_rsa_check_pub_priv>:
20029b88:	b538      	push	{r3, r4, r5, lr}
20029b8a:	4605      	mov	r5, r0
20029b8c:	460c      	mov	r4, r1
20029b8e:	f7ff fecb 	bl	20029928 <mbedtls_rsa_check_pubkey>
20029b92:	b918      	cbnz	r0, 20029b9c <mbedtls_rsa_check_pub_priv+0x14>
20029b94:	4620      	mov	r0, r4
20029b96:	f7ff fef3 	bl	20029980 <mbedtls_rsa_check_privkey>
20029b9a:	b108      	cbz	r0, 20029ba0 <mbedtls_rsa_check_pub_priv+0x18>
20029b9c:	4809      	ldr	r0, [pc, #36]	@ (20029bc4 <mbedtls_rsa_check_pub_priv+0x3c>)
20029b9e:	bd38      	pop	{r3, r4, r5, pc}
20029ba0:	f104 0108 	add.w	r1, r4, #8
20029ba4:	f105 0008 	add.w	r0, r5, #8
20029ba8:	f7fe fc54 	bl	20028454 <mbedtls_mpi_cmp_mpi>
20029bac:	2800      	cmp	r0, #0
20029bae:	d1f5      	bne.n	20029b9c <mbedtls_rsa_check_pub_priv+0x14>
20029bb0:	f104 0114 	add.w	r1, r4, #20
20029bb4:	f105 0014 	add.w	r0, r5, #20
20029bb8:	f7fe fc4c 	bl	20028454 <mbedtls_mpi_cmp_mpi>
20029bbc:	2800      	cmp	r0, #0
20029bbe:	d0ee      	beq.n	20029b9e <mbedtls_rsa_check_pub_priv+0x16>
20029bc0:	e7ec      	b.n	20029b9c <mbedtls_rsa_check_pub_priv+0x14>
20029bc2:	bf00      	nop
20029bc4:	ffffbe00 	.word	0xffffbe00

20029bc8 <mbedtls_rsa_public>:
20029bc8:	b5f0      	push	{r4, r5, r6, r7, lr}
20029bca:	460c      	mov	r4, r1
20029bcc:	4605      	mov	r5, r0
20029bce:	b087      	sub	sp, #28
20029bd0:	a803      	add	r0, sp, #12
20029bd2:	4616      	mov	r6, r2
20029bd4:	f7fe f9e6 	bl	20027fa4 <mbedtls_mpi_init>
20029bd8:	4621      	mov	r1, r4
20029bda:	686a      	ldr	r2, [r5, #4]
20029bdc:	a803      	add	r0, sp, #12
20029bde:	f7fe faa9 	bl	20028134 <mbedtls_mpi_read_binary>
20029be2:	4604      	mov	r4, r0
20029be4:	b9d0      	cbnz	r0, 20029c1c <mbedtls_rsa_public+0x54>
20029be6:	f105 0408 	add.w	r4, r5, #8
20029bea:	4621      	mov	r1, r4
20029bec:	a803      	add	r0, sp, #12
20029bee:	f7fe fc31 	bl	20028454 <mbedtls_mpi_cmp_mpi>
20029bf2:	2800      	cmp	r0, #0
20029bf4:	da1b      	bge.n	20029c2e <mbedtls_rsa_public+0x66>
20029bf6:	f105 0368 	add.w	r3, r5, #104	@ 0x68
20029bfa:	a903      	add	r1, sp, #12
20029bfc:	686f      	ldr	r7, [r5, #4]
20029bfe:	4608      	mov	r0, r1
20029c00:	9300      	str	r3, [sp, #0]
20029c02:	f105 0214 	add.w	r2, r5, #20
20029c06:	4623      	mov	r3, r4
20029c08:	f7ff f81b 	bl	20028c42 <mbedtls_mpi_exp_mod>
20029c0c:	4604      	mov	r4, r0
20029c0e:	b928      	cbnz	r0, 20029c1c <mbedtls_rsa_public+0x54>
20029c10:	463a      	mov	r2, r7
20029c12:	4631      	mov	r1, r6
20029c14:	a803      	add	r0, sp, #12
20029c16:	f7fe fac2 	bl	2002819e <mbedtls_mpi_write_binary>
20029c1a:	4604      	mov	r4, r0
20029c1c:	a803      	add	r0, sp, #12
20029c1e:	f7fe f9c8 	bl	20027fb2 <mbedtls_mpi_free>
20029c22:	b10c      	cbz	r4, 20029c28 <mbedtls_rsa_public+0x60>
20029c24:	f5a4 4485 	sub.w	r4, r4, #17024	@ 0x4280
20029c28:	4620      	mov	r0, r4
20029c2a:	b007      	add	sp, #28
20029c2c:	bdf0      	pop	{r4, r5, r6, r7, pc}
20029c2e:	f06f 0403 	mvn.w	r4, #3
20029c32:	e7f3      	b.n	20029c1c <mbedtls_rsa_public+0x54>

20029c34 <mbedtls_rsa_private>:
20029c34:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
20029c38:	461e      	mov	r6, r3
20029c3a:	6b43      	ldr	r3, [r0, #52]	@ 0x34
20029c3c:	4604      	mov	r4, r0
20029c3e:	460d      	mov	r5, r1
20029c40:	4617      	mov	r7, r2
20029c42:	b09d      	sub	sp, #116	@ 0x74
20029c44:	2b00      	cmp	r3, #0
20029c46:	f000 8179 	beq.w	20029f3c <mbedtls_rsa_private+0x308>
20029c4a:	6c03      	ldr	r3, [r0, #64]	@ 0x40
20029c4c:	2b00      	cmp	r3, #0
20029c4e:	f000 8175 	beq.w	20029f3c <mbedtls_rsa_private+0x308>
20029c52:	6a83      	ldr	r3, [r0, #40]	@ 0x28
20029c54:	2b00      	cmp	r3, #0
20029c56:	f000 8171 	beq.w	20029f3c <mbedtls_rsa_private+0x308>
20029c5a:	a804      	add	r0, sp, #16
20029c5c:	f7fe f9a2 	bl	20027fa4 <mbedtls_mpi_init>
20029c60:	a807      	add	r0, sp, #28
20029c62:	f7fe f99f 	bl	20027fa4 <mbedtls_mpi_init>
20029c66:	a80a      	add	r0, sp, #40	@ 0x28
20029c68:	f7fe f99c 	bl	20027fa4 <mbedtls_mpi_init>
20029c6c:	a80d      	add	r0, sp, #52	@ 0x34
20029c6e:	f7fe f999 	bl	20027fa4 <mbedtls_mpi_init>
20029c72:	a810      	add	r0, sp, #64	@ 0x40
20029c74:	f7fe f996 	bl	20027fa4 <mbedtls_mpi_init>
20029c78:	a813      	add	r0, sp, #76	@ 0x4c
20029c7a:	f7fe f993 	bl	20027fa4 <mbedtls_mpi_init>
20029c7e:	b12d      	cbz	r5, 20029c8c <mbedtls_rsa_private+0x58>
20029c80:	a816      	add	r0, sp, #88	@ 0x58
20029c82:	f7fe f98f 	bl	20027fa4 <mbedtls_mpi_init>
20029c86:	a819      	add	r0, sp, #100	@ 0x64
20029c88:	f7fe f98c 	bl	20027fa4 <mbedtls_mpi_init>
20029c8c:	4631      	mov	r1, r6
20029c8e:	6862      	ldr	r2, [r4, #4]
20029c90:	a804      	add	r0, sp, #16
20029c92:	f7fe fa4f 	bl	20028134 <mbedtls_mpi_read_binary>
20029c96:	4603      	mov	r3, r0
20029c98:	2800      	cmp	r0, #0
20029c9a:	f040 80e0 	bne.w	20029e5e <mbedtls_rsa_private+0x22a>
20029c9e:	f104 0608 	add.w	r6, r4, #8
20029ca2:	4631      	mov	r1, r6
20029ca4:	a804      	add	r0, sp, #16
20029ca6:	f7fe fbd5 	bl	20028454 <mbedtls_mpi_cmp_mpi>
20029caa:	2800      	cmp	r0, #0
20029cac:	f280 8143 	bge.w	20029f36 <mbedtls_rsa_private+0x302>
20029cb0:	f104 0a44 	add.w	sl, r4, #68	@ 0x44
20029cb4:	f104 0950 	add.w	r9, r4, #80	@ 0x50
20029cb8:	2d00      	cmp	r5, #0
20029cba:	f000 8089 	beq.w	20029dd0 <mbedtls_rsa_private+0x19c>
20029cbe:	f8d4 30a0 	ldr.w	r3, [r4, #160]	@ 0xa0
20029cc2:	2b00      	cmp	r3, #0
20029cc4:	f000 80f4 	beq.w	20029eb0 <mbedtls_rsa_private+0x27c>
20029cc8:	f104 088c 	add.w	r8, r4, #140	@ 0x8c
20029ccc:	4642      	mov	r2, r8
20029cce:	4641      	mov	r1, r8
20029cd0:	4640      	mov	r0, r8
20029cd2:	f7fe fd0f 	bl	200286f4 <mbedtls_mpi_mul_mpi>
20029cd6:	4603      	mov	r3, r0
20029cd8:	2800      	cmp	r0, #0
20029cda:	f040 80c0 	bne.w	20029e5e <mbedtls_rsa_private+0x22a>
20029cde:	4632      	mov	r2, r6
20029ce0:	4641      	mov	r1, r8
20029ce2:	4640      	mov	r0, r8
20029ce4:	f7fe ff7b 	bl	20028bde <mbedtls_mpi_mod_mpi>
20029ce8:	4603      	mov	r3, r0
20029cea:	2800      	cmp	r0, #0
20029cec:	f040 80b7 	bne.w	20029e5e <mbedtls_rsa_private+0x22a>
20029cf0:	f104 0898 	add.w	r8, r4, #152	@ 0x98
20029cf4:	4642      	mov	r2, r8
20029cf6:	4641      	mov	r1, r8
20029cf8:	4640      	mov	r0, r8
20029cfa:	f7fe fcfb 	bl	200286f4 <mbedtls_mpi_mul_mpi>
20029cfe:	4603      	mov	r3, r0
20029d00:	2800      	cmp	r0, #0
20029d02:	f040 80ac 	bne.w	20029e5e <mbedtls_rsa_private+0x22a>
20029d06:	4632      	mov	r2, r6
20029d08:	4641      	mov	r1, r8
20029d0a:	4640      	mov	r0, r8
20029d0c:	f7fe ff67 	bl	20028bde <mbedtls_mpi_mod_mpi>
20029d10:	4603      	mov	r3, r0
20029d12:	2800      	cmp	r0, #0
20029d14:	f040 80a3 	bne.w	20029e5e <mbedtls_rsa_private+0x22a>
20029d18:	a904      	add	r1, sp, #16
20029d1a:	4608      	mov	r0, r1
20029d1c:	f104 028c 	add.w	r2, r4, #140	@ 0x8c
20029d20:	f7fe fce8 	bl	200286f4 <mbedtls_mpi_mul_mpi>
20029d24:	4603      	mov	r3, r0
20029d26:	2800      	cmp	r0, #0
20029d28:	f040 8099 	bne.w	20029e5e <mbedtls_rsa_private+0x22a>
20029d2c:	a904      	add	r1, sp, #16
20029d2e:	4632      	mov	r2, r6
20029d30:	4608      	mov	r0, r1
20029d32:	f7fe ff54 	bl	20028bde <mbedtls_mpi_mod_mpi>
20029d36:	4603      	mov	r3, r0
20029d38:	2800      	cmp	r0, #0
20029d3a:	f040 8090 	bne.w	20029e5e <mbedtls_rsa_private+0x22a>
20029d3e:	2201      	movs	r2, #1
20029d40:	f104 012c 	add.w	r1, r4, #44	@ 0x2c
20029d44:	a80d      	add	r0, sp, #52	@ 0x34
20029d46:	f7fe fcbf 	bl	200286c8 <mbedtls_mpi_sub_int>
20029d4a:	4603      	mov	r3, r0
20029d4c:	2800      	cmp	r0, #0
20029d4e:	f040 8086 	bne.w	20029e5e <mbedtls_rsa_private+0x22a>
20029d52:	2201      	movs	r2, #1
20029d54:	f104 0138 	add.w	r1, r4, #56	@ 0x38
20029d58:	a810      	add	r0, sp, #64	@ 0x40
20029d5a:	f7fe fcb5 	bl	200286c8 <mbedtls_mpi_sub_int>
20029d5e:	4603      	mov	r3, r0
20029d60:	2800      	cmp	r0, #0
20029d62:	d17c      	bne.n	20029e5e <mbedtls_rsa_private+0x22a>
20029d64:	463b      	mov	r3, r7
20029d66:	462a      	mov	r2, r5
20029d68:	211c      	movs	r1, #28
20029d6a:	a813      	add	r0, sp, #76	@ 0x4c
20029d6c:	f7ff f9fb 	bl	20029166 <mbedtls_mpi_fill_random>
20029d70:	4603      	mov	r3, r0
20029d72:	2800      	cmp	r0, #0
20029d74:	d173      	bne.n	20029e5e <mbedtls_rsa_private+0x22a>
20029d76:	aa13      	add	r2, sp, #76	@ 0x4c
20029d78:	a90d      	add	r1, sp, #52	@ 0x34
20029d7a:	a816      	add	r0, sp, #88	@ 0x58
20029d7c:	f7fe fcba 	bl	200286f4 <mbedtls_mpi_mul_mpi>
20029d80:	4603      	mov	r3, r0
20029d82:	2800      	cmp	r0, #0
20029d84:	d16b      	bne.n	20029e5e <mbedtls_rsa_private+0x22a>
20029d86:	a916      	add	r1, sp, #88	@ 0x58
20029d88:	4652      	mov	r2, sl
20029d8a:	4608      	mov	r0, r1
20029d8c:	f7fe fc4f 	bl	2002862e <mbedtls_mpi_add_mpi>
20029d90:	4603      	mov	r3, r0
20029d92:	2800      	cmp	r0, #0
20029d94:	d163      	bne.n	20029e5e <mbedtls_rsa_private+0x22a>
20029d96:	463b      	mov	r3, r7
20029d98:	462a      	mov	r2, r5
20029d9a:	211c      	movs	r1, #28
20029d9c:	a813      	add	r0, sp, #76	@ 0x4c
20029d9e:	f7ff f9e2 	bl	20029166 <mbedtls_mpi_fill_random>
20029da2:	4603      	mov	r3, r0
20029da4:	2800      	cmp	r0, #0
20029da6:	d15a      	bne.n	20029e5e <mbedtls_rsa_private+0x22a>
20029da8:	aa13      	add	r2, sp, #76	@ 0x4c
20029daa:	a910      	add	r1, sp, #64	@ 0x40
20029dac:	a819      	add	r0, sp, #100	@ 0x64
20029dae:	f7fe fca1 	bl	200286f4 <mbedtls_mpi_mul_mpi>
20029db2:	4603      	mov	r3, r0
20029db4:	2800      	cmp	r0, #0
20029db6:	d152      	bne.n	20029e5e <mbedtls_rsa_private+0x22a>
20029db8:	a919      	add	r1, sp, #100	@ 0x64
20029dba:	464a      	mov	r2, r9
20029dbc:	4608      	mov	r0, r1
20029dbe:	f7fe fc36 	bl	2002862e <mbedtls_mpi_add_mpi>
20029dc2:	4603      	mov	r3, r0
20029dc4:	2800      	cmp	r0, #0
20029dc6:	d14a      	bne.n	20029e5e <mbedtls_rsa_private+0x22a>
20029dc8:	f10d 0964 	add.w	r9, sp, #100	@ 0x64
20029dcc:	f10d 0a58 	add.w	sl, sp, #88	@ 0x58
20029dd0:	f104 0374 	add.w	r3, r4, #116	@ 0x74
20029dd4:	f104 082c 	add.w	r8, r4, #44	@ 0x2c
20029dd8:	9300      	str	r3, [sp, #0]
20029dda:	4652      	mov	r2, sl
20029ddc:	4643      	mov	r3, r8
20029dde:	a904      	add	r1, sp, #16
20029de0:	a807      	add	r0, sp, #28
20029de2:	f7fe ff2e 	bl	20028c42 <mbedtls_mpi_exp_mod>
20029de6:	4603      	mov	r3, r0
20029de8:	2800      	cmp	r0, #0
20029dea:	d138      	bne.n	20029e5e <mbedtls_rsa_private+0x22a>
20029dec:	f104 0380 	add.w	r3, r4, #128	@ 0x80
20029df0:	f104 0738 	add.w	r7, r4, #56	@ 0x38
20029df4:	9300      	str	r3, [sp, #0]
20029df6:	464a      	mov	r2, r9
20029df8:	463b      	mov	r3, r7
20029dfa:	a904      	add	r1, sp, #16
20029dfc:	a80a      	add	r0, sp, #40	@ 0x28
20029dfe:	f7fe ff20 	bl	20028c42 <mbedtls_mpi_exp_mod>
20029e02:	4603      	mov	r3, r0
20029e04:	bb58      	cbnz	r0, 20029e5e <mbedtls_rsa_private+0x22a>
20029e06:	aa0a      	add	r2, sp, #40	@ 0x28
20029e08:	a907      	add	r1, sp, #28
20029e0a:	a804      	add	r0, sp, #16
20029e0c:	f7fe fc35 	bl	2002867a <mbedtls_mpi_sub_mpi>
20029e10:	4603      	mov	r3, r0
20029e12:	bb20      	cbnz	r0, 20029e5e <mbedtls_rsa_private+0x22a>
20029e14:	f104 025c 	add.w	r2, r4, #92	@ 0x5c
20029e18:	a904      	add	r1, sp, #16
20029e1a:	a807      	add	r0, sp, #28
20029e1c:	f7fe fc6a 	bl	200286f4 <mbedtls_mpi_mul_mpi>
20029e20:	4603      	mov	r3, r0
20029e22:	b9e0      	cbnz	r0, 20029e5e <mbedtls_rsa_private+0x22a>
20029e24:	4642      	mov	r2, r8
20029e26:	a907      	add	r1, sp, #28
20029e28:	a804      	add	r0, sp, #16
20029e2a:	f7fe fed8 	bl	20028bde <mbedtls_mpi_mod_mpi>
20029e2e:	4603      	mov	r3, r0
20029e30:	b9a8      	cbnz	r0, 20029e5e <mbedtls_rsa_private+0x22a>
20029e32:	463a      	mov	r2, r7
20029e34:	a904      	add	r1, sp, #16
20029e36:	a807      	add	r0, sp, #28
20029e38:	f7fe fc5c 	bl	200286f4 <mbedtls_mpi_mul_mpi>
20029e3c:	4603      	mov	r3, r0
20029e3e:	b970      	cbnz	r0, 20029e5e <mbedtls_rsa_private+0x22a>
20029e40:	aa07      	add	r2, sp, #28
20029e42:	a90a      	add	r1, sp, #40	@ 0x28
20029e44:	a804      	add	r0, sp, #16
20029e46:	f7fe fbf2 	bl	2002862e <mbedtls_mpi_add_mpi>
20029e4a:	4603      	mov	r3, r0
20029e4c:	b938      	cbnz	r0, 20029e5e <mbedtls_rsa_private+0x22a>
20029e4e:	2d00      	cmp	r5, #0
20029e50:	d15f      	bne.n	20029f12 <mbedtls_rsa_private+0x2de>
20029e52:	6862      	ldr	r2, [r4, #4]
20029e54:	9926      	ldr	r1, [sp, #152]	@ 0x98
20029e56:	a804      	add	r0, sp, #16
20029e58:	f7fe f9a1 	bl	2002819e <mbedtls_mpi_write_binary>
20029e5c:	4603      	mov	r3, r0
20029e5e:	a804      	add	r0, sp, #16
20029e60:	9303      	str	r3, [sp, #12]
20029e62:	f7fe f8a6 	bl	20027fb2 <mbedtls_mpi_free>
20029e66:	a807      	add	r0, sp, #28
20029e68:	f7fe f8a3 	bl	20027fb2 <mbedtls_mpi_free>
20029e6c:	a80a      	add	r0, sp, #40	@ 0x28
20029e6e:	f7fe f8a0 	bl	20027fb2 <mbedtls_mpi_free>
20029e72:	a80d      	add	r0, sp, #52	@ 0x34
20029e74:	f7fe f89d 	bl	20027fb2 <mbedtls_mpi_free>
20029e78:	a810      	add	r0, sp, #64	@ 0x40
20029e7a:	f7fe f89a 	bl	20027fb2 <mbedtls_mpi_free>
20029e7e:	a813      	add	r0, sp, #76	@ 0x4c
20029e80:	f7fe f897 	bl	20027fb2 <mbedtls_mpi_free>
20029e84:	9b03      	ldr	r3, [sp, #12]
20029e86:	b135      	cbz	r5, 20029e96 <mbedtls_rsa_private+0x262>
20029e88:	a816      	add	r0, sp, #88	@ 0x58
20029e8a:	f7fe f892 	bl	20027fb2 <mbedtls_mpi_free>
20029e8e:	a819      	add	r0, sp, #100	@ 0x64
20029e90:	f7fe f88f 	bl	20027fb2 <mbedtls_mpi_free>
20029e94:	9b03      	ldr	r3, [sp, #12]
20029e96:	b10b      	cbz	r3, 20029e9c <mbedtls_rsa_private+0x268>
20029e98:	f5a3 4386 	sub.w	r3, r3, #17152	@ 0x4300
20029e9c:	4618      	mov	r0, r3
20029e9e:	b01d      	add	sp, #116	@ 0x74
20029ea0:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
20029ea4:	9b03      	ldr	r3, [sp, #12]
20029ea6:	3b01      	subs	r3, #1
20029ea8:	9303      	str	r3, [sp, #12]
20029eaa:	d107      	bne.n	20029ebc <mbedtls_rsa_private+0x288>
20029eac:	4b24      	ldr	r3, [pc, #144]	@ (20029f40 <mbedtls_rsa_private+0x30c>)
20029eae:	e7d6      	b.n	20029e5e <mbedtls_rsa_private+0x22a>
20029eb0:	230b      	movs	r3, #11
20029eb2:	f104 0b98 	add.w	fp, r4, #152	@ 0x98
20029eb6:	9303      	str	r3, [sp, #12]
20029eb8:	f104 088c 	add.w	r8, r4, #140	@ 0x8c
20029ebc:	6861      	ldr	r1, [r4, #4]
20029ebe:	463b      	mov	r3, r7
20029ec0:	462a      	mov	r2, r5
20029ec2:	4658      	mov	r0, fp
20029ec4:	3901      	subs	r1, #1
20029ec6:	f7ff f94e 	bl	20029166 <mbedtls_mpi_fill_random>
20029eca:	4603      	mov	r3, r0
20029ecc:	2800      	cmp	r0, #0
20029ece:	d1c6      	bne.n	20029e5e <mbedtls_rsa_private+0x22a>
20029ed0:	4632      	mov	r2, r6
20029ed2:	4659      	mov	r1, fp
20029ed4:	4640      	mov	r0, r8
20029ed6:	f7ff f8c8 	bl	2002906a <mbedtls_mpi_gcd>
20029eda:	4603      	mov	r3, r0
20029edc:	2800      	cmp	r0, #0
20029ede:	d1be      	bne.n	20029e5e <mbedtls_rsa_private+0x22a>
20029ee0:	2101      	movs	r1, #1
20029ee2:	4640      	mov	r0, r8
20029ee4:	f7fe faf7 	bl	200284d6 <mbedtls_mpi_cmp_int>
20029ee8:	2800      	cmp	r0, #0
20029eea:	d1db      	bne.n	20029ea4 <mbedtls_rsa_private+0x270>
20029eec:	4632      	mov	r2, r6
20029eee:	4659      	mov	r1, fp
20029ef0:	4640      	mov	r0, r8
20029ef2:	f7ff f955 	bl	200291a0 <mbedtls_mpi_inv_mod>
20029ef6:	4603      	mov	r3, r0
20029ef8:	2800      	cmp	r0, #0
20029efa:	d1b0      	bne.n	20029e5e <mbedtls_rsa_private+0x22a>
20029efc:	f104 0368 	add.w	r3, r4, #104	@ 0x68
20029f00:	9300      	str	r3, [sp, #0]
20029f02:	4641      	mov	r1, r8
20029f04:	4633      	mov	r3, r6
20029f06:	4640      	mov	r0, r8
20029f08:	f104 0214 	add.w	r2, r4, #20
20029f0c:	f7fe fe99 	bl	20028c42 <mbedtls_mpi_exp_mod>
20029f10:	e6fe      	b.n	20029d10 <mbedtls_rsa_private+0xdc>
20029f12:	a904      	add	r1, sp, #16
20029f14:	4608      	mov	r0, r1
20029f16:	f104 0298 	add.w	r2, r4, #152	@ 0x98
20029f1a:	f7fe fbeb 	bl	200286f4 <mbedtls_mpi_mul_mpi>
20029f1e:	4603      	mov	r3, r0
20029f20:	2800      	cmp	r0, #0
20029f22:	d19c      	bne.n	20029e5e <mbedtls_rsa_private+0x22a>
20029f24:	a904      	add	r1, sp, #16
20029f26:	4632      	mov	r2, r6
20029f28:	4608      	mov	r0, r1
20029f2a:	f7fe fe58 	bl	20028bde <mbedtls_mpi_mod_mpi>
20029f2e:	4603      	mov	r3, r0
20029f30:	2800      	cmp	r0, #0
20029f32:	d08e      	beq.n	20029e52 <mbedtls_rsa_private+0x21e>
20029f34:	e793      	b.n	20029e5e <mbedtls_rsa_private+0x22a>
20029f36:	f06f 0303 	mvn.w	r3, #3
20029f3a:	e790      	b.n	20029e5e <mbedtls_rsa_private+0x22a>
20029f3c:	4b01      	ldr	r3, [pc, #4]	@ (20029f44 <mbedtls_rsa_private+0x310>)
20029f3e:	e7ad      	b.n	20029e9c <mbedtls_rsa_private+0x268>
20029f40:	ffffbb80 	.word	0xffffbb80
20029f44:	ffffbf80 	.word	0xffffbf80

20029f48 <mbedtls_rsa_rsaes_pkcs1_v15_encrypt>:
20029f48:	e92d 4ff7 	stmdb	sp!, {r0, r1, r2, r4, r5, r6, r7, r8, r9, sl, fp, lr}
20029f4c:	4698      	mov	r8, r3
20029f4e:	e9dd a30c 	ldrd	sl, r3, [sp, #48]	@ 0x30
20029f52:	f1b8 0f01 	cmp.w	r8, #1
20029f56:	4606      	mov	r6, r0
20029f58:	460f      	mov	r7, r1
20029f5a:	4691      	mov	r9, r2
20029f5c:	9d0e      	ldr	r5, [sp, #56]	@ 0x38
20029f5e:	d103      	bne.n	20029f68 <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0x20>
20029f60:	f8d0 20a4 	ldr.w	r2, [r0, #164]	@ 0xa4
20029f64:	2a00      	cmp	r2, #0
20029f66:	d162      	bne.n	2002a02e <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0xe6>
20029f68:	2f00      	cmp	r7, #0
20029f6a:	d060      	beq.n	2002a02e <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0xe6>
20029f6c:	2b00      	cmp	r3, #0
20029f6e:	d05e      	beq.n	2002a02e <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0xe6>
20029f70:	2d00      	cmp	r5, #0
20029f72:	d05c      	beq.n	2002a02e <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0xe6>
20029f74:	f11a 0f0c 	cmn.w	sl, #12
20029f78:	6874      	ldr	r4, [r6, #4]
20029f7a:	d858      	bhi.n	2002a02e <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0xe6>
20029f7c:	f10a 020b 	add.w	r2, sl, #11
20029f80:	42a2      	cmp	r2, r4
20029f82:	d854      	bhi.n	2002a02e <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0xe6>
20029f84:	4629      	mov	r1, r5
20029f86:	2200      	movs	r2, #0
20029f88:	eba4 040a 	sub.w	r4, r4, sl
20029f8c:	3c03      	subs	r4, #3
20029f8e:	f801 2b02 	strb.w	r2, [r1], #2
20029f92:	f1b8 0f00 	cmp.w	r8, #0
20029f96:	d131      	bne.n	20029ffc <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0xb4>
20029f98:	2202      	movs	r2, #2
20029f9a:	4414      	add	r4, r2
20029f9c:	706a      	strb	r2, [r5, #1]
20029f9e:	442c      	add	r4, r5
20029fa0:	42a1      	cmp	r1, r4
20029fa2:	d112      	bne.n	20029fca <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0x82>
20029fa4:	2200      	movs	r2, #0
20029fa6:	4620      	mov	r0, r4
20029fa8:	4619      	mov	r1, r3
20029faa:	f800 2b01 	strb.w	r2, [r0], #1
20029fae:	4652      	mov	r2, sl
20029fb0:	f000 fdaa 	bl	2002ab08 <memcpy>
20029fb4:	f1b8 0f00 	cmp.w	r8, #0
20029fb8:	d12f      	bne.n	2002a01a <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0xd2>
20029fba:	462a      	mov	r2, r5
20029fbc:	4629      	mov	r1, r5
20029fbe:	4630      	mov	r0, r6
20029fc0:	b003      	add	sp, #12
20029fc2:	e8bd 4ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
20029fc6:	f7ff bdff 	b.w	20029bc8 <mbedtls_rsa_public>
20029fca:	f04f 0b64 	mov.w	fp, #100	@ 0x64
20029fce:	2201      	movs	r2, #1
20029fd0:	4648      	mov	r0, r9
20029fd2:	9301      	str	r3, [sp, #4]
20029fd4:	9100      	str	r1, [sp, #0]
20029fd6:	47b8      	blx	r7
20029fd8:	9900      	ldr	r1, [sp, #0]
20029fda:	9b01      	ldr	r3, [sp, #4]
20029fdc:	780a      	ldrb	r2, [r1, #0]
20029fde:	b94a      	cbnz	r2, 20029ff4 <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0xac>
20029fe0:	f1bb 0b01 	subs.w	fp, fp, #1
20029fe4:	d001      	beq.n	20029fea <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0xa2>
20029fe6:	2800      	cmp	r0, #0
20029fe8:	d0f1      	beq.n	20029fce <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0x86>
20029fea:	f5a0 4089 	sub.w	r0, r0, #17536	@ 0x4480
20029fee:	b003      	add	sp, #12
20029ff0:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
20029ff4:	2800      	cmp	r0, #0
20029ff6:	d1f8      	bne.n	20029fea <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0xa2>
20029ff8:	3101      	adds	r1, #1
20029ffa:	e7d1      	b.n	20029fa0 <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0x58>
20029ffc:	2001      	movs	r0, #1
20029ffe:	462a      	mov	r2, r5
2002a000:	f04f 0cff 	mov.w	ip, #255	@ 0xff
2002a004:	f802 0f01 	strb.w	r0, [r2, #1]!
2002a008:	1820      	adds	r0, r4, r0
2002a00a:	4428      	add	r0, r5
2002a00c:	4282      	cmp	r2, r0
2002a00e:	d101      	bne.n	2002a014 <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0xcc>
2002a010:	440c      	add	r4, r1
2002a012:	e7c7      	b.n	20029fa4 <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0x5c>
2002a014:	f802 cf01 	strb.w	ip, [r2, #1]!
2002a018:	e7f8      	b.n	2002a00c <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0xc4>
2002a01a:	462b      	mov	r3, r5
2002a01c:	464a      	mov	r2, r9
2002a01e:	4639      	mov	r1, r7
2002a020:	4630      	mov	r0, r6
2002a022:	950c      	str	r5, [sp, #48]	@ 0x30
2002a024:	b003      	add	sp, #12
2002a026:	e8bd 4ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
2002a02a:	f7ff be03 	b.w	20029c34 <mbedtls_rsa_private>
2002a02e:	4801      	ldr	r0, [pc, #4]	@ (2002a034 <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0xec>)
2002a030:	e7dd      	b.n	20029fee <mbedtls_rsa_rsaes_pkcs1_v15_encrypt+0xa6>
2002a032:	bf00      	nop
2002a034:	ffffbf80 	.word	0xffffbf80

2002a038 <mbedtls_rsa_pkcs1_encrypt>:
2002a038:	b410      	push	{r4}
2002a03a:	f8d0 40a4 	ldr.w	r4, [r0, #164]	@ 0xa4
2002a03e:	b91c      	cbnz	r4, 2002a048 <mbedtls_rsa_pkcs1_encrypt+0x10>
2002a040:	f85d 4b04 	ldr.w	r4, [sp], #4
2002a044:	f7ff bf80 	b.w	20029f48 <mbedtls_rsa_rsaes_pkcs1_v15_encrypt>
2002a048:	4801      	ldr	r0, [pc, #4]	@ (2002a050 <mbedtls_rsa_pkcs1_encrypt+0x18>)
2002a04a:	f85d 4b04 	ldr.w	r4, [sp], #4
2002a04e:	4770      	bx	lr
2002a050:	ffffbf00 	.word	0xffffbf00

2002a054 <mbedtls_rsa_rsaes_pkcs1_v15_decrypt>:
2002a054:	e92d 41f0 	stmdb	sp!, {r4, r5, r6, r7, r8, lr}
2002a058:	4698      	mov	r8, r3
2002a05a:	f5ad 6d81 	sub.w	sp, sp, #1032	@ 0x408
2002a05e:	f1b8 0f01 	cmp.w	r8, #1
2002a062:	f8dd 3424 	ldr.w	r3, [sp, #1060]	@ 0x424
2002a066:	d103      	bne.n	2002a070 <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0x1c>
2002a068:	f8d0 40a4 	ldr.w	r4, [r0, #164]	@ 0xa4
2002a06c:	2c00      	cmp	r4, #0
2002a06e:	d17c      	bne.n	2002a16a <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0x116>
2002a070:	6845      	ldr	r5, [r0, #4]
2002a072:	f1a5 0410 	sub.w	r4, r5, #16
2002a076:	f5b4 7f7c 	cmp.w	r4, #1008	@ 0x3f0
2002a07a:	d876      	bhi.n	2002a16a <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0x116>
2002a07c:	ae02      	add	r6, sp, #8
2002a07e:	f1b8 0f00 	cmp.w	r8, #0
2002a082:	d153      	bne.n	2002a12c <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0xd8>
2002a084:	4632      	mov	r2, r6
2002a086:	4619      	mov	r1, r3
2002a088:	f7ff fd9e 	bl	20029bc8 <mbedtls_rsa_public>
2002a08c:	4604      	mov	r4, r0
2002a08e:	2800      	cmp	r0, #0
2002a090:	d140      	bne.n	2002a114 <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0xc0>
2002a092:	f1b8 0f01 	cmp.w	r8, #1
2002a096:	7831      	ldrb	r1, [r6, #0]
2002a098:	7872      	ldrb	r2, [r6, #1]
2002a09a:	f1a5 0703 	sub.w	r7, r5, #3
2002a09e:	d149      	bne.n	2002a134 <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0xe0>
2002a0a0:	f082 0202 	eor.w	r2, r2, #2
2002a0a4:	ea41 0302 	orr.w	r3, r1, r2
2002a0a8:	4684      	mov	ip, r0
2002a0aa:	4686      	mov	lr, r0
2002a0ac:	4602      	mov	r2, r0
2002a0ae:	f10d 0109 	add.w	r1, sp, #9
2002a0b2:	f811 0f01 	ldrb.w	r0, [r1, #1]!
2002a0b6:	f10e 0e01 	add.w	lr, lr, #1
2002a0ba:	f1c0 0800 	rsb	r8, r0, #0
2002a0be:	ea40 0008 	orr.w	r0, r0, r8
2002a0c2:	f3c0 10c0 	ubfx	r0, r0, #7, #1
2002a0c6:	f080 0001 	eor.w	r0, r0, #1
2002a0ca:	ea4c 0c00 	orr.w	ip, ip, r0
2002a0ce:	f1cc 0000 	rsb	r0, ip, #0
2002a0d2:	ea4c 0000 	orr.w	r0, ip, r0
2002a0d6:	f3c0 10c0 	ubfx	r0, r0, #7, #1
2002a0da:	f080 0001 	eor.w	r0, r0, #1
2002a0de:	45be      	cmp	lr, r7
2002a0e0:	4402      	add	r2, r0
2002a0e2:	d3e6      	bcc.n	2002a0b2 <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0x5e>
2002a0e4:	f10d 000a 	add.w	r0, sp, #10
2002a0e8:	1881      	adds	r1, r0, r2
2002a0ea:	5c80      	ldrb	r0, [r0, r2]
2002a0ec:	3101      	adds	r1, #1
2002a0ee:	4303      	orrs	r3, r0
2002a0f0:	2a07      	cmp	r2, #7
2002a0f2:	bf98      	it	ls
2002a0f4:	f043 0301 	orrls.w	r3, r3, #1
2002a0f8:	bb9b      	cbnz	r3, 2002a162 <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0x10e>
2002a0fa:	1b8b      	subs	r3, r1, r6
2002a0fc:	1aea      	subs	r2, r5, r3
2002a0fe:	f8dd 342c 	ldr.w	r3, [sp, #1068]	@ 0x42c
2002a102:	429a      	cmp	r2, r3
2002a104:	d82f      	bhi.n	2002a166 <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0x112>
2002a106:	f8dd 3420 	ldr.w	r3, [sp, #1056]	@ 0x420
2002a10a:	f8dd 0428 	ldr.w	r0, [sp, #1064]	@ 0x428
2002a10e:	601a      	str	r2, [r3, #0]
2002a110:	f000 fcfa 	bl	2002ab08 <memcpy>
2002a114:	2300      	movs	r3, #0
2002a116:	461a      	mov	r2, r3
2002a118:	54f2      	strb	r2, [r6, r3]
2002a11a:	3301      	adds	r3, #1
2002a11c:	f5b3 6f80 	cmp.w	r3, #1024	@ 0x400
2002a120:	d1fa      	bne.n	2002a118 <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0xc4>
2002a122:	4620      	mov	r0, r4
2002a124:	f50d 6d81 	add.w	sp, sp, #1032	@ 0x408
2002a128:	e8bd 81f0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, pc}
2002a12c:	9600      	str	r6, [sp, #0]
2002a12e:	f7ff fd81 	bl	20029c34 <mbedtls_rsa_private>
2002a132:	e7ab      	b.n	2002a08c <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0x38>
2002a134:	f082 0201 	eor.w	r2, r2, #1
2002a138:	ea41 0302 	orr.w	r3, r1, r2
2002a13c:	4684      	mov	ip, r0
2002a13e:	4602      	mov	r2, r0
2002a140:	f10d 0109 	add.w	r1, sp, #9
2002a144:	f811 ef01 	ldrb.w	lr, [r1, #1]!
2002a148:	3001      	adds	r0, #1
2002a14a:	f1be 0fff 	cmp.w	lr, #255	@ 0xff
2002a14e:	bf18      	it	ne
2002a150:	f04c 0c01 	orrne.w	ip, ip, #1
2002a154:	42b8      	cmp	r0, r7
2002a156:	f08c 0e01 	eor.w	lr, ip, #1
2002a15a:	fa52 f28e 	uxtab	r2, r2, lr
2002a15e:	d3f1      	bcc.n	2002a144 <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0xf0>
2002a160:	e7c0      	b.n	2002a0e4 <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0x90>
2002a162:	4c03      	ldr	r4, [pc, #12]	@ (2002a170 <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0x11c>)
2002a164:	e7d6      	b.n	2002a114 <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0xc0>
2002a166:	4c03      	ldr	r4, [pc, #12]	@ (2002a174 <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0x120>)
2002a168:	e7d4      	b.n	2002a114 <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0xc0>
2002a16a:	4c03      	ldr	r4, [pc, #12]	@ (2002a178 <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0x124>)
2002a16c:	e7d9      	b.n	2002a122 <mbedtls_rsa_rsaes_pkcs1_v15_decrypt+0xce>
2002a16e:	bf00      	nop
2002a170:	ffffbf00 	.word	0xffffbf00
2002a174:	ffffbc00 	.word	0xffffbc00
2002a178:	ffffbf80 	.word	0xffffbf80

2002a17c <mbedtls_rsa_pkcs1_decrypt>:
2002a17c:	b410      	push	{r4}
2002a17e:	f8d0 40a4 	ldr.w	r4, [r0, #164]	@ 0xa4
2002a182:	b91c      	cbnz	r4, 2002a18c <mbedtls_rsa_pkcs1_decrypt+0x10>
2002a184:	f85d 4b04 	ldr.w	r4, [sp], #4
2002a188:	f7ff bf64 	b.w	2002a054 <mbedtls_rsa_rsaes_pkcs1_v15_decrypt>
2002a18c:	4801      	ldr	r0, [pc, #4]	@ (2002a194 <mbedtls_rsa_pkcs1_decrypt+0x18>)
2002a18e:	f85d 4b04 	ldr.w	r4, [sp], #4
2002a192:	4770      	bx	lr
2002a194:	ffffbf00 	.word	0xffffbf00

2002a198 <mbedtls_rsa_rsassa_pkcs1_v15_sign>:
2002a198:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
2002a19c:	4692      	mov	sl, r2
2002a19e:	2200      	movs	r2, #0
2002a1a0:	b089      	sub	sp, #36	@ 0x24
2002a1a2:	2b01      	cmp	r3, #1
2002a1a4:	4604      	mov	r4, r0
2002a1a6:	461f      	mov	r7, r3
2002a1a8:	e9cd 2206 	strd	r2, r2, [sp, #24]
2002a1ac:	f89d 8048 	ldrb.w	r8, [sp, #72]	@ 0x48
2002a1b0:	f8dd 904c 	ldr.w	r9, [sp, #76]	@ 0x4c
2002a1b4:	9e15      	ldr	r6, [sp, #84]	@ 0x54
2002a1b6:	9102      	str	r1, [sp, #8]
2002a1b8:	d107      	bne.n	2002a1ca <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x32>
2002a1ba:	f8d0 20a4 	ldr.w	r2, [r0, #164]	@ 0xa4
2002a1be:	b122      	cbz	r2, 2002a1ca <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x32>
2002a1c0:	4d59      	ldr	r5, [pc, #356]	@ (2002a328 <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x190>)
2002a1c2:	4628      	mov	r0, r5
2002a1c4:	b009      	add	sp, #36	@ 0x24
2002a1c6:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
2002a1ca:	f8d4 b004 	ldr.w	fp, [r4, #4]
2002a1ce:	f1ab 0503 	sub.w	r5, fp, #3
2002a1d2:	f1b8 0f00 	cmp.w	r8, #0
2002a1d6:	d014      	beq.n	2002a202 <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x6a>
2002a1d8:	4640      	mov	r0, r8
2002a1da:	f7fb ff75 	bl	200260c8 <mbedtls_md_info_from_type>
2002a1de:	4681      	mov	r9, r0
2002a1e0:	2800      	cmp	r0, #0
2002a1e2:	d0ed      	beq.n	2002a1c0 <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x28>
2002a1e4:	4640      	mov	r0, r8
2002a1e6:	aa06      	add	r2, sp, #24
2002a1e8:	a907      	add	r1, sp, #28
2002a1ea:	f7ff f9d3 	bl	20029594 <mbedtls_oid_get_oid_by_md>
2002a1ee:	2800      	cmp	r0, #0
2002a1f0:	d1e6      	bne.n	2002a1c0 <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x28>
2002a1f2:	9a06      	ldr	r2, [sp, #24]
2002a1f4:	4648      	mov	r0, r9
2002a1f6:	1aaa      	subs	r2, r5, r2
2002a1f8:	f1a2 050a 	sub.w	r5, r2, #10
2002a1fc:	f7fb ff70 	bl	200260e0 <mbedtls_md_get_size>
2002a200:	4681      	mov	r9, r0
2002a202:	eba5 0209 	sub.w	r2, r5, r9
2002a206:	2a07      	cmp	r2, #7
2002a208:	d9da      	bls.n	2002a1c0 <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x28>
2002a20a:	4593      	cmp	fp, r2
2002a20c:	d3d8      	bcc.n	2002a1c0 <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x28>
2002a20e:	46b3      	mov	fp, r6
2002a210:	2500      	movs	r5, #0
2002a212:	2101      	movs	r1, #1
2002a214:	f80b 5b02 	strb.w	r5, [fp], #2
2002a218:	4658      	mov	r0, fp
2002a21a:	7071      	strb	r1, [r6, #1]
2002a21c:	21ff      	movs	r1, #255	@ 0xff
2002a21e:	9203      	str	r2, [sp, #12]
2002a220:	f000 fc58 	bl	2002aad4 <memset>
2002a224:	9a03      	ldr	r2, [sp, #12]
2002a226:	eb0b 0002 	add.w	r0, fp, r2
2002a22a:	f80b 5002 	strb.w	r5, [fp, r2]
2002a22e:	f1b8 0f00 	cmp.w	r8, #0
2002a232:	d10c      	bne.n	2002a24e <mbedtls_rsa_rsassa_pkcs1_v15_sign+0xb6>
2002a234:	464a      	mov	r2, r9
2002a236:	9914      	ldr	r1, [sp, #80]	@ 0x50
2002a238:	3001      	adds	r0, #1
2002a23a:	f000 fc65 	bl	2002ab08 <memcpy>
2002a23e:	bb8f      	cbnz	r7, 2002a2a4 <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x10c>
2002a240:	4632      	mov	r2, r6
2002a242:	4631      	mov	r1, r6
2002a244:	4620      	mov	r0, r4
2002a246:	f7ff fcbf 	bl	20029bc8 <mbedtls_rsa_public>
2002a24a:	4605      	mov	r5, r0
2002a24c:	e7b9      	b.n	2002a1c2 <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x2a>
2002a24e:	2130      	movs	r1, #48	@ 0x30
2002a250:	7041      	strb	r1, [r0, #1]
2002a252:	9a06      	ldr	r2, [sp, #24]
2002a254:	70c1      	strb	r1, [r0, #3]
2002a256:	3208      	adds	r2, #8
2002a258:	fa52 f289 	uxtab	r2, r2, r9
2002a25c:	7082      	strb	r2, [r0, #2]
2002a25e:	9a06      	ldr	r2, [sp, #24]
2002a260:	f100 0807 	add.w	r8, r0, #7
2002a264:	b2d1      	uxtb	r1, r2
2002a266:	f101 0c04 	add.w	ip, r1, #4
2002a26a:	f880 c004 	strb.w	ip, [r0, #4]
2002a26e:	f04f 0c06 	mov.w	ip, #6
2002a272:	7181      	strb	r1, [r0, #6]
2002a274:	f880 c005 	strb.w	ip, [r0, #5]
2002a278:	9907      	ldr	r1, [sp, #28]
2002a27a:	4640      	mov	r0, r8
2002a27c:	9203      	str	r2, [sp, #12]
2002a27e:	f000 fc43 	bl	2002ab08 <memcpy>
2002a282:	2105      	movs	r1, #5
2002a284:	9a03      	ldr	r2, [sp, #12]
2002a286:	fa5f fb89 	uxtb.w	fp, r9
2002a28a:	eb08 0002 	add.w	r0, r8, r2
2002a28e:	f808 1002 	strb.w	r1, [r8, r2]
2002a292:	2204      	movs	r2, #4
2002a294:	7045      	strb	r5, [r0, #1]
2002a296:	7082      	strb	r2, [r0, #2]
2002a298:	f880 b003 	strb.w	fp, [r0, #3]
2002a29c:	464a      	mov	r2, r9
2002a29e:	9914      	ldr	r1, [sp, #80]	@ 0x50
2002a2a0:	3004      	adds	r0, #4
2002a2a2:	e7ca      	b.n	2002a23a <mbedtls_rsa_rsassa_pkcs1_v15_sign+0xa2>
2002a2a4:	6865      	ldr	r5, [r4, #4]
2002a2a6:	2001      	movs	r0, #1
2002a2a8:	4629      	mov	r1, r5
2002a2aa:	f000 fb31 	bl	2002a910 <calloc>
2002a2ae:	4607      	mov	r7, r0
2002a2b0:	b140      	cbz	r0, 2002a2c4 <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x12c>
2002a2b2:	4629      	mov	r1, r5
2002a2b4:	2001      	movs	r0, #1
2002a2b6:	f000 fb2b 	bl	2002a910 <calloc>
2002a2ba:	4680      	mov	r8, r0
2002a2bc:	b928      	cbnz	r0, 2002a2ca <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x132>
2002a2be:	4638      	mov	r0, r7
2002a2c0:	f000 fb42 	bl	2002a948 <free>
2002a2c4:	f06f 050f 	mvn.w	r5, #15
2002a2c8:	e77b      	b.n	2002a1c2 <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x2a>
2002a2ca:	4633      	mov	r3, r6
2002a2cc:	4652      	mov	r2, sl
2002a2ce:	4620      	mov	r0, r4
2002a2d0:	9902      	ldr	r1, [sp, #8]
2002a2d2:	9700      	str	r7, [sp, #0]
2002a2d4:	f7ff fcae 	bl	20029c34 <mbedtls_rsa_private>
2002a2d8:	4605      	mov	r5, r0
2002a2da:	b9a0      	cbnz	r0, 2002a306 <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x16e>
2002a2dc:	4642      	mov	r2, r8
2002a2de:	4639      	mov	r1, r7
2002a2e0:	4620      	mov	r0, r4
2002a2e2:	f7ff fc71 	bl	20029bc8 <mbedtls_rsa_public>
2002a2e6:	4605      	mov	r5, r0
2002a2e8:	b968      	cbnz	r0, 2002a306 <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x16e>
2002a2ea:	4601      	mov	r1, r0
2002a2ec:	4603      	mov	r3, r0
2002a2ee:	6862      	ldr	r2, [r4, #4]
2002a2f0:	429a      	cmp	r2, r3
2002a2f2:	d10f      	bne.n	2002a314 <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x17c>
2002a2f4:	f88d 1017 	strb.w	r1, [sp, #23]
2002a2f8:	f89d 3017 	ldrb.w	r3, [sp, #23]
2002a2fc:	b98b      	cbnz	r3, 2002a322 <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x18a>
2002a2fe:	4639      	mov	r1, r7
2002a300:	4630      	mov	r0, r6
2002a302:	f000 fc01 	bl	2002ab08 <memcpy>
2002a306:	4638      	mov	r0, r7
2002a308:	f000 fb1e 	bl	2002a948 <free>
2002a30c:	4640      	mov	r0, r8
2002a30e:	f000 fb1b 	bl	2002a948 <free>
2002a312:	e756      	b.n	2002a1c2 <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x2a>
2002a314:	f818 0003 	ldrb.w	r0, [r8, r3]
2002a318:	5cf4      	ldrb	r4, [r6, r3]
2002a31a:	3301      	adds	r3, #1
2002a31c:	4060      	eors	r0, r4
2002a31e:	4301      	orrs	r1, r0
2002a320:	e7e6      	b.n	2002a2f0 <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x158>
2002a322:	4d02      	ldr	r5, [pc, #8]	@ (2002a32c <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x194>)
2002a324:	e7ef      	b.n	2002a306 <mbedtls_rsa_rsassa_pkcs1_v15_sign+0x16e>
2002a326:	bf00      	nop
2002a328:	ffffbf80 	.word	0xffffbf80
2002a32c:	ffffbd00 	.word	0xffffbd00

2002a330 <mbedtls_rsa_pkcs1_sign>:
2002a330:	b430      	push	{r4, r5}
2002a332:	f8d0 50a4 	ldr.w	r5, [r0, #164]	@ 0xa4
2002a336:	f89d 4008 	ldrb.w	r4, [sp, #8]
2002a33a:	b91d      	cbnz	r5, 2002a344 <mbedtls_rsa_pkcs1_sign+0x14>
2002a33c:	9402      	str	r4, [sp, #8]
2002a33e:	bc30      	pop	{r4, r5}
2002a340:	f7ff bf2a 	b.w	2002a198 <mbedtls_rsa_rsassa_pkcs1_v15_sign>
2002a344:	4801      	ldr	r0, [pc, #4]	@ (2002a34c <mbedtls_rsa_pkcs1_sign+0x1c>)
2002a346:	bc30      	pop	{r4, r5}
2002a348:	4770      	bx	lr
2002a34a:	bf00      	nop
2002a34c:	ffffbf00 	.word	0xffffbf00

2002a350 <mbedtls_rsa_rsassa_pkcs1_v15_verify>:
2002a350:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
2002a354:	461c      	mov	r4, r3
2002a356:	f2ad 4d2c 	subw	sp, sp, #1068	@ 0x42c
2002a35a:	f89d 3450 	ldrb.w	r3, [sp, #1104]	@ 0x450
2002a35e:	2c01      	cmp	r4, #1
2002a360:	9303      	str	r3, [sp, #12]
2002a362:	f8dd 8454 	ldr.w	r8, [sp, #1108]	@ 0x454
2002a366:	f8dd 345c 	ldr.w	r3, [sp, #1116]	@ 0x45c
2002a36a:	d108      	bne.n	2002a37e <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x2e>
2002a36c:	f8d0 50a4 	ldr.w	r5, [r0, #164]	@ 0xa4
2002a370:	b12d      	cbz	r5, 2002a37e <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x2e>
2002a372:	4d60      	ldr	r5, [pc, #384]	@ (2002a4f4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x1a4>)
2002a374:	4628      	mov	r0, r5
2002a376:	f20d 4d2c 	addw	sp, sp, #1068	@ 0x42c
2002a37a:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
2002a37e:	6846      	ldr	r6, [r0, #4]
2002a380:	f1a6 0510 	sub.w	r5, r6, #16
2002a384:	f5b5 7f7c 	cmp.w	r5, #1008	@ 0x3f0
2002a388:	d8f3      	bhi.n	2002a372 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x22>
2002a38a:	af0a      	add	r7, sp, #40	@ 0x28
2002a38c:	b954      	cbnz	r4, 2002a3a4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x54>
2002a38e:	463a      	mov	r2, r7
2002a390:	4619      	mov	r1, r3
2002a392:	f7ff fc19 	bl	20029bc8 <mbedtls_rsa_public>
2002a396:	4605      	mov	r5, r0
2002a398:	2800      	cmp	r0, #0
2002a39a:	d1eb      	bne.n	2002a374 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x24>
2002a39c:	783b      	ldrb	r3, [r7, #0]
2002a39e:	b12b      	cbz	r3, 2002a3ac <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x5c>
2002a3a0:	4d55      	ldr	r5, [pc, #340]	@ (2002a4f8 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x1a8>)
2002a3a2:	e7e7      	b.n	2002a374 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x24>
2002a3a4:	9700      	str	r7, [sp, #0]
2002a3a6:	f7ff fc45 	bl	20029c34 <mbedtls_rsa_private>
2002a3aa:	e7f4      	b.n	2002a396 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x46>
2002a3ac:	787b      	ldrb	r3, [r7, #1]
2002a3ae:	ac06      	add	r4, sp, #24
2002a3b0:	f10d 002a 	add.w	r0, sp, #42	@ 0x2a
2002a3b4:	2b01      	cmp	r3, #1
2002a3b6:	6020      	str	r0, [r4, #0]
2002a3b8:	d1f2      	bne.n	2002a3a0 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x50>
2002a3ba:	1e73      	subs	r3, r6, #1
2002a3bc:	443b      	add	r3, r7
2002a3be:	7802      	ldrb	r2, [r0, #0]
2002a3c0:	b992      	cbnz	r2, 2002a3e8 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x98>
2002a3c2:	3001      	adds	r0, #1
2002a3c4:	1bc7      	subs	r7, r0, r7
2002a3c6:	2f0a      	cmp	r7, #10
2002a3c8:	6020      	str	r0, [r4, #0]
2002a3ca:	dde9      	ble.n	2002a3a0 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x50>
2002a3cc:	1bf6      	subs	r6, r6, r7
2002a3ce:	4546      	cmp	r6, r8
2002a3d0:	d112      	bne.n	2002a3f8 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0xa8>
2002a3d2:	9b03      	ldr	r3, [sp, #12]
2002a3d4:	b983      	cbnz	r3, 2002a3f8 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0xa8>
2002a3d6:	4642      	mov	r2, r8
2002a3d8:	f8dd 1458 	ldr.w	r1, [sp, #1112]	@ 0x458
2002a3dc:	f000 fb6a 	bl	2002aab4 <memcmp>
2002a3e0:	2800      	cmp	r0, #0
2002a3e2:	d0c7      	beq.n	2002a374 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x24>
2002a3e4:	4d45      	ldr	r5, [pc, #276]	@ (2002a4fc <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x1ac>)
2002a3e6:	e7c5      	b.n	2002a374 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x24>
2002a3e8:	4298      	cmp	r0, r3
2002a3ea:	d2d9      	bcs.n	2002a3a0 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x50>
2002a3ec:	2aff      	cmp	r2, #255	@ 0xff
2002a3ee:	f100 0001 	add.w	r0, r0, #1
2002a3f2:	d1d5      	bne.n	2002a3a0 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x50>
2002a3f4:	6020      	str	r0, [r4, #0]
2002a3f6:	e7e2      	b.n	2002a3be <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x6e>
2002a3f8:	9803      	ldr	r0, [sp, #12]
2002a3fa:	f7fb fe65 	bl	200260c8 <mbedtls_md_info_from_type>
2002a3fe:	2800      	cmp	r0, #0
2002a400:	d0b7      	beq.n	2002a372 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x22>
2002a402:	f7fb fe6d 	bl	200260e0 <mbedtls_md_get_size>
2002a406:	f8d4 a000 	ldr.w	sl, [r4]
2002a40a:	af05      	add	r7, sp, #20
2002a40c:	eb0a 0806 	add.w	r8, sl, r6
2002a410:	4681      	mov	r9, r0
2002a412:	2330      	movs	r3, #48	@ 0x30
2002a414:	463a      	mov	r2, r7
2002a416:	4641      	mov	r1, r8
2002a418:	4620      	mov	r0, r4
2002a41a:	f7fd fb95 	bl	20027b48 <mbedtls_asn1_get_tag>
2002a41e:	2800      	cmp	r0, #0
2002a420:	d1e0      	bne.n	2002a3e4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x94>
2002a422:	f8d4 b000 	ldr.w	fp, [r4]
2002a426:	f10a 0a02 	add.w	sl, sl, #2
2002a42a:	45d3      	cmp	fp, sl
2002a42c:	d1da      	bne.n	2002a3e4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x94>
2002a42e:	683b      	ldr	r3, [r7, #0]
2002a430:	3302      	adds	r3, #2
2002a432:	42b3      	cmp	r3, r6
2002a434:	d1d6      	bne.n	2002a3e4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x94>
2002a436:	2330      	movs	r3, #48	@ 0x30
2002a438:	463a      	mov	r2, r7
2002a43a:	4641      	mov	r1, r8
2002a43c:	4620      	mov	r0, r4
2002a43e:	f7fd fb83 	bl	20027b48 <mbedtls_asn1_get_tag>
2002a442:	2800      	cmp	r0, #0
2002a444:	d1ce      	bne.n	2002a3e4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x94>
2002a446:	f8d4 a000 	ldr.w	sl, [r4]
2002a44a:	f10b 0b02 	add.w	fp, fp, #2
2002a44e:	45da      	cmp	sl, fp
2002a450:	d1c8      	bne.n	2002a3e4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x94>
2002a452:	683b      	ldr	r3, [r7, #0]
2002a454:	3306      	adds	r3, #6
2002a456:	444b      	add	r3, r9
2002a458:	42b3      	cmp	r3, r6
2002a45a:	d1c3      	bne.n	2002a3e4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x94>
2002a45c:	2306      	movs	r3, #6
2002a45e:	4641      	mov	r1, r8
2002a460:	4620      	mov	r0, r4
2002a462:	aa08      	add	r2, sp, #32
2002a464:	ae07      	add	r6, sp, #28
2002a466:	f7fd fb6f 	bl	20027b48 <mbedtls_asn1_get_tag>
2002a46a:	2800      	cmp	r0, #0
2002a46c:	d1ba      	bne.n	2002a3e4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x94>
2002a46e:	6823      	ldr	r3, [r4, #0]
2002a470:	f10a 0a02 	add.w	sl, sl, #2
2002a474:	4553      	cmp	r3, sl
2002a476:	d1b5      	bne.n	2002a3e4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x94>
2002a478:	9a08      	ldr	r2, [sp, #32]
2002a47a:	f10d 0a13 	add.w	sl, sp, #19
2002a47e:	9309      	str	r3, [sp, #36]	@ 0x24
2002a480:	4651      	mov	r1, sl
2002a482:	4413      	add	r3, r2
2002a484:	4630      	mov	r0, r6
2002a486:	6023      	str	r3, [r4, #0]
2002a488:	f7ff f86a 	bl	20029560 <mbedtls_oid_get_md_alg>
2002a48c:	2800      	cmp	r0, #0
2002a48e:	d1a9      	bne.n	2002a3e4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x94>
2002a490:	f89d 3013 	ldrb.w	r3, [sp, #19]
2002a494:	9a03      	ldr	r2, [sp, #12]
2002a496:	4293      	cmp	r3, r2
2002a498:	d1a4      	bne.n	2002a3e4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x94>
2002a49a:	2305      	movs	r3, #5
2002a49c:	463a      	mov	r2, r7
2002a49e:	4641      	mov	r1, r8
2002a4a0:	4620      	mov	r0, r4
2002a4a2:	f8d4 a000 	ldr.w	sl, [r4]
2002a4a6:	f7fd fb4f 	bl	20027b48 <mbedtls_asn1_get_tag>
2002a4aa:	2800      	cmp	r0, #0
2002a4ac:	d19a      	bne.n	2002a3e4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x94>
2002a4ae:	6826      	ldr	r6, [r4, #0]
2002a4b0:	f10a 0a02 	add.w	sl, sl, #2
2002a4b4:	4556      	cmp	r6, sl
2002a4b6:	d195      	bne.n	2002a3e4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x94>
2002a4b8:	2304      	movs	r3, #4
2002a4ba:	463a      	mov	r2, r7
2002a4bc:	4641      	mov	r1, r8
2002a4be:	4620      	mov	r0, r4
2002a4c0:	f7fd fb42 	bl	20027b48 <mbedtls_asn1_get_tag>
2002a4c4:	2800      	cmp	r0, #0
2002a4c6:	d18d      	bne.n	2002a3e4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x94>
2002a4c8:	6824      	ldr	r4, [r4, #0]
2002a4ca:	3602      	adds	r6, #2
2002a4cc:	42b4      	cmp	r4, r6
2002a4ce:	d189      	bne.n	2002a3e4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x94>
2002a4d0:	683b      	ldr	r3, [r7, #0]
2002a4d2:	454b      	cmp	r3, r9
2002a4d4:	d186      	bne.n	2002a3e4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x94>
2002a4d6:	464a      	mov	r2, r9
2002a4d8:	4620      	mov	r0, r4
2002a4da:	f8dd 1458 	ldr.w	r1, [sp, #1112]	@ 0x458
2002a4de:	f000 fae9 	bl	2002aab4 <memcmp>
2002a4e2:	2800      	cmp	r0, #0
2002a4e4:	f47f af7e 	bne.w	2002a3e4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x94>
2002a4e8:	444c      	add	r4, r9
2002a4ea:	45a0      	cmp	r8, r4
2002a4ec:	f43f af42 	beq.w	2002a374 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x24>
2002a4f0:	e778      	b.n	2002a3e4 <mbedtls_rsa_rsassa_pkcs1_v15_verify+0x94>
2002a4f2:	bf00      	nop
2002a4f4:	ffffbf80 	.word	0xffffbf80
2002a4f8:	ffffbf00 	.word	0xffffbf00
2002a4fc:	ffffbc80 	.word	0xffffbc80

2002a500 <mbedtls_rsa_pkcs1_verify>:
2002a500:	b430      	push	{r4, r5}
2002a502:	f8d0 50a4 	ldr.w	r5, [r0, #164]	@ 0xa4
2002a506:	f89d 4008 	ldrb.w	r4, [sp, #8]
2002a50a:	b91d      	cbnz	r5, 2002a514 <mbedtls_rsa_pkcs1_verify+0x14>
2002a50c:	9402      	str	r4, [sp, #8]
2002a50e:	bc30      	pop	{r4, r5}
2002a510:	f7ff bf1e 	b.w	2002a350 <mbedtls_rsa_rsassa_pkcs1_v15_verify>
2002a514:	4801      	ldr	r0, [pc, #4]	@ (2002a51c <mbedtls_rsa_pkcs1_verify+0x1c>)
2002a516:	bc30      	pop	{r4, r5}
2002a518:	4770      	bx	lr
2002a51a:	bf00      	nop
2002a51c:	ffffbf00 	.word	0xffffbf00

2002a520 <mbedtls_rsa_free>:
2002a520:	b510      	push	{r4, lr}
2002a522:	4604      	mov	r4, r0
2002a524:	308c      	adds	r0, #140	@ 0x8c
2002a526:	f7fd fd44 	bl	20027fb2 <mbedtls_mpi_free>
2002a52a:	f104 0098 	add.w	r0, r4, #152	@ 0x98
2002a52e:	f7fd fd40 	bl	20027fb2 <mbedtls_mpi_free>
2002a532:	f104 0080 	add.w	r0, r4, #128	@ 0x80
2002a536:	f7fd fd3c 	bl	20027fb2 <mbedtls_mpi_free>
2002a53a:	f104 0074 	add.w	r0, r4, #116	@ 0x74
2002a53e:	f7fd fd38 	bl	20027fb2 <mbedtls_mpi_free>
2002a542:	f104 0068 	add.w	r0, r4, #104	@ 0x68
2002a546:	f7fd fd34 	bl	20027fb2 <mbedtls_mpi_free>
2002a54a:	f104 005c 	add.w	r0, r4, #92	@ 0x5c
2002a54e:	f7fd fd30 	bl	20027fb2 <mbedtls_mpi_free>
2002a552:	f104 0050 	add.w	r0, r4, #80	@ 0x50
2002a556:	f7fd fd2c 	bl	20027fb2 <mbedtls_mpi_free>
2002a55a:	f104 0044 	add.w	r0, r4, #68	@ 0x44
2002a55e:	f7fd fd28 	bl	20027fb2 <mbedtls_mpi_free>
2002a562:	f104 0038 	add.w	r0, r4, #56	@ 0x38
2002a566:	f7fd fd24 	bl	20027fb2 <mbedtls_mpi_free>
2002a56a:	f104 002c 	add.w	r0, r4, #44	@ 0x2c
2002a56e:	f7fd fd20 	bl	20027fb2 <mbedtls_mpi_free>
2002a572:	f104 0020 	add.w	r0, r4, #32
2002a576:	f7fd fd1c 	bl	20027fb2 <mbedtls_mpi_free>
2002a57a:	f104 0014 	add.w	r0, r4, #20
2002a57e:	f7fd fd18 	bl	20027fb2 <mbedtls_mpi_free>
2002a582:	f104 0008 	add.w	r0, r4, #8
2002a586:	e8bd 4010 	ldmia.w	sp!, {r4, lr}
2002a58a:	f7fd bd12 	b.w	20027fb2 <mbedtls_mpi_free>
	...

2002a590 <__aeabi_uldivmod>:
2002a590:	b953      	cbnz	r3, 2002a5a8 <__aeabi_uldivmod+0x18>
2002a592:	b94a      	cbnz	r2, 2002a5a8 <__aeabi_uldivmod+0x18>
2002a594:	2900      	cmp	r1, #0
2002a596:	bf08      	it	eq
2002a598:	2800      	cmpeq	r0, #0
2002a59a:	bf1c      	itt	ne
2002a59c:	f04f 31ff 	movne.w	r1, #4294967295
2002a5a0:	f04f 30ff 	movne.w	r0, #4294967295
2002a5a4:	f000 b9b2 	b.w	2002a90c <__aeabi_idiv0>
2002a5a8:	f1ad 0c08 	sub.w	ip, sp, #8
2002a5ac:	e96d ce04 	strd	ip, lr, [sp, #-16]!
2002a5b0:	f000 f806 	bl	2002a5c0 <__udivmoddi4>
2002a5b4:	f8dd e004 	ldr.w	lr, [sp, #4]
2002a5b8:	e9dd 2302 	ldrd	r2, r3, [sp, #8]
2002a5bc:	b004      	add	sp, #16
2002a5be:	4770      	bx	lr

2002a5c0 <__udivmoddi4>:
2002a5c0:	e92d 4ff0 	stmdb	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, lr}
2002a5c4:	468c      	mov	ip, r1
2002a5c6:	9e09      	ldr	r6, [sp, #36]	@ 0x24
2002a5c8:	4604      	mov	r4, r0
2002a5ca:	460f      	mov	r7, r1
2002a5cc:	2b00      	cmp	r3, #0
2002a5ce:	d148      	bne.n	2002a662 <__udivmoddi4+0xa2>
2002a5d0:	428a      	cmp	r2, r1
2002a5d2:	4615      	mov	r5, r2
2002a5d4:	d95e      	bls.n	2002a694 <__udivmoddi4+0xd4>
2002a5d6:	fab2 f382 	clz	r3, r2
2002a5da:	b13b      	cbz	r3, 2002a5ec <__udivmoddi4+0x2c>
2002a5dc:	f1c3 0220 	rsb	r2, r3, #32
2002a5e0:	409f      	lsls	r7, r3
2002a5e2:	409d      	lsls	r5, r3
2002a5e4:	409c      	lsls	r4, r3
2002a5e6:	fa20 f202 	lsr.w	r2, r0, r2
2002a5ea:	4317      	orrs	r7, r2
2002a5ec:	ea4f 4e15 	mov.w	lr, r5, lsr #16
2002a5f0:	fa1f fc85 	uxth.w	ip, r5
2002a5f4:	0c22      	lsrs	r2, r4, #16
2002a5f6:	fbb7 f1fe 	udiv	r1, r7, lr
2002a5fa:	fb0e 7711 	mls	r7, lr, r1, r7
2002a5fe:	fb01 f00c 	mul.w	r0, r1, ip
2002a602:	ea42 4207 	orr.w	r2, r2, r7, lsl #16
2002a606:	4290      	cmp	r0, r2
2002a608:	d907      	bls.n	2002a61a <__udivmoddi4+0x5a>
2002a60a:	18aa      	adds	r2, r5, r2
2002a60c:	f101 37ff 	add.w	r7, r1, #4294967295
2002a610:	d202      	bcs.n	2002a618 <__udivmoddi4+0x58>
2002a612:	4290      	cmp	r0, r2
2002a614:	f200 8158 	bhi.w	2002a8c8 <__udivmoddi4+0x308>
2002a618:	4639      	mov	r1, r7
2002a61a:	1a12      	subs	r2, r2, r0
2002a61c:	b2a4      	uxth	r4, r4
2002a61e:	fbb2 f0fe 	udiv	r0, r2, lr
2002a622:	fb0e 2210 	mls	r2, lr, r0, r2
2002a626:	fb00 fc0c 	mul.w	ip, r0, ip
2002a62a:	ea44 4402 	orr.w	r4, r4, r2, lsl #16
2002a62e:	45a4      	cmp	ip, r4
2002a630:	d90b      	bls.n	2002a64a <__udivmoddi4+0x8a>
2002a632:	192c      	adds	r4, r5, r4
2002a634:	f100 32ff 	add.w	r2, r0, #4294967295
2002a638:	bf2c      	ite	cs
2002a63a:	2701      	movcs	r7, #1
2002a63c:	2700      	movcc	r7, #0
2002a63e:	45a4      	cmp	ip, r4
2002a640:	d902      	bls.n	2002a648 <__udivmoddi4+0x88>
2002a642:	2f00      	cmp	r7, #0
2002a644:	f000 8143 	beq.w	2002a8ce <__udivmoddi4+0x30e>
2002a648:	4610      	mov	r0, r2
2002a64a:	ea40 4001 	orr.w	r0, r0, r1, lsl #16
2002a64e:	eba4 040c 	sub.w	r4, r4, ip
2002a652:	2100      	movs	r1, #0
2002a654:	b11e      	cbz	r6, 2002a65e <__udivmoddi4+0x9e>
2002a656:	40dc      	lsrs	r4, r3
2002a658:	2300      	movs	r3, #0
2002a65a:	e9c6 4300 	strd	r4, r3, [r6]
2002a65e:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
2002a662:	428b      	cmp	r3, r1
2002a664:	d906      	bls.n	2002a674 <__udivmoddi4+0xb4>
2002a666:	b10e      	cbz	r6, 2002a66c <__udivmoddi4+0xac>
2002a668:	e9c6 0100 	strd	r0, r1, [r6]
2002a66c:	2100      	movs	r1, #0
2002a66e:	4608      	mov	r0, r1
2002a670:	e8bd 8ff0 	ldmia.w	sp!, {r4, r5, r6, r7, r8, r9, sl, fp, pc}
2002a674:	fab3 f183 	clz	r1, r3
2002a678:	2900      	cmp	r1, #0
2002a67a:	d151      	bne.n	2002a720 <__udivmoddi4+0x160>
2002a67c:	4563      	cmp	r3, ip
2002a67e:	f0c0 8116 	bcc.w	2002a8ae <__udivmoddi4+0x2ee>
2002a682:	4282      	cmp	r2, r0
2002a684:	f240 8113 	bls.w	2002a8ae <__udivmoddi4+0x2ee>
2002a688:	4608      	mov	r0, r1
2002a68a:	2e00      	cmp	r6, #0
2002a68c:	d0e7      	beq.n	2002a65e <__udivmoddi4+0x9e>
2002a68e:	e9c6 4700 	strd	r4, r7, [r6]
2002a692:	e7e4      	b.n	2002a65e <__udivmoddi4+0x9e>
2002a694:	2a00      	cmp	r2, #0
2002a696:	f000 80af 	beq.w	2002a7f8 <__udivmoddi4+0x238>
2002a69a:	fab2 f382 	clz	r3, r2
2002a69e:	2b00      	cmp	r3, #0
2002a6a0:	f040 80c2 	bne.w	2002a828 <__udivmoddi4+0x268>
2002a6a4:	1a8a      	subs	r2, r1, r2
2002a6a6:	ea4f 4e15 	mov.w	lr, r5, lsr #16
2002a6aa:	b2af      	uxth	r7, r5
2002a6ac:	2101      	movs	r1, #1
2002a6ae:	0c20      	lsrs	r0, r4, #16
2002a6b0:	fbb2 fcfe 	udiv	ip, r2, lr
2002a6b4:	fb0e 221c 	mls	r2, lr, ip, r2
2002a6b8:	ea40 4202 	orr.w	r2, r0, r2, lsl #16
2002a6bc:	fb07 f00c 	mul.w	r0, r7, ip
2002a6c0:	4290      	cmp	r0, r2
2002a6c2:	d90e      	bls.n	2002a6e2 <__udivmoddi4+0x122>
2002a6c4:	18aa      	adds	r2, r5, r2
2002a6c6:	f10c 38ff 	add.w	r8, ip, #4294967295
2002a6ca:	bf2c      	ite	cs
2002a6cc:	f04f 0901 	movcs.w	r9, #1
2002a6d0:	f04f 0900 	movcc.w	r9, #0
2002a6d4:	4290      	cmp	r0, r2
2002a6d6:	d903      	bls.n	2002a6e0 <__udivmoddi4+0x120>
2002a6d8:	f1b9 0f00 	cmp.w	r9, #0
2002a6dc:	f000 80f0 	beq.w	2002a8c0 <__udivmoddi4+0x300>
2002a6e0:	46c4      	mov	ip, r8
2002a6e2:	1a12      	subs	r2, r2, r0
2002a6e4:	b2a4      	uxth	r4, r4
2002a6e6:	fbb2 f0fe 	udiv	r0, r2, lr
2002a6ea:	fb0e 2210 	mls	r2, lr, r0, r2
2002a6ee:	fb00 f707 	mul.w	r7, r0, r7
2002a6f2:	ea44 4402 	orr.w	r4, r4, r2, lsl #16
2002a6f6:	42a7      	cmp	r7, r4
2002a6f8:	d90e      	bls.n	2002a718 <__udivmoddi4+0x158>
2002a6fa:	192c      	adds	r4, r5, r4
2002a6fc:	f100 32ff 	add.w	r2, r0, #4294967295
2002a700:	bf2c      	ite	cs
2002a702:	f04f 0e01 	movcs.w	lr, #1
2002a706:	f04f 0e00 	movcc.w	lr, #0
2002a70a:	42a7      	cmp	r7, r4
2002a70c:	d903      	bls.n	2002a716 <__udivmoddi4+0x156>
2002a70e:	f1be 0f00 	cmp.w	lr, #0
2002a712:	f000 80d2 	beq.w	2002a8ba <__udivmoddi4+0x2fa>
2002a716:	4610      	mov	r0, r2
2002a718:	1be4      	subs	r4, r4, r7
2002a71a:	ea40 400c 	orr.w	r0, r0, ip, lsl #16
2002a71e:	e799      	b.n	2002a654 <__udivmoddi4+0x94>
2002a720:	f1c1 0520 	rsb	r5, r1, #32
2002a724:	408b      	lsls	r3, r1
2002a726:	fa0c f401 	lsl.w	r4, ip, r1
2002a72a:	fa00 f901 	lsl.w	r9, r0, r1
2002a72e:	fa22 f705 	lsr.w	r7, r2, r5
2002a732:	fa2c fc05 	lsr.w	ip, ip, r5
2002a736:	408a      	lsls	r2, r1
2002a738:	431f      	orrs	r7, r3
2002a73a:	fa20 f305 	lsr.w	r3, r0, r5
2002a73e:	0c38      	lsrs	r0, r7, #16
2002a740:	4323      	orrs	r3, r4
2002a742:	fa1f fe87 	uxth.w	lr, r7
2002a746:	0c1c      	lsrs	r4, r3, #16
2002a748:	fbbc f8f0 	udiv	r8, ip, r0
2002a74c:	fb00 cc18 	mls	ip, r0, r8, ip
2002a750:	ea44 440c 	orr.w	r4, r4, ip, lsl #16
2002a754:	fb08 fc0e 	mul.w	ip, r8, lr
2002a758:	45a4      	cmp	ip, r4
2002a75a:	d90e      	bls.n	2002a77a <__udivmoddi4+0x1ba>
2002a75c:	193c      	adds	r4, r7, r4
2002a75e:	f108 3aff 	add.w	sl, r8, #4294967295
2002a762:	bf2c      	ite	cs
2002a764:	f04f 0b01 	movcs.w	fp, #1
2002a768:	f04f 0b00 	movcc.w	fp, #0
2002a76c:	45a4      	cmp	ip, r4
2002a76e:	d903      	bls.n	2002a778 <__udivmoddi4+0x1b8>
2002a770:	f1bb 0f00 	cmp.w	fp, #0
2002a774:	f000 80b8 	beq.w	2002a8e8 <__udivmoddi4+0x328>
2002a778:	46d0      	mov	r8, sl
2002a77a:	eba4 040c 	sub.w	r4, r4, ip
2002a77e:	fa1f fc83 	uxth.w	ip, r3
2002a782:	fbb4 f3f0 	udiv	r3, r4, r0
2002a786:	fb00 4413 	mls	r4, r0, r3, r4
2002a78a:	fb03 fe0e 	mul.w	lr, r3, lr
2002a78e:	ea4c 4404 	orr.w	r4, ip, r4, lsl #16
2002a792:	45a6      	cmp	lr, r4
2002a794:	d90e      	bls.n	2002a7b4 <__udivmoddi4+0x1f4>
2002a796:	193c      	adds	r4, r7, r4
2002a798:	f103 30ff 	add.w	r0, r3, #4294967295
2002a79c:	bf2c      	ite	cs
2002a79e:	f04f 0c01 	movcs.w	ip, #1
2002a7a2:	f04f 0c00 	movcc.w	ip, #0
2002a7a6:	45a6      	cmp	lr, r4
2002a7a8:	d903      	bls.n	2002a7b2 <__udivmoddi4+0x1f2>
2002a7aa:	f1bc 0f00 	cmp.w	ip, #0
2002a7ae:	f000 809f 	beq.w	2002a8f0 <__udivmoddi4+0x330>
2002a7b2:	4603      	mov	r3, r0
2002a7b4:	ea43 4008 	orr.w	r0, r3, r8, lsl #16
2002a7b8:	eba4 040e 	sub.w	r4, r4, lr
2002a7bc:	fba0 ec02 	umull	lr, ip, r0, r2
2002a7c0:	4564      	cmp	r4, ip
2002a7c2:	4673      	mov	r3, lr
2002a7c4:	46e0      	mov	r8, ip
2002a7c6:	d302      	bcc.n	2002a7ce <__udivmoddi4+0x20e>
2002a7c8:	d107      	bne.n	2002a7da <__udivmoddi4+0x21a>
2002a7ca:	45f1      	cmp	r9, lr
2002a7cc:	d205      	bcs.n	2002a7da <__udivmoddi4+0x21a>
2002a7ce:	ebbe 0302 	subs.w	r3, lr, r2
2002a7d2:	eb6c 0c07 	sbc.w	ip, ip, r7
2002a7d6:	3801      	subs	r0, #1
2002a7d8:	46e0      	mov	r8, ip
2002a7da:	b15e      	cbz	r6, 2002a7f4 <__udivmoddi4+0x234>
2002a7dc:	ebb9 0203 	subs.w	r2, r9, r3
2002a7e0:	eb64 0408 	sbc.w	r4, r4, r8
2002a7e4:	fa04 f505 	lsl.w	r5, r4, r5
2002a7e8:	fa22 f301 	lsr.w	r3, r2, r1
2002a7ec:	40cc      	lsrs	r4, r1
2002a7ee:	431d      	orrs	r5, r3
2002a7f0:	e9c6 5400 	strd	r5, r4, [r6]
2002a7f4:	2100      	movs	r1, #0
2002a7f6:	e732      	b.n	2002a65e <__udivmoddi4+0x9e>
2002a7f8:	0842      	lsrs	r2, r0, #1
2002a7fa:	462f      	mov	r7, r5
2002a7fc:	084b      	lsrs	r3, r1, #1
2002a7fe:	46ac      	mov	ip, r5
2002a800:	ea42 72c1 	orr.w	r2, r2, r1, lsl #31
2002a804:	46ae      	mov	lr, r5
2002a806:	07c4      	lsls	r4, r0, #31
2002a808:	0c11      	lsrs	r1, r2, #16
2002a80a:	b292      	uxth	r2, r2
2002a80c:	ea41 4103 	orr.w	r1, r1, r3, lsl #16
2002a810:	ea42 4201 	orr.w	r2, r2, r1, lsl #16
2002a814:	fbb1 f1f5 	udiv	r1, r1, r5
2002a818:	fbb3 f0f5 	udiv	r0, r3, r5
2002a81c:	231f      	movs	r3, #31
2002a81e:	eba2 020c 	sub.w	r2, r2, ip
2002a822:	ea41 4100 	orr.w	r1, r1, r0, lsl #16
2002a826:	e742      	b.n	2002a6ae <__udivmoddi4+0xee>
2002a828:	409d      	lsls	r5, r3
2002a82a:	f1c3 0220 	rsb	r2, r3, #32
2002a82e:	4099      	lsls	r1, r3
2002a830:	409c      	lsls	r4, r3
2002a832:	fa2c fc02 	lsr.w	ip, ip, r2
2002a836:	ea4f 4e15 	mov.w	lr, r5, lsr #16
2002a83a:	fa20 f202 	lsr.w	r2, r0, r2
2002a83e:	b2af      	uxth	r7, r5
2002a840:	fbbc f8fe 	udiv	r8, ip, lr
2002a844:	430a      	orrs	r2, r1
2002a846:	fb0e cc18 	mls	ip, lr, r8, ip
2002a84a:	0c11      	lsrs	r1, r2, #16
2002a84c:	ea41 410c 	orr.w	r1, r1, ip, lsl #16
2002a850:	fb08 fc07 	mul.w	ip, r8, r7
2002a854:	458c      	cmp	ip, r1
2002a856:	d950      	bls.n	2002a8fa <__udivmoddi4+0x33a>
2002a858:	1869      	adds	r1, r5, r1
2002a85a:	f108 30ff 	add.w	r0, r8, #4294967295
2002a85e:	bf2c      	ite	cs
2002a860:	f04f 0901 	movcs.w	r9, #1
2002a864:	f04f 0900 	movcc.w	r9, #0
2002a868:	458c      	cmp	ip, r1
2002a86a:	d902      	bls.n	2002a872 <__udivmoddi4+0x2b2>
2002a86c:	f1b9 0f00 	cmp.w	r9, #0
2002a870:	d030      	beq.n	2002a8d4 <__udivmoddi4+0x314>
2002a872:	eba1 010c 	sub.w	r1, r1, ip
2002a876:	fbb1 f8fe 	udiv	r8, r1, lr
2002a87a:	fb08 fc07 	mul.w	ip, r8, r7
2002a87e:	fb0e 1118 	mls	r1, lr, r8, r1
2002a882:	b292      	uxth	r2, r2
2002a884:	ea42 4201 	orr.w	r2, r2, r1, lsl #16
2002a888:	4562      	cmp	r2, ip
2002a88a:	d234      	bcs.n	2002a8f6 <__udivmoddi4+0x336>
2002a88c:	18aa      	adds	r2, r5, r2
2002a88e:	f108 31ff 	add.w	r1, r8, #4294967295
2002a892:	bf2c      	ite	cs
2002a894:	f04f 0901 	movcs.w	r9, #1
2002a898:	f04f 0900 	movcc.w	r9, #0
2002a89c:	4562      	cmp	r2, ip
2002a89e:	d2be      	bcs.n	2002a81e <__udivmoddi4+0x25e>
2002a8a0:	f1b9 0f00 	cmp.w	r9, #0
2002a8a4:	d1bb      	bne.n	2002a81e <__udivmoddi4+0x25e>
2002a8a6:	f1a8 0102 	sub.w	r1, r8, #2
2002a8aa:	442a      	add	r2, r5
2002a8ac:	e7b7      	b.n	2002a81e <__udivmoddi4+0x25e>
2002a8ae:	1a84      	subs	r4, r0, r2
2002a8b0:	eb6c 0203 	sbc.w	r2, ip, r3
2002a8b4:	2001      	movs	r0, #1
2002a8b6:	4617      	mov	r7, r2
2002a8b8:	e6e7      	b.n	2002a68a <__udivmoddi4+0xca>
2002a8ba:	442c      	add	r4, r5
2002a8bc:	3802      	subs	r0, #2
2002a8be:	e72b      	b.n	2002a718 <__udivmoddi4+0x158>
2002a8c0:	f1ac 0c02 	sub.w	ip, ip, #2
2002a8c4:	442a      	add	r2, r5
2002a8c6:	e70c      	b.n	2002a6e2 <__udivmoddi4+0x122>
2002a8c8:	3902      	subs	r1, #2
2002a8ca:	442a      	add	r2, r5
2002a8cc:	e6a5      	b.n	2002a61a <__udivmoddi4+0x5a>
2002a8ce:	442c      	add	r4, r5
2002a8d0:	3802      	subs	r0, #2
2002a8d2:	e6ba      	b.n	2002a64a <__udivmoddi4+0x8a>
2002a8d4:	eba5 0c0c 	sub.w	ip, r5, ip
2002a8d8:	f1a8 0002 	sub.w	r0, r8, #2
2002a8dc:	4461      	add	r1, ip
2002a8de:	fbb1 f8fe 	udiv	r8, r1, lr
2002a8e2:	fb08 fc07 	mul.w	ip, r8, r7
2002a8e6:	e7ca      	b.n	2002a87e <__udivmoddi4+0x2be>
2002a8e8:	f1a8 0802 	sub.w	r8, r8, #2
2002a8ec:	443c      	add	r4, r7
2002a8ee:	e744      	b.n	2002a77a <__udivmoddi4+0x1ba>
2002a8f0:	3b02      	subs	r3, #2
2002a8f2:	443c      	add	r4, r7
2002a8f4:	e75e      	b.n	2002a7b4 <__udivmoddi4+0x1f4>
2002a8f6:	4641      	mov	r1, r8
2002a8f8:	e791      	b.n	2002a81e <__udivmoddi4+0x25e>
2002a8fa:	eba1 010c 	sub.w	r1, r1, ip
2002a8fe:	4640      	mov	r0, r8
2002a900:	fbb1 f8fe 	udiv	r8, r1, lr
2002a904:	fb08 fc07 	mul.w	ip, r8, r7
2002a908:	e7b9      	b.n	2002a87e <__udivmoddi4+0x2be>
2002a90a:	bf00      	nop

2002a90c <__aeabi_idiv0>:
2002a90c:	4770      	bx	lr
2002a90e:	bf00      	nop

2002a910 <calloc>:
2002a910:	4b02      	ldr	r3, [pc, #8]	@ (2002a91c <calloc+0xc>)
2002a912:	460a      	mov	r2, r1
2002a914:	4601      	mov	r1, r0
2002a916:	6818      	ldr	r0, [r3, #0]
2002a918:	f000 b802 	b.w	2002a920 <_calloc_r>
2002a91c:	200049a8 	.word	0x200049a8

2002a920 <_calloc_r>:
2002a920:	b570      	push	{r4, r5, r6, lr}
2002a922:	fba1 5402 	umull	r5, r4, r1, r2
2002a926:	b934      	cbnz	r4, 2002a936 <_calloc_r+0x16>
2002a928:	4629      	mov	r1, r5
2002a92a:	f000 f837 	bl	2002a99c <_malloc_r>
2002a92e:	4606      	mov	r6, r0
2002a930:	b928      	cbnz	r0, 2002a93e <_calloc_r+0x1e>
2002a932:	4630      	mov	r0, r6
2002a934:	bd70      	pop	{r4, r5, r6, pc}
2002a936:	220c      	movs	r2, #12
2002a938:	2600      	movs	r6, #0
2002a93a:	6002      	str	r2, [r0, #0]
2002a93c:	e7f9      	b.n	2002a932 <_calloc_r+0x12>
2002a93e:	462a      	mov	r2, r5
2002a940:	4621      	mov	r1, r4
2002a942:	f000 f8c7 	bl	2002aad4 <memset>
2002a946:	e7f4      	b.n	2002a932 <_calloc_r+0x12>

2002a948 <free>:
2002a948:	4b02      	ldr	r3, [pc, #8]	@ (2002a954 <free+0xc>)
2002a94a:	4601      	mov	r1, r0
2002a94c:	6818      	ldr	r0, [r3, #0]
2002a94e:	f000 b8e9 	b.w	2002ab24 <_free_r>
2002a952:	bf00      	nop
2002a954:	200049a8 	.word	0x200049a8

2002a958 <sbrk_aligned>:
2002a958:	b570      	push	{r4, r5, r6, lr}
2002a95a:	4e0f      	ldr	r6, [pc, #60]	@ (2002a998 <sbrk_aligned+0x40>)
2002a95c:	460c      	mov	r4, r1
2002a95e:	4605      	mov	r5, r0
2002a960:	6831      	ldr	r1, [r6, #0]
2002a962:	b911      	cbnz	r1, 2002a96a <sbrk_aligned+0x12>
2002a964:	f000 f8be 	bl	2002aae4 <_sbrk_r>
2002a968:	6030      	str	r0, [r6, #0]
2002a96a:	4621      	mov	r1, r4
2002a96c:	4628      	mov	r0, r5
2002a96e:	f000 f8b9 	bl	2002aae4 <_sbrk_r>
2002a972:	1c43      	adds	r3, r0, #1
2002a974:	d103      	bne.n	2002a97e <sbrk_aligned+0x26>
2002a976:	f04f 34ff 	mov.w	r4, #4294967295
2002a97a:	4620      	mov	r0, r4
2002a97c:	bd70      	pop	{r4, r5, r6, pc}
2002a97e:	1cc4      	adds	r4, r0, #3
2002a980:	f024 0403 	bic.w	r4, r4, #3
2002a984:	42a0      	cmp	r0, r4
2002a986:	d0f8      	beq.n	2002a97a <sbrk_aligned+0x22>
2002a988:	1a21      	subs	r1, r4, r0
2002a98a:	4628      	mov	r0, r5
2002a98c:	f000 f8aa 	bl	2002aae4 <_sbrk_r>
2002a990:	3001      	adds	r0, #1
2002a992:	d1f2      	bne.n	2002a97a <sbrk_aligned+0x22>
2002a994:	e7ef      	b.n	2002a976 <sbrk_aligned+0x1e>
2002a996:	bf00      	nop
2002a998:	2000d0c0 	.word	0x2000d0c0

2002a99c <_malloc_r>:
2002a99c:	e92d 43f8 	stmdb	sp!, {r3, r4, r5, r6, r7, r8, r9, lr}
2002a9a0:	1ccd      	adds	r5, r1, #3
2002a9a2:	4606      	mov	r6, r0
2002a9a4:	f025 0503 	bic.w	r5, r5, #3
2002a9a8:	3508      	adds	r5, #8
2002a9aa:	2d0c      	cmp	r5, #12
2002a9ac:	bf38      	it	cc
2002a9ae:	250c      	movcc	r5, #12
2002a9b0:	2d00      	cmp	r5, #0
2002a9b2:	db01      	blt.n	2002a9b8 <_malloc_r+0x1c>
2002a9b4:	42a9      	cmp	r1, r5
2002a9b6:	d904      	bls.n	2002a9c2 <_malloc_r+0x26>
2002a9b8:	230c      	movs	r3, #12
2002a9ba:	6033      	str	r3, [r6, #0]
2002a9bc:	2000      	movs	r0, #0
2002a9be:	e8bd 83f8 	ldmia.w	sp!, {r3, r4, r5, r6, r7, r8, r9, pc}
2002a9c2:	f8df 80d4 	ldr.w	r8, [pc, #212]	@ 2002aa98 <_malloc_r+0xfc>
2002a9c6:	f000 f869 	bl	2002aa9c <__malloc_lock>
2002a9ca:	f8d8 3000 	ldr.w	r3, [r8]
2002a9ce:	461c      	mov	r4, r3
2002a9d0:	bb44      	cbnz	r4, 2002aa24 <_malloc_r+0x88>
2002a9d2:	4629      	mov	r1, r5
2002a9d4:	4630      	mov	r0, r6
2002a9d6:	f7ff ffbf 	bl	2002a958 <sbrk_aligned>
2002a9da:	1c43      	adds	r3, r0, #1
2002a9dc:	4604      	mov	r4, r0
2002a9de:	d158      	bne.n	2002aa92 <_malloc_r+0xf6>
2002a9e0:	f8d8 4000 	ldr.w	r4, [r8]
2002a9e4:	4627      	mov	r7, r4
2002a9e6:	2f00      	cmp	r7, #0
2002a9e8:	d143      	bne.n	2002aa72 <_malloc_r+0xd6>
2002a9ea:	2c00      	cmp	r4, #0
2002a9ec:	d04b      	beq.n	2002aa86 <_malloc_r+0xea>
2002a9ee:	6823      	ldr	r3, [r4, #0]
2002a9f0:	4639      	mov	r1, r7
2002a9f2:	4630      	mov	r0, r6
2002a9f4:	eb04 0903 	add.w	r9, r4, r3
2002a9f8:	f000 f874 	bl	2002aae4 <_sbrk_r>
2002a9fc:	4581      	cmp	r9, r0
2002a9fe:	d142      	bne.n	2002aa86 <_malloc_r+0xea>
2002aa00:	6821      	ldr	r1, [r4, #0]
2002aa02:	4630      	mov	r0, r6
2002aa04:	1a6d      	subs	r5, r5, r1
2002aa06:	4629      	mov	r1, r5
2002aa08:	f7ff ffa6 	bl	2002a958 <sbrk_aligned>
2002aa0c:	3001      	adds	r0, #1
2002aa0e:	d03a      	beq.n	2002aa86 <_malloc_r+0xea>
2002aa10:	6823      	ldr	r3, [r4, #0]
2002aa12:	442b      	add	r3, r5
2002aa14:	6023      	str	r3, [r4, #0]
2002aa16:	f8d8 3000 	ldr.w	r3, [r8]
2002aa1a:	685a      	ldr	r2, [r3, #4]
2002aa1c:	bb62      	cbnz	r2, 2002aa78 <_malloc_r+0xdc>
2002aa1e:	f8c8 7000 	str.w	r7, [r8]
2002aa22:	e00f      	b.n	2002aa44 <_malloc_r+0xa8>
2002aa24:	6822      	ldr	r2, [r4, #0]
2002aa26:	1b52      	subs	r2, r2, r5
2002aa28:	d420      	bmi.n	2002aa6c <_malloc_r+0xd0>
2002aa2a:	2a0b      	cmp	r2, #11
2002aa2c:	d917      	bls.n	2002aa5e <_malloc_r+0xc2>
2002aa2e:	1961      	adds	r1, r4, r5
2002aa30:	42a3      	cmp	r3, r4
2002aa32:	6025      	str	r5, [r4, #0]
2002aa34:	bf18      	it	ne
2002aa36:	6059      	strne	r1, [r3, #4]
2002aa38:	6863      	ldr	r3, [r4, #4]
2002aa3a:	bf08      	it	eq
2002aa3c:	f8c8 1000 	streq.w	r1, [r8]
2002aa40:	5162      	str	r2, [r4, r5]
2002aa42:	604b      	str	r3, [r1, #4]
2002aa44:	4630      	mov	r0, r6
2002aa46:	f000 f82f 	bl	2002aaa8 <__malloc_unlock>
2002aa4a:	f104 000b 	add.w	r0, r4, #11
2002aa4e:	1d23      	adds	r3, r4, #4
2002aa50:	f020 0007 	bic.w	r0, r0, #7
2002aa54:	1ac2      	subs	r2, r0, r3
2002aa56:	bf1c      	itt	ne
2002aa58:	1a1b      	subne	r3, r3, r0
2002aa5a:	50a3      	strne	r3, [r4, r2]
2002aa5c:	e7af      	b.n	2002a9be <_malloc_r+0x22>
2002aa5e:	6862      	ldr	r2, [r4, #4]
2002aa60:	42a3      	cmp	r3, r4
2002aa62:	bf0c      	ite	eq
2002aa64:	f8c8 2000 	streq.w	r2, [r8]
2002aa68:	605a      	strne	r2, [r3, #4]
2002aa6a:	e7eb      	b.n	2002aa44 <_malloc_r+0xa8>
2002aa6c:	4623      	mov	r3, r4
2002aa6e:	6864      	ldr	r4, [r4, #4]
2002aa70:	e7ae      	b.n	2002a9d0 <_malloc_r+0x34>
2002aa72:	463c      	mov	r4, r7
2002aa74:	687f      	ldr	r7, [r7, #4]
2002aa76:	e7b6      	b.n	2002a9e6 <_malloc_r+0x4a>
2002aa78:	461a      	mov	r2, r3
2002aa7a:	685b      	ldr	r3, [r3, #4]
2002aa7c:	42a3      	cmp	r3, r4
2002aa7e:	d1fb      	bne.n	2002aa78 <_malloc_r+0xdc>
2002aa80:	2300      	movs	r3, #0
2002aa82:	6053      	str	r3, [r2, #4]
2002aa84:	e7de      	b.n	2002aa44 <_malloc_r+0xa8>
2002aa86:	230c      	movs	r3, #12
2002aa88:	4630      	mov	r0, r6
2002aa8a:	6033      	str	r3, [r6, #0]
2002aa8c:	f000 f80c 	bl	2002aaa8 <__malloc_unlock>
2002aa90:	e794      	b.n	2002a9bc <_malloc_r+0x20>
2002aa92:	6005      	str	r5, [r0, #0]
2002aa94:	e7d6      	b.n	2002aa44 <_malloc_r+0xa8>
2002aa96:	bf00      	nop
2002aa98:	2000d0c4 	.word	0x2000d0c4

2002aa9c <__malloc_lock>:
2002aa9c:	4801      	ldr	r0, [pc, #4]	@ (2002aaa4 <__malloc_lock+0x8>)
2002aa9e:	f000 b831 	b.w	2002ab04 <__retarget_lock_acquire_recursive>
2002aaa2:	bf00      	nop
2002aaa4:	2000d204 	.word	0x2000d204

2002aaa8 <__malloc_unlock>:
2002aaa8:	4801      	ldr	r0, [pc, #4]	@ (2002aab0 <__malloc_unlock+0x8>)
2002aaaa:	f000 b82c 	b.w	2002ab06 <__retarget_lock_release_recursive>
2002aaae:	bf00      	nop
2002aab0:	2000d204 	.word	0x2000d204

2002aab4 <memcmp>:
2002aab4:	3901      	subs	r1, #1
2002aab6:	4402      	add	r2, r0
2002aab8:	b510      	push	{r4, lr}
2002aaba:	4290      	cmp	r0, r2
2002aabc:	d101      	bne.n	2002aac2 <memcmp+0xe>
2002aabe:	2000      	movs	r0, #0
2002aac0:	e005      	b.n	2002aace <memcmp+0x1a>
2002aac2:	7803      	ldrb	r3, [r0, #0]
2002aac4:	f811 4f01 	ldrb.w	r4, [r1, #1]!
2002aac8:	42a3      	cmp	r3, r4
2002aaca:	d001      	beq.n	2002aad0 <memcmp+0x1c>
2002aacc:	1b18      	subs	r0, r3, r4
2002aace:	bd10      	pop	{r4, pc}
2002aad0:	3001      	adds	r0, #1
2002aad2:	e7f2      	b.n	2002aaba <memcmp+0x6>

2002aad4 <memset>:
2002aad4:	4402      	add	r2, r0
2002aad6:	4603      	mov	r3, r0
2002aad8:	4293      	cmp	r3, r2
2002aada:	d100      	bne.n	2002aade <memset+0xa>
2002aadc:	4770      	bx	lr
2002aade:	f803 1b01 	strb.w	r1, [r3], #1
2002aae2:	e7f9      	b.n	2002aad8 <memset+0x4>

2002aae4 <_sbrk_r>:
2002aae4:	b538      	push	{r3, r4, r5, lr}
2002aae6:	2300      	movs	r3, #0
2002aae8:	4d05      	ldr	r5, [pc, #20]	@ (2002ab00 <_sbrk_r+0x1c>)
2002aaea:	4604      	mov	r4, r0
2002aaec:	4608      	mov	r0, r1
2002aaee:	602b      	str	r3, [r5, #0]
2002aaf0:	f000 f862 	bl	2002abb8 <_sbrk>
2002aaf4:	1c43      	adds	r3, r0, #1
2002aaf6:	d102      	bne.n	2002aafe <_sbrk_r+0x1a>
2002aaf8:	682b      	ldr	r3, [r5, #0]
2002aafa:	b103      	cbz	r3, 2002aafe <_sbrk_r+0x1a>
2002aafc:	6023      	str	r3, [r4, #0]
2002aafe:	bd38      	pop	{r3, r4, r5, pc}
2002ab00:	2000d200 	.word	0x2000d200

2002ab04 <__retarget_lock_acquire_recursive>:
2002ab04:	4770      	bx	lr

2002ab06 <__retarget_lock_release_recursive>:
2002ab06:	4770      	bx	lr

2002ab08 <memcpy>:
2002ab08:	440a      	add	r2, r1
2002ab0a:	1e43      	subs	r3, r0, #1
2002ab0c:	4291      	cmp	r1, r2
2002ab0e:	d100      	bne.n	2002ab12 <memcpy+0xa>
2002ab10:	4770      	bx	lr
2002ab12:	b510      	push	{r4, lr}
2002ab14:	f811 4b01 	ldrb.w	r4, [r1], #1
2002ab18:	4291      	cmp	r1, r2
2002ab1a:	f803 4f01 	strb.w	r4, [r3, #1]!
2002ab1e:	d1f9      	bne.n	2002ab14 <memcpy+0xc>
2002ab20:	bd10      	pop	{r4, pc}
	...

2002ab24 <_free_r>:
2002ab24:	b538      	push	{r3, r4, r5, lr}
2002ab26:	4605      	mov	r5, r0
2002ab28:	2900      	cmp	r1, #0
2002ab2a:	d041      	beq.n	2002abb0 <_free_r+0x8c>
2002ab2c:	f851 3c04 	ldr.w	r3, [r1, #-4]
2002ab30:	1f0c      	subs	r4, r1, #4
2002ab32:	2b00      	cmp	r3, #0
2002ab34:	bfb8      	it	lt
2002ab36:	18e4      	addlt	r4, r4, r3
2002ab38:	f7ff ffb0 	bl	2002aa9c <__malloc_lock>
2002ab3c:	4a1d      	ldr	r2, [pc, #116]	@ (2002abb4 <_free_r+0x90>)
2002ab3e:	6813      	ldr	r3, [r2, #0]
2002ab40:	b933      	cbnz	r3, 2002ab50 <_free_r+0x2c>
2002ab42:	6063      	str	r3, [r4, #4]
2002ab44:	6014      	str	r4, [r2, #0]
2002ab46:	4628      	mov	r0, r5
2002ab48:	e8bd 4038 	ldmia.w	sp!, {r3, r4, r5, lr}
2002ab4c:	f7ff bfac 	b.w	2002aaa8 <__malloc_unlock>
2002ab50:	42a3      	cmp	r3, r4
2002ab52:	d908      	bls.n	2002ab66 <_free_r+0x42>
2002ab54:	6820      	ldr	r0, [r4, #0]
2002ab56:	1821      	adds	r1, r4, r0
2002ab58:	428b      	cmp	r3, r1
2002ab5a:	bf01      	itttt	eq
2002ab5c:	6819      	ldreq	r1, [r3, #0]
2002ab5e:	685b      	ldreq	r3, [r3, #4]
2002ab60:	1809      	addeq	r1, r1, r0
2002ab62:	6021      	streq	r1, [r4, #0]
2002ab64:	e7ed      	b.n	2002ab42 <_free_r+0x1e>
2002ab66:	461a      	mov	r2, r3
2002ab68:	685b      	ldr	r3, [r3, #4]
2002ab6a:	b10b      	cbz	r3, 2002ab70 <_free_r+0x4c>
2002ab6c:	42a3      	cmp	r3, r4
2002ab6e:	d9fa      	bls.n	2002ab66 <_free_r+0x42>
2002ab70:	6811      	ldr	r1, [r2, #0]
2002ab72:	1850      	adds	r0, r2, r1
2002ab74:	42a0      	cmp	r0, r4
2002ab76:	d10b      	bne.n	2002ab90 <_free_r+0x6c>
2002ab78:	6820      	ldr	r0, [r4, #0]
2002ab7a:	4401      	add	r1, r0
2002ab7c:	1850      	adds	r0, r2, r1
2002ab7e:	6011      	str	r1, [r2, #0]
2002ab80:	4283      	cmp	r3, r0
2002ab82:	d1e0      	bne.n	2002ab46 <_free_r+0x22>
2002ab84:	6818      	ldr	r0, [r3, #0]
2002ab86:	685b      	ldr	r3, [r3, #4]
2002ab88:	4408      	add	r0, r1
2002ab8a:	6053      	str	r3, [r2, #4]
2002ab8c:	6010      	str	r0, [r2, #0]
2002ab8e:	e7da      	b.n	2002ab46 <_free_r+0x22>
2002ab90:	d902      	bls.n	2002ab98 <_free_r+0x74>
2002ab92:	230c      	movs	r3, #12
2002ab94:	602b      	str	r3, [r5, #0]
2002ab96:	e7d6      	b.n	2002ab46 <_free_r+0x22>
2002ab98:	6820      	ldr	r0, [r4, #0]
2002ab9a:	1821      	adds	r1, r4, r0
2002ab9c:	428b      	cmp	r3, r1
2002ab9e:	bf02      	ittt	eq
2002aba0:	6819      	ldreq	r1, [r3, #0]
2002aba2:	685b      	ldreq	r3, [r3, #4]
2002aba4:	1809      	addeq	r1, r1, r0
2002aba6:	6063      	str	r3, [r4, #4]
2002aba8:	bf08      	it	eq
2002abaa:	6021      	streq	r1, [r4, #0]
2002abac:	6054      	str	r4, [r2, #4]
2002abae:	e7ca      	b.n	2002ab46 <_free_r+0x22>
2002abb0:	bd38      	pop	{r3, r4, r5, pc}
2002abb2:	bf00      	nop
2002abb4:	2000d0c4 	.word	0x2000d0c4

2002abb8 <_sbrk>:
2002abb8:	4a05      	ldr	r2, [pc, #20]	@ (2002abd0 <_sbrk+0x18>)
2002abba:	4603      	mov	r3, r0
2002abbc:	6810      	ldr	r0, [r2, #0]
2002abbe:	b110      	cbz	r0, 2002abc6 <_sbrk+0xe>
2002abc0:	4403      	add	r3, r0
2002abc2:	6013      	str	r3, [r2, #0]
2002abc4:	4770      	bx	lr
2002abc6:	4803      	ldr	r0, [pc, #12]	@ (2002abd4 <_sbrk+0x1c>)
2002abc8:	4403      	add	r3, r0
2002abca:	6013      	str	r3, [r2, #0]
2002abcc:	4770      	bx	lr
2002abce:	bf00      	nop
2002abd0:	2000d208 	.word	0x2000d208
2002abd4:	20002000 	.word	0x20002000
2002abd8:	50041000 	.word	0x50041000
2002abdc:	00000002 	.word	0x00000002
2002abe0:	10000000 	.word	0x10000000
2002abe4:	00000004 	.word	0x00000004
2002abe8:	00000000 	.word	0x00000000
2002abec:	50042000 	.word	0x50042000
2002abf0:	00000002 	.word	0x00000002
2002abf4:	12000000 	.word	0x12000000
2002abf8:	00000004 	.word	0x00000004
2002abfc:	00000000 	.word	0x00000000
2002ac00:	62636573 	.word	0x62636573
2002ac04:	20746f6f 	.word	0x20746f6f
2002ac08:	6b676973 	.word	0x6b676973
2002ac0c:	70207965 	.word	0x70207965
2002ac10:	65206275 	.word	0x65206275
2002ac14:	00217272 	.word	0x00217272
2002ac18:	62636573 	.word	0x62636573
2002ac1c:	20746f6f 	.word	0x20746f6f
2002ac20:	20676d69 	.word	0x20676d69
2002ac24:	68736168 	.word	0x68736168
2002ac28:	67697320 	.word	0x67697320
2002ac2c:	72726520 	.word	0x72726520
2002ac30:	65730021 	.word	0x65730021
2002ac34:	6f6f6263 	.word	0x6f6f6263
2002ac38:	78652074 	.word	0x78652074
2002ac3c:	20747063 	.word	0x20747063
2002ac40:	6c6c756e 	.word	0x6c6c756e
2002ac44:	41480021 	.word	0x41480021
2002ac48:	535f4853 	.word	0x535f4853
2002ac4c:	49545445 	.word	0x49545445
2002ac50:	253d474e 	.word	0x253d474e
2002ac54:	0a583830 	.word	0x0a583830
2002ac58:	616f4c00 	.word	0x616f4c00
2002ac5c:	56492064 	.word	0x56492064
2002ac60:	646e6120 	.word	0x646e6120
2002ac64:	6e656c20 	.word	0x6e656c20
2002ac68:	20687467 	.word	0x20687467
2002ac6c:	48534148 	.word	0x48534148
2002ac70:	5445535f 	.word	0x5445535f
2002ac74:	474e4954 	.word	0x474e4954
2002ac78:	3830253d 	.word	0x3830253d
2002ac7c:	69202c58 	.word	0x69202c58
2002ac80:	656c2076 	.word	0x656c2076
2002ac84:	6874676e 	.word	0x6874676e
2002ac88:	0a64253d 	.word	0x0a64253d
2002ac8c:	73655200 	.word	0x73655200
2002ac90:	20746c75 	.word	0x20746c75
2002ac94:	3d6e656c 	.word	0x3d6e656c
2002ac98:	000a6425 	.word	0x000a6425
2002ac9c:	2070614d 	.word	0x2070614d
2002aca0:	6f727265 	.word	0x6f727265
2002aca4:	6c203a72 	.word	0x6c203a72
2002aca8:	6369676f 	.word	0x6369676f
2002acac:	2c642520 	.word	0x2c642520
2002acb0:	79687020 	.word	0x79687020
2002acb4:	0a642520 	.word	0x0a642520
2002acb8:	52524500 	.word	0x52524500
2002acbc:	2032203a 	.word	0x2032203a
2002acc0:	69676f6c 	.word	0x69676f6c
2002acc4:	6c622063 	.word	0x6c622063
2002acc8:	736b636f 	.word	0x736b636f
2002accc:	70616d20 	.word	0x70616d20
2002acd0:	206f7420 	.word	0x206f7420
2002acd4:	656d6173 	.word	0x656d6173
2002acd8:	6b6c6220 	.word	0x6b6c6220
2002acdc:	6f6c203a 	.word	0x6f6c203a
2002ace0:	30636967 	.word	0x30636967
2002ace4:	2c642520 	.word	0x2c642520
2002ace8:	79687020 	.word	0x79687020
2002acec:	64252030 	.word	0x64252030
2002acf0:	6f6c202c 	.word	0x6f6c202c
2002acf4:	31636967 	.word	0x31636967
2002acf8:	2c642520 	.word	0x2c642520
2002acfc:	79687020 	.word	0x79687020
2002ad00:	64252031 	.word	0x64252031
2002ad04:	614d000a 	.word	0x614d000a
2002ad08:	72652070 	.word	0x72652070
2002ad0c:	30726f72 	.word	0x30726f72
2002ad10:	6f6c203a 	.word	0x6f6c203a
2002ad14:	20636967 	.word	0x20636967
2002ad18:	202c6425 	.word	0x202c6425
2002ad1c:	20796870 	.word	0x20796870
2002ad20:	000a6425 	.word	0x000a6425
2002ad24:	20746547 	.word	0x20746547
2002ad28:	2070616d 	.word	0x2070616d
2002ad2c:	636f6c62 	.word	0x636f6c62
2002ad30:	7265206b 	.word	0x7265206b
2002ad34:	20726f72 	.word	0x20726f72
2002ad38:	2d206425 	.word	0x2d206425
2002ad3c:	25203e2d 	.word	0x25203e2d
2002ad40:	42000a64 	.word	0x42000a64
2002ad44:	76204d42 	.word	0x76204d42
2002ad48:	69737265 	.word	0x69737265
2002ad4c:	6e206e6f 	.word	0x6e206e6f
2002ad50:	6920746f 	.word	0x6920746f
2002ad54:	6572636e 	.word	0x6572636e
2002ad58:	64657361 	.word	0x64657361
2002ad5c:	7270203a 	.word	0x7270203a
2002ad60:	25207665 	.word	0x25207665
2002ad64:	63202c64 	.word	0x63202c64
2002ad68:	20727275 	.word	0x20727275
2002ad6c:	000a6425 	.word	0x000a6425
2002ad70:	41544144 	.word	0x41544144
2002ad74:	746f6e20 	.word	0x746f6e20
2002ad78:	61657220 	.word	0x61657220
2002ad7c:	616e6f73 	.word	0x616e6f73
2002ad80:	20656c62 	.word	0x20656c62
2002ad84:	42206e69 	.word	0x42206e69
2002ad88:	62204d42 	.word	0x62204d42
2002ad8c:	25206b6c 	.word	0x25206b6c
2002ad90:	61702064 	.word	0x61702064
2002ad94:	25206567 	.word	0x25206567
2002ad98:	30203a64 	.word	0x30203a64
2002ad9c:	0a782578 	.word	0x0a782578
2002ada0:	61655200 	.word	0x61655200
2002ada4:	62622064 	.word	0x62622064
2002ada8:	6c62206d 	.word	0x6c62206d
2002adac:	6425206b 	.word	0x6425206b
2002adb0:	67617020 	.word	0x67617020
2002adb4:	64252065 	.word	0x64252065
2002adb8:	69616620 	.word	0x69616620
2002adbc:	49000a6c 	.word	0x49000a6c
2002adc0:	6c61766e 	.word	0x6c61766e
2002adc4:	42206469 	.word	0x42206469
2002adc8:	49204d42 	.word	0x49204d42
2002adcc:	25205844 	.word	0x25205844
2002add0:	56000a64 	.word	0x56000a64
2002add4:	64252031 	.word	0x64252031
2002add8:	206e6920 	.word	0x206e6920
2002addc:	636f6c62 	.word	0x636f6c62
2002ade0:	6425206b 	.word	0x6425206b
2002ade4:	3256202c 	.word	0x3256202c
2002ade8:	20642520 	.word	0x20642520
2002adec:	62206e69 	.word	0x62206e69
2002adf0:	6b636f6c 	.word	0x6b636f6c
2002adf4:	0a642520 	.word	0x0a642520
2002adf8:	6d615300 	.word	0x6d615300
2002adfc:	69687465 	.word	0x69687465
2002ae00:	6d20676e 	.word	0x6d20676e
2002ae04:	20747375 	.word	0x20747375
2002ae08:	77206562 	.word	0x77206562
2002ae0c:	676e6f72 	.word	0x676e6f72
2002ae10:	6567202c 	.word	0x6567202c
2002ae14:	656e2074 	.word	0x656e2074
2002ae18:	65762077 	.word	0x65762077
2002ae1c:	6f697372 	.word	0x6f697372
2002ae20:	6425206e 	.word	0x6425206e
2002ae24:	206f6420 	.word	0x206f6420
2002ae28:	20746f6e 	.word	0x20746f6e
2002ae2c:	656d6173 	.word	0x656d6173
2002ae30:	206f7420 	.word	0x206f7420
2002ae34:	76657270 	.word	0x76657270
2002ae38:	65686320 	.word	0x65686320
2002ae3c:	25206b63 	.word	0x25206b63
2002ae40:	43000a64 	.word	0x43000a64
2002ae44:	63204352 	.word	0x63204352
2002ae48:	6b636568 	.word	0x6b636568
2002ae4c:	72726520 	.word	0x72726520
2002ae50:	0a20726f 	.word	0x0a20726f
2002ae54:	61655200 	.word	0x61655200
2002ae58:	62622064 	.word	0x62622064
2002ae5c:	6c62206d 	.word	0x6c62206d
2002ae60:	6425206b 	.word	0x6425206b
2002ae64:	67617020 	.word	0x67617020
2002ae68:	64252065 	.word	0x64252065
2002ae6c:	74616420 	.word	0x74616420
2002ae70:	6f6e2061 	.word	0x6f6e2061
2002ae74:	72772074 	.word	0x72772074
2002ae78:	20657469 	.word	0x20657469
2002ae7c:	20726f66 	.word	0x20726f66
2002ae80:	20646e32 	.word	0x20646e32
2002ae84:	656d6974 	.word	0x656d6974
2002ae88:	6552000a 	.word	0x6552000a
2002ae8c:	62206461 	.word	0x62206461
2002ae90:	62206d62 	.word	0x62206d62
2002ae94:	25206b6c 	.word	0x25206b6c
2002ae98:	61702064 	.word	0x61702064
2002ae9c:	25206567 	.word	0x25206567
2002aea0:	61662064 	.word	0x61662064
2002aea4:	66206c69 	.word	0x66206c69
2002aea8:	3220726f 	.word	0x3220726f
2002aeac:	7420646e 	.word	0x7420646e
2002aeb0:	3f656d69 	.word	0x3f656d69
2002aeb4:	614c000a 	.word	0x614c000a
2002aeb8:	74736574 	.word	0x74736574
2002aebc:	72657620 	.word	0x72657620
2002aec0:	6e6f6973 	.word	0x6e6f6973
2002aec4:	0a642520 	.word	0x0a642520
2002aec8:	74654700 	.word	0x74654700
2002aecc:	79687020 	.word	0x79687020
2002aed0:	6b6c6220 	.word	0x6b6c6220
2002aed4:	726f6620 	.word	0x726f6620
2002aed8:	20642520 	.word	0x20642520
2002aedc:	6c696166 	.word	0x6c696166
2002aee0:	65687720 	.word	0x65687720
2002aee4:	6572206e 	.word	0x6572206e
2002aee8:	000a6461 	.word	0x000a6461
2002aeec:	636f6c42 	.word	0x636f6c42
2002aef0:	6425206b 	.word	0x6425206b
2002aef4:	61726520 	.word	0x61726520
2002aef8:	66206573 	.word	0x66206573
2002aefc:	2c6c6961 	.word	0x2c6c6961
2002af00:	72616d20 	.word	0x72616d20
2002af04:	7361206b 	.word	0x7361206b
2002af08:	64616220 	.word	0x64616220
2002af0c:	6c42000a 	.word	0x6c42000a
2002af10:	206b636f 	.word	0x206b636f
2002af14:	63206425 	.word	0x63206425
2002af18:	6b636568 	.word	0x6b636568
2002af1c:	20736120 	.word	0x20736120
2002af20:	20646162 	.word	0x20646162
2002af24:	636f6c62 	.word	0x636f6c62
2002af28:	42000a6b 	.word	0x42000a6b
2002af2c:	6b636f6c 	.word	0x6b636f6c
2002af30:	20642520 	.word	0x20642520
2002af34:	62207369 	.word	0x62207369
2002af38:	69206461 	.word	0x69206461
2002af3c:	7375206e 	.word	0x7375206e
2002af40:	62207265 	.word	0x62207265
2002af44:	6b636f6c 	.word	0x6b636f6c
2002af48:	6162000a 	.word	0x6162000a
2002af4c:	64252064 	.word	0x64252064
2002af50:	6572202c 	.word	0x6572202c
2002af54:	63616c70 	.word	0x63616c70
2002af58:	64252065 	.word	0x64252065
2002af5c:	6f4e000a 	.word	0x6f4e000a
2002af60:	63616220 	.word	0x63616220
2002af64:	2070756b 	.word	0x2070756b
2002af68:	636f6c62 	.word	0x636f6c62
2002af6c:	6e61206b 	.word	0x6e61206b
2002af70:	6f6d2079 	.word	0x6f6d2079
2002af74:	000a6572 	.word	0x000a6572
2002af78:	74706d65 	.word	0x74706d65
2002af7c:	61742079 	.word	0x61742079
2002af80:	20656c62 	.word	0x20656c62
2002af84:	6e206425 	.word	0x6e206425
2002af88:	6520746f 	.word	0x6520746f
2002af8c:	67756f6e 	.word	0x67756f6e
2002af90:	6f662068 	.word	0x6f662068
2002af94:	6e692072 	.word	0x6e692072
2002af98:	61697469 	.word	0x61697469
2002af9c:	55000a6c 	.word	0x55000a6c
2002afa0:	74616470 	.word	0x74616470
2002afa4:	61742065 	.word	0x61742065
2002afa8:	20656c62 	.word	0x20656c62
2002afac:	66206f74 	.word	0x66206f74
2002afb0:	6873616c 	.word	0x6873616c
2002afb4:	6e6f6420 	.word	0x6e6f6420
2002afb8:	49000a65 	.word	0x49000a65
2002afbc:	6974696e 	.word	0x6974696e
2002afc0:	74206c61 	.word	0x74206c61
2002afc4:	656c6261 	.word	0x656c6261
2002afc8:	69616620 	.word	0x69616620
2002afcc:	42000a6c 	.word	0x42000a6c
2002afd0:	69204d42 	.word	0x69204d42
2002afd4:	6974696e 	.word	0x6974696e
2002afd8:	7a696c61 	.word	0x7a696c61
2002afdc:	62206465 	.word	0x62206465
2002afe0:	726f6665 	.word	0x726f6665
2002afe4:	64202c65 	.word	0x64202c65
2002afe8:	6f6e206f 	.word	0x6f6e206f
2002afec:	6e692074 	.word	0x6e692074
2002aff0:	61207469 	.word	0x61207469
2002aff4:	6d20796e 	.word	0x6d20796e
2002aff8:	0a65726f 	.word	0x0a65726f
2002affc:	54454400 	.word	0x54454400
2002b000:	20642520 	.word	0x20642520
2002b004:	0a646162 	.word	0x0a646162
2002b008:	4b4c4200 	.word	0x4b4c4200
2002b00c:	20642520 	.word	0x20642520
2002b010:	64616572 	.word	0x64616572
2002b014:	69616620 	.word	0x69616620
2002b018:	6d202c6c 	.word	0x6d202c6c
2002b01c:	206b7261 	.word	0x206b7261
2002b020:	62207361 	.word	0x62207361
2002b024:	000a6461 	.word	0x000a6461
2002b028:	20746564 	.word	0x20746564
2002b02c:	206d6262 	.word	0x206d6262
2002b030:	6c626174 	.word	0x6c626174
2002b034:	69772065 	.word	0x69772065
2002b038:	25206874 	.word	0x25206874
2002b03c:	25202c64 	.word	0x25202c64
2002b040:	25202c64 	.word	0x25202c64
2002b044:	64000a64 	.word	0x64000a64
2002b048:	63657465 	.word	0x63657465
2002b04c:	65722074 	.word	0x65722074
2002b050:	746c7573 	.word	0x746c7573
2002b054:	0a642520 	.word	0x0a642520
2002b058:	20317600 	.word	0x20317600
2002b05c:	69206425 	.word	0x69206425
2002b060:	6c62206e 	.word	0x6c62206e
2002b064:	6425206b 	.word	0x6425206b
2002b068:	3276202c 	.word	0x3276202c
2002b06c:	20642520 	.word	0x20642520
2002b070:	62206e69 	.word	0x62206e69
2002b074:	6b636f6c 	.word	0x6b636f6c
2002b078:	0a642520 	.word	0x0a642520
2002b07c:	65684300 	.word	0x65684300
2002b080:	62206b63 	.word	0x62206b63
2002b084:	74206d62 	.word	0x74206d62
2002b088:	656c6261 	.word	0x656c6261
2002b08c:	69616620 	.word	0x69616620
2002b090:	64000a6c 	.word	0x64000a6c
2002b094:	63657465 	.word	0x63657465
2002b098:	65722074 	.word	0x65722074
2002b09c:	746c7573 	.word	0x746c7573
2002b0a0:	20642520 	.word	0x20642520
2002b0a4:	20746f6e 	.word	0x20746f6e
2002b0a8:	73616572 	.word	0x73616572
2002b0ac:	62616e6f 	.word	0x62616e6f
2002b0b0:	000a656c 	.word	0x000a656c
2002b0b4:	204d4242 	.word	0x204d4242
2002b0b8:	3a4d454d 	.word	0x3a4d454d
2002b0bc:	78746320 	.word	0x78746320
2002b0c0:	2c702520 	.word	0x2c702520
2002b0c4:	70616d20 	.word	0x70616d20
2002b0c8:	70252031 	.word	0x70252031
2002b0cc:	616d202c 	.word	0x616d202c
2002b0d0:	25203270 	.word	0x25203270
2002b0d4:	000a2070 	.word	0x000a2070
2002b0d8:	5f666973 	.word	0x5f666973
2002b0dc:	5f6d6262 	.word	0x5f6d6262
2002b0e0:	74696e69 	.word	0x74696e69
2002b0e4:	6e6f6420 	.word	0x6e6f6420
2002b0e8:	53000a65 	.word	0x53000a65
2002b0ec:	31354148 	.word	0x31354148
2002b0f0:	48530032 	.word	0x48530032
2002b0f4:	34383341 	.word	0x34383341
2002b0f8:	41485300 	.word	0x41485300
2002b0fc:	00363532 	.word	0x00363532
2002b100:	32414853 	.word	0x32414853
2002b104:	60003432 	.word	0x60003432
2002b108:	65014886 	.word	0x65014886
2002b10c:	04020403 	.word	0x04020403
2002b110:	2d646900 	.word	0x2d646900
2002b114:	32616873 	.word	0x32616873
2002b118:	60003432 	.word	0x60003432
2002b11c:	65014886 	.word	0x65014886
2002b120:	01020403 	.word	0x01020403
2002b124:	2d646900 	.word	0x2d646900
2002b128:	32616873 	.word	0x32616873
2002b12c:	60003635 	.word	0x60003635
2002b130:	65014886 	.word	0x65014886
2002b134:	02020403 	.word	0x02020403
2002b138:	2d646900 	.word	0x2d646900
2002b13c:	33616873 	.word	0x33616873
2002b140:	60003438 	.word	0x60003438
2002b144:	65014886 	.word	0x65014886
2002b148:	03020403 	.word	0x03020403
2002b14c:	2d646900 	.word	0x2d646900
2002b150:	35616873 	.word	0x35616873
2002b154:	2b003231 	.word	0x2b003231
2002b158:	0702030e 	.word	0x0702030e
2002b15c:	73656400 	.word	0x73656400
2002b160:	00434243 	.word	0x00434243
2002b164:	2d534544 	.word	0x2d534544
2002b168:	00434243 	.word	0x00434243
2002b16c:	8648862a 	.word	0x8648862a
2002b170:	07030df7 	.word	0x07030df7
2002b174:	73656400 	.word	0x73656400
2002b178:	6564652d 	.word	0x6564652d
2002b17c:	62632d33 	.word	0x62632d33
2002b180:	45440063 	.word	0x45440063
2002b184:	44452d53 	.word	0x44452d53
2002b188:	432d3345 	.word	0x432d3345
2002b18c:	2a004342 	.word	0x2a004342
2002b190:	f7864886 	.word	0xf7864886
2002b194:	0101010d 	.word	0x0101010d
2002b198:	61737200 	.word	0x61737200
2002b19c:	72636e45 	.word	0x72636e45
2002b1a0:	69747079 	.word	0x69747079
2002b1a4:	52006e6f 	.word	0x52006e6f
2002b1a8:	2a004153 	.word	0x2a004153
2002b1ac:	3dce4886 	.word	0x3dce4886
2002b1b0:	69000102 	.word	0x69000102
2002b1b4:	63652d64 	.word	0x63652d64
2002b1b8:	6c627550 	.word	0x6c627550
2002b1bc:	654b6369 	.word	0x654b6369
2002b1c0:	65470079 	.word	0x65470079
2002b1c4:	6972656e 	.word	0x6972656e
2002b1c8:	43452063 	.word	0x43452063
2002b1cc:	79656b20 	.word	0x79656b20
2002b1d0:	04812b00 	.word	0x04812b00
2002b1d4:	69000c01 	.word	0x69000c01
2002b1d8:	63652d64 	.word	0x63652d64
2002b1dc:	45004844 	.word	0x45004844
2002b1e0:	656b2043 	.word	0x656b2043
2002b1e4:	6f662079 	.word	0x6f662079
2002b1e8:	43452072 	.word	0x43452072
2002b1ec:	2a004844 	.word	0x2a004844
2002b1f0:	f7864886 	.word	0xf7864886
2002b1f4:	0e01010d 	.word	0x0e01010d
2002b1f8:	61687300 	.word	0x61687300
2002b1fc:	57343232 	.word	0x57343232
2002b200:	52687469 	.word	0x52687469
2002b204:	6e454153 	.word	0x6e454153
2002b208:	70797263 	.word	0x70797263
2002b20c:	6e6f6974 	.word	0x6e6f6974
2002b210:	41535200 	.word	0x41535200
2002b214:	74697720 	.word	0x74697720
2002b218:	48532068 	.word	0x48532068
2002b21c:	32322d41 	.word	0x32322d41
2002b220:	862a0034 	.word	0x862a0034
2002b224:	0df78648 	.word	0x0df78648
2002b228:	000b0101 	.word	0x000b0101
2002b22c:	32616873 	.word	0x32616873
2002b230:	69573635 	.word	0x69573635
2002b234:	53526874 	.word	0x53526874
2002b238:	636e4541 	.word	0x636e4541
2002b23c:	74707972 	.word	0x74707972
2002b240:	006e6f69 	.word	0x006e6f69
2002b244:	20415352 	.word	0x20415352
2002b248:	68746977 	.word	0x68746977
2002b24c:	41485320 	.word	0x41485320
2002b250:	3635322d 	.word	0x3635322d
2002b254:	48862a00 	.word	0x48862a00
2002b258:	010df786 	.word	0x010df786
2002b25c:	73000c01 	.word	0x73000c01
2002b260:	38336168 	.word	0x38336168
2002b264:	74695734 	.word	0x74695734
2002b268:	41535268 	.word	0x41535268
2002b26c:	72636e45 	.word	0x72636e45
2002b270:	69747079 	.word	0x69747079
2002b274:	52006e6f 	.word	0x52006e6f
2002b278:	77204153 	.word	0x77204153
2002b27c:	20687469 	.word	0x20687469
2002b280:	2d414853 	.word	0x2d414853
2002b284:	00343833 	.word	0x00343833
2002b288:	8648862a 	.word	0x8648862a
2002b28c:	01010df7 	.word	0x01010df7
2002b290:	6873000d 	.word	0x6873000d
2002b294:	32313561 	.word	0x32313561
2002b298:	68746957 	.word	0x68746957
2002b29c:	45415352 	.word	0x45415352
2002b2a0:	7972636e 	.word	0x7972636e
2002b2a4:	6f697470 	.word	0x6f697470
2002b2a8:	5352006e 	.word	0x5352006e
2002b2ac:	69772041 	.word	0x69772041
2002b2b0:	53206874 	.word	0x53206874
2002b2b4:	352d4148 	.word	0x352d4148
2002b2b8:	2a003231 	.word	0x2a003231
2002b2bc:	f7864886 	.word	0xf7864886
2002b2c0:	0a01010d 	.word	0x0a01010d
2002b2c4:	41535200 	.word	0x41535200
2002b2c8:	2d415353 	.word	0x2d415353
2002b2cc:	00535350 	.word	0x00535350
2002b2d0:	2e617372 	.word	0x2e617372
2002b2d4:	7372004e 	.word	0x7372004e
2002b2d8:	00452e61 	.word	0x00452e61

2002b2dc <pin_pad_func_lcpu>:
	...
2002b2fc:	032100b2 00000301 00000000 024b023b     ..!.........;.K.
2002b30c:	00000237 00000000 00000000 00000000     7...............
2002b31c:	032200b3 00000302 00000000 024b023c     ..".........<.K.
2002b32c:	00000238 00000000 00000000 00000000     8...............
2002b33c:	032300b4 00000303 00000000 024b023d     ..#.........=.K.
2002b34c:	0000023a 00000000 00000000 00000000     :...............
2002b35c:	032400b5 00000304 00000000 024b023e     ..$.........>.K.
2002b36c:	00000239 00000000 00000000 00000000     9...............

2002b37c <pin_pad_func_hcpu>:
	...
2002b39c:	000400f2 00000000 000b0000 00000000     ................
	...
2002b3bc:	000900f3 00000000 00030000 00000000     ................
	...
2002b3dc:	000a00f4 00000000 000a0000 00000000     ................
	...
2002b3fc:	000b00f5 00000000 000b0000 00000000     ................
	...
2002b41c:	000c00f6 00000000 00030000 00000000     ................
	...
2002b43c:	000300f7 000d0000 00000009 00000000     ................
	...
2002b45c:	000200f8 000e0000 0000000b 00000000     ................
	...
2002b47c:	000100f9 000f0000 0009000a 00000000     ................
	...
2002b49c:	000d00fa 00100000 000c0003 00000000     ................
	...
2002b4bc:	000e00fb 00060000 00010001 00000000     ................
	...
2002b4dc:	000f00fc 00010000 000c000c 00000000     ................
	...
2002b4fc:	001000fd 00030000 00090000 00000000     ................
	...
2002b51c:	000500fe 00000006 00000000 00000000     ................
	...
2002b53c:	01540052 00000000 026302b2 016a0000     R.T.......c...j.
	...
2002b55c:	00000053 00000000 026402b3 00000000     S.........d.....
	...
2002b57c:	01550054 01c60000 026502b4 016b019a     T.U.......e...k.
2002b58c:	023b0000 02270000 00000000 00000000     ..;...'.........
2002b59c:	014e0055 01c80000 026602b5 015f0199     U.N.......f..._.
2002b5ac:	023c0000 02280000 00000000 00000000     ..<...(.........
2002b5bc:	014f0056 01c70000 026702b6 015e0197     V.O.......g...^.
2002b5cc:	023d0000 02290000 00000000 00000000     ..=...).........
2002b5dc:	01500057 01c40000 026802b7 01680195     W.P.......h...h.
2002b5ec:	023e0000 022a0000 00000000 00000000     ..>...*.........
2002b5fc:	01510058 01c50000 026902b8 01690194     X.Q.......i...i.
2002b60c:	023f0000 022b0000 00000000 00000000     ..?...+.........
2002b61c:	01520059 01d40000 026a02b9 01600192     Y.R.......j...`.
2002b62c:	02400000 022c0000 00000000 00000000     ..@...,.........
2002b63c:	0153005a 01d50000 026b02ba 01610191     Z.S.......k...a.
2002b64c:	02410000 0000023a 00000000 00000000     ..A.:...........
2002b65c:	0000005b 00000000 026c02bb 00000000     [.........l.....
2002b66c:	02420000 00000239 00000000 00000000     ..B.9...........
2002b67c:	0000005c 00000000 026d02bc 00000000     \.........m.....
	...
2002b69c:	0000005d 00000000 026e02bd 00000000     ].........n.....
2002b6ac:	01d30000 02210237 00000000 00000000     ....7.!.........
2002b6bc:	001b005e 000001b7 026f02be 00000000     ^.........o.....
2002b6cc:	00000000 02220238 00000000 00000000     ....8.".........
2002b6dc:	0022005f 000001b8 027002bf 00000000     _.".......p.....
2002b6ec:	00000000 02230000 00000000 00000000     ......#.........
2002b6fc:	00230060 000001b2 027102c0 00000000     `.#.......q.....
2002b70c:	00000000 02240000 00000000 00000000     ......$.........
2002b71c:	00210061 000001b4 027202c1 00000000     a.!.......r.....
2002b72c:	00000000 02250000 00000000 00000000     ......%.........
2002b73c:	00190062 000001b5 027302c2 00000000     b.........s.....
2002b74c:	00000000 02260000 00000000 00000000     ......&.........
2002b75c:	00240063 000001b6 027402c3 00000000     c.$.......t.....
	...
2002b77c:	00000064 0000021a 027502c4 00000000     d.........u.....
	...
2002b79c:	00000065 00000219 027602c5 00000000     e.........v.....
	...
2002b7bc:	00000066 00000000 027702c6 00000000     f.........w.....
2002b7cc:	024b0000 00000000 00000000 00000000     ..K.............
2002b7dc:	00000067 00000000 027802c7 00000000     g.........x.....
	...
2002b7fc:	00000068 01d40000 027902c8 00000000     h.........y.....
	...
2002b81c:	00000069 01d50000 027a02c9 00000000     i.........z.....
	...
2002b83c:	0000006a 01c60149 027b02ca 03620361     j...I.....{.a.b.
2002b84c:	03640363 03660365 00000000 00000000     c.d.e.f.........
2002b85c:	0000006b 01c80148 027c02cb 03620361     k...H.....|.a.b.
2002b86c:	03640363 03660365 00000000 00000000     c.d.e.f.........
2002b87c:	0000006c 00000000 027d02cc 03620361     l.........}.a.b.
2002b88c:	03640363 03660365 00000000 00000000     c.d.e.f.........
2002b89c:	0000006d 00000000 027e02cd 03620361     m.........~.a.b.
2002b8ac:	03640363 03660365 00000000 00000000     c.d.e.f.........
2002b8bc:	0000006e 01c70146 027f02ce 00000000     n...F...........
	...
2002b8dc:	0000006f 01c40147 028002cf 00000000     o...G...........
	...
2002b8fc:	00000070 01c50000 028102d0 00000000     p...............
	...
2002b91c:	00000071 00000000 028202d1 00000000     q...............
2002b92c:	02430000 00000000 00000000 00000000     ..C.............
2002b93c:	00000072 00000000 028302d2 00000000     r...............
	...
2002b95c:	00000073 00000000 028402d3 00000000     s...............
	...
2002b97c:	00000074 00000000 028502d4 00000000     t...............
	...
2002b99c:	00000075 00000000 028602d5 00000000     u...............
	...
2002b9bc:	00000076 00000000 028702d6 00000000     v...............
	...
2002b9dc:	00000077 0000014d 028802d7 01620000     w...M.........b.
2002b9ec:	02440000 00000000 00000000 00000000     ..D.............
2002b9fc:	00000078 0000014c 028902d8 00000000     x...L...........
	...
2002ba1c:	00000079 0000014a 028a02d9 01630190     y...J.........c.
2002ba2c:	02450000 022f0000 00000000 00000000     ..E.../.........
2002ba3c:	0000007a 0000014b 028b02da 0164018f     z...K.........d.
2002ba4c:	02460000 02300000 00000000 00000000     ..F...0.........
2002ba5c:	0000007b 00000000 028c02db 01650193     {.............e.
2002ba6c:	02470000 02310000 00000000 00000000     ..G...1.........
2002ba7c:	0000007c 00000000 028d02dc 01660196     |.............f.
2002ba8c:	02480000 02320000 00000000 00000000     ..H...2.........
2002ba9c:	0000007d 00000000 028e02dd 01670198     }.............g.
2002baac:	02490000 02330000 00000000 00000000     ..I...3.........
2002babc:	0000007e 00000000 028f02de 00000000     ~...............
2002bacc:	024a0000 02340000 00000000 00000000     ..J...4.........

2002badc <HASH_SIZE>:
2002badc:	20202014 00000000 04030201 00000000     .   ............
2002baec:	01060204                                ....

2002baf0 <CSWTCH.40>:
2002baf0:	0000003f 00003f00 003f0000              ?....?....?.

2002bafc <hpsys_dll2_limit>:
	...
2002bb04:	112a8800 112a8800                       ..*...*.

2002bb0c <hpsys_dvfs_config>:
2002bb0c:	000906fb 00100330 000a08fd 00110331     ....0.......1...
2002bb1c:	000d0b00 00130213 000f0d02 00130213     ................

2002bb2c <crc32tab>:
2002bb2c:	00000000 77073096 ee0e612c 990951ba     .....0.w,a...Q..
2002bb3c:	076dc419 706af48f e963a535 9e6495a3     ..m...jp5.c...d.
2002bb4c:	0edb8832 79dcb8a4 e0d5e91e 97d2d988     2......y........
2002bb5c:	09b64c2b 7eb17cbd e7b82d07 90bf1d91     +L...|.~.-......
2002bb6c:	1db71064 6ab020f2 f3b97148 84be41de     d.... .jHq...A..
2002bb7c:	1adad47d 6ddde4eb f4d4b551 83d385c7     }......mQ.......
2002bb8c:	136c9856 646ba8c0 fd62f97a 8a65c9ec     V.l...kdz.b...e.
2002bb9c:	14015c4f 63066cd9 fa0f3d63 8d080df5     O\...l.cc=......
2002bbac:	3b6e20c8 4c69105e d56041e4 a2677172     . n;^.iL.A`.rqg.
2002bbbc:	3c03e4d1 4b04d447 d20d85fd a50ab56b     ...<G..K....k...
2002bbcc:	35b5a8fa 42b2986c dbbbc9d6 acbcf940     ...5l..B....@...
2002bbdc:	32d86ce3 45df5c75 dcd60dcf abd13d59     .l.2u\.E....Y=..
2002bbec:	26d930ac 51de003a c8d75180 bfd06116     .0.&:..Q.Q...a..
2002bbfc:	21b4f4b5 56b3c423 cfba9599 b8bda50f     ...!#..V........
2002bc0c:	2802b89e 5f058808 c60cd9b2 b10be924     ...(..._....$...
2002bc1c:	2f6f7c87 58684c11 c1611dab b6662d3d     .|o/.LhX..a.=-f.
2002bc2c:	76dc4190 01db7106 98d220bc efd5102a     .A.v.q... ..*...
2002bc3c:	71b18589 06b6b51f 9fbfe4a5 e8b8d433     ...q........3...
2002bc4c:	7807c9a2 0f00f934 9609a88e e10e9818     ...x4...........
2002bc5c:	7f6a0dbb 086d3d2d 91646c97 e6635c01     ..j.-=m..ld..\c.
2002bc6c:	6b6b51f4 1c6c6162 856530d8 f262004e     .Qkkbal..0e.N.b.
2002bc7c:	6c0695ed 1b01a57b 8208f4c1 f50fc457     ...l{.......W...
2002bc8c:	65b0d9c6 12b7e950 8bbeb8ea fcb9887c     ...eP.......|...
2002bc9c:	62dd1ddf 15da2d49 8cd37cf3 fbd44c65     ...bI-...|..eL..
2002bcac:	4db26158 3ab551ce a3bc0074 d4bb30e2     Xa.M.Q.:t....0..
2002bcbc:	4adfa541 3dd895d7 a4d1c46d d3d6f4fb     A..J...=m.......
2002bccc:	4369e96a 346ed9fc ad678846 da60b8d0     j.iC..n4F.g...`.
2002bcdc:	44042d73 33031de5 aa0a4c5f dd0d7cc9     s-.D...3_L...|..
2002bcec:	5005713c 270241aa be0b1010 c90c2086     <q.P.A.'..... ..
2002bcfc:	5768b525 206f85b3 b966d409 ce61e49f     %.hW..o ..f...a.
2002bd0c:	5edef90e 29d9c998 b0d09822 c7d7a8b4     ...^...)".......
2002bd1c:	59b33d17 2eb40d81 b7bd5c3b c0ba6cad     .=.Y....;\...l..
2002bd2c:	edb88320 9abfb3b6 03b6e20c 74b1d29a      ..............t
2002bd3c:	ead54739 9dd277af 04db2615 73dc1683     9G...w...&.....s
2002bd4c:	e3630b12 94643b84 0d6d6a3e 7a6a5aa8     ..c..;d.>jm..Zjz
2002bd5c:	e40ecf0b 9309ff9d 0a00ae27 7d079eb1     ........'......}
2002bd6c:	f00f9344 8708a3d2 1e01f268 6906c2fe     D.......h......i
2002bd7c:	f762575d 806567cb 196c3671 6e6b06e7     ]Wb..ge.q6l...kn
2002bd8c:	fed41b76 89d32be0 10da7a5a 67dd4acc     v....+..Zz...J.g
2002bd9c:	f9b9df6f 8ebeeff9 17b7be43 60b08ed5     o.......C......`
2002bdac:	d6d6a3e8 a1d1937e 38d8c2c4 4fdff252     ....~......8R..O
2002bdbc:	d1bb67f1 a6bc5767 3fb506dd 48b2364b     .g..gW.....?K6.H
2002bdcc:	d80d2bda af0a1b4c 36034af6 41047a60     .+..L....J.6`z.A
2002bddc:	df60efc3 a867df55 316e8eef 4669be79     ..`.U.g...n1y.iF
2002bdec:	cb61b38c bc66831a 256fd2a0 5268e236     ..a...f...o%6.hR
2002bdfc:	cc0c7795 bb0b4703 220216b9 5505262f     .w...G....."/&.U
2002be0c:	c5ba3bbe b2bd0b28 2bb45a92 5cb36a04     .;..(....Z.+.j.\
2002be1c:	c2d7ffa7 b5d0cf31 2cd99e8b 5bdeae1d     ....1......,...[
2002be2c:	9b64c2b0 ec63f226 756aa39c 026d930a     ..d.&.c...ju..m.
2002be3c:	9c0906a9 eb0e363f 72076785 05005713     ....?6...g.r.W..
2002be4c:	95bf4a82 e2b87a14 7bb12bae 0cb61b38     .J...z...+.{8...
2002be5c:	92d28e9b e5d5be0d 7cdcefb7 0bdbdf21     ...........|!...
2002be6c:	86d3d2d4 f1d4e242 68ddb3f8 1fda836e     ....B......hn...
2002be7c:	81be16cd f6b9265b 6fb077e1 18b74777     ....[&...w.owG..
2002be8c:	88085ae6 ff0f6a70 66063bca 11010b5c     .Z..pj...;.f\...
2002be9c:	8f659eff f862ae69 616bffd3 166ccf45     ..e.i.b...kaE.l.
2002beac:	a00ae278 d70dd2ee 4e048354 3903b3c2     x.......T..N...9
2002bebc:	a7672661 d06016f7 4969474d 3e6e77db     a&g...`.MGiI.wn>
2002becc:	aed16a4a d9d65adc 40df0b66 37d83bf0     Jj...Z..f..@.;.7
2002bedc:	a9bcae53 debb9ec5 47b2cf7f 30b5ffe9     S..........G...0
2002beec:	bdbdf21c cabac28a 53b39330 24b4a3a6     ........0..S...$
2002befc:	bad03605 cdd70693 54de5729 23d967bf     .6......)W.T.g.#
2002bf0c:	b3667a2e c4614ab8 5d681b02 2a6f2b94     .zf..Ja...h].+o*
2002bf1c:	b40bbe37 c30c8ea1 5a05df1b 2d02ef8d     7..........Z...-

2002bf2c <CSWTCH.5>:
2002bf2c:	2002bfcc 2002bf9c 2002bf6c 2002bf3c     ... ... l.. <.. 

2002bf3c <mbedtls_sha512_info>:
2002bf3c:	00000008 2002b0eb 00000040 00000080     ....... @.......
2002bf4c:	20026181 20026177 20026173 2002616d     .a. wa. sa. ma. 
2002bf5c:	20026151 2002613f 2002613b 20026137     Qa. ?a. ;a. 7a. 

2002bf6c <mbedtls_sha384_info>:
2002bf6c:	00000007 2002b0f2 00000030 00000080     ....... 0.......
2002bf7c:	2002617b 20026177 20026173 20026167     {a. wa. sa. ga. 
2002bf8c:	20026151 2002613f 2002613b 20026137     Qa. ?a. ;a. 7a. 

2002bf9c <mbedtls_sha256_info>:
2002bf9c:	00000006 2002b0f9 00000020 00000040     .......  ...@...
2002bfac:	20026131 20026127 20026123 2002611d     1a. 'a. #a. .a. 
2002bfbc:	20026101 200260ef 200260eb 200260e7     .a. .`. .`. .`. 

2002bfcc <mbedtls_sha224_info>:
2002bfcc:	00000005 2002b100 0000001c 00000040     ....... ....@...
2002bfdc:	2002612b 20026127 20026123 20026117     +a. 'a. #a. .a. 
2002bfec:	20026101 200260ef 200260eb 200260e7     .a. .`. .`. .`. 

2002bffc <sha256_padding>:
2002bffc:	00000080 00000000 00000000 00000000     ................
	...

2002c03c <K>:
2002c03c:	428a2f98 71374491 b5c0fbcf e9b5dba5     ./.B.D7q........
2002c04c:	3956c25b 59f111f1 923f82a4 ab1c5ed5     [.V9...Y..?..^..
2002c05c:	d807aa98 12835b01 243185be 550c7dc3     .....[....1$.}.U
2002c06c:	72be5d74 80deb1fe 9bdc06a7 c19bf174     t].r........t...
2002c07c:	e49b69c1 efbe4786 0fc19dc6 240ca1cc     .i...G.........$
2002c08c:	2de92c6f 4a7484aa 5cb0a9dc 76f988da     o,.-..tJ...\...v
2002c09c:	983e5152 a831c66d b00327c8 bf597fc7     RQ>.m.1..'....Y.
2002c0ac:	c6e00bf3 d5a79147 06ca6351 14292967     ....G...Qc..g)).
2002c0bc:	27b70a85 2e1b2138 4d2c6dfc 53380d13     ...'8!...m,M..8S
2002c0cc:	650a7354 766a0abb 81c2c92e 92722c85     Ts.e..jv.....,r.
2002c0dc:	a2bfe8a1 a81a664b c24b8b70 c76c51a3     ....Kf..p.K..Ql.
2002c0ec:	d192e819 d6990624 f40e3585 106aa070     ....$....5..p.j.
2002c0fc:	19a4c116 1e376c08 2748774c 34b0bcb5     .....l7.LwH'...4
2002c10c:	391c0cb3 4ed8aa4a 5b9cca4f 682e6ff3     ...9J..NO..[.o.h
2002c11c:	748f82ee 78a5636f 84c87814 8cc70208     ...toc.x.x......
2002c12c:	90befffa a4506ceb bef9a3f7 c67178f2     .....lP......xq.

2002c13c <sha512_padding>:
2002c13c:	00000080 00000000 00000000 00000000     ................
	...

2002c1c0 <K>:
2002c1c0:	d728ae22 428a2f98 23ef65cd 71374491     ".(../.B.e.#.D7q
2002c1d0:	ec4d3b2f b5c0fbcf 8189dbbc e9b5dba5     /;M.............
2002c1e0:	f348b538 3956c25b b605d019 59f111f1     8.H.[.V9.......Y
2002c1f0:	af194f9b 923f82a4 da6d8118 ab1c5ed5     .O....?...m..^..
2002c200:	a3030242 d807aa98 45706fbe 12835b01     B........opE.[..
2002c210:	4ee4b28c 243185be d5ffb4e2 550c7dc3     ...N..1$.....}.U
2002c220:	f27b896f 72be5d74 3b1696b1 80deb1fe     o.{.t].r...;....
2002c230:	25c71235 9bdc06a7 cf692694 c19bf174     5..%.....&i.t...
2002c240:	9ef14ad2 e49b69c1 384f25e3 efbe4786     .J...i...%O8.G..
2002c250:	8b8cd5b5 0fc19dc6 77ac9c65 240ca1cc     ........e..w...$
2002c260:	592b0275 2de92c6f 6ea6e483 4a7484aa     u.+Yo,.-...n..tJ
2002c270:	bd41fbd4 5cb0a9dc 831153b5 76f988da     ..A....\.S.....v
2002c280:	ee66dfab 983e5152 2db43210 a831c66d     ..f.RQ>..2.-m.1.
2002c290:	98fb213f b00327c8 beef0ee4 bf597fc7     ?!...'........Y.
2002c2a0:	3da88fc2 c6e00bf3 930aa725 d5a79147     ...=....%...G...
2002c2b0:	e003826f 06ca6351 0a0e6e70 14292967     o...Qc..pn..g)).
2002c2c0:	46d22ffc 27b70a85 5c26c926 2e1b2138     ./.F...'&.&\8!..
2002c2d0:	5ac42aed 4d2c6dfc 9d95b3df 53380d13     .*.Z.m,M......8S
2002c2e0:	8baf63de 650a7354 3c77b2a8 766a0abb     .c..Ts.e..w<..jv
2002c2f0:	47edaee6 81c2c92e 1482353b 92722c85     ...G....;5...,r.
2002c300:	4cf10364 a2bfe8a1 bc423001 a81a664b     d..L.....0B.Kf..
2002c310:	d0f89791 c24b8b70 0654be30 c76c51a3     ....p.K.0.T..Ql.
2002c320:	d6ef5218 d192e819 5565a910 d6990624     .R........eU$...
2002c330:	5771202a f40e3585 32bbd1b8 106aa070     * qW.5.....2p.j.
2002c340:	b8d2d0c8 19a4c116 5141ab53 1e376c08     ........S.AQ.l7.
2002c350:	df8eeb99 2748774c e19b48a8 34b0bcb5     ....LwH'.H.....4
2002c360:	c5c95a63 391c0cb3 e3418acb 4ed8aa4a     cZ.....9..A.J..N
2002c370:	7763e373 5b9cca4f d6b2b8a3 682e6ff3     s.cwO..[.....o.h
2002c380:	5defb2fc 748f82ee 43172f60 78a5636f     ...]...t`/.Coc.x
2002c390:	a1f0ab72 84c87814 1a6439ec 8cc70208     r....x...9d.....
2002c3a0:	23631e28 90befffa de82bde9 a4506ceb     (.c#.........lP.
2002c3b0:	b2c67915 bef9a3f7 e372532b c67178f2     .y......+Sr..xq.
2002c3c0:	ea26619c ca273ece 21c0c207 d186b8c7     .a&..>'....!....
2002c3d0:	cde0eb1e eada7dd6 ee6ed178 f57d4f7f     .....}..x.n..O}.
2002c3e0:	72176fba 06f067aa a2c898a6 0a637dc5     .o.r.g.......}c.
2002c3f0:	bef90dae 113f9804 131c471b 1b710b35     ......?..G..5.q.
2002c400:	23047d84 28db77f5 40c72493 32caab7b     .}.#.w.(.$.@{..2
2002c410:	15c9bebc 3c9ebe0a 9c100d4c 431d67c4     .......<L....g.C
2002c420:	cb3e42b6 4cc5d4be fc657e2a 597f299c     .B>....L*~e..).Y
2002c430:	3ad6faec 5fcb6fab 4a475817 6c44198c     ...:.o._.XGJ..Dl

2002c440 <oid_md_alg>:
2002c440:	2002b107 00000009 2002b111 2002b21a     ... ....... ... 
2002c450:	00000005 2002b11b 00000009 2002b125     ....... ....%.. 
2002c460:	2002b24d 00000006 2002b12f 00000009     M.. ..../.. ....
2002c470:	2002b139 2002b280 00000007 2002b143     9.. ... ....C.. 
2002c480:	00000009 2002b14d 2002b2b3 00000008     ....M.. ... ....
	...

2002c4a4 <oid_pk_alg>:
2002c4a4:	2002b18f 00000009 2002b199 2002b1a7     ... ....... ... 
2002c4b4:	00000001 2002b1ab 00000007 2002b1b3     ....... ....... 
2002c4c4:	2002b1c2 00000002 2002b1d1 00000005     ... ....... ....
2002c4d4:	2002b1d7 2002b1df 00000003 00000000     ... ... ........
	...

2002c4f4 <mbedtls_rsa_info>:
2002c4f4:	00000001 2002b1a7 200297f7 200297eb     ....... ... ... 
2002c504:	200298d1 200298ad 20029881 20029851     ... ... ... Q.. 
2002c514:	2002984d 20029833 20029821 200297fd     M.. 3.. !.. ... 

2002c524 <_init>:
2002c524:	b5f8      	push	{r3, r4, r5, r6, r7, lr}
2002c526:	bf00      	nop
2002c528:	bcf8      	pop	{r3, r4, r5, r6, r7}
2002c52a:	bc08      	pop	{r3}
2002c52c:	469e      	mov	lr, r3
2002c52e:	4770      	bx	lr

2002c530 <_fini>:
2002c530:	b5f8      	push	{r3, r4, r5, r6, r7, lr}
2002c532:	bf00      	nop
2002c534:	bcf8      	pop	{r3, r4, r5, r6, r7}
2002c536:	bc08      	pop	{r3}
2002c538:	469e      	mov	lr, r3
2002c53a:	4770      	bx	lr

2002c53c <__EH_FRAME_BEGIN__>:
2002c53c:	0000 0000                                   ....

Disassembly of section .l1_ret_text_HAL_Set_backup:

2002c540 <HAL_Set_backup>:
2002c540:	4b01      	ldr	r3, [pc, #4]	@ (2002c548 <HAL_Set_backup+0x8>)
2002c542:	f843 1020 	str.w	r1, [r3, r0, lsl #2]
2002c546:	4770      	bx	lr
2002c548:	500cb030 	.word	0x500cb030

Disassembly of section .l1_ret_text_HAL_Get_backup:

2002c54c <HAL_Get_backup>:
2002c54c:	4b01      	ldr	r3, [pc, #4]	@ (2002c554 <HAL_Get_backup+0x8>)
2002c54e:	f853 0020 	ldr.w	r0, [r3, r0, lsl #2]
2002c552:	4770      	bx	lr
2002c554:	500cb030 	.word	0x500cb030

Disassembly of section .l1_ret_text_HAL_PMU_ConfigPeriLdo:

2002c558 <HAL_PMU_ConfigPeriLdo>:
2002c558:	b538      	push	{r3, r4, r5, lr}
2002c55a:	b150      	cbz	r0, 2002c572 <HAL_PMU_ConfigPeriLdo+0x1a>
2002c55c:	4c18      	ldr	r4, [pc, #96]	@ (2002c5c0 <HAL_PMU_ConfigPeriLdo+0x68>)
2002c55e:	6863      	ldr	r3, [r4, #4]
2002c560:	b2db      	uxtb	r3, r3
2002c562:	2b07      	cmp	r3, #7
2002c564:	d101      	bne.n	2002c56a <HAL_PMU_ConfigPeriLdo+0x12>
2002c566:	2000      	movs	r0, #0
2002c568:	bd38      	pop	{r3, r4, r5, pc}
2002c56a:	6863      	ldr	r3, [r4, #4]
2002c56c:	b2db      	uxtb	r3, r3
2002c56e:	2b0f      	cmp	r3, #15
2002c570:	d0f9      	beq.n	2002c566 <HAL_PMU_ConfigPeriLdo+0xe>
2002c572:	4c13      	ldr	r4, [pc, #76]	@ (2002c5c0 <HAL_PMU_ConfigPeriLdo+0x68>)
2002c574:	6863      	ldr	r3, [r4, #4]
2002c576:	b2db      	uxtb	r3, r3
2002c578:	2b07      	cmp	r3, #7
2002c57a:	d0f4      	beq.n	2002c566 <HAL_PMU_ConfigPeriLdo+0xe>
2002c57c:	6863      	ldr	r3, [r4, #4]
2002c57e:	b2db      	uxtb	r3, r3
2002c580:	2b0f      	cmp	r3, #15
2002c582:	d0f0      	beq.n	2002c566 <HAL_PMU_ConfigPeriLdo+0xe>
2002c584:	2810      	cmp	r0, #16
2002c586:	d818      	bhi.n	2002c5ba <HAL_PMU_ConfigPeriLdo+0x62>
2002c588:	4b0e      	ldr	r3, [pc, #56]	@ (2002c5c4 <HAL_PMU_ConfigPeriLdo+0x6c>)
2002c58a:	40c3      	lsrs	r3, r0
2002c58c:	07db      	lsls	r3, r3, #31
2002c58e:	d514      	bpl.n	2002c5ba <HAL_PMU_ConfigPeriLdo+0x62>
2002c590:	2900      	cmp	r1, #0
2002c592:	f04f 0421 	mov.w	r4, #33	@ 0x21
2002c596:	bf0c      	ite	eq
2002c598:	2120      	moveq	r1, #32
2002c59a:	2101      	movne	r1, #1
2002c59c:	4d0a      	ldr	r5, [pc, #40]	@ (2002c5c8 <HAL_PMU_ConfigPeriLdo+0x70>)
2002c59e:	4084      	lsls	r4, r0
2002c5a0:	6deb      	ldr	r3, [r5, #92]	@ 0x5c
2002c5a2:	4081      	lsls	r1, r0
2002c5a4:	ea23 0304 	bic.w	r3, r3, r4
2002c5a8:	430b      	orrs	r3, r1
2002c5aa:	65eb      	str	r3, [r5, #92]	@ 0x5c
2002c5ac:	2a00      	cmp	r2, #0
2002c5ae:	d0da      	beq.n	2002c566 <HAL_PMU_ConfigPeriLdo+0xe>
2002c5b0:	f241 3088 	movw	r0, #5000	@ 0x1388
2002c5b4:	f7f5 fe15 	bl	200221e2 <HAL_Delay_us>
2002c5b8:	e7d5      	b.n	2002c566 <HAL_PMU_ConfigPeriLdo+0xe>
2002c5ba:	2001      	movs	r0, #1
2002c5bc:	e7d4      	b.n	2002c568 <HAL_PMU_ConfigPeriLdo+0x10>
2002c5be:	bf00      	nop
2002c5c0:	5000b000 	.word	0x5000b000
2002c5c4:	00010101 	.word	0x00010101
2002c5c8:	500ca000 	.word	0x500ca000

Disassembly of section .l1_ret_text_HAL_PMU_Reboot:

2002c5cc <HAL_PMU_Reboot>:
2002c5cc:	b538      	push	{r3, r4, r5, lr}
2002c5ce:	f3ef 8310 	mrs	r3, PRIMASK
2002c5d2:	2501      	movs	r5, #1
2002c5d4:	f385 8810 	msr	PRIMASK, r5
2002c5d8:	2002      	movs	r0, #2
2002c5da:	f7f6 fb61 	bl	20022ca0 <HAL_HPAON_WakeCore>
2002c5de:	4628      	mov	r0, r5
2002c5e0:	f7f8 ff62 	bl	200254a8 <HAL_RCC_Reset_and_Halt_LCPU>
2002c5e4:	462a      	mov	r2, r5
2002c5e6:	2100      	movs	r1, #0
2002c5e8:	2008      	movs	r0, #8
2002c5ea:	f7ff ffb5 	bl	2002c558 <HAL_PMU_ConfigPeriLdo>
2002c5ee:	f44f 50fa 	mov.w	r0, #8000	@ 0x1f40
2002c5f2:	f7f5 fd9f 	bl	20022134 <HAL_Delay_us_>
2002c5f6:	2000      	movs	r0, #0
2002c5f8:	f7f8 fd4e 	bl	20025098 <HAL_RCC_HCPU_GetClockSrc>
2002c5fc:	4604      	mov	r4, r0
2002c5fe:	b928      	cbnz	r0, 2002c60c <HAL_PMU_Reboot+0x40>
2002c600:	f7f6 fb78 	bl	20022cf4 <HAL_HPAON_EnableXT48>
2002c604:	4629      	mov	r1, r5
2002c606:	4620      	mov	r0, r4
2002c608:	f7f8 fe16 	bl	20025238 <HAL_RCC_HCPU_ClockSelect>
2002c60c:	4b10      	ldr	r3, [pc, #64]	@ (2002c650 <HAL_PMU_Reboot+0x84>)
2002c60e:	4c11      	ldr	r4, [pc, #68]	@ (2002c654 <HAL_PMU_Reboot+0x88>)
2002c610:	2000      	movs	r0, #0
2002c612:	6763      	str	r3, [r4, #116]	@ 0x74
2002c614:	f7ff ff9a 	bl	2002c54c <HAL_Get_backup>
2002c618:	4601      	mov	r1, r0
2002c61a:	f020 407f 	bic.w	r0, r0, #4278190080	@ 0xff000000
2002c61e:	f020 000f 	bic.w	r0, r0, #15
2002c622:	b928      	cbnz	r0, 2002c630 <HAL_PMU_Reboot+0x64>
2002c624:	f441 41a0 	orr.w	r1, r1, #20480	@ 0x5000
2002c628:	f041 0150 	orr.w	r1, r1, #80	@ 0x50
2002c62c:	f7ff ff88 	bl	2002c540 <HAL_Set_backup>
2002c630:	6823      	ldr	r3, [r4, #0]
2002c632:	075b      	lsls	r3, r3, #29
2002c634:	d506      	bpl.n	2002c644 <HAL_PMU_Reboot+0x78>
2002c636:	6823      	ldr	r3, [r4, #0]
2002c638:	4807      	ldr	r0, [pc, #28]	@ (2002c658 <HAL_PMU_Reboot+0x8c>)
2002c63a:	f023 0304 	bic.w	r3, r3, #4
2002c63e:	6023      	str	r3, [r4, #0]
2002c640:	f7f5 fdcf 	bl	200221e2 <HAL_Delay_us>
2002c644:	4a03      	ldr	r2, [pc, #12]	@ (2002c654 <HAL_PMU_Reboot+0x88>)
2002c646:	6813      	ldr	r3, [r2, #0]
2002c648:	f043 0304 	orr.w	r3, r3, #4
2002c64c:	6013      	str	r3, [r2, #0]
2002c64e:	e7fe      	b.n	2002c64e <HAL_PMU_Reboot+0x82>
2002c650:	0a50c015 	.word	0x0a50c015
2002c654:	500ca000 	.word	0x500ca000
2002c658:	000186a0 	.word	0x000186a0

Disassembly of section .l1_ret_text_HAL_PMU_GetHpsysVoutRef:

2002c65c <HAL_PMU_GetHpsysVoutRef>:
2002c65c:	4b04      	ldr	r3, [pc, #16]	@ (2002c670 <HAL_PMU_GetHpsysVoutRef+0x14>)
2002c65e:	781a      	ldrb	r2, [r3, #0]
2002c660:	b122      	cbz	r2, 2002c66c <HAL_PMU_GetHpsysVoutRef+0x10>
2002c662:	b118      	cbz	r0, 2002c66c <HAL_PMU_GetHpsysVoutRef+0x10>
2002c664:	78db      	ldrb	r3, [r3, #3]
2002c666:	7003      	strb	r3, [r0, #0]
2002c668:	2000      	movs	r0, #0
2002c66a:	4770      	bx	lr
2002c66c:	2001      	movs	r0, #1
2002c66e:	4770      	bx	lr
2002c670:	2000cc71 	.word	0x2000cc71

Disassembly of section .l1_ret_text_HAL_PMU_GetHpsysVoutRef2:

2002c674 <HAL_PMU_GetHpsysVoutRef2>:
2002c674:	4b04      	ldr	r3, [pc, #16]	@ (2002c688 <HAL_PMU_GetHpsysVoutRef2+0x14>)
2002c676:	781a      	ldrb	r2, [r3, #0]
2002c678:	b122      	cbz	r2, 2002c684 <HAL_PMU_GetHpsysVoutRef2+0x10>
2002c67a:	b118      	cbz	r0, 2002c684 <HAL_PMU_GetHpsysVoutRef2+0x10>
2002c67c:	7b5b      	ldrb	r3, [r3, #13]
2002c67e:	7003      	strb	r3, [r0, #0]
2002c680:	2000      	movs	r0, #0
2002c682:	4770      	bx	lr
2002c684:	2001      	movs	r0, #1
2002c686:	4770      	bx	lr
2002c688:	2000cc71 	.word	0x2000cc71
