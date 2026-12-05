package androidx.compose.foundation.relocation;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.collection.c f4472a = new androidx.compose.runtime.collection.c(new e[16]);

    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:18:0x005f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005d -> B:19:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(androidx.compose.ui.geometry.c r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1 r0 = (androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1) r0
            int r1 = r0.f4459g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4459g = r1
            goto L18
        L13:
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1 r0 = new androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f4457e
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f4459g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L31
            int r7 = r0.f4456d
            int r8 = r0.f4455c
            java.lang.Object[] r2 = r0.b
            androidx.compose.ui.geometry.c r5 = r0.f4454a
            kotlin.l.b(r9)
            r9 = r5
            goto L60
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r7)
            r7 = 0
            return r7
        L38:
            kotlin.l.b(r9)
            androidx.compose.runtime.collection.c r7 = r7.f4472a
            java.lang.Object[] r9 = r7.f6310a
            int r7 = r7.f6311c
            r2 = r9
            r9 = r8
            r8 = r3
        L44:
            if (r8 >= r7) goto L62
            r5 = r2[r8]
            androidx.compose.foundation.relocation.e r5 = (androidx.compose.foundation.relocation.e) r5
            androidx.compose.foundation.relocation.b r6 = new androidx.compose.foundation.relocation.b
            r6.<init>(r9, r3)
            r0.f4454a = r9
            r0.b = r2
            r0.f4455c = r8
            r0.f4456d = r7
            r0.f4459g = r4
            java.lang.Object r5 = androidx.compose.ui.relocation.b.a(r5, r6, r0)
            if (r5 != r1) goto L60
            return r1
        L60:
            int r8 = r8 + r4
            goto L44
        L62:
            kotlin.Unit r7 = kotlin.Unit.f87273a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.relocation.c.a(androidx.compose.ui.geometry.c, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
