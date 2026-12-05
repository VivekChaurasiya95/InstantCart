package in.swiggy.android.swiggylynx.plugin.payment.upiplugin;

import android.content.pm.PackageManager;
import in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.IsUpiAvailableRequestPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.payment.upiplugin.UpiPlugin$processAllUpiIntentAvailableMethod$1", f = "UpiPlugin.kt", l = {244}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class UpiPlugin$processAllUpiIntentAvailableMethod$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PackageManager f65610a;
    public IsUpiAvailableRequestPayload b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f65611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.swiggy.lynx.webinterface.a f65612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f65613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Iterator f65614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f65615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f65616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f65617i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f65618j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ List f65619k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f65620l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f65621m;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ PackageManager o;
    public final /* synthetic */ IsUpiAvailableRequestPayload p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpiPlugin$processAllUpiIntentAvailableMethod$1(List list, SwiggyLynxWebView swiggyLynxWebView, String str, ArrayList arrayList, PackageManager packageManager, IsUpiAvailableRequestPayload isUpiAvailableRequestPayload, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f65619k = list;
        this.f65620l = swiggyLynxWebView;
        this.f65621m = str;
        this.n = arrayList;
        this.o = packageManager;
        this.p = isUpiAvailableRequestPayload;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new UpiPlugin$processAllUpiIntentAvailableMethod$1(this.f65619k, this.f65620l, this.f65621m, this.n, this.o, this.p, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UpiPlugin$processAllUpiIntentAvailableMethod$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0061  */
    /* JADX WARN: Code duplicated, block: B:20:0x0069  */
    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    /* JADX WARN: Code duplicated, block: B:24:0x007c A[Catch: Exception -> 0x0101, TRY_LEAVE, TryCatch #5 {Exception -> 0x0101, blocks: (B:21:0x006e, B:24:0x007c), top: B:68:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0088 A[Catch: Exception -> 0x00e4, TryCatch #3 {Exception -> 0x00e4, blocks: (B:25:0x0080, B:27:0x0088, B:29:0x0097), top: B:64:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0097 A[Catch: Exception -> 0x00e4, TRY_LEAVE, TryCatch #3 {Exception -> 0x00e4, blocks: (B:25:0x0080, B:27:0x0088, B:29:0x0097), top: B:64:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9 A[Catch: Exception -> 0x00d9, TryCatch #2 {Exception -> 0x00d9, blocks: (B:38:0x00c5, B:40:0x00c9, B:35:0x00bc, B:50:0x00ec), top: B:62:0x00c5 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ec A[Catch: Exception -> 0x00d9, TRY_LEAVE, TryCatch #2 {Exception -> 0x00d9, blocks: (B:38:0x00c5, B:40:0x00c9, B:35:0x00bc, B:50:0x00ec), top: B:62:0x00c5 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c2 -> B:62:0x00c5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00e8 -> B:55:0x0123). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00ec -> B:55:0x0123). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0106 -> B:55:0x0123). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:24:0x007c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.swiggylynx.plugin.payment.upiplugin.UpiPlugin$processAllUpiIntentAvailableMethod$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
