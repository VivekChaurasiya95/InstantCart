package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import in.swiggy.android.dls.imagecard.ImageCard;

/* JADX INFO: loaded from: classes4.dex */
public abstract class m3 extends androidx.databinding.z {
    public static final /* synthetic */ int A = 0;
    public final l0 w;
    public final ImageCard x;
    public final LinearLayoutCompat y;
    public in.swiggy.android.feature.dbbpopup.view.viewmodel.i z;

    public m3(androidx.databinding.g gVar, View view, l0 l0Var, ImageCard imageCard, LinearLayoutCompat linearLayoutCompat) {
        super(2, view, gVar);
        this.w = l0Var;
        this.x = imageCard;
        this.y = linearLayoutCompat;
    }

    public abstract void Z(in.swiggy.android.feature.dbbpopup.view.viewmodel.i iVar);
}
