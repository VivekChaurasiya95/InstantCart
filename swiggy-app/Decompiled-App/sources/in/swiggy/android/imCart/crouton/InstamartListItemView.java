package in.swiggy.android.imCart.crouton;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.n;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.commons.utils.z;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.UnavailableItemButtonV2;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.imCart.p0;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class InstamartListItemView extends ConstraintLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f52032d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.imCart.databinding.k f52033a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f52034c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartListItemView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, InstamartListItemView$binding$1.b);
        aVarO.getClass();
        this.f52033a = (in.swiggy.android.imCart.databinding.k) aVarO;
        this.b = LazyKt.lazy(new z(context, 7));
        this.f52034c = new ArrayList();
    }

    private final in.swiggy.android.dls.imageloading.g getImageLoader() {
        return (in.swiggy.android.dls.imageloading.g) this.b.getF87262a();
    }

    public final void l(k kVar) {
        kVar.getClass();
        m();
        in.swiggy.android.imCart.databinding.k kVar2 = this.f52033a;
        ImageCard imageCard = kVar2.f52329d;
        DlsStrikethroughTextView dlsStrikethroughTextView = kVar2.f52335j;
        AddItemButtonV2 addItemButtonV2 = kVar2.b;
        UnavailableItemButtonV2 unavailableItemButtonV2 = kVar2.f52328c;
        String str = kVar.f52138a;
        boolean z = kVar.f52142f;
        in.swiggy.android.dls.imageloading.h hVar = kVar.b;
        in.swiggy.android.dls.imageloading.g imageLoader = getImageLoader();
        hVar.getClass();
        imageLoader.getClass();
        o6.w(imageCard, imageLoader, hVar.b(imageCard.getLayoutParams().height, imageCard.getLayoutParams().width, str), imageCard.getImageView$lib_release());
        MaterialCardView materialCardView = kVar2.f52330e;
        float f2 = kVar.f52144h;
        materialCardView.setAlpha(f2);
        DlsTextView dlsTextView = kVar2.f52332g;
        dlsTextView.setText(kVar.f52139c);
        dlsTextView.setAlpha(f2);
        DlsTextView dlsTextView2 = kVar2.f52334i;
        dlsTextView2.setText(kVar.f52140d);
        dlsTextView2.setAlpha(f2);
        addItemButtonV2.setVisibility(!z ? 0 : 8);
        addItemButtonV2.setDataModel(kVar.f52143g);
        unavailableItemButtonV2.setVisibility(z ? 0 : 8);
        unavailableItemButtonV2.setLabel(getResources().getString(p0.out_of_stock));
        kVar2.f52333h.setAlpha(f2);
        dlsStrikethroughTextView.setAlpha(f2);
        dlsStrikethroughTextView.setVisibility(kVar.f52141e ? 0 : 8);
        kVar2.f52331f.setVisibility(z ? 0 : 8);
        unavailableItemButtonV2.setAlpha(f2);
    }

    public final void m() {
        ArrayList<Pair> arrayList = this.f52034c;
        for (Pair pair : arrayList) {
            ((n) pair.f87263a).y3((androidx.databinding.m) pair.b);
        }
        arrayList.clear();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m();
    }

    public final void setMrpPrice(@NotNull String str) {
        str.getClass();
        this.f52033a.f52335j.setText(str);
    }

    public final void setOfferPrice(@NotNull String str) {
        str.getClass();
        this.f52033a.f52333h.setText(str);
    }

    public final void setQuantity(int i2) {
        this.f52033a.b.B(i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InstamartListItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InstamartListItemView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ InstamartListItemView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
