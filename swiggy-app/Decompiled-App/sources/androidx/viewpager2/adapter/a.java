package androidx.viewpager2.adapter;

import android.text.Layout;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.swiggy.android.dw.schema.model.v2.r;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.splashcommon.models.InitialSplashPage;
import in.swiggy.android.track.v4.service.l;
import in.swiggy.android.track.v4.viewmodels.p;
import in.swiggy.android.widget.instamart.item.component.s0;
import in.swiggy.dls.componentkit.addressSelector.AddressSelectorItem;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import in.swiggy.dls.do_component_kit.balanceSummaryWidget.ui.BalanceSummaryWidget;
import in.swiggy.dls.im.componentkit.croutons.cart.q;
import java.lang.ref.WeakReference;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12253a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f12255d;

    public a(q qVar, FrameLayout frameLayout, String str, in.swiggy.android.dls.imageloading.d dVar) {
        this.f12253a = 6;
        this.b = frameLayout;
        this.f12254c = str;
        this.f12255d = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        DlsIcon iconIvBinding;
        int i10 = this.f12253a;
        Object obj = this.f12255d;
        Object obj2 = this.f12254c;
        Object obj3 = this.b;
        switch (i10) {
            case 0:
                FrameLayout frameLayout = (FrameLayout) obj3;
                if (frameLayout.getParent() != null) {
                    frameLayout.removeOnLayoutChangeListener(this);
                    ((i) obj).B((j) obj2);
                }
                break;
            case 1:
                view.removeOnLayoutChangeListener(this);
                if (((com.swiggy.android.dw.renderer.view.ui.view.b) obj3).getDataModel() == ((r) obj2)) {
                    ((androidx.compose.foundation.j) obj).invoke(Integer.valueOf(view.getWidth()), Integer.valueOf(view.getHeight()));
                }
                break;
            case 2:
                view.removeOnLayoutChangeListener(this);
                int[] iArr = new int[2];
                FoodDiscoveryFragment foodDiscoveryFragment = (FoodDiscoveryFragment) obj3;
                if (((y) foodDiscoveryFragment.u1()).s.f64514f) {
                    AddressSelectorItem addressSelectorItem = ((in.swiggy.android.food.databinding.b) obj2).z.w;
                    if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) obj)).a())) {
                        addressSelectorItem.getSla().setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        iconIvBinding = addressSelectorItem.getAddressIcon();
                    } else {
                        iconIvBinding = addressSelectorItem.getIconIvBinding();
                    }
                    iconIvBinding.setVisibility(4);
                    iconIvBinding.getLocationOnScreen(iArr);
                    FragmentActivity activity = foodDiscoveryFragment.getActivity();
                    in.swiggy.android.discovery.interfaces.h hVar = activity instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity : null;
                    if (hVar != null) {
                        ((HomeActivity) hVar).G1(iArr, InitialSplashPage.Food);
                    }
                }
                break;
            case 3:
                p pVar = (p) obj;
                view.removeOnLayoutChangeListener(this);
                l lVar = (l) obj3;
                if (lVar.p()) {
                    WeakReference weakReference = lVar.f67273i;
                    OrderTrackingStatusCardView orderTrackingStatusCardView = (OrderTrackingStatusCardView) obj2;
                    if ((weakReference != null ? (OrderTrackingStatusCardView) weakReference.get() : null) == orderTrackingStatusCardView) {
                        ViewParent parent = orderTrackingStatusCardView.getParent();
                        View view2 = parent instanceof View ? (View) parent : null;
                        int height = view2 != null ? view2.getHeight() : 0;
                        if (height > 0) {
                            lVar.f67276l = height;
                            if (((Boolean) lVar.A.getF87262a()).booleanValue()) {
                                ((q0) lVar.g()).l(null, Integer.valueOf(height));
                            }
                        }
                        if (pVar.K2.c() && pVar.D4()) {
                            lVar.f67267c.B1().r(pVar.p1);
                            break;
                        }
                    }
                }
                break;
            case 4:
                DlsTextView dlsTextView = (DlsTextView) obj3;
                dlsTextView.removeOnLayoutChangeListener(this);
                s0.p(dlsTextView, (String) obj2, (String) obj);
                break;
            case 5:
                ImageView imageView = (ImageView) obj;
                view.removeOnLayoutChangeListener(this);
                DlsTextView dlsTextView2 = (DlsTextView) obj3;
                Layout layout = dlsTextView2.getLayout();
                if (layout != null) {
                    int lineCount = layout.getLineCount();
                    Integer numValueOf = lineCount > 0 ? Integer.valueOf(lineCount) : null;
                    if (numValueOf != null) {
                        int iIntValue = numValueOf.intValue() - 1;
                        float lineRight = layout.getLineRight(iIntValue) + dlsTextView2.getCompoundPaddingLeft() + ((BalanceSummaryWidget) obj2).getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_4dp);
                        int lineTop = layout.getLineTop(iIntValue) + dlsTextView2.getExtendedPaddingTop();
                        float lineBottom = ((((layout.getLineBottom(iIntValue) + dlsTextView2.getExtendedPaddingTop()) - lineTop) - imageView.getHeight()) / 2.0f) + lineTop;
                        imageView.setTranslationX(lineRight - (imageView.getLeft() - dlsTextView2.getLeft()));
                        imageView.setTranslationY(lineBottom - (imageView.getTop() - dlsTextView2.getTop()));
                    }
                    break;
                }
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                View childAt = ((FrameLayout) obj3).getChildAt(0);
                childAt.getClass();
                com.payu.crashlogger.e.M((ImageCard) childAt, String.valueOf((String) obj2), (in.swiggy.android.dls.imageloading.d) obj);
                break;
        }
    }

    public /* synthetic */ a(int i2, Object obj, Object obj2, Object obj3) {
        this.f12253a = i2;
        this.b = obj;
        this.f12254c = obj2;
        this.f12255d = obj3;
    }

    public a(i iVar, FrameLayout frameLayout, j jVar) {
        this.f12253a = 0;
        this.f12255d = iVar;
        this.b = frameLayout;
        this.f12254c = jVar;
    }
}
