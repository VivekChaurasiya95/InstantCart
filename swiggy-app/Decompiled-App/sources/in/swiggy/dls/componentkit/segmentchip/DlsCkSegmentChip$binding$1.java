package in.swiggy.dls.componentkit.segmentchip;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.appevents.c;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.v0;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class DlsCkSegmentChip$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, v0> {
    public static final DlsCkSegmentChip$binding$1 b = new DlsCkSegmentChip$binding$1(2, v0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkLayoutSegmentchipBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_layout_segmentchip, viewGroup);
        int i2 = g.chipRootLayout;
        if (((ConstraintLayout) c.u(viewGroup, i2)) != null) {
            i2 = g.ivLogoLeft;
            AppCompatImageView appCompatImageView = (AppCompatImageView) c.u(viewGroup, i2);
            if (appCompatImageView != null) {
                i2 = g.ivLogoRight;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) c.u(viewGroup, i2);
                if (appCompatImageView2 != null) {
                    i2 = g.label;
                    DlsTextView dlsTextView = (DlsTextView) c.u(viewGroup, i2);
                    if (dlsTextView != null && (viewU = c.u(viewGroup, (i2 = g.overlay))) != null) {
                        return new v0(viewGroup, appCompatImageView, appCompatImageView2, dlsTextView, viewU);
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
