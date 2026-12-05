package in.swiggy.dls.componentkit.snackbar.datamodels;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.work.impl.model.p;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.l2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/dls/componentkit/snackbar/datamodels/SnackbarItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/snackbar/datamodels/g;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/snackbar/datamodels/g;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/snackbar/datamodels/g;)V", "Lkotlin/Function0;", "action", "setActionCallback", "(Lkotlin/jvm/functions/Function0;)V", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"PrivateResource"})
public final class SnackbarItem extends ConstraintLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f82048d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l2 f82049a;
    public g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function0 f82050c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnackbarItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, SnackbarItem$binding$1.b);
        aVarO.getClass();
        this.f82049a = (l2) aVarO;
    }

    public final void l(AppCompatImageView appCompatImageView, b bVar, c cVar) {
        appCompatImageView.setVisibility(0);
        appCompatImageView.setImageDrawable(bVar.f82052a);
        if (bVar.b != null) {
            appCompatImageView.setOnTouchListener(new in.swiggy.android.dls.bottomhalfcards.c(5, this, new in.swiggy.dls.componentkit.searchbar.hint.c(2, bVar, this)));
        }
        if (cVar != null) {
            int i2 = cVar.f82053a;
            appCompatImageView.setPadding(i2, i2, i2, i2);
        }
    }

    public final void m(e eVar, boolean z) {
        Pair pair;
        if (eVar instanceof d) {
            d dVar = (d) eVar;
            pair = new Pair(dVar.f82054a, dVar.b);
        } else {
            pair = new Pair(eVar, null);
        }
        e eVar2 = (e) pair.f87263a;
        c cVar = (c) pair.b;
        boolean z2 = eVar2 instanceof a;
        l2 l2Var = this.f82049a;
        if (!z2) {
            if (eVar2 instanceof b) {
                if (z) {
                    l(l2Var.f80576f, (b) eVar2, cVar);
                    return;
                } else {
                    l(l2Var.f80578h, (b) eVar2, cVar);
                    return;
                }
            }
            if (eVar2 instanceof d) {
                l2Var.b.setVisibility(8);
                return;
            } else {
                p.j();
                return;
            }
        }
        int i2 = 5;
        int i3 = 1;
        if (z) {
            DlsTextView dlsTextView = l2Var.f80575e;
            a aVar = (a) eVar2;
            dlsTextView.setVisibility(0);
            dlsTextView.setText(aVar.f82051a);
            dlsTextView.setOnTouchListener(new in.swiggy.android.dls.bottomhalfcards.c(i2, this, new in.swiggy.dls.componentkit.searchbar.hint.c(i3, aVar, this)));
            return;
        }
        DlsTextView dlsTextView2 = l2Var.f80577g;
        a aVar2 = (a) eVar2;
        dlsTextView2.setVisibility(0);
        dlsTextView2.setText(aVar2.f82051a);
        dlsTextView2.setOnTouchListener(new in.swiggy.android.dls.bottomhalfcards.c(i2, this, new in.swiggy.dls.componentkit.searchbar.hint.c(i3, aVar2, this)));
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEvent(int i2) {
        super.sendAccessibilityEvent(i2);
        this.f82049a.f80574d.sendAccessibilityEvent(i2);
    }

    public final void setActionCallback(@NotNull Function0<Unit> action) {
        action.getClass();
        this.f82050c = action;
    }

    public void setDataModel(@NotNull g model) {
        model.getClass();
        this.b = model;
        l2 l2Var = this.f82049a;
        DlsTextView dlsTextView = l2Var.f80579i;
        FrameLayout frameLayout = l2Var.f80574d;
        ConstraintLayout constraintLayout = l2Var.b;
        String str = model.f82056a;
        in.swiggy.android.dls.a aVar = model.f82060f;
        e eVar = model.f82057c;
        dlsTextView.setText(str);
        e eVar2 = model.b;
        if (eVar2 == null && eVar == null && str.length() == 0) {
            constraintLayout.setVisibility(8);
        }
        if (eVar2 != null) {
            l2Var.f80573c.setVisibility(0);
            m(eVar2, true);
        }
        if (eVar != null) {
            frameLayout.setVisibility(0);
            frameLayout.setContentDescription(aVar != null ? aVar.f43904a : null);
            in.swiggy.android.discovery.b.O(frameLayout, aVar != null ? aVar.b : null, null, null, null, null, 124);
            m(eVar, false);
        }
        if (model.f82059e) {
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.width = -2;
            constraintLayout.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = dlsTextView.getLayoutParams();
            layoutParams2.width = -2;
            dlsTextView.setLayoutParams(layoutParams2);
        }
        f fVar = model.f82061g;
        if (fVar != null) {
            constraintLayout.setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            int iIntValue = fVar.f82055a.intValue();
            constraintLayout.setPaddingRelative(constraintLayout.getPaddingStart(), iIntValue, constraintLayout.getPaddingEnd(), iIntValue);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public g m410getDataModel() {
        return this.b;
    }
}
