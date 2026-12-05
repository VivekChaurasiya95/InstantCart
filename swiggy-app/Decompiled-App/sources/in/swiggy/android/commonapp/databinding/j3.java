package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import in.swiggy.android.dls.imagecard.ImageCard;

/* JADX INFO: loaded from: classes4.dex */
public abstract class j3 extends androidx.databinding.z {
    public static final /* synthetic */ int A = 0;
    public final r3 w;
    public final ImageCard x;
    public final LinearLayoutCompat y;
    public in.swiggy.android.feature.dbbpopup.view.viewmodel.m z;

    public j3(androidx.databinding.g gVar, View view, r3 r3Var, ImageCard imageCard, LinearLayoutCompat linearLayoutCompat) {
        super(5, view, gVar);
        this.w = r3Var;
        this.x = imageCard;
        this.y = linearLayoutCompat;
    }

    public abstract void Z(in.swiggy.android.feature.dbbpopup.view.viewmodel.m mVar);
}
