package org.jetbrains.compose.resources.vector;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.jetbrains.compose.resources.vector.XmlVectorParserKt$childrenSequence$1", f = "XmlVectorParser.kt", l = {273}, m = "invokeSuspend", v = 2)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/n;", "", "", "<anonymous>", "(Lkotlin/sequences/n;)V"}, k = 3, mv = {2, 3, 0})
final class XmlVectorParserKt$childrenSequence$1 extends RestrictedSuspendLambda implements Function2<n, d<? super Unit>, Object> {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f90142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f90143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f90144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ org.jetbrains.compose.resources.vector.xmldom.a f90145f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XmlVectorParserKt$childrenSequence$1(org.jetbrains.compose.resources.vector.xmldom.a aVar, d dVar) {
        super(2, dVar);
        this.f90145f = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        XmlVectorParserKt$childrenSequence$1 xmlVectorParserKt$childrenSequence$1 = new XmlVectorParserKt$childrenSequence$1(this.f90145f, dVar);
        xmlVectorParserKt$childrenSequence$1.f90144e = obj;
        return xmlVectorParserKt$childrenSequence$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((XmlVectorParserKt$childrenSequence$1) create((n) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0032  */
    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:13:0x004d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0063 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0061 -> B:17:0x0064). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0032
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            org.jetbrains.compose.resources.vector.xmldom.a r0 = r7.f90145f
            java.lang.Object r0 = r0.f85741a
            org.w3c.dom.Node r0 = (org.w3c.dom.Node) r0
            java.lang.Object r1 = r7.f90144e
            kotlin.sequences.n r1 = (kotlin.sequences.n) r1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r7.f90143d
            r4 = 1
            if (r3 == 0) goto L22
            if (r3 != r4) goto L1b
            int r3 = r7.f90142c
            int r5 = r7.b
            kotlin.l.b(r8)
            goto L64
        L1b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r7)
            r7 = 0
            return r7
        L22:
            kotlin.l.b(r8)
            org.w3c.dom.NodeList r8 = r0.getChildNodes()
            int r8 = r8.getLength()
            r3 = 0
            r5 = r3
            r3 = r8
        L30:
            if (r5 >= r3) goto L66
            org.w3c.dom.NodeList r8 = r0.getChildNodes()
            r8.getLength()
            org.w3c.dom.NodeList r8 = r0.getChildNodes()
            org.w3c.dom.Node r8 = r8.item(r5)
            boolean r6 = r8 instanceof org.w3c.dom.Element
            if (r6 == 0) goto L4d
            org.jetbrains.compose.resources.vector.xmldom.a r6 = new org.jetbrains.compose.resources.vector.xmldom.a
            org.w3c.dom.Element r8 = (org.w3c.dom.Element) r8
            r6.<init>(r8)
            goto L55
        L4d:
            io.github.jamsesso.jsonlogic.evaluator.b r6 = new io.github.jamsesso.jsonlogic.evaluator.b
            r8.getClass()
            r6.<init>(r8)
        L55:
            r7.f90144e = r1
            r7.b = r5
            r7.f90142c = r3
            r7.f90143d = r4
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = r1.a(r6, r7)
            if (r8 != r2) goto L64
            return r2
        L64:
            int r5 = r5 + r4
            goto L30
        L66:
            kotlin.Unit r7 = kotlin.Unit.f87273a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jetbrains.compose.resources.vector.XmlVectorParserKt$childrenSequence$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
