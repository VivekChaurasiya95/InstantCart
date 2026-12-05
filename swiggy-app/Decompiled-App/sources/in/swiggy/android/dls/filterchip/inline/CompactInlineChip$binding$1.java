package in.swiggy.android.dls.filterchip.inline;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public /* synthetic */ class CompactInlineChip$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.android.dls.databinding.j> {
    public static final CompactInlineChip$binding$1 b = new CompactInlineChip$binding$1(2, in.swiggy.android.dls.databinding.j.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/dls/databinding/LayoutInlineChipBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.android.dls.m.layout_inline_chip, viewGroup);
        int i2 = in.swiggy.android.dls.k.cross_container;
        if (((FrameLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
            i2 = in.swiggy.android.dls.k.cross_icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
            if (appCompatImageView != null) {
                i2 = in.swiggy.android.dls.k.label;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsTextView != null) {
                    i2 = in.swiggy.android.dls.k.logo_image;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (appCompatImageView2 != null) {
                        return new in.swiggy.android.dls.databinding.j(viewGroup, appCompatImageView, dlsTextView, appCompatImageView2);
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
