package in.swiggy.android.composer.feature.landing.plan.benefittracker;

import android.content.res.Resources;
import android.graphics.Color;
import androidx.compose.foundation.text.f1;
import androidx.compose.runtime.h1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.drawscope.h;
import androidx.compose.ui.graphics.e1;
import androidx.compose.ui.graphics.i0;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListFragment;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37946a = 0;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f37947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f37948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.f f37949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f37950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f37951g;

    public /* synthetic */ g(int i2, String str, String str2, Function0 function0, Function0 function1, Resources resources) {
        this.f37947c = i2;
        this.b = str;
        this.f37948d = str2;
        this.f37949e = function0;
        this.f37950f = function1;
        this.f37951g = resources;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f37946a;
        Object obj2 = this.f37951g;
        Object obj3 = this.f37950f;
        kotlin.f fVar = this.f37949e;
        int i3 = this.f37947c;
        Object obj4 = this.f37948d;
        String str = this.b;
        switch (i2) {
            case 0:
                String str2 = (String) obj4;
                Function0 function0 = (Function0) fVar;
                Function0 function1 = (Function0) obj3;
                Resources resources = (Resources) obj2;
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                float f2 = i3;
                androidx.compose.ui.graphics.drawscope.d.q0(dVar, i0.b(Color.parseColor("#C0C1C2")), 180.0f, 180.0f, 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() & 4294967295L)))) & 4294967295L), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new h(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, 0, null, 26), 848);
                a0 a0VarI = in.swiggy.android.instamart_widgets.di.b.I(str);
                a0 a0Var = new a0(a0VarI != null ? a0VarI.f7017a : a0.f7011g);
                a0 a0VarI2 = in.swiggy.android.instamart_widgets.di.b.I(str2);
                androidx.compose.ui.graphics.drawscope.d.u(dVar, new e1((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) / 2.0f)) & 4294967295L), kotlin.collections.a0.j(a0Var, new a0(a0VarI2 != null ? a0VarI2.f7017a : a0.f7013i)), null), 180.0f, ((Number) function0.invoke()).floatValue() * 180.0f, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() & 4294967295L)))) & 4294967295L), new h(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, 0, null, 26), 848);
                double dDoubleValue = (((Number) function1.invoke()).doubleValue() * 180.0d) + 90.0d;
                double dIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() >> 32)) / 2.0f;
                float fIntBitsToFloat = (Float.intBitsToFloat((int) (dVar.h() >> 32)) / 2.0f) + (-((float) (Math.sin(Math.toRadians(dDoubleValue)) * dIntBitsToFloat)));
                float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) / 2.0f) + ((float) (Math.cos(Math.toRadians(dDoubleValue)) * dIntBitsToFloat));
                float dimensionPixelSize = resources.getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                androidx.compose.ui.graphics.drawscope.d.I(dVar, a0.f7009e, dimensionPixelSize * 2.0f, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), null, 120);
                a0 a0VarI3 = in.swiggy.android.instamart_widgets.di.b.I(str);
                androidx.compose.ui.graphics.drawscope.d.I(dVar, a0VarI3 != null ? a0VarI3.f7017a : a0.f7011g, dimensionPixelSize, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), null, 120);
                break;
            default:
                Function2 function2 = (Function2) obj4;
                Function1 function3 = (Function1) fVar;
                in.swiggy.android.composer.feature.shoppingList.data.a aVar = (in.swiggy.android.composer.feature.shoppingList.data.a) obj3;
                h1 h1Var = (h1) obj2;
                ((f1) obj).getClass();
                if (!Intrinsics.e((String) h1Var.getValue(), str)) {
                    function2.invoke(Integer.valueOf(i3), (String) h1Var.getValue());
                }
                function3.invoke(-1);
                str.getClass();
                in.swiggy.android.imshoppinglist.viewmodels.c cVar = (in.swiggy.android.imshoppinglist.viewmodels.c) ((ShoppingListFragment) aVar).u1();
                cVar.getClass();
                cVar.f53365d.d(cVar.R3(i3, "click-list-item-edit", str, new HashMap()));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ g(String str, Function2 function2, int i2, Function1 function1, in.swiggy.android.composer.feature.shoppingList.data.a aVar, h1 h1Var) {
        this.b = str;
        this.f37948d = function2;
        this.f37947c = i2;
        this.f37949e = function1;
        this.f37950f = aVar;
        this.f37951g = h1Var;
    }
}
