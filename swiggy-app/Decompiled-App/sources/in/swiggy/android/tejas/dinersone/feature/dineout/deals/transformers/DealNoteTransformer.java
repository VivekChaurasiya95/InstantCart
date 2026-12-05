package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import com.swiggy.gandalf.widgets.v2.RichText;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.DealNote;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.InventoryTextInfo;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DealNoteTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/DealNote;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DealNote;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/DealNote;)Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DealNote;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DealNoteTransformer implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public DealNote transform(@NotNull com.swiggy.presentation.dinersone.v1.DealNote t) {
        t.getClass();
        RichText tnc = t.getTnc();
        String title = tnc != null ? tnc.getTitle() : null;
        if (title == null) {
            title = "";
        }
        RichText tnc2 = t.getTnc();
        String subtitle = tnc2 != null ? tnc2.getSubtitle() : null;
        InventoryTextInfo inventoryTextInfo = new InventoryTextInfo(title, null, subtitle == null ? "" : subtitle, null, null, 26, null);
        RichText things_to_remember_v2 = t.getThings_to_remember_v2();
        String title2 = things_to_remember_v2 != null ? things_to_remember_v2.getTitle() : null;
        String str = title2 == null ? "" : title2;
        RichText things_to_remember_v3 = t.getThings_to_remember_v2();
        return new DealNote(inventoryTextInfo, new InventoryTextInfo(str, null, things_to_remember_v3 != null ? things_to_remember_v3.getSubtitle() : null, null, null, 26, null));
    }
}
