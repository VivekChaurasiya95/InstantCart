package androidx.databinding.adapters;

import android.widget.CompoundButton;
import androidx.databinding.i;
import com.google.android.material.chip.ChipGroup;
import com.wibmo.threeds2.sdk.ui.ChallengeNativeActivity;
import in.swiggy.android.feature.print.viewmodels.r;
import in.swiggy.android.print.databinding.e;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10113a;
    public final Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f10113a = i2;
        this.b = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i2 = this.f10113a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((i) obj).b();
                break;
            case 1:
                ChipGroup chipGroup = (ChipGroup) obj;
                if (!chipGroup.f22043l) {
                    if (chipGroup.getCheckedChipIds().isEmpty() && chipGroup.f22039h) {
                        chipGroup.c(compoundButton.getId(), true);
                        chipGroup.f22042k = compoundButton.getId();
                    } else {
                        int id = compoundButton.getId();
                        int i3 = chipGroup.f22042k;
                        if (z) {
                            if (i3 != -1 && i3 != id && chipGroup.f22038g) {
                                chipGroup.c(i3, false);
                            }
                            chipGroup.setCheckedId(id);
                        } else if (i3 == id) {
                            chipGroup.setCheckedId(-1);
                        }
                    }
                    break;
                }
                break;
            case 2:
                ((ChallengeNativeActivity) obj).A0 = z;
                break;
            default:
                r rVar = ((e) obj).C;
                if (rVar != null) {
                    rVar.U3(z);
                }
                break;
        }
    }
}
