package in.swiggy.dls.im.componentkit.items.coloredChips;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.facebook.appevents.c;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.dls.im.componentkit.databinding.d;
import in.swiggy.dls.im.componentkit.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class GradientInlineChipView$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, d> {
    public static final GradientInlineChipView$binding$1 b = new GradientInlineChipView$binding$1(2, d.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/im/componentkit/databinding/ImCkGradientChipBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(e.im_ck_gradient_chip, viewGroup);
        int i2 = in.swiggy.dls.im.componentkit.d.chip_container;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) c.u(viewGroup, i2);
        if (linearLayoutCompat != null) {
            i2 = in.swiggy.dls.im.componentkit.d.label_text;
            MaterialTextView materialTextView = (MaterialTextView) c.u(viewGroup, i2);
            if (materialTextView != null) {
                i2 = in.swiggy.dls.im.componentkit.d.prefix_icon;
                AppCompatImageView appCompatImageView = (AppCompatImageView) c.u(viewGroup, i2);
                if (appCompatImageView != null) {
                    i2 = in.swiggy.dls.im.componentkit.d.suffix_icon;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) c.u(viewGroup, i2);
                    if (appCompatImageView2 != null) {
                        return new d(viewGroup, linearLayoutCompat, materialTextView, appCompatImageView, appCompatImageView2);
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
