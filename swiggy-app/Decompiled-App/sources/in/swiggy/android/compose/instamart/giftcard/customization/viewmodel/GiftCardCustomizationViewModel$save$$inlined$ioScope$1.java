package in.swiggy.android.compose.instamart.giftcard.customization.viewmodel;

import in.swiggy.android.compose.screen.host.CustomizeItemWidget;
import in.swiggy.android.compose.screen.host.ThemeMap;
import in.swiggy.android.imCart.data.o;
import in.swiggy.android.imCart.y;
import in.swiggy.android.tejas.feature.home.model.k;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.GiftCardCustomizationViewModel$save$$inlined$ioScope$1", f = "GiftCardCustomizationViewModel.kt", l = {156, 164}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class GiftCardCustomizationViewModel$save$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33341a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f33342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f33343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33344e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftCardCustomizationViewModel$save$$inlined$ioScope$1(kotlin.coroutines.d dVar, j jVar, b bVar) {
        super(2, dVar);
        this.f33342c = jVar;
        this.f33343d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        GiftCardCustomizationViewModel$save$$inlined$ioScope$1 giftCardCustomizationViewModel$save$$inlined$ioScope$1 = new GiftCardCustomizationViewModel$save$$inlined$ioScope$1(dVar, this.f33342c, this.f33343d);
        giftCardCustomizationViewModel$save$$inlined$ioScope$1.b = obj;
        return giftCardCustomizationViewModel$save$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftCardCustomizationViewModel$save$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fd, code lost:
    
        if (r1.emit(in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.a.f33345a, r23) == r12) goto L46;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object next;
        Object obj2;
        boolean z;
        Object objV;
        int i2;
        Object value;
        Object objA;
        b bVar = this.f33343d;
        String str = bVar.b;
        CustomizeItemWidget customizeItemWidget = bVar.f33346a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f33341a;
        j jVar = this.f33342c;
        if (i3 != 0) {
            if (i3 == 1) {
                i2 = this.f33344e;
                l.b(obj);
                z = true;
                objV = obj;
                obj2 = null;
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        y yVar = jVar.f33366f;
        String str2 = jVar.u;
        String str3 = jVar.f33364d.f33176a;
        customizeItemWidget.getClass();
        ArrayList arrayList = customizeItemWidget.f33905g;
        String str4 = StringsKt.T(str) ? customizeItemWidget.b.f34611c : str;
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((ThemeMap) next).f34605a, str4));
        ThemeMap themeMap = (ThemeMap) next;
        if (themeMap == null) {
            themeMap = (ThemeMap) CollectionsKt.firstOrNull(arrayList);
        }
        ThemeMap themeMap2 = themeMap;
        String str5 = bVar.f33349e;
        String strD = ((in.swiggy.android.repositories.saveablecontexts.f) jVar.f33367g).D();
        if (strD == null) {
            strD = "";
        }
        String str6 = bVar.n;
        String str7 = bVar.f33352h;
        String str8 = bVar.f33355k;
        String str9 = i.f33363a[bVar.f33347c.ordinal()] == 1 ? "SELF" : k.OTHER;
        String str10 = themeMap2 != null ? themeMap2.b : null;
        obj2 = null;
        o oVar = new o(str5, strD, str6, str, str7, str8, str9, str10 != null ? str10 : "", customizeItemWidget.f33900a.b);
        this.b = null;
        this.f33344e = 0;
        z = true;
        this.f33341a = 1;
        objV = yVar.v(str2, str3, oVar, this);
        if (objV != coroutineSingletons) {
            i2 = 0;
        }
        return coroutineSingletons;
        boolean z2 = ((in.swiggy.android.imCart.data.f) objV) instanceof in.swiggy.android.imCart.data.e;
        in.swiggy.android.compose.instamart.giftcard.customization.a aVar = jVar.f33372l;
        if (z2) {
            aVar.b(bVar, z);
            j0 j0Var = jVar.o;
            this.b = obj2;
            this.f33344e = i2;
            this.f33341a = 2;
        } else {
            aVar.b(bVar, false);
            q0 q0Var = jVar.f33373m;
            do {
                value = q0Var.getValue();
                objA = (e) value;
                if (objA instanceof b) {
                    objA = b.a((b) objA, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, "Could not save customisation. Try again.", Blake2xsDigest.UNKNOWN_DIGEST_LENGTH);
                }
            } while (!q0Var.j(value, objA));
        }
        return Unit.f87273a;
    }
}
