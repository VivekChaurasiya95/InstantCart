package in.swiggy.android.instamart_widgets.databinding;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.bindingadapters.f0;
import in.swiggy.android.commonsui.bindingadapters.y;
import in.swiggy.android.commonsui.utils.SafeGridLayoutManager;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.menu.header.d0;
import in.swiggy.android.menu.header.h0;
import in.swiggy.android.menu.header.l0;
import in.swiggy.android.menupage.view.CartFabV4Toing;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.view.SwiggyRecyclerView;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import in.swiggy.dls.componentkit.tabs.TabsComponentV2;
import in.swiggy.dls.giftstore_component_kit.product_item.view.HamperCardView;
import in.swiggy.dls.giftstore_component_kit.product_item.view.ProductCardView;
import in.swiggy.dls.im.componentkit.items.ShoppingListThreeColumnCardItemComponent;
import in.swiggy.dls.im.componentkit.items.coloredChips.GradientInlineChipView;
import in.swiggy.dls.im.componentkit.items.shoppingList.ShoppingListItemComponent;
import in.swiggy.dls.im.componentkit.items.w0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public final /* synthetic */ int w;
    public long x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view, int i2) {
        super(0, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                AppCompatImageView appCompatImageView = (AppCompatImageView) z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = appCompatImageView;
                this.x = -1L;
                appCompatImageView.setTag(null);
                K(view);
                t();
                break;
            case 2:
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) z.x(gVar, view, 1, null, null)[0];
                super(3, view, gVar);
                this.y = dLSLottieAnimationView;
                this.x = -1L;
                dLSLottieAnimationView.setTag(null);
                K(view);
                t();
                break;
            case 3:
                DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) z.x(gVar, view, 1, null, null)[0];
                super(3, view, gVar);
                this.y = dLSLottieAnimationView2;
                this.x = -1L;
                dLSLottieAnimationView2.setTag(null);
                K(view);
                t();
                break;
            case 4:
                CartFabV4Toing cartFabV4Toing = (CartFabV4Toing) z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = cartFabV4Toing;
                this.x = -1L;
                cartFabV4Toing.setTag(null);
                K(view);
                t();
                break;
            case 5:
                Object[] objArrX = z.x(gVar, view, 2, null, null);
                RecyclerView recyclerView = (RecyclerView) objArrX[1];
                super(1, view, gVar);
                this.y = recyclerView;
                this.x = -1L;
                ((ConstraintLayout) objArrX[0]).setTag(null);
                recyclerView.setTag(null);
                K(view);
                t();
                break;
            case 6:
                DlsTextView dlsTextView = (DlsTextView) z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = dlsTextView;
                this.x = -1L;
                dlsTextView.setTag(null);
                K(view);
                t();
                break;
            case 7:
                Object[] objArrX2 = z.x(gVar, view, 2, null, null);
                DlsTextView dlsTextView2 = (DlsTextView) objArrX2[1];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrX2[0];
                super(0, view, gVar);
                this.y = dlsTextView2;
                this.x = -1L;
                dlsTextView2.setTag(null);
                constraintLayout.setTag(null);
                K(view);
                t();
                break;
            case 8:
                Object[] objArrX3 = z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                FrameLayout frameLayout = (FrameLayout) objArrX3[0];
                this.z = frameLayout;
                frameLayout.setTag(null);
                K(view);
                t();
                break;
            case 9:
                Object[] objArrX4 = z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                View view2 = (View) objArrX4[0];
                this.z = view2;
                view2.setTag(null);
                K(view);
                t();
                break;
            case 10:
                HamperCardView hamperCardView = (HamperCardView) z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = hamperCardView;
                this.x = -1L;
                hamperCardView.setTag(null);
                K(view);
                t();
                break;
            case 11:
                ProductCardView productCardView = (ProductCardView) z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = productCardView;
                this.x = -1L;
                productCardView.setTag(null);
                K(view);
                t();
                break;
            case 12:
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = appCompatImageView2;
                this.x = -1L;
                appCompatImageView2.setTag(null);
                K(view);
                t();
                break;
            case 13:
                DLSLottieAnimationView dLSLottieAnimationView3 = (DLSLottieAnimationView) z.x(gVar, view, 1, null, null)[0];
                super(8, view, gVar);
                this.y = dLSLottieAnimationView3;
                this.x = -1L;
                dLSLottieAnimationView3.setTag(null);
                K(view);
                t();
                break;
            case 14:
                ShoppingListItemComponent shoppingListItemComponent = (ShoppingListItemComponent) z.x(gVar, view, 1, null, null)[0];
                super(4, view, gVar);
                this.y = shoppingListItemComponent;
                this.x = -1L;
                shoppingListItemComponent.setTag(null);
                K(view);
                t();
                break;
            case 15:
                Object[] objArrX5 = z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                DlsTextView dlsTextView3 = (DlsTextView) objArrX5[0];
                this.z = dlsTextView3;
                dlsTextView3.setTag(null);
                K(view);
                t();
                break;
            case 16:
                Object[] objArrX6 = z.x(gVar, view, 2, null, null);
                View view3 = (View) objArrX6[1];
                super(0, view, gVar);
                this.y = view3;
                this.x = -1L;
                ((FrameLayout) objArrX6[0]).setTag(null);
                view3.setTag(null);
                K(view);
                t();
                break;
            case 17:
                Object[] objArrX7 = z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                GradientInlineChipView gradientInlineChipView = (GradientInlineChipView) objArrX7[0];
                this.z = gradientInlineChipView;
                gradientInlineChipView.setTag(null);
                K(view);
                t();
                break;
            case 18:
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = appCompatImageView3;
                this.x = -1L;
                appCompatImageView3.setTag(null);
                K(view);
                t();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ShoppingListThreeColumnCardItemComponent shoppingListThreeColumnCardItemComponent = (ShoppingListThreeColumnCardItemComponent) z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = shoppingListThreeColumnCardItemComponent;
                this.x = -1L;
                shoppingListThreeColumnCardItemComponent.setTag(null);
                K(view);
                t();
                break;
            case 20:
                Object[] objArrX8 = z.x(gVar, view, 2, null, null);
                TabsComponentV2 tabsComponentV2 = (TabsComponentV2) objArrX8[1];
                super(0, view, gVar);
                this.y = tabsComponentV2;
                this.x = -1L;
                ((ConstraintLayout) objArrX8[0]).setTag(null);
                tabsComponentV2.setTag(null);
                K(view);
                t();
                break;
            case 21:
                Object[] objArrX9 = z.x(gVar, view, 1, null, null);
                super(1, view, gVar);
                this.x = -1L;
                View view4 = (View) objArrX9[0];
                this.z = view4;
                view4.setTag(null);
                K(view);
                t();
                break;
            case 22:
                FrameLayout frameLayout2 = (FrameLayout) z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.y = frameLayout2;
                this.x = -1L;
                frameLayout2.setTag(null);
                K(view);
                t();
                break;
            case 23:
                SwiggyRecyclerView swiggyRecyclerView = (SwiggyRecyclerView) z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.y = swiggyRecyclerView;
                this.x = -1L;
                swiggyRecyclerView.setTag(null);
                K(view);
                t();
                break;
            case 24:
                CroutonView croutonView = (CroutonView) z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.y = croutonView;
                this.x = -1L;
                croutonView.setTag(null);
                K(view);
                t();
                break;
            case 25:
                Object[] objArrX10 = z.x(gVar, view, 1, null, null);
                super(2, view, gVar);
                this.x = -1L;
                View view5 = (View) objArrX10[0];
                this.z = view5;
                view5.setTag(null);
                K(view);
                t();
                break;
            case 26:
                View view6 = (View) z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = view6;
                this.x = -1L;
                view6.setTag(null);
                K(view);
                t();
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.y = addItemButtonV2;
                this.x = -1L;
                addItemButtonV2.setTag(null);
                K(view);
                t();
                break;
            case 28:
                RecyclerView recyclerView2 = (RecyclerView) z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.y = recyclerView2;
                this.x = -1L;
                recyclerView2.setTag(null);
                K(view);
                t();
                break;
            case 29:
                Object[] objArrX11 = z.x(gVar, view, 1, null, null);
                super(2, view, gVar);
                this.x = -1L;
                ViewPager2 viewPager2 = (ViewPager2) objArrX11[0];
                this.z = viewPager2;
                viewPager2.setTag(null);
                K(view);
                t();
                break;
            default:
                ShapeableImageView shapeableImageView = (ShapeableImageView) z.x(gVar, view, 1, null, null)[0];
                this.y = shapeableImageView;
                this.x = -1L;
                shapeableImageView.setTag(null);
                K(view);
                t();
                break;
        }
    }

    private final void Z() {
        long j2;
        long j3;
        int i2;
        boolean z;
        int i3;
        int iN;
        int iN2;
        synchronized (this) {
            j2 = this.x;
            j3 = 0;
            this.x = 0L;
        }
        in.swiggy.android.mxn.feature.habitforming.n nVar = (in.swiggy.android.mxn.feature.habitforming.n) this.z;
        long j4 = j2 & 3;
        int i4 = 0;
        if (j4 != 0) {
            if (nVar != null) {
                z = nVar.f58920c;
                i3 = nVar.f58919a;
                i2 = nVar.b;
            } else {
                i2 = 0;
                z = false;
                i3 = 0;
            }
            if (j4 != 0) {
                j2 = z ? j2 | 8 : j2 | 4;
            }
        } else {
            j3 = 0;
            i2 = 0;
            z = false;
            i3 = 0;
        }
        long j5 = j2 & 4;
        if (j5 != j3) {
            boolean z2 = nVar != null ? nVar.f58921d : false;
            if (j5 != j3) {
                j2 |= z2 ? 128L : 64L;
            }
            iN = z.n((View) this.y, z2 ? in.swiggy.android.mxn.h.color_B8B8B8 : in.swiggy.android.commonsui.ui.f.color_EAEDF2);
        } else {
            iN = 0;
        }
        long j6 = j2 & 8;
        if (j6 != j3) {
            boolean z3 = nVar != null ? nVar.f58922e : false;
            if (j6 != j3) {
                j2 |= z3 ? 32L : 16L;
            }
            iN2 = z.n((View) this.y, z3 ? in.swiggy.android.commonsui.ui.f.darkSkyBlue : in.swiggy.android.commonsui.ui.f.color_F45F6C);
        } else {
            iN2 = 0;
        }
        long j7 = j2 & 3;
        if (j7 != j3) {
            i4 = z ? iN2 : iN;
        }
        if (j7 != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.U((View) this.y, i3);
            kotlin.jvm.internal.m.d0((View) this.y, i2);
            if (z.p >= 21) {
                ((View) this.y).setBackgroundTintList(ColorStateList.valueOf(i4));
            }
        }
    }

    private final void a0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.mxn.coloredChips.c cVar = (in.swiggy.android.mxn.coloredChips.c) this.y;
        long j3 = j2 & 3;
        in.swiggy.android.mxn.coloredChips.b bVar = (j3 == 0 || cVar == null) ? null : cVar.f58385c;
        if (j3 != 0) {
            ((GradientInlineChipView) this.z).setDataModel(bVar);
        }
    }

    private final void c0() {
        long j2;
        int i2;
        x xVar;
        int i3;
        String str;
        String str2;
        String str3;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.mxn.feature.stackedwidget.cta.c cVar = (in.swiggy.android.mxn.feature.stackedwidget.cta.c) this.z;
        long j3 = j2 & 3;
        if (j3 == 0 || cVar == null) {
            i2 = 0;
            xVar = null;
            i3 = 0;
            str = null;
            str2 = null;
            str3 = null;
        } else {
            i2 = cVar.N;
            i3 = cVar.M;
            xVar = cVar.J;
            str2 = (String) cVar.P.getF87262a();
            String str4 = cVar.y;
            str = cVar.x;
            str3 = str4;
        }
        if (j3 != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.U((AppCompatImageView) this.y, i3);
            androidx.compose.foundation.text.contextmenu.internal.z.R((AppCompatImageView) this.y, i2);
            com.facebook.appevents.c.o0((AppCompatImageView) this.y, xVar);
            com.google.android.play.core.splitinstall.l.K((AppCompatImageView) this.y, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
            com.facebook.appevents.c.W((AppCompatImageView) this.y, str3, null, null, null, null);
            if (z.p >= 4) {
                ((AppCompatImageView) this.y).setContentDescription(str);
            }
        }
    }

    private final void d0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.mxn.instamart.imageCard.b bVar = (in.swiggy.android.mxn.instamart.imageCard.b) this.z;
        long j3 = j2 & 7;
        w0 w0Var = null;
        if (j3 != 0) {
            ObservableField observableField = bVar != null ? bVar.f59884i : null;
            R(0, observableField);
            if (observableField != null) {
                w0Var = (w0) observableField.e();
            }
        }
        if (j3 != 0) {
            ((ShoppingListThreeColumnCardItemComponent) this.y).setDataModel(w0Var);
        }
    }

    private final void e0() {
        long j2;
        in.swiggy.android.listingkit.f fVar;
        in.swiggy.dls.componentkit.tabs.h hVar;
        boolean z;
        int i2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.mxn.feature.stackedwidget.tabs.r rVar = (in.swiggy.android.mxn.feature.stackedwidget.tabs.r) this.z;
        long j3 = j2 & 3;
        if (j3 != 0) {
            if (rVar != null) {
                z = rVar.F;
                fVar = rVar.e1;
                hVar = rVar.U;
                i2 = rVar.C0;
            } else {
                fVar = null;
                hVar = null;
                z = false;
                i2 = 0;
            }
            if (j3 != 0) {
                j2 = z ? j2 | 8 : j2 | 4;
            }
        } else {
            fVar = null;
            hVar = null;
            z = false;
            i2 = 0;
        }
        boolean z2 = ((j2 & 8) == 0 || rVar == null) ? false : rVar.G;
        long j4 = j2 & 3;
        if (j4 == 0 || !z) {
            z2 = false;
        }
        if (j4 != 0) {
            kotlin.jvm.internal.m.j0((TabsComponentV2) this.y, i2);
            TabsComponentV2 tabsComponentV2 = (TabsComponentV2) this.y;
            tabsComponentV2.getClass();
            fVar.getClass();
            in.swiggy.android.commonsui.bindingadapters.g.p0(0, tabsComponentV2.getRecyclerView(), fVar);
            ((TabsComponentV2) this.y).setDataModel(hVar);
            com.facebook.appevents.c.z0((TabsComponentV2) this.y, z2);
        }
    }

    private final void f0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.orderdetails.viewmodel.e eVar = (in.swiggy.android.orderdetails.viewmodel.e) this.y;
        long j3 = j2 & 7;
        int i2 = 0;
        if (j3 != 0) {
            ObservableInt observableInt = eVar != null ? eVar.f61216a : null;
            R(0, observableInt);
            if (observableInt != null) {
                i2 = observableInt.b;
            }
        }
        if (j3 != 0) {
            float f2 = i2;
            kotlin.jvm.internal.m.g0((View) this.z, f2);
            kotlin.jvm.internal.m.h0((View) this.z, f2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    private final void i0() {
        long j2;
        int i2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.orderdetails.viewmodel.f fVar = (in.swiggy.android.orderdetails.viewmodel.f) this.z;
        int i3 = 0;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt = fVar != null ? fVar.b : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableInt observableInt2 = fVar != null ? fVar.f61218a : null;
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                }
            }
        } else {
            i2 = 0;
        }
        if ((14 & j2) != 0) {
            kotlin.jvm.internal.m.Y((FrameLayout) this.y, i3);
        }
        if ((j2 & 13) != 0) {
            kotlin.jvm.internal.m.c0(i2, (FrameLayout) this.y);
        }
    }

    private final void j0() {
        long j2;
        ObservableArrayList observableArrayList;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.orderdetails.viewmodel.account.l lVar = (in.swiggy.android.orderdetails.viewmodel.account.l) this.z;
        long j3 = 7 & j2;
        if (j3 != 0) {
            observableArrayList = lVar != null ? lVar.H : null;
            T(1, observableArrayList);
        } else {
            observableArrayList = null;
        }
        long j4 = j2 & 4;
        HashMap map = j4 != 0 ? (HashMap) in.swiggy.android.orderdetails.b.f61169a.getF87262a() : null;
        if (j4 != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.u0((SwiggyRecyclerView) this.y, true);
            SwiggyRecyclerView swiggyRecyclerView = (SwiggyRecyclerView) this.y;
            swiggyRecyclerView.getClass();
            swiggyRecyclerView.setOnTouchListener(new in.swiggy.android.a(10));
            com.facebook.appevents.c.n0((SwiggyRecyclerView) this.y, true);
            in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyRecyclerView) this.y, map, true, false, null, null, 0, 0, null, false, null);
        }
        if (j3 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyRecyclerView) this.y, observableArrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    private final void l0() {
        long j2;
        in.swiggy.dls.componentkit.basecrouton.models.i iVar;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.overlays.trackCrouton.ui.b bVar = (in.swiggy.android.overlays.trackCrouton.ui.b) this.z;
        in.swiggy.dls.componentkit.basecrouton.models.i iVar2 = null;
        int i2 = 0;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                iVar = null;
            } else {
                ObservableField observableField = bVar != null ? bVar.f61575h : null;
                R(0, observableField);
                if (observableField != null) {
                    iVar = (in.swiggy.dls.componentkit.basecrouton.models.i) observableField.e();
                } else {
                    iVar = null;
                }
            }
            long j3 = j2 & 14;
            if (j3 != 0) {
                ObservableBoolean observableBoolean = bVar != null ? bVar.r : null;
                R(1, observableBoolean);
                boolean z = observableBoolean != null ? observableBoolean.b : false;
                if (j3 != 0) {
                    j2 |= z ? 32L : 16L;
                }
                if (!z) {
                    i2 = 8;
                }
            }
            iVar2 = iVar;
        }
        if ((j2 & 14) != 0) {
            kotlin.jvm.internal.m.d((CroutonView) this.y, i2);
        }
        if ((8 & j2) != 0) {
            in.swiggy.android.widget.clustercard.di.a.F((CroutonView) this.y);
        }
        if ((j2 & 13) != 0) {
            ((CroutonView) this.y).setDataModel(iVar2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    private final void m0() {
        long j2;
        int i2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.pagination.viewmodels.b bVar = (in.swiggy.android.pagination.viewmodels.b) this.y;
        int i3 = 0;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt = bVar != null ? bVar.f61621c : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableInt observableInt2 = bVar != null ? bVar.b : null;
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                }
            }
        } else {
            i2 = 0;
        }
        if ((14 & j2) != 0 && z.p >= 16) {
            ((View) this.z).setBackground(new ColorDrawable(i3));
        }
        if ((j2 & 13) != 0) {
            com.facebook.appevents.c.k0((View) this.z, i2);
        }
    }

    private final void n0() {
        long j2;
        int i2;
        int i3;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.pagination.viewmodels.a aVar = (in.swiggy.android.pagination.viewmodels.a) this.z;
        long j3 = j2 & 3;
        if (j3 == 0 || aVar == null) {
            i2 = 0;
            i3 = 0;
        } else {
            i2 = aVar.b;
            i3 = aVar.f61619a;
        }
        if (j3 != 0) {
            kotlin.jvm.internal.m.X((View) this.y, i2);
            com.facebook.appevents.c.k0((View) this.y, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    private final void p0() {
        long j2;
        in.swiggy.android.dls.addbutton.g gVar;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.feature.print.viewmodels.d dVar = (in.swiggy.android.feature.print.viewmodels.d) this.z;
        int i2 = 0;
        in.swiggy.android.dls.addbutton.g gVar2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                gVar = null;
            } else {
                ObservableField observableField = dVar != null ? dVar.p : null;
                R(0, observableField);
                if (observableField != null) {
                    gVar = (in.swiggy.android.dls.addbutton.g) observableField.e();
                } else {
                    gVar = null;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableInt observableInt = dVar != null ? dVar.q : null;
                R(1, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                }
            }
            gVar2 = gVar;
        }
        if ((j2 & 13) != 0) {
            ((AddItemButtonV2) this.y).setDataModel(gVar2);
        }
        if ((j2 & 14) != 0) {
            ((AddItemButtonV2) this.y).B(i2);
        }
    }

    private final void q0() {
        long j2;
        androidx.databinding.q qVar;
        in.swiggy.android.commonsui.view.decorations.c cVar;
        ObservableInt observableInt;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.feature.print.viewmodels.d dVar = (in.swiggy.android.feature.print.viewmodels.d) this.z;
        int i2 = 0;
        if ((15 & j2) != 0) {
            if ((j2 & 13) != 0) {
                if (dVar != null) {
                    observableInt = dVar.r;
                    cVar = (in.swiggy.android.commonsui.view.decorations.c) dVar.y.getF87262a();
                } else {
                    observableInt = null;
                    cVar = null;
                }
                R(0, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                }
            } else {
                cVar = null;
            }
            if ((j2 & 14) != 0) {
                qVar = dVar != null ? dVar.s : null;
                T(1, qVar);
            } else {
                qVar = null;
            }
        } else {
            qVar = null;
            cVar = null;
        }
        long j3 = 13 & j2;
        HashMap map = j3 != 0 ? (HashMap) in.swiggy.android.feature.print.g.f49725a.getF87262a() : null;
        if ((j2 & 14) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0((RecyclerView) this.y, qVar);
        }
        if (j3 != 0) {
            RecyclerView recyclerView = (RecyclerView) this.y;
            if (i2 > 0) {
                try {
                    boolean z = recyclerView.getLayoutManager() instanceof GridLayoutManager;
                    recyclerView.setLayoutManager(new SafeGridLayoutManager(recyclerView.getContext(), 2, 1));
                    if (!z && cVar != null) {
                        recyclerView.h(cVar);
                    }
                    Collection collection = (Collection) recyclerView.getTag(-201);
                    LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(recyclerView);
                    if (lifecycleOwner == null) {
                        Context context = recyclerView.getContext();
                        context.getClass();
                        lifecycleOwner = (LifecycleOwner) in.swiggy.android.utils.toolargetool.d.g(context, kotlin.jvm.internal.q.a(LifecycleOwner.class));
                    }
                    recyclerView.setAdapter(new in.swiggy.android.mxn_common.bindingadapters.e(ThemeType.THEME_TYPE_LIGHT, map, collection, lifecycleOwner, in.swiggy.android.mvvm.bindingadapters.b.q0(recyclerView), null, null));
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("RecyclerViewBindingAdapters", e2);
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
            case 0:
                return false;
            case 1:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 2:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 3:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 4:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 5:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 6:
                return false;
            case 7:
                return false;
            case 8:
                return false;
            case 9:
                return false;
            case 10:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 11:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 12:
                return false;
            case 13:
                switch (i2) {
                    case 0:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 7:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 128;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
            case 14:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 15:
                return false;
            case 16:
                return false;
            case 17:
                return false;
            case 18:
                return false;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 20:
                return false;
            case 21:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 22:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 23:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 24:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 25:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 26:
                return false;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 28:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            default:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.instamart_widgets.pdp.content.a) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 1:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.menu.header.e) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 2:
                if (225 != i2) {
                    return false;
                }
                this.z = (h0) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 3:
                if (225 != i2) {
                    return false;
                }
                this.z = (l0) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 4:
                if (27 != i2) {
                    return false;
                }
                in.swiggy.android.mvvm.viewmodels.l lVar = (in.swiggy.android.mvvm.viewmodels.l) obj;
                R(0, lVar);
                this.z = lVar;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(27);
                C();
                return true;
            case 5:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.dish.toppicks.a) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 6:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.menucommons.viewmodel.e) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 7:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.menupage.subpages.outletselector.viewmodels.b) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 8:
                if (131 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(131);
                C();
                return true;
            case 9:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.swiggy.mxn_kit.common.e) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 10:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.mxn.gifting.grid.viewmodel.items.a) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 11:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.mxn.gifting.grid.viewmodel.items.b) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 12:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 13:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) obj;
                synchronized (this) {
                    this.x |= 256;
                    break;
                }
                c(225);
                C();
                return true;
            case 14:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.mxn.instamart.shoppingList.a) obj;
                synchronized (this) {
                    this.x |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 15:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.mxn.instamart.shoppingList.listing.g) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 16:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.mxn.feature.habitforming.n) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 17:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.mxn.coloredChips.c) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 18:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.mxn.feature.stackedwidget.cta.c) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.mxn.instamart.imageCard.b) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 20:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.mxn.feature.stackedwidget.tabs.r) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 21:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.orderdetails.viewmodel.e) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 22:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.orderdetails.viewmodel.f) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 23:
                if (225 != i2) {
                    return false;
                }
                in.swiggy.android.orderdetails.viewmodel.account.l lVar2 = (in.swiggy.android.orderdetails.viewmodel.account.l) obj;
                R(0, lVar2);
                this.z = lVar2;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 24:
                if (111 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.overlays.trackCrouton.ui.b) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(111);
                C();
                return true;
            case 25:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.pagination.viewmodels.b) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 26:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.pagination.viewmodels.a) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.feature.print.viewmodels.d) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 28:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.feature.print.viewmodels.d) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.feature.print.viewmodels.v) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0209  */
    /* JADX WARN: Code duplicated, block: B:148:0x0226  */
    /* JADX WARN: Code duplicated, block: B:157:0x0243  */
    /* JADX WARN: Code duplicated, block: B:22:0x0070  */
    /* JADX WARN: Code duplicated, block: B:254:0x0416 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:255:0x0418  */
    /* JADX WARN: Code duplicated, block: B:257:0x041c  */
    /* JADX WARN: Code duplicated, block: B:260:0x0424  */
    /* JADX WARN: Code duplicated, block: B:261:0x042b  */
    /* JADX WARN: Code duplicated, block: B:264:0x0435 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:265:0x0437  */
    /* JADX WARN: Code duplicated, block: B:266:0x043a  */
    /* JADX WARN: Code duplicated, block: B:269:0x0442  */
    /* JADX WARN: Code duplicated, block: B:270:0x0449  */
    /* JADX WARN: Code duplicated, block: B:297:0x04d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:298:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:299:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:301:0x04da  */
    /* JADX WARN: Code duplicated, block: B:302:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:304:0x050a  */
    /* JADX WARN: Code duplicated, block: B:383:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:385:0x06da  */
    /* JADX WARN: Code duplicated, block: B:412:0x072d  */
    /* JADX WARN: Code duplicated, block: B:414:0x073d  */
    /* JADX WARN: Code duplicated, block: B:505:0x085d  */
    /* JADX WARN: Code duplicated, block: B:508:0x086b  */
    /* JADX WARN: Code duplicated, block: B:510:0x088b  */
    /* JADX WARN: Code duplicated, block: B:513:0x0894  */
    /* JADX WARN: Code duplicated, block: B:515:0x089d  */
    /* JADX WARN: Code duplicated, block: B:565:0x0926  */
    /* JADX WARN: Code duplicated, block: B:575:0x0942  */
    /* JADX WARN: Code duplicated, block: B:620:0x09e7  */
    /* JADX WARN: Code duplicated, block: B:630:0x0a03  */
    /* JADX WARN: Code duplicated, block: B:731:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:732:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:739:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [in.swiggy.android.widget.multisizemxn.item.d] */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v4, types: [in.swiggy.android.commons.utils.imageutil.BusinessLine] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [in.swiggy.android.commonsui.utils.dls.j] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v100 */
    /* JADX WARN: Type inference failed for: r2v101 */
    /* JADX WARN: Type inference failed for: r2v102 */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v104, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v109 */
    /* JADX WARN: Type inference failed for: r2v110, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r2v162 */
    /* JADX WARN: Type inference failed for: r2v163 */
    /* JADX WARN: Type inference failed for: r2v164 */
    /* JADX WARN: Type inference failed for: r2v165 */
    /* JADX WARN: Type inference failed for: r2v166 */
    /* JADX WARN: Type inference failed for: r2v167 */
    /* JADX WARN: Type inference failed for: r2v168 */
    /* JADX WARN: Type inference failed for: r2v169 */
    /* JADX WARN: Type inference failed for: r2v82 */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r2v92, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v96 */
    /* JADX WARN: Type inference failed for: r31v1 */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r31v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r31v4 */
    /* JADX WARN: Type inference failed for: r38v10 */
    /* JADX WARN: Type inference failed for: r38v5 */
    /* JADX WARN: Type inference failed for: r38v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r38v7 */
    /* JADX WARN: Type inference failed for: r38v9 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r46v2 */
    /* JADX WARN: Type inference failed for: r46v3 */
    /* JADX WARN: Type inference failed for: r46v7 */
    /* JADX WARN: Type inference failed for: r47v10 */
    /* JADX WARN: Type inference failed for: r47v11 */
    /* JADX WARN: Type inference failed for: r47v12 */
    /* JADX WARN: Type inference failed for: r47v4 */
    /* JADX WARN: Type inference failed for: r47v5 */
    /* JADX WARN: Type inference failed for: r47v6 */
    /* JADX WARN: Type inference failed for: r47v9 */
    /* JADX WARN: Type inference failed for: r48v10 */
    /* JADX WARN: Type inference failed for: r48v2 */
    /* JADX WARN: Type inference failed for: r48v3 */
    /* JADX WARN: Type inference failed for: r48v4 */
    /* JADX WARN: Type inference failed for: r48v7 */
    /* JADX WARN: Type inference failed for: r48v8 */
    /* JADX WARN: Type inference failed for: r48v9 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v55, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v68 */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r4v70, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r4v85 */
    /* JADX WARN: Type inference failed for: r4v86 */
    /* JADX WARN: Type inference failed for: r4v87 */
    /* JADX WARN: Type inference failed for: r4v88 */
    /* JADX WARN: Type inference failed for: r52v0 */
    /* JADX WARN: Type inference failed for: r52v1, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r52v2 */
    /* JADX WARN: Type inference failed for: r52v3 */
    /* JADX WARN: Type inference failed for: r56v2 */
    /* JADX WARN: Type inference failed for: r57v0, types: [androidx.databinding.z, in.swiggy.android.instamart_widgets.databinding.b] */
    /* JADX WARN: Type inference failed for: r5v102 */
    /* JADX WARN: Type inference failed for: r5v67 */
    /* JADX WARN: Type inference failed for: r5v68, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v80 */
    /* JADX WARN: Type inference failed for: r5v81 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v34, types: [android.view.View, in.swiggy.android.dls.DLSLottieAnimationView] */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        Drawable drawable;
        String str;
        long j3;
        long j4;
        String str2;
        int i2;
        int i3;
        long j5;
        String str3;
        boolean z;
        float f2;
        float fD;
        String str4;
        long j6;
        String str5;
        boolean z2;
        float f3;
        float fD2;
        String str6;
        long j7;
        in.swiggy.android.menupage.databinding.s sVar;
        long j8;
        ArrayList arrayList;
        in.swiggy.android.listingkit.c cVar;
        in.swiggy.android.listingkit.f fVar;
        int i4;
        long j9;
        in.swiggy.android.menupage.c cVar2;
        long j10;
        long j11;
        long j12;
        long j13;
        int i5;
        int i6;
        long j14;
        in.swiggy.android.dogallery.ui.a aVar;
        in.swiggy.dls.giftstore_component_kit.product_item.model.d dVarF0;
        int i7;
        long j15;
        in.swiggy.android.dogallery.ui.a aVar2;
        in.swiggy.dls.giftstore_component_kit.product_item.model.d dVarF1;
        int i8;
        long j16;
        in.swiggy.android.dls.imageloading.h hVar;
        String str7;
        String str8;
        in.swiggy.android.dls.imageloading.g gVar;
        int i9;
        int i10;
        long j17;
        long j18;
        long j19;
        long j20;
        long j21;
        in.swiggy.android.mxn.grid.viewmodels.remotelottie.a aVar3;
        Boolean bool;
        ?? r3;
        ?? r4;
        ?? r5;
        ?? r7;
        ?? r12;
        ?? r13;
        ?? r14;
        String str9;
        Drawable drawable2;
        String str10;
        in.swiggy.android.mvvm.viewmodels.address.e eVar;
        ?? r52;
        String str11;
        in.swiggy.android.commonsui.utils.f fVar2;
        int i11;
        int i12;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i13;
        int i14;
        boolean z8;
        ?? r31;
        boolean z9;
        DLSLottieAnimationView dLSLottieAnimationView;
        in.swiggy.android.mxn.grid.viewmodels.remotelottie.a aVar4;
        Boolean bool2;
        boolean z10;
        Object obj;
        String str12;
        in.swiggy.android.commonsui.utils.f fVar3;
        in.swiggy.android.mvvm.viewmodels.address.e eVar2;
        String str13;
        Drawable drawable3;
        int i15;
        int i16;
        boolean zG;
        ?? r6;
        ?? r8;
        ?? r2;
        ?? r15;
        int i17;
        int i18;
        ?? r9;
        ?? r46;
        ?? r10;
        ?? r47;
        ?? r48;
        boolean z11;
        ?? r49;
        ?? r410;
        boolean z12;
        boolean z13;
        ?? r11;
        ?? r16;
        ?? r17;
        ?? r18;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        long j22;
        in.swiggy.dls.im.componentkit.items.shoppingList.e eVar3;
        in.swiggy.dls.im.componentkit.items.shoppingList.a aVar5;
        in.swiggy.dls.im.componentkit.items.shoppingList.f fVar4;
        boolean z14;
        int i19;
        in.swiggy.dls.im.componentkit.items.shoppingList.a aVar6;
        in.swiggy.dls.im.componentkit.items.shoppingList.h hVar2;
        in.swiggy.dls.im.componentkit.items.shoppingList.f fVar5;
        boolean zP0;
        int i20;
        long j23;
        long j24;
        long j25;
        long j26;
        int iIntValue;
        int i21;
        ObservableArrayList observableArrayList;
        in.swiggy.android.feature.print.viewmodels.u uVar;
        Haptic haptic;
        in.swiggy.android.commonsui.view.decorations.a aVar7;
        in.swiggy.android.feature.print.viewmodels.t tVar;
        int i22 = 20;
        String str14 = null;
        str14 = 0;
        str = null;
        String str15 = null;
        eVar = null;
        in.swiggy.dls.im.componentkit.items.shoppingList.e eVar4 = null;
        in.swiggy.dls.im.componentkit.items.shoppingList.h hVar3 = null;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.instamart_widgets.pdp.content.a aVar8 = (in.swiggy.android.instamart_widgets.pdp.content.a) this.z;
                long j27 = j2 & 3;
                if (j27 == 0 || aVar8 == null) {
                    drawable = null;
                    str = null;
                } else {
                    str = aVar8.f54756g;
                    drawable = aVar8.f54755f;
                }
                if (j27 != 0) {
                    com.google.android.play.core.splitinstall.l.J((ShapeableImageView) this.y, str, drawable, BucketKey$BucketKeyValue.AGGRESSIVE);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j3 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.menu.header.e eVar5 = (in.swiggy.android.menu.header.e) this.z;
                long j28 = j3 & 7;
                if (j28 != 0) {
                    ObservableInt observableInt = eVar5 != null ? eVar5.f55860c : null;
                    R(0, observableInt);
                    i3 = observableInt != null ? observableInt.b : 0;
                    j4 = 0;
                    if ((j3 & 6) == 0 || eVar5 == null) {
                        str2 = null;
                        i2 = 0;
                    } else {
                        String str16 = eVar5.b;
                        i2 = eVar5.f55859a;
                        str2 = str16;
                    }
                } else {
                    j4 = 0;
                    str2 = null;
                    i2 = 0;
                    i3 = 0;
                }
                if ((j3 & 4) != j4) {
                    com.facebook.appevents.c.Q((AppCompatImageView) this.y, true);
                }
                if ((j3 & 6) != j4) {
                    com.facebook.appevents.c.k0((AppCompatImageView) this.y, i2);
                    com.google.android.play.core.splitinstall.l.K((AppCompatImageView) this.y, str2, BucketKey$BucketKeyValue.PASSIVE);
                }
                if (j28 != 0) {
                    kotlin.jvm.internal.m.i0((AppCompatImageView) this.y, i3);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j5 = this.x;
                    this.x = 0L;
                    break;
                }
                h0 h0Var = (h0) this.z;
                if ((j5 & 31) != 0) {
                    if ((j5 & 26) != 0) {
                        d0 d0VarY3 = h0Var != null ? h0Var.Y3() : null;
                        ObservableField observableField4 = d0VarY3 != null ? d0VarY3.F : null;
                        R(1, observableField4);
                        fD = z.D(observableField4 != null ? (Float) observableField4.e() : null);
                    } else {
                        fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j5 & 25) == 0) {
                        str4 = null;
                    } else {
                        ObservableField observableField5 = h0Var != null ? h0Var.P : null;
                        R(0, observableField5);
                        if (observableField5 != null) {
                            str4 = (String) observableField5.e();
                        } else {
                            str4 = null;
                        }
                    }
                    if ((j5 & 28) == 0) {
                        f2 = fD;
                        str3 = str4;
                        z = false;
                    } else {
                        ObservableBoolean observableBoolean = h0Var != null ? h0Var.O : null;
                        R(2, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                            f2 = fD;
                            str3 = str4;
                        } else {
                            f2 = fD;
                            str3 = str4;
                            z = false;
                        }
                    }
                } else {
                    str3 = null;
                    z = false;
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j5 & 26) != 0) {
                    ((DLSLottieAnimationView) this.y).setAlpha(f2);
                }
                if ((j5 & 28) != 0) {
                    com.facebook.appevents.c.z0((DLSLottieAnimationView) this.y, z);
                    in.swiggy.android.mxn.bindingadapters.w.l((DLSLottieAnimationView) this.y, z);
                }
                if ((j5 & 25) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.v((DLSLottieAnimationView) this.y, str3, -1, 0, null, null, null, null, null, null, null, null);
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j6 = this.x;
                    this.x = 0L;
                    break;
                }
                l0 l0Var = (l0) this.z;
                if ((j6 & 31) != 0) {
                    if ((j6 & 26) != 0) {
                        d0 d0VarJ4 = l0Var != null ? l0Var.j4() : null;
                        ObservableField observableField6 = d0VarJ4 != null ? d0VarJ4.F : null;
                        R(1, observableField6);
                        fD2 = z.D(observableField6 != null ? (Float) observableField6.e() : null);
                    } else {
                        fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j6 & 25) == 0) {
                        str6 = null;
                    } else {
                        ObservableField observableField7 = l0Var != null ? l0Var.c1 : null;
                        R(0, observableField7);
                        if (observableField7 != null) {
                            str6 = (String) observableField7.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j6 & 28) == 0) {
                        f3 = fD2;
                        str5 = str6;
                        z2 = false;
                    } else {
                        ObservableBoolean observableBoolean2 = l0Var != null ? l0Var.C0 : null;
                        R(2, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z2 = observableBoolean2.b;
                            f3 = fD2;
                            str5 = str6;
                        } else {
                            f3 = fD2;
                            str5 = str6;
                            z2 = false;
                        }
                    }
                } else {
                    str5 = null;
                    z2 = false;
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j6 & 26) != 0) {
                    ((DLSLottieAnimationView) this.y).setAlpha(f3);
                }
                if ((j6 & 28) != 0) {
                    com.facebook.appevents.c.z0((DLSLottieAnimationView) this.y, z2);
                    in.swiggy.android.mxn.bindingadapters.w.l((DLSLottieAnimationView) this.y, z2);
                }
                if ((j6 & 25) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.v((DLSLottieAnimationView) this.y, str5, -1, 0, null, null, null, null, null, null, null, null);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j7 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.mvvm.viewmodels.l lVar = (in.swiggy.android.mvvm.viewmodels.l) this.z;
                if ((j7 & 3) != 0) {
                    CartFabV4Toing cartFabV4Toing = (CartFabV4Toing) this.y;
                    if (lVar == null || cartFabV4Toing == null || (sVar = cartFabV4Toing.f56801a) == null) {
                        return;
                    }
                    sVar.Z(lVar);
                    return;
                }
                return;
            case 5:
                HashMap map = null;
                synchronized (this) {
                    j8 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.dish.toppicks.a aVar9 = (in.swiggy.android.dish.toppicks.a) this.z;
                long j29 = j8 & 7;
                if (j29 != 0) {
                    if ((j8 & 6) == 0 || aVar9 == null) {
                        arrayList = null;
                        cVar = null;
                        fVar = null;
                    } else {
                        arrayList = aVar9.f43838e;
                        cVar = aVar9.f43842i;
                        fVar = aVar9.f43843j;
                    }
                    ObservableInt observableInt2 = aVar9 != null ? aVar9.f43844k : null;
                    R(0, observableInt2);
                    i4 = observableInt2 != null ? observableInt2.b : 0;
                    j9 = j8 & 4;
                    if (j9 != 0) {
                        map = (HashMap) in.swiggy.android.dish.viewprovider.a.f43851d.getF87262a();
                    }
                    if ((j8 & 6) != 0) {
                        in.swiggy.android.commonsui.bindingadapters.g.o0((RecyclerView) this.y, fVar);
                        in.swiggy.android.menupage.bindingadapters.e.m0((RecyclerView) this.y, arrayList);
                        RecyclerView recyclerView = (RecyclerView) this.y;
                        recyclerView.getClass();
                        cVar.getClass();
                        cVar2 = (in.swiggy.android.menupage.c) recyclerView.getAdapter();
                        if (cVar2 != null) {
                            cVar2.f56204j = cVar;
                        }
                        recyclerView.setTag(-202, cVar);
                    }
                    if (j29 != 0) {
                        androidx.compose.foundation.text.contextmenu.internal.z.L((RecyclerView) this.y, i4);
                    }
                    if (j9 != 0) {
                        in.swiggy.android.menupage.bindingadapters.e.l0((RecyclerView) this.y, map, false);
                        return;
                    }
                    return;
                }
                arrayList = null;
                cVar = null;
                fVar = null;
                j9 = j8 & 4;
                if (j9 != 0) {
                    map = (HashMap) in.swiggy.android.dish.viewprovider.a.f43851d.getF87262a();
                }
                if ((j8 & 6) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.o0((RecyclerView) this.y, fVar);
                    in.swiggy.android.menupage.bindingadapters.e.m0((RecyclerView) this.y, arrayList);
                    RecyclerView recyclerView2 = (RecyclerView) this.y;
                    recyclerView2.getClass();
                    cVar.getClass();
                    cVar2 = (in.swiggy.android.menupage.c) recyclerView2.getAdapter();
                    if (cVar2 != null) {
                        cVar2.f56204j = cVar;
                    }
                    recyclerView2.setTag(-202, cVar);
                }
                if (j29 != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.L((RecyclerView) this.y, i4);
                }
                if (j9 != 0) {
                    in.swiggy.android.menupage.bindingadapters.e.l0((RecyclerView) this.y, map, false);
                    return;
                }
                return;
            case 6:
                synchronized (this) {
                    j10 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.menucommons.viewmodel.e eVar6 = (in.swiggy.android.menucommons.viewmodel.e) this.z;
                long j30 = j10 & 3;
                String str17 = (j30 == 0 || eVar6 == null) ? null : eVar6.f56181a;
                if (j30 != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.y, str17);
                    return;
                }
                return;
            case 7:
                synchronized (this) {
                    j11 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.menupage.subpages.outletselector.viewmodels.b bVar = (in.swiggy.android.menupage.subpages.outletselector.viewmodels.b) this.z;
                long j31 = j11 & 3;
                String str18 = (j31 == 0 || bVar == null) ? null : bVar.f56640d;
                if (j31 != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.y, str18);
                    return;
                }
                return;
            case 8:
                synchronized (this) {
                    j12 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k kVar = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k) this.y;
                if ((j12 & 3) != 0) {
                    FrameLayout frameLayout = (FrameLayout) this.z;
                    frameLayout.getClass();
                    if (kVar == null || frameLayout.getChildCount() > 0) {
                        return;
                    }
                    if (kVar.f45809f == null) {
                        Intrinsics.l("voucherCroutonInflater");
                        throw null;
                    }
                    in.swiggy.android.dovoucher.databinding.f fVar6 = (in.swiggy.android.dovoucher.databinding.f) androidx.databinding.h.d(LayoutInflater.from(frameLayout.getContext()), in.swiggy.android.dovoucher.c.widget_voucher_cart_crouton, frameLayout, true, null);
                    fVar6.Z(kVar);
                    fVar6.J(ViewTreeLifecycleOwner.get(frameLayout));
                    return;
                }
                return;
            case 9:
                synchronized (this) {
                    j13 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.swiggy.mxn_kit.common.e eVar7 = (in.swiggy.swiggy.mxn_kit.common.e) this.y;
                long j32 = j13 & 3;
                if (j32 == 0 || eVar7 == null) {
                    i5 = 0;
                    i6 = 0;
                } else {
                    int i23 = eVar7.b;
                    i6 = eVar7.f85384a;
                    i5 = i23;
                }
                if (j32 != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.U((View) this.z, i6);
                    androidx.compose.foundation.text.contextmenu.internal.z.R((View) this.z, i5);
                    return;
                }
                return;
            case 10:
                synchronized (this) {
                    j14 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.mxn.gifting.grid.viewmodel.items.a aVar10 = (in.swiggy.android.mxn.gifting.grid.viewmodel.items.a) this.z;
                long j33 = j14 & 7;
                if (j33 != 0) {
                    if ((j14 & 6) == 0 || aVar10 == null) {
                        aVar = null;
                        dVarF0 = null;
                    } else {
                        aVar = new in.swiggy.android.dogallery.ui.a(aVar10, i22);
                        dVarF0 = aVar10.F0();
                    }
                    ObservableInt observableInt3 = aVar10 != null ? aVar10.f59340c : null;
                    R(0, observableInt3);
                    i7 = observableInt3 != null ? observableInt3.b : 0;
                    if ((j14 & 6) != 0) {
                        ((HamperCardView) this.y).setOnClickListener(aVar);
                        ((HamperCardView) this.y).setDataModel(dVarF0);
                    }
                    if (j33 != 0) {
                        ((HamperCardView) this.y).setQuantity(i7);
                        return;
                    }
                    return;
                }
                aVar = null;
                dVarF0 = null;
                if ((j14 & 6) != 0) {
                    ((HamperCardView) this.y).setOnClickListener(aVar);
                    ((HamperCardView) this.y).setDataModel(dVarF0);
                }
                if (j33 != 0) {
                    ((HamperCardView) this.y).setQuantity(i7);
                    return;
                }
                return;
            case 11:
                synchronized (this) {
                    j15 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.mxn.gifting.grid.viewmodel.items.b bVar2 = (in.swiggy.android.mxn.gifting.grid.viewmodel.items.b) this.z;
                long j34 = j15 & 7;
                if (j34 != 0) {
                    if ((j15 & 6) == 0 || bVar2 == null) {
                        aVar2 = null;
                        dVarF1 = null;
                    } else {
                        aVar2 = new in.swiggy.android.dogallery.ui.a(bVar2, i22);
                        dVarF1 = bVar2.F0();
                    }
                    ObservableInt observableInt4 = bVar2 != null ? bVar2.f59340c : null;
                    R(0, observableInt4);
                    i8 = observableInt4 != null ? observableInt4.b : 0;
                    if ((j15 & 6) != 0) {
                        ((ProductCardView) this.y).setOnClickListener(aVar2);
                        ((ProductCardView) this.y).setDataModel(dVarF1);
                    }
                    if (j34 != 0) {
                        ((ProductCardView) this.y).setQuantity(i8);
                        return;
                    }
                    return;
                }
                aVar2 = null;
                dVarF1 = null;
                if ((j15 & 6) != 0) {
                    ((ProductCardView) this.y).setOnClickListener(aVar2);
                    ((ProductCardView) this.y).setDataModel(dVarF1);
                }
                if (j34 != 0) {
                    ((ProductCardView) this.y).setQuantity(i8);
                    return;
                }
                return;
            case 12:
                synchronized (this) {
                    j16 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.mxn.grid.viewmodels.remotelottie.e eVar8 = (in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) this.z;
                long j35 = j16 & 3;
                if (j35 == 0 || eVar8 == null) {
                    hVar = null;
                    str7 = null;
                    str8 = null;
                    gVar = null;
                    i9 = 0;
                    i10 = 0;
                } else {
                    i10 = eVar8.f59696m;
                    i9 = eVar8.f59695l;
                    str7 = eVar8.c2;
                    str8 = eVar8.R;
                    gVar = (in.swiggy.android.dls.imageloading.g) eVar8.T.getF87262a();
                    hVar = (in.swiggy.android.dls.imageloading.h) eVar8.S.getF87262a();
                }
                if (j35 != 0) {
                    if (z.p >= 4) {
                        ((AppCompatImageView) this.y).setContentDescription(str7);
                    }
                    com.facebook.appevents.c.k0((AppCompatImageView) this.y, i10);
                    com.facebook.appevents.c.l0((AppCompatImageView) this.y, i9);
                    in.swiggy.android.notificationkit.processors.b.x((AppCompatImageView) this.y, str8, hVar, gVar);
                    return;
                }
                return;
            case 13:
                synchronized (this) {
                    j17 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.mxn.grid.viewmodels.remotelottie.e eVar9 = (in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) this.z;
                if ((1023 & j17) != 0) {
                    long j36 = j17 & 896;
                    if (j36 != 0) {
                        if (eVar9 != null) {
                            z10 = eVar9.Z1;
                            aVar4 = eVar9.a2;
                            observableField3 = eVar9.b2;
                        } else {
                            aVar4 = null;
                            observableField3 = null;
                            z10 = false;
                        }
                        j19 = 784;
                        R(7, observableField3);
                        bool2 = observableField3 != null ? (Boolean) observableField3.e() : null;
                    } else {
                        j19 = 784;
                        aVar4 = null;
                        bool2 = null;
                        z10 = false;
                    }
                    if ((j17 & 833) != 0) {
                        if (eVar9 != null) {
                            in.swiggy.android.commonsui.utils.f fVar7 = (in.swiggy.android.commonsui.utils.f) eVar9.C0.getF87262a();
                            observableField2 = eVar9.U1;
                            j20 = 768;
                            int i24 = eVar9.e2;
                            eVar2 = eVar9.r2;
                            j21 = 800;
                            str13 = (String) eVar9.A0.getF87262a();
                            ObservableField observableField8 = eVar9.X1;
                            int i25 = eVar9.f2;
                            drawable3 = (Drawable) eVar9.p0.getF87262a();
                            i16 = i25;
                            i15 = i24;
                            fVar3 = fVar7;
                            observableField = observableField8;
                            str14 = eVar9.G;
                        } else {
                            j20 = 768;
                            j21 = 800;
                            observableField = null;
                            fVar3 = null;
                            eVar2 = null;
                            observableField2 = null;
                            str13 = null;
                            drawable3 = null;
                            i15 = 0;
                            i16 = 0;
                        }
                        R(0, observableField2);
                        R(6, observableField);
                        Object obj2 = observableField2 != null ? (Boolean) observableField2.e() : str14;
                        if (observableField != null) {
                            str12 = (String) observableField.e();
                            obj = obj2;
                        } else {
                            str12 = str14;
                            obj = obj2;
                        }
                    } else {
                        str14 = 0;
                        j20 = 768;
                        j21 = 800;
                        obj = null;
                        str14 = null;
                        str12 = null;
                        fVar3 = null;
                        eVar2 = null;
                        str13 = null;
                        drawable3 = null;
                        i15 = 0;
                        i16 = 0;
                    }
                    if ((j17 & 772) != 0) {
                        ?? r19 = eVar9 != null ? eVar9.Y1 : str14;
                        R(2, r19);
                        zG = z.G(r19 != 0 ? (Boolean) r19.e() : str14);
                    } else {
                        zG = false;
                    }
                    if ((j17 & 810) != 0) {
                        ?? Q0 = eVar9 != null ? eVar9.Q0() : str14;
                        if ((j17 & 770) != 0) {
                            z7 = zG;
                            ?? r20 = Q0 != 0 ? Q0.f75925k : str14;
                            j18 = j17;
                            R(1, r20);
                            if (r20 != 0) {
                                r11 = (Map) r20.e();
                            }
                            if ((j18 & 776) == 0) {
                                r16 = str14;
                            } else {
                                if (Q0 != 0) {
                                    r18 = Q0.f75924j;
                                } else {
                                    r18 = str14;
                                }
                                R(3, r18);
                                if (r18 != 0) {
                                    r16 = (Map) r18.e();
                                } else {
                                    r16 = str14;
                                }
                            }
                            if ((j18 & j21) == 0) {
                                r6 = str14;
                                r2 = r11;
                                r8 = r16;
                            } else {
                                if (Q0 != 0) {
                                    r17 = Q0.f75923i;
                                } else {
                                    r17 = str14;
                                }
                                R(5, r17);
                                if (r17 != 0) {
                                    r2 = r11;
                                    r8 = r16;
                                    r6 = (Map) r17.e();
                                } else {
                                    r6 = str14;
                                    r2 = r11;
                                    r8 = r16;
                                }
                            }
                        } else {
                            z7 = zG;
                            j18 = j17;
                        }
                        r11 = str14;
                        if ((j18 & 776) == 0) {
                            r16 = str14;
                        } else {
                            if (Q0 != 0) {
                                r18 = Q0.f75924j;
                            } else {
                                r18 = str14;
                            }
                            R(3, r18);
                            if (r18 != 0) {
                                r16 = (Map) r18.e();
                            } else {
                                r16 = str14;
                            }
                        }
                        if ((j18 & j21) == 0) {
                            r6 = str14;
                            r2 = r11;
                            r8 = r16;
                        } else {
                            if (Q0 != 0) {
                                r17 = Q0.f75923i;
                            } else {
                                r17 = str14;
                            }
                            R(5, r17);
                            if (r17 != 0) {
                                r2 = r11;
                                r8 = r16;
                                r6 = (Map) r17.e();
                            } else {
                                r6 = str14;
                                r2 = r11;
                                r8 = r16;
                            }
                        }
                    } else {
                        z7 = zG;
                        j18 = j17;
                        ?? r21 = str14;
                        ?? r22 = r21;
                        r6 = r22;
                        r2 = r21;
                        r8 = r22;
                    }
                    if ((j18 & j20) == 0 || eVar9 == null) {
                        ?? r23 = str14;
                        r15 = r23;
                        i17 = 0;
                        i18 = 0;
                        r9 = r23;
                    } else {
                        int i26 = eVar9.f59696m;
                        int i27 = eVar9.f59695l;
                        String str19 = eVar9.c2;
                        r15 = eVar9.d2;
                        r9 = str19;
                        i18 = i27;
                        i17 = i26;
                    }
                    if ((j18 & 776) == 0 || eVar9 == null) {
                        ?? r24 = str14;
                        r46 = r24;
                        r10 = r24;
                    } else {
                        BusinessLine businessLine = eVar9.v;
                        in.swiggy.android.commonsui.utils.dls.j jVar = eVar9.P;
                        if (jVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw str14;
                        }
                        r46 = jVar;
                        r10 = businessLine;
                    }
                    ?? R0 = str14;
                    if ((j18 & j19) != 0) {
                        if (eVar9 != null) {
                            R0 = eVar9.R0();
                        }
                        ?? r411 = r10;
                        ?? r412 = r8;
                        ?? r25 = R0;
                        R(4, r25);
                        r47 = r411;
                        r48 = r412;
                        if (r25 != 0) {
                            z11 = r25.b;
                            r410 = r411;
                            r49 = r412;
                        }
                        if ((j18 & 961) != 0) {
                            if (eVar9 != null) {
                                z12 = eVar9.Z;
                            } else {
                                z12 = false;
                            }
                            if (j36 != 0) {
                                z13 = !z12;
                            } else {
                                z13 = false;
                            }
                            int i28 = i16;
                            z6 = z12;
                            aVar3 = aVar4;
                            r7 = r15;
                            r13 = r410;
                            i14 = i15;
                            r14 = r46;
                            i13 = i28;
                            str10 = str14;
                            str11 = str12;
                            fVar2 = fVar3;
                            eVar = eVar2;
                            r52 = obj;
                            i12 = i18;
                            r5 = r9;
                            r12 = r49;
                            z4 = z10;
                            str9 = str13;
                            i11 = i17;
                            drawable2 = drawable3;
                            z5 = z11;
                            bool = bool2;
                            z3 = z13;
                            r3 = r2;
                            r4 = r6;
                        } else {
                            str10 = str14;
                            aVar3 = aVar4;
                            str11 = str12;
                            fVar2 = fVar3;
                            eVar = eVar2;
                            r7 = r15;
                            r3 = r2;
                            r52 = obj;
                            i12 = i18;
                            r5 = r9;
                            r13 = r410;
                            r12 = r49;
                            z4 = z10;
                            i14 = i15;
                            str9 = str13;
                            i11 = i17;
                            drawable2 = drawable3;
                            r14 = r46;
                            z5 = z11;
                            bool = bool2;
                            i13 = i16;
                            z3 = false;
                            z6 = false;
                            r4 = r6;
                        }
                    } else {
                        r47 = r10;
                        r48 = r8;
                    }
                    z11 = false;
                    r410 = r47;
                    r49 = r48;
                    if ((j18 & 961) != 0) {
                        if (eVar9 != null) {
                            z12 = eVar9.Z;
                        } else {
                            z12 = false;
                        }
                        if (j36 != 0) {
                            z13 = !z12;
                        } else {
                            z13 = false;
                        }
                        int i29 = i16;
                        z6 = z12;
                        aVar3 = aVar4;
                        r7 = r15;
                        r13 = r410;
                        i14 = i15;
                        r14 = r46;
                        i13 = i29;
                        str10 = str14;
                        str11 = str12;
                        fVar2 = fVar3;
                        eVar = eVar2;
                        r52 = obj;
                        i12 = i18;
                        r5 = r9;
                        r12 = r49;
                        z4 = z10;
                        str9 = str13;
                        i11 = i17;
                        drawable2 = drawable3;
                        z5 = z11;
                        bool = bool2;
                        z3 = z13;
                        r3 = r2;
                        r4 = r6;
                    } else {
                        str10 = str14;
                        aVar3 = aVar4;
                        str11 = str12;
                        fVar2 = fVar3;
                        eVar = eVar2;
                        r7 = r15;
                        r3 = r2;
                        r52 = obj;
                        i12 = i18;
                        r5 = r9;
                        r13 = r410;
                        r12 = r49;
                        z4 = z10;
                        i14 = i15;
                        str9 = str13;
                        i11 = i17;
                        drawable2 = drawable3;
                        r14 = r46;
                        z5 = z11;
                        bool = bool2;
                        i13 = i16;
                        z3 = false;
                        z6 = false;
                        r4 = r6;
                    }
                } else {
                    j18 = j17;
                    j19 = 784;
                    j20 = 768;
                    j21 = 800;
                    aVar3 = null;
                    bool = null;
                    r3 = 0;
                    r4 = 0;
                    r5 = 0;
                    r7 = 0;
                    r12 = 0;
                    r13 = 0;
                    r14 = 0;
                    str9 = null;
                    drawable2 = null;
                    str10 = null;
                    eVar = null;
                    r52 = 0;
                    str11 = null;
                    fVar2 = null;
                    i11 = 0;
                    i12 = 0;
                    z3 = false;
                    z4 = false;
                    z5 = false;
                    z6 = false;
                    z7 = false;
                    i13 = 0;
                    i14 = 0;
                }
                if ((j18 & j20) != 0) {
                    ?? r32 = r7;
                    if (z.p >= 4) {
                        ((DLSLottieAnimationView) this.y).setContentDescription(r5);
                    }
                    com.facebook.appevents.c.k0((DLSLottieAnimationView) this.y, i11);
                    com.facebook.appevents.c.l0((DLSLottieAnimationView) this.y, i12);
                    ?? r56 = r12;
                    z9 = z4;
                    z8 = z3;
                    r31 = r56;
                    com.facebook.appevents.c.W((DLSLottieAnimationView) this.y, r32, null, null, null, null);
                } else {
                    z8 = z3;
                    r31 = r12;
                    z9 = z4;
                }
                if ((j18 & j19) != 0) {
                    ((DLSLottieAnimationView) this.y).setIsInForeground(z5);
                }
                if ((j18 & j21) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.x((DLSLottieAnimationView) this.y, r4);
                }
                if ((j18 & 772) != 0 && (dLSLottieAnimationView = (DLSLottieAnimationView) this.y) != null && z7) {
                    new Handler(Looper.getMainLooper()).postDelayed(new y(dLSLottieAnimationView, 0), 100L);
                }
                if ((j18 & 833) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.v((DLSLottieAnimationView) this.y, str9, i13, i14, drawable2, str10, eVar, null, r52, str11, fVar2, Boolean.valueOf(z6));
                }
                if ((j18 & 896) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.a((DLSLottieAnimationView) this.y, aVar3, bool, z8, z9);
                }
                if ((j18 & 770) != 0) {
                    com.payu.otpparser.d.b0((DLSLottieAnimationView) this.y, r3);
                }
                if ((j18 & 776) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.s((DLSLottieAnimationView) this.y, r31, r13, r14);
                    return;
                }
                return;
            case 14:
                synchronized (this) {
                    j22 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.mxn.instamart.shoppingList.a aVar11 = (in.swiggy.android.mxn.instamart.shoppingList.a) this.z;
                if ((63 & j22) != 0) {
                    if ((j22 & 49) == 0) {
                        aVar6 = null;
                    } else {
                        ObservableField observableField9 = aVar11 != null ? aVar11.f59944g : null;
                        R(0, observableField9);
                        if (observableField9 != null) {
                            aVar6 = (in.swiggy.dls.im.componentkit.items.shoppingList.a) observableField9.e();
                        } else {
                            aVar6 = null;
                        }
                    }
                    if ((j22 & 50) == 0) {
                        hVar2 = null;
                    } else {
                        ObservableField observableField10 = aVar11 != null ? aVar11.f59943f : null;
                        R(1, observableField10);
                        if (observableField10 != null) {
                            hVar2 = (in.swiggy.dls.im.componentkit.items.shoppingList.h) observableField10.e();
                        } else {
                            hVar2 = null;
                        }
                    }
                    if ((j22 & 52) == 0) {
                        fVar5 = null;
                    } else {
                        ObservableField observableFieldF0 = aVar11 != null ? aVar11.F0() : null;
                        R(2, observableFieldF0);
                        if (observableFieldF0 != null) {
                            fVar5 = (in.swiggy.dls.im.componentkit.items.shoppingList.f) observableFieldF0.e();
                        } else {
                            fVar5 = null;
                        }
                    }
                    if ((j22 & 48) == 0 || aVar11 == null) {
                        zP0 = false;
                        i20 = 0;
                    } else {
                        int iQ0 = aVar11.Q0();
                        zP0 = aVar11.P0();
                        i20 = iQ0;
                    }
                    if ((j22 & 56) != 0) {
                        ObservableField observableField11 = aVar11 != null ? aVar11.f59945h : null;
                        R(3, observableField11);
                        if (observableField11 != null) {
                            eVar4 = (in.swiggy.dls.im.componentkit.items.shoppingList.e) observableField11.e();
                        }
                    }
                    in.swiggy.dls.im.componentkit.items.shoppingList.a aVar12 = aVar6;
                    eVar3 = eVar4;
                    hVar3 = hVar2;
                    aVar5 = aVar12;
                    fVar4 = fVar5;
                    z14 = zP0;
                    i19 = i20;
                } else {
                    eVar3 = null;
                    aVar5 = null;
                    fVar4 = null;
                    z14 = false;
                    i19 = 0;
                }
                if ((48 & j22) != 0) {
                    ShoppingListItemComponent shoppingListItemComponent = (ShoppingListItemComponent) this.y;
                    shoppingListItemComponent.getClass();
                    shoppingListItemComponent.setItemEnabled(z14);
                    ShoppingListItemComponent shoppingListItemComponent2 = (ShoppingListItemComponent) this.y;
                    shoppingListItemComponent2.getClass();
                    shoppingListItemComponent2.setExtraPaddingHorizontal(i19);
                }
                if ((j22 & 50) != 0) {
                    ((ShoppingListItemComponent) this.y).setDataModel(hVar3);
                }
                if ((56 & j22) != 0) {
                    ShoppingListItemComponent shoppingListItemComponent3 = (ShoppingListItemComponent) this.y;
                    shoppingListItemComponent3.getClass();
                    shoppingListItemComponent3.setButtonDataModel(eVar3);
                }
                if ((j22 & 49) != 0) {
                    ShoppingListItemComponent shoppingListItemComponent4 = (ShoppingListItemComponent) this.y;
                    shoppingListItemComponent4.getClass();
                    shoppingListItemComponent4.setPriceDataModel(aVar5);
                }
                if ((j22 & 52) != 0) {
                    ShoppingListItemComponent shoppingListItemComponent5 = (ShoppingListItemComponent) this.y;
                    shoppingListItemComponent5.getClass();
                    fVar4.getClass();
                    shoppingListItemComponent5.setItemChecked(fVar4);
                    return;
                }
                return;
            case 15:
                synchronized (this) {
                    j23 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.mxn.instamart.shoppingList.listing.g gVar2 = (in.swiggy.android.mxn.instamart.shoppingList.listing.g) this.y;
                long j37 = j23 & 3;
                if (j37 != 0 && gVar2 != null) {
                    str15 = gVar2.f59969a;
                }
                if (j37 != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.z, str15);
                    return;
                }
                return;
            case 16:
                Z();
                return;
            case 17:
                a0();
                return;
            case 18:
                c0();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                d0();
                return;
            case 20:
                e0();
                return;
            case 21:
                f0();
                return;
            case 22:
                i0();
                return;
            case 23:
                j0();
                return;
            case 24:
                l0();
                return;
            case 25:
                m0();
                return;
            case 26:
                n0();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                p0();
                return;
            case 28:
                q0();
                return;
            default:
                synchronized (this) {
                    j24 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.feature.print.viewmodels.v vVar = (in.swiggy.android.feature.print.viewmodels.v) this.y;
                if ((15 & j24) != 0) {
                    if ((j24 & 12) == 0 || vVar == null) {
                        j25 = 14;
                        j26 = 13;
                        iIntValue = 0;
                        uVar = null;
                        haptic = null;
                        aVar7 = null;
                        tVar = null;
                    } else {
                        uVar = vVar.q;
                        haptic = vVar.f49851l;
                        j25 = 14;
                        iIntValue = ((Number) vVar.f49852m.getF87262a()).intValue();
                        aVar7 = vVar.p;
                        j26 = 13;
                        tVar = vVar.o;
                    }
                    if ((j24 & j26) == 0) {
                        i21 = 0;
                    } else {
                        ObservableInt observableInt5 = vVar != null ? vVar.f49847h : null;
                        R(0, observableInt5);
                        if (observableInt5 != null) {
                            i21 = observableInt5.b;
                        } else {
                            i21 = 0;
                        }
                    }
                    if ((j24 & j25) != 0) {
                        observableArrayList = vVar != null ? vVar.f49846g : null;
                        T(1, observableArrayList);
                    } else {
                        observableArrayList = null;
                    }
                } else {
                    j25 = 14;
                    j26 = 13;
                    iIntValue = 0;
                    i21 = 0;
                    observableArrayList = null;
                    uVar = null;
                    haptic = null;
                    aVar7 = null;
                    tVar = null;
                }
                long j38 = j24 & 12;
                HashMap map2 = j38 != 0 ? (HashMap) in.swiggy.android.feature.print.g.f49726c.getF87262a() : null;
                if (j38 != 0) {
                    com.facebook.appevents.c.k0((ViewPager2) this.z, iIntValue);
                    final ViewPager2 viewPager2 = (ViewPager2) this.z;
                    viewPager2.getClass();
                    map2.getClass();
                    if (viewPager2.getAdapter() == null) {
                        viewPager2.setAdapter(new in.swiggy.android.commonsui.ui.binding.a(map2, null, 12));
                        viewPager2.f(new f0(uVar, haptic, viewPager2));
                    }
                    v0 adapter = viewPager2.getAdapter();
                    in.swiggy.android.commonsui.ui.binding.a aVar13 = adapter instanceof in.swiggy.android.commonsui.ui.binding.a ? (in.swiggy.android.commonsui.ui.binding.a) adapter : null;
                    Object tag = viewPager2.getTag(-201);
                    Collection collection = tag instanceof Collection ? (Collection) tag : null;
                    Object tag2 = viewPager2.getTag(-5478);
                    Integer num = tag2 instanceof Integer ? (Integer) tag2 : null;
                    int iIntValue2 = num != null ? num.intValue() : 0;
                    if (collection != null && aVar13 != null) {
                        aVar13.x(collection);
                    }
                    viewPager2.setPageTransformer(tVar);
                    if (aVar7 != null) {
                        viewPager2.f12284j.h(aVar7);
                    }
                    final int i30 = 0;
                    viewPager2.i(iIntValue2, false);
                    viewPager2.post(new Runnable() { // from class: in.swiggy.android.commonsui.bindingadapters.k0
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i31 = i30;
                            ViewPager2 viewPager3 = viewPager2;
                            switch (i31) {
                                case 0:
                                    viewPager3.g();
                                    break;
                                default:
                                    viewPager3.g();
                                    break;
                            }
                        }
                    });
                }
                if ((j24 & j25) != 0) {
                    ViewPager2 viewPager3 = (ViewPager2) this.z;
                    viewPager3.getClass();
                    observableArrayList.getClass();
                    v0 adapter2 = viewPager3.getAdapter();
                    in.swiggy.android.commonsui.ui.binding.a aVar14 = adapter2 instanceof in.swiggy.android.commonsui.ui.binding.a ? (in.swiggy.android.commonsui.ui.binding.a) adapter2 : null;
                    if (aVar14 != null) {
                        aVar14.x(observableArrayList);
                    }
                    viewPager3.setTag(-201, observableArrayList);
                }
                if ((j24 & j26) != 0) {
                    final ViewPager2 viewPager4 = (ViewPager2) this.z;
                    viewPager4.getClass();
                    if (i21 > -1) {
                        viewPager4.i(i21, false);
                        final int i31 = 1;
                        viewPager4.post(new Runnable() { // from class: in.swiggy.android.commonsui.bindingadapters.k0
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i32 = i31;
                                ViewPager2 viewPager5 = viewPager4;
                                switch (i32) {
                                    case 0:
                                        viewPager5.g();
                                        break;
                                    default:
                                        viewPager5.g();
                                        break;
                                }
                            }
                        });
                    }
                    viewPager4.setTag(-5478, Integer.valueOf(i21));
                }
                if ((8 & j24) != 0) {
                    ViewPager2 viewPager5 = (ViewPager2) this.z;
                    viewPager5.getClass();
                    viewPager5.setOffscreenPageLimit(3);
                    return;
                }
                return;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 3:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            case 4:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
            case 5:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            case 6:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            case 7:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
            case 8:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th9) {
                        throw th9;
                    }
                }
            case 9:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th10) {
                        throw th10;
                    }
                }
            case 10:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th11) {
                        throw th11;
                    }
                }
            case 11:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th12) {
                        throw th12;
                    }
                }
            case 12:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th13) {
                        throw th13;
                    }
                }
            case 13:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th14) {
                        throw th14;
                    }
                }
            case 14:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th15) {
                        throw th15;
                    }
                }
            case 15:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th16) {
                        throw th16;
                    }
                }
            case 16:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th17) {
                        throw th17;
                    }
                }
            case 17:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th18) {
                        throw th18;
                    }
                }
            case 18:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th19) {
                        throw th19;
                    }
                }
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th20) {
                        throw th20;
                    }
                }
            case 20:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th21) {
                        throw th21;
                    }
                }
            case 21:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th22) {
                        throw th22;
                    }
                }
            case 22:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th23) {
                        throw th23;
                    }
                }
            case 23:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th24) {
                        throw th24;
                    }
                }
            case 24:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th25) {
                        throw th25;
                    }
                }
            case 25:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th26) {
                        throw th26;
                    }
                }
            case 26:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th27) {
                        throw th27;
                    }
                }
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th28) {
                        throw th28;
                    }
                }
            case 28:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th29) {
                        throw th29;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th30) {
                        throw th30;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 1:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 2:
                synchronized (this) {
                    this.x = 16L;
                    break;
                }
                C();
                return;
            case 3:
                synchronized (this) {
                    this.x = 16L;
                    break;
                }
                C();
                return;
            case 4:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 5:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 6:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 7:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 8:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 9:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 10:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 11:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 12:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 13:
                synchronized (this) {
                    this.x = 512L;
                    break;
                }
                C();
                return;
            case 14:
                synchronized (this) {
                    this.x = 32L;
                    break;
                }
                C();
                return;
            case 15:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 16:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 17:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 18:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 20:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 21:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 22:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 23:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 24:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 25:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 26:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 28:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
        }
    }
}
