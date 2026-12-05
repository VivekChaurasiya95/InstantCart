package kotlinx.coroutines.flow;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88043a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i2) {
        this.f88043a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:38:0x009c  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00ac -> B:41:0x00b0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlinx.coroutines.flow.g
    public final java.lang.Object collect(kotlinx.coroutines.flow.h r9, kotlin.coroutines.d r10) {
        /*
            r8 = this;
            int r0 = r8.f88043a
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            java.lang.Object r3 = r8.b
            r4 = 0
            r5 = 1
            switch(r0) {
                case 0: goto L5e;
                case 1: goto L52;
                default: goto Ld;
            }
        Ld:
            boolean r0 = r10 instanceof kotlinx.coroutines.flow.StartedLazily$command$$inlined$unsafeFlow$1$1
            if (r0 == 0) goto L1e
            r0 = r10
            kotlinx.coroutines.flow.StartedLazily$command$$inlined$unsafeFlow$1$1 r0 = (kotlinx.coroutines.flow.StartedLazily$command$$inlined$unsafeFlow$1$1) r0
            int r6 = r0.b
            r7 = r6 & r2
            if (r7 == 0) goto L1e
            int r6 = r6 - r2
            r0.b = r6
            goto L23
        L1e:
            kotlinx.coroutines.flow.StartedLazily$command$$inlined$unsafeFlow$1$1 r0 = new kotlinx.coroutines.flow.StartedLazily$command$$inlined$unsafeFlow$1$1
            r0.<init>(r8, r10)
        L23:
            java.lang.Object r8 = r0.f87929a
            kotlin.coroutines.intrinsics.CoroutineSingletons r10 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.b
            if (r2 == 0) goto L35
            if (r2 == r5) goto L31
            defpackage.e.f(r1)
            goto L51
        L31:
            kotlin.l.b(r8)
            goto L4e
        L35:
            kotlin.l.b(r8)
            kotlin.jvm.internal.Ref$BooleanRef r8 = new kotlin.jvm.internal.Ref$BooleanRef
            r8.<init>()
            kotlinx.coroutines.flow.internal.v r3 = (kotlinx.coroutines.flow.internal.v) r3
            kotlinx.coroutines.flow.p r1 = new kotlinx.coroutines.flow.p
            r1.<init>(r8, r9, r5)
            r0.b = r5
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlinx.coroutines.flow.j0.l(r3, r1, r0)
            if (r8 != r10) goto L4e
            r4 = r10
            goto L51
        L4e:
            androidx.work.impl.model.p.e()
        L51:
            return r4
        L52:
            java.lang.Object r8 = r9.emit(r3, r10)
            kotlin.coroutines.intrinsics.CoroutineSingletons r9 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r8 != r9) goto L5b
            goto L5d
        L5b:
            kotlin.Unit r8 = kotlin.Unit.f87273a
        L5d:
            return r8
        L5e:
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            boolean r0 = r10 instanceof kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1$1
            if (r0 == 0) goto L71
            r0 = r10
            kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1$1) r0
            int r6 = r0.b
            r7 = r6 & r2
            if (r7 == 0) goto L71
            int r6 = r6 - r2
            r0.b = r6
            goto L76
        L71:
            kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1$1
            r0.<init>(r8, r10)
        L76:
            java.lang.Object r8 = r0.f87785a
            kotlin.coroutines.intrinsics.CoroutineSingletons r10 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.b
            if (r2 == 0) goto L91
            if (r2 != r5) goto L8d
            int r9 = r0.f87790g
            int r1 = r0.f87789f
            int r2 = r0.f87788e
            kotlinx.coroutines.flow.h r4 = r0.f87787d
            kotlin.l.b(r8)
            r8 = r4
            goto Lb0
        L8d:
            defpackage.e.f(r1)
            goto Lb4
        L91:
            kotlin.l.b(r8)
            int r8 = r3.length
            r1 = 0
            r2 = r9
            r9 = r8
            r8 = r2
            r2 = r1
        L9a:
            if (r1 >= r9) goto Lb2
            r4 = r3[r1]
            r0.f87787d = r8
            r0.f87788e = r2
            r0.f87789f = r1
            r0.f87790g = r9
            r0.b = r5
            java.lang.Object r4 = r8.emit(r4, r0)
            if (r4 != r10) goto Lb0
            r4 = r10
            goto Lb4
        Lb0:
            int r1 = r1 + r5
            goto L9a
        Lb2:
            kotlin.Unit r4 = kotlin.Unit.f87273a
        Lb4:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.j.collect(kotlinx.coroutines.flow.h, kotlin.coroutines.d):java.lang.Object");
    }
}
