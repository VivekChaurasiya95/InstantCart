package in.swiggy.android.imCart.crouton;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.dls.im.componentkit.croutons.cart.e0;
import in.swiggy.dls.im.componentkit.croutons.cart.g0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.crouton.BaseCartCroutonHandler$debouncedSyncCroutonV2$1", f = "BaseCartCroutonHandler.kt", l = {255}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BaseCartCroutonHandler$debouncedSyncCroutonV2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52020a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Double f52021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.imCart.data.i f52022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f52023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f52024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f52025g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.a f52026h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.swiggylynx.utils.f f52027i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCartCroutonHandler$debouncedSyncCroutonV2$1(b bVar, Double d2, in.swiggy.android.imCart.data.i iVar, int i2, int i3, boolean z, in.swiggy.android.dls.a aVar, in.swiggy.android.swiggylynx.utils.f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f52021c = d2;
        this.f52022d = iVar;
        this.f52023e = i2;
        this.f52024f = i3;
        this.f52025g = z;
        this.f52026h = aVar;
        this.f52027i = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BaseCartCroutonHandler$debouncedSyncCroutonV2$1(this.b, this.f52021c, this.f52022d, this.f52023e, this.f52024f, this.f52025g, this.f52026h, this.f52027i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BaseCartCroutonHandler$debouncedSyncCroutonV2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0101  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r8v16 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        in.swiggy.dls.im.componentkit.croutons.cart.h hVar;
        SpannableString spannableStringValueOf;
        String str2;
        ?? arrayList;
        boolean z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52020a;
        Object fVar = null;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f52020a = 1;
            if (n.l(50L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        b bVar = this.b;
        bVar.getClass();
        int i3 = this.f52023e;
        boolean z2 = i3 == 1 && this.f52025g;
        if (i3 == 0) {
            str = "NO ITEMS";
        } else {
            int i4 = this.f52024f;
            str = i4 == 1 ? "1 ITEM" : i4 + " ITEMS";
        }
        in.swiggy.android.imCart.data.i iVar = this.f52022d;
        if (iVar == null || (arrayList = iVar.b) == 0) {
            hVar = null;
        } else {
            Iterable iterable = (Iterable) arrayList;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (((in.swiggy.android.imCart.data.l) it.next()).f52274c.getInStock()) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            if (((Boolean) bVar.r.getF87262a()).booleanValue() && z) {
                arrayList = new ArrayList();
                for (Object obj2 : iterable) {
                    if (((in.swiggy.android.imCart.data.l) obj2).f52274c.getInStock()) {
                        arrayList.add(obj2);
                    }
                }
            }
            boolean zIsEmpty = ((Collection) arrayList).isEmpty();
            ?? r6 = arrayList;
            if (zIsEmpty) {
                r6 = 0;
            }
            if (r6 != 0) {
                ArrayList arrayList2 = new ArrayList();
                for (in.swiggy.android.imCart.data.l lVar : (Iterable) r6) {
                    int i5 = lVar.b;
                    for (int i6 = 0; i6 < i5; i6++) {
                        arrayList2.add(new in.swiggy.dls.im.componentkit.croutons.cart.g((String) CollectionsKt.firstOrNull(lVar.f52274c.getImages()), lVar.f52273a));
                    }
                }
                hVar = new in.swiggy.dls.im.componentkit.croutons.cart.h(str, arrayList2);
            } else {
                hVar = null;
            }
        }
        bVar.z = hVar;
        in.swiggy.dls.im.componentkit.croutons.cart.d0 d0Var = bVar.x;
        if (d0Var == null || (str2 = d0Var.f83489c) == null) {
            spannableStringValueOf = null;
        } else {
            ArrayList<in.swiggy.android.tejas.feature.listing.removefilter.model.h> arrayListC = in.swiggy.android.tejas.utils.g.c(in.swiggy.android.tejas.utils.g.INSTANCE, str2, "<b>", "</b>");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar2 : arrayListC) {
                in.swiggy.android.commonsui.view.fonts.d dVar = bVar.f52039e;
                int length = spannableStringBuilder.length();
                if (hVar2 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                    spannableStringBuilder.append((CharSequence) ((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar2).a());
                    spannableStringBuilder.setSpan(new androidx.compose.ui.text.android.style.l(dVar.a(Font.DLSGilroyBold)), length, spannableStringBuilder.length(), 33);
                } else {
                    spannableStringBuilder.append((CharSequence) hVar2.a());
                    spannableStringBuilder.setSpan(new androidx.compose.ui.text.android.style.l(dVar.a(Font.DLSGilroyMedium)), length, spannableStringBuilder.length(), 33);
                }
            }
            spannableStringValueOf = SpannableString.valueOf(spannableStringBuilder);
        }
        in.swiggy.dls.im.componentkit.croutons.cart.h hVar3 = bVar.z;
        g0 g0Var = new g0(spannableStringValueOf, hVar3 == null);
        if (hVar3 != null) {
            e0 e0Var = bVar.y;
            fVar = new in.swiggy.dls.im.componentkit.croutons.cart.f(e0Var != null ? e0Var.f83515e : this.f52021c, bVar.f52037c, bVar.b, e0Var != null ? e0Var.f83512a : null, e0Var != null ? e0Var.b : null, hVar3, e0Var != null ? e0Var.f83513c : null, i3 > 0, new BaseCartCroutonHandler$syncCroutonV2$croutonData$1$1(2, bVar, b.class, "getMessageWithColor", "getMessageWithColor(Ljava/lang/String;I)Landroid/text/Spannable;", 0), this.f52026h, z2, bVar.f52047m, new in.swiggy.android.dls.compose.filterchip.c(bVar, 22), this.f52027i, new BaseCartCroutonHandler$syncCroutonV2$croutonData$1$2(0, bVar, b.class, "clearPostNudgeState", "clearPostNudgeState-d1pmJ48()Ljava/lang/Object;", 8));
        }
        if (bVar.n) {
            bVar.t.f(g0Var);
        }
        bVar.s.f(fVar);
        return Unit.f87273a;
    }
}
