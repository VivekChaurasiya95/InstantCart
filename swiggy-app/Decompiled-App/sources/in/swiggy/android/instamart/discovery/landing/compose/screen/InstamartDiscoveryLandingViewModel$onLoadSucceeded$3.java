package in.swiggy.android.instamart.discovery.landing.compose.screen;

import android.net.Uri;
import androidx.appcompat.widget.h3;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingViewModel$onLoadSucceeded$3", f = "InstamartDiscoveryLandingViewModel.kt", l = {556}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartDiscoveryLandingViewModel$onLoadSucceeded$3 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53614a;
    public final /* synthetic */ g2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.b f53615c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartDiscoveryLandingViewModel$onLoadSucceeded$3(g2 g2Var, in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = g2Var;
        this.f53615c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartDiscoveryLandingViewModel$onLoadSucceeded$3(this.b, this.f53615c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartDiscoveryLandingViewModel$onLoadSucceeded$3) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA;
        String str;
        String lastPathSegment;
        String str2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53614a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            h3 h3Var = this.b.f53723k;
            in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar = this.f53615c.f53856a;
            this.f53614a = 1;
            h3Var.getClass();
            if (aVar == null || (str = aVar.f53852f) == null) {
                objA = Unit.f87273a;
            } else {
                if (StringsKt.T(str)) {
                    str = null;
                }
                if (str != null && ((Boolean) ((Lazy) h3Var.f714g).getF87262a()).booleanValue()) {
                    try {
                        lastPathSegment = Uri.parse(StringsKt.u0(str).toString()).getLastPathSegment();
                        if (lastPathSegment == null) {
                            lastPathSegment = str;
                        }
                    } catch (Exception unused) {
                    }
                    String strK0 = StringsKt.k0(FilenameUtils.EXTENSION_SEPARATOR, lastPathSegment, "");
                    Locale locale = Locale.ROOT;
                    locale.getClass();
                    String lowerCase = strK0.toLowerCase(locale);
                    lowerCase.getClass();
                    if (lowerCase.equals("json") || lowerCase.equals("lottie")) {
                        objA = Unit.f87273a;
                    } else if (!Intrinsics.e((String) h3Var.f712e, str) || (str2 = (String) h3Var.f713f) == null || StringsKt.T(str2)) {
                        if (!Intrinsics.e((String) h3Var.f712e, str)) {
                            h3Var.f712e = str;
                            h3Var.f713f = null;
                        }
                        objA = ((in.swiggy.android.services.f) h3Var.f710c).a(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) h3Var.b)).A(BusinessLine.Instamart, str), new j0(h3Var, 6), this);
                        if (objA != CoroutineSingletons.COROUTINE_SUSPENDED) {
                            objA = Unit.f87273a;
                        }
                    } else {
                        objA = Unit.f87273a;
                    }
                } else {
                    objA = Unit.f87273a;
                }
            }
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
