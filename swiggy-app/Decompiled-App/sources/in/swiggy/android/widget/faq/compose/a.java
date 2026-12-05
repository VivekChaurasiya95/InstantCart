package in.swiggy.android.widget.faq.compose;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.compose.runtime.d0;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.node.h0;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import com.airbnb.lottie.LottieAnimationView;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.grid.dish.first.compose.kit.j0;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.t;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.w;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.u;
import in.swiggy.android.widget.instamart.item.component.FullWidthHorizontalComponent;
import in.swiggy.android.widget.instamart.item.component.ImageContainerV4View;
import in.swiggy.android.widget.instamart.item.component.OpenItemEmiInfo;
import in.swiggy.android.widget.instamart.item.component.SwitchItemAnimationOverlayView;
import in.swiggy.android.widget.menu.header.compose.kit.m1;
import in.swiggy.dls.im.componentkit.items.j1;
import in.swiggy.dls.im.componentkit.items.v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71410a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f71410a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f71410a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((b) obj2).g(new h(((Integer) obj).intValue()));
                return Unit.f87273a;
            case 1:
                Integer num = (Integer) obj;
                num.getClass();
                ((k) ((c2) obj2)).f71442f.invoke(num);
                return Unit.f87273a;
            case 2:
                in.swiggy.android.widget.grid.compose.i iVar = (in.swiggy.android.widget.grid.compose.i) obj2;
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                List list = iVar.f71615g;
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    a0 a0VarE0 = com.payu.otpparser.d.e0((String) it.next());
                    if (a0VarE0 != null) {
                        arrayList.add(a0VarE0);
                    }
                }
                if (arrayList.size() < 2) {
                    return Unit.f87273a;
                }
                double radians = Math.toRadians(iVar.f71616h);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((float) Math.sin(radians))) & 4294967295L) | (((long) Float.floatToRawIntBits((float) Math.cos(radians))) << 32);
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) / 2.0f)) & 4294967295L);
                float fMax = Math.max(Float.intBitsToFloat((int) (dVar.h() >> 32)), Float.intBitsToFloat((int) (4294967295L & dVar.h()))) / 2.0f;
                androidx.compose.ui.graphics.drawscope.d.A(dVar, new m0(0, androidx.compose.ui.geometry.b.f(jFloatToRawIntBits2, androidx.compose.ui.geometry.b.h(jFloatToRawIntBits, fMax)), androidx.compose.ui.geometry.b.g(jFloatToRawIntBits2, androidx.compose.ui.geometry.b.h(jFloatToRawIntBits, fMax)), null, arrayList), 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 126);
                return Unit.f87273a;
            case 3:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                String str = ((in.swiggy.android.widget.grid.dinersone.restaurant.compose.kit.d) obj2).o;
                if (str != null) {
                    y.h(b0Var, str);
                }
                return Unit.f87273a;
            case 4:
                b0 b0Var2 = (b0) obj;
                b0Var2.getClass();
                y.h(b0Var2, ((in.swiggy.android.widget.grid.dish.first.compose.kit.a) obj2).F);
                return Unit.f87273a;
            case 5:
                b0 b0Var3 = (b0) obj;
                b0Var3.getClass();
                ((j0) obj2).getClass();
                y.l(b0Var3, 0);
                return Unit.f87273a;
            case 6:
                androidx.compose.ui.draw.d dVar2 = (androidx.compose.ui.draw.d) obj;
                dVar2.getClass();
                in.swiggy.android.widget.instamart.item.component.shoppingList.a aVar = new in.swiggy.android.widget.instamart.item.component.shoppingList.a(dVar2.l0() * in.swiggy.android.widget.grid.open.item.v4.compose.y.f72831l, dVar2.l0() * in.swiggy.android.widget.grid.open.item.v4.compose.y.f72832m, dVar2.l0() * in.swiggy.android.widget.grid.open.item.v4.compose.y.n);
                aVar.e(((Integer) obj2).intValue());
                return dVar2.b(new a(aVar, 7));
            case 7:
                in.swiggy.android.widget.instamart.item.component.shoppingList.a aVar2 = (in.swiggy.android.widget.instamart.item.component.shoppingList.a) obj2;
                h0 h0Var = (h0) obj;
                h0Var.getClass();
                h0Var.a();
                androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
                aVar2.setBounds(0, 0, (int) Float.intBitsToFloat((int) (bVar.h() >> 32)), (int) Float.intBitsToFloat((int) (bVar.h() & 4294967295L)));
                aVar2.draw(androidx.compose.ui.graphics.d.a(bVar.b.k()));
                return Unit.f87273a;
            case 8:
                in.swiggy.dls.im.componentkit.items.d dVar3 = (in.swiggy.dls.im.componentkit.items.d) obj2;
                androidx.compose.ui.graphics.drawscope.d dVar4 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar4.getClass();
                dVar3.setBounds(0, 0, (int) Float.intBitsToFloat((int) (dVar4.h() >> 32)), (int) Float.intBitsToFloat((int) (dVar4.h() & 4294967295L)));
                dVar3.draw(androidx.compose.ui.graphics.d.a(dVar4.x0().k()));
                return Unit.f87273a;
            case 9:
                v vVar = (v) obj2;
                androidx.compose.ui.graphics.drawscope.d dVar5 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar5.getClass();
                vVar.setBounds(0, 0, (int) Float.intBitsToFloat((int) (dVar5.h() >> 32)), (int) Float.intBitsToFloat((int) (dVar5.h() & 4294967295L)));
                vVar.draw(androidx.compose.ui.graphics.d.a(dVar5.x0().k()));
                return Unit.f87273a;
            case 10:
                return ((t) ((kotlinx.collections.immutable.b) obj2).get(((Integer) obj).intValue())).f72695f;
            case 11:
                boolean[] zArr = (boolean[]) obj2;
                ((d0) obj).getClass();
                zArr[0] = true;
                return new androidx.activity.compose.e(zArr, 17);
            case 12:
                b0 b0Var4 = (b0) obj;
                b0Var4.getClass();
                y.h(b0Var4, ((w) obj2).w);
                return Unit.f87273a;
            case 13:
                b0 b0Var5 = (b0) obj;
                b0Var5.getClass();
                y.h(b0Var5, ((u) obj2).v);
                return Unit.f87273a;
            case 14:
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.h hVar = (in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.h) obj2;
                b0 b0Var6 = (b0) obj;
                b0Var6.getClass();
                if (hVar.r.length() > 0) {
                    y.h(b0Var6, hVar.r);
                }
                return Unit.f87273a;
            case 15:
                in.swiggy.android.widget.instamart.item.autoplay.b bVar2 = (in.swiggy.android.widget.instamart.item.autoplay.b) obj2;
                Integer num2 = (Integer) obj;
                return Boolean.valueOf((num2.intValue() == bVar2.f73742e || bVar2.f73743f.contains(num2)) ? false : true);
            case 16:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                j1 j1Var = ((FullWidthHorizontalComponent) obj2).f73783d;
                if (zBooleanValue) {
                    if (j1Var != null) {
                        j1Var.e();
                    }
                } else if (j1Var != null) {
                    j1Var.f83864l = false;
                    j1Var.h();
                }
                return Unit.f87273a;
            case 17:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj;
                int i3 = ImageContainerV4View.o;
                lottieAnimationView.getClass();
                in.swiggy.android.dinersone.dineoutHalfCard.f fVar = ((ImageContainerV4View) obj2).f73807l;
                if (fVar != null) {
                    lottieAnimationView.setOutlineProvider(new com.google.android.material.chip.b(fVar));
                }
                lottieAnimationView.setClipToOutline(true);
                return Unit.f87273a;
            case 18:
                in.swiggy.dls.im.componentkit.items.k kVar = (in.swiggy.dls.im.componentkit.items.k) obj2;
                int i4 = OpenItemEmiInfo.f73832c;
                Function1 function1 = kVar.f83874j;
                String str2 = kVar.f83873i;
                if (str2 == null) {
                    str2 = "";
                }
                function1.invoke(str2);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                Function1 function2 = ((SwitchItemAnimationOverlayView) obj2).t;
                if (function2 != null) {
                    function2.invoke(bool);
                }
                return Unit.f87273a;
            case 20:
                in.swiggy.android.widget.item.meals.b bVar3 = (in.swiggy.android.widget.item.meals.b) obj2;
                if (!bVar3.o) {
                    int iB = bVar3.b();
                    Iterator it2 = bVar3.f74514m.iterator();
                    while (it2.hasNext()) {
                        View view = (View) ((WeakReference) it2.next()).get();
                        if (view != null) {
                            ((AddItemButtonV2) view).B(iB);
                        } else {
                            it2.remove();
                        }
                    }
                }
                return Unit.f87273a;
            case 21:
                in.swiggy.android.widget.instamart.item.component.carousel.c cVar = (in.swiggy.android.widget.instamart.item.component.carousel.c) obj2;
                in.swiggy.android.widget.compose.kit.b bVar4 = (in.swiggy.android.widget.compose.kit.b) obj;
                bVar4.getClass();
                if (bVar4 instanceof in.swiggy.android.widget.pagination.compose.e) {
                    ((in.swiggy.android.widget.instamart.item.component.reels.b) cVar.b).invoke();
                }
                return Unit.f87273a;
            case 22:
                ((Boolean) obj).getClass();
                ((ListingMenuItem) obj2).getMenuItem().isFromMenuCrossSellSource = false;
                return Unit.f87273a;
            case 23:
                b0 b0Var7 = (b0) obj;
                b0Var7.getClass();
                y.h(b0Var7, ((in.swiggy.android.widget.menu.filter.badge.compose.kit.l) obj2).b);
                androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.w.f8263j;
                Unit unit = Unit.f87273a;
                b0Var7.a(a0Var, unit);
                return unit;
            case 24:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj2;
                ((ThemeColorMode) obj).getClass();
                return bitmapDrawable;
            case 25:
                String str3 = (String) obj;
                str3.getClass();
                return in.swiggy.android.commonsui.utils.dls.j.b(((in.swiggy.android.widget.menu.filter.badge.compose.factory.c) obj2).f75232g, false, null, null, false, false, 511).b(0, 0, str3);
            case 26:
                GradientDrawable gradientDrawable = (GradientDrawable) obj2;
                androidx.compose.ui.graphics.drawscope.d dVar6 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar6.getClass();
                gradientDrawable.setBounds(0, 0, kotlin.math.c.b(Float.intBitsToFloat((int) (dVar6.h() >> 32))), kotlin.math.c.b(Float.intBitsToFloat((int) (dVar6.h() & 4294967295L))));
                gradientDrawable.draw(androidx.compose.ui.graphics.d.a(dVar6.x0().k()));
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((in.swiggy.android.widget.menu.freebie.compose.factory.a) obj2).h();
                return Unit.f87273a;
            case 28:
                String str4 = (String) obj;
                str4.getClass();
                return ((in.swiggy.android.widget.menu.freebie.compose.factory.b) obj2).f75321a.d(in.swiggy.android.widget.menu.freebie.compose.factory.d.menu_freebie_locked_state_text, str4);
            default:
                b0 b0Var8 = (b0) obj;
                b0Var8.getClass();
                y.h(b0Var8, ((m1) obj2).M);
                return Unit.f87273a;
        }
    }
}
