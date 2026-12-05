package in.swiggy.android.swiggylynx.ui;

import in.juspay.hyperutil.constants.LogLevel;
import in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.QuickCheckoutPayload;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.ui.LynxJSHelper$QuickCheckout$sendUpdateQuickCheckout$2", f = "LynxJSHelper.kt", l = {924}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LynxJSHelper$QuickCheckout$sendUpdateQuickCheckout$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f65927a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f65928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f65929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f65930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f65931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f65932g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f65933h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ QuickCheckoutPayload f65934i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dogallery.ui.gallery.tab.a f65935j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.analytics.newrelic.b f65936k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxJSHelper$QuickCheckout$sendUpdateQuickCheckout$2(QuickCheckoutPayload quickCheckoutPayload, in.swiggy.android.dogallery.ui.gallery.tab.a aVar, in.swiggy.android.analytics.newrelic.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f65934i = quickCheckoutPayload;
        this.f65935j = aVar;
        this.f65936k = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        LynxJSHelper$QuickCheckout$sendUpdateQuickCheckout$2 lynxJSHelper$QuickCheckout$sendUpdateQuickCheckout$2 = new LynxJSHelper$QuickCheckout$sendUpdateQuickCheckout$2(this.f65934i, this.f65935j, this.f65936k, dVar);
        lynxJSHelper$QuickCheckout$sendUpdateQuickCheckout$2.f65933h = obj;
        return lynxJSHelper$QuickCheckout$sendUpdateQuickCheckout$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LynxJSHelper$QuickCheckout$sendUpdateQuickCheckout$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0079 A[Catch: Exception -> 0x00b9, CancellationException -> 0x00be, TryCatch #8 {CancellationException -> 0x00be, Exception -> 0x00b9, blocks: (B:23:0x0096, B:18:0x0073, B:20:0x0079), top: B:71:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c8 A[Catch: Exception -> 0x00d7, CancellationException -> 0x00da, TRY_LEAVE, TryCatch #6 {CancellationException -> 0x00da, Exception -> 0x00d7, blocks: (B:38:0x00c2, B:40:0x00c8), top: B:75:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:57:0x0105  */
    /* JADX WARN: Code duplicated, block: B:58:0x010a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0119  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0093 -> B:71:0x0096). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Exception exc;
        long j2;
        int i2;
        String str;
        long j3;
        String str2;
        int i3;
        String str3;
        int i4;
        String name;
        Object objA;
        String str4;
        d0 d0Var = (d0) this.f65933h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = this.f65932g;
        in.swiggy.android.analytics.newrelic.b bVar = this.f65936k;
        QuickCheckoutPayload quickCheckoutPayload = this.f65934i;
        int i6 = 0;
        if (i5 == 0) {
            kotlin.l.b(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                String strD = t.f66022a.d(QuickCheckoutPayload.INSTANCE.serializer(), quickCheckoutPayload);
                String strQuote = JSONObject.quote(strD);
                str2 = strD;
                i3 = 3;
                str3 = "globalJSBridgeHandler(" + strQuote + ")";
                j3 = jCurrentTimeMillis;
                str = null;
                i4 = 0;
                if (kotlinx.coroutines.n.u(d0Var)) {
                    i4++;
                    kotlinx.serialization.json.r rVar = t.f66022a;
                    in.swiggy.android.dogallery.ui.gallery.tab.a aVar = this.f65935j;
                    this.f65933h = d0Var;
                    this.f65927a = str;
                    this.b = str2;
                    this.f65928c = str3;
                    this.f65929d = j3;
                    this.f65930e = i4;
                    this.f65931f = i3;
                    this.f65932g = 1;
                    objA = t.a(aVar, str2, str3, this);
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    str4 = (String) objA;
                    if (String.valueOf(str4).equals(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                    }
                    str = str4;
                }
                j2 = j3;
                i2 = i4;
                if (kotlinx.coroutines.n.u(d0Var)) {
                    in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.a.a(bVar, quickCheckoutPayload, in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.a.b(str), str, i2, System.currentTimeMillis() - j2, null);
                }
            } catch (CancellationException e2) {
                e = e2;
                j3 = jCurrentTimeMillis;
                str = null;
            } catch (Exception e3) {
                exc = e3;
                j2 = jCurrentTimeMillis;
                i2 = 0;
                str = null;
                if (d0Var.getClass().isAnonymousClass()) {
                    name = d0Var.getClass().getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = d0Var.getClass().getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name, exc);
                in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.a.a(bVar, quickCheckoutPayload, LogLevel.EXCEPTION, str, i2, System.currentTimeMillis() - j2, exc);
                return Unit.f87273a;
            }
            return Unit.f87273a;
        }
        if (i5 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i3 = this.f65931f;
        i4 = this.f65930e;
        long j4 = this.f65929d;
        String str5 = this.f65928c;
        String str6 = this.b;
        String str7 = this.f65927a;
        try {
            kotlin.l.b(obj);
            str3 = str5;
            j3 = j4;
            str = str7;
            str2 = str6;
            objA = obj;
            try {
                try {
                    str4 = (String) objA;
                    if (String.valueOf(str4).equals(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT) || i3 <= 0) {
                        str = str4;
                    } else {
                        i3--;
                        str = str4;
                        if (kotlinx.coroutines.n.u(d0Var)) {
                            i4++;
                            kotlinx.serialization.json.r rVar2 = t.f66022a;
                            in.swiggy.android.dogallery.ui.gallery.tab.a aVar2 = this.f65935j;
                            this.f65933h = d0Var;
                            this.f65927a = str;
                            this.b = str2;
                            this.f65928c = str3;
                            this.f65929d = j3;
                            this.f65930e = i4;
                            this.f65931f = i3;
                            this.f65932g = 1;
                            objA = t.a(aVar2, str2, str3, this);
                            if (objA == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            str4 = (String) objA;
                            if (String.valueOf(str4).equals(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                            }
                            str = str4;
                        }
                    }
                    j2 = j3;
                    i2 = i4;
                    try {
                        if (kotlinx.coroutines.n.u(d0Var)) {
                            in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.a.a(bVar, quickCheckoutPayload, in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.a.b(str), str, i2, System.currentTimeMillis() - j2, null);
                        }
                    } catch (CancellationException e4) {
                        e = e4;
                        i6 = i2;
                        j3 = j2;
                    } catch (Exception e5) {
                        exc = e5;
                        if (d0Var.getClass().isAnonymousClass()) {
                            name = d0Var.getClass().getSimpleName();
                            if (name.length() > 23) {
                                name = name.substring(0, 23);
                            }
                        } else {
                            name = d0Var.getClass().getName();
                            if (name.length() > 23) {
                                name = name.substring(name.length() - 23, name.length());
                            }
                        }
                        in.swiggy.android.commons.utils.w.l(name, exc);
                        in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.a.a(bVar, quickCheckoutPayload, LogLevel.EXCEPTION, str, i2, System.currentTimeMillis() - j2, exc);
                    }
                } catch (CancellationException e6) {
                    e = e6;
                    i6 = i4;
                    str = str4;
                } catch (Exception e7) {
                    exc = e7;
                    j2 = j3;
                    str = str4;
                    i2 = i4;
                    if (d0Var.getClass().isAnonymousClass()) {
                        name = d0Var.getClass().getSimpleName();
                        if (name.length() > 23) {
                            name = name.substring(0, 23);
                        }
                    } else {
                        name = d0Var.getClass().getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    }
                    in.swiggy.android.commons.utils.w.l(name, exc);
                    in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.a.a(bVar, quickCheckoutPayload, LogLevel.EXCEPTION, str, i2, System.currentTimeMillis() - j2, exc);
                    return Unit.f87273a;
                }
            } catch (CancellationException e8) {
                e = e8;
                i6 = i4;
            } catch (Exception e9) {
                exc = e9;
                j2 = j3;
            }
        } catch (CancellationException e10) {
            e = e10;
            i6 = i4;
            j3 = j4;
            str = str7;
        } catch (Exception e11) {
            j2 = j4;
            str = str7;
            exc = e11;
            i2 = i4;
            if (d0Var.getClass().isAnonymousClass()) {
                name = d0Var.getClass().getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            } else {
                name = d0Var.getClass().getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            }
            in.swiggy.android.commons.utils.w.l(name, exc);
            in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.a.a(bVar, quickCheckoutPayload, LogLevel.EXCEPTION, str, i2, System.currentTimeMillis() - j2, exc);
            return Unit.f87273a;
        }
        return Unit.f87273a;
        in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.a.a(bVar, quickCheckoutPayload, "cancelled", str, i6, System.currentTimeMillis() - j3, null);
        throw e;
    }
}
