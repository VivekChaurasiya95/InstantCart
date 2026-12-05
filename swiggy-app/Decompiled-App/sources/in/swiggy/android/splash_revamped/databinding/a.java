package in.swiggy.android.splash_revamped.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.dls.componentkit.addressSelector.AddressSelectorItem;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends z {
    public static final /* synthetic */ int C = 0;
    public final f A;
    public final androidx.compose.runtime.internal.b B;
    public final AddressSelectorItem w;
    public final ConstraintLayout x;
    public final View y;
    public final androidx.compose.runtime.internal.b z;

    public a(g gVar, View view, AddressSelectorItem addressSelectorItem, ConstraintLayout constraintLayout, View view2, androidx.compose.runtime.internal.b bVar, f fVar, androidx.compose.runtime.internal.b bVar2) {
        super(1, view, gVar);
        this.w = addressSelectorItem;
        this.x = constraintLayout;
        this.y = view2;
        this.z = bVar;
        this.A = fVar;
        this.B = bVar2;
    }
}
