package in.swiggy.android.blpathways.view;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class BlPathwaysView$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.android.blpathways.databinding.b> {
    public static final BlPathwaysView$binding$1 b = new BlPathwaysView$binding$1(2, in.swiggy.android.blpathways.databinding.b.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/blpathways/databinding/LayoutBlPathwaysItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.android.blpathways.k.layout_bl_pathways_item, viewGroup);
        int i2 = in.swiggy.android.blpathways.j.prefix_asset;
        AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
        if (appCompatImageView != null) {
            i2 = in.swiggy.android.blpathways.j.suffix_asset_image_view_stub_layout_id;
            ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
            if (viewStub != null) {
                i2 = in.swiggy.android.blpathways.j.suffix_asset__lottie_view_stub_layout_id;
                ViewStub viewStub2 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                if (viewStub2 != null) {
                    i2 = in.swiggy.android.blpathways.j.title;
                    MaterialTextView materialTextView = (MaterialTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (materialTextView != null) {
                        return new in.swiggy.android.blpathways.databinding.b(viewGroup, appCompatImageView, viewStub, viewStub2, materialTextView);
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
