package in.swiggy.dls.componentkit.view.dietindicator;

import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lin/swiggy/dls/componentkit/view/dietindicator/VegClassifiers;", "", "s", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "NON_VEG", MenuItem.EGG, "ELSE", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum VegClassifiers {
    NON_VEG(MenuItem.NON_VEG),
    EGG(MenuItem.EGG),
    ELSE("");

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    VegClassifiers(String str) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }
}
