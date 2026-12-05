package in.swiggy.android.tejas.oldapi.models.listing;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\b¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/listing/c;", "", "", "option", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "setOption", "(Ljava/lang/String;)V", "", "selected", "I", "getSelected", "()I", "i", "(I)V", "visible", "getVisible", "setVisible", "id", "e", "setId", "operator", "getOperator", "setOperator", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class c {
    private static final int INVISIBLE = 0;
    private static final int UNSELECTED = 0;
    private String id;
    private String operator;

    @SerializedName("option")
    @NotNull
    private String option;

    @SerializedName("selected")
    private int selected;

    @SerializedName("visible")
    private int visible;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);
    private static final int SELECTED = 1;
    private static final int VISIBLE = 1;

    public c(String str, String str2, int i2, int i3, String str3) {
        str.getClass();
        this.option = str;
        this.selected = i2;
        this.visible = i3;
        this.id = str2;
        this.operator = str3;
    }

    public static c d(c cVar) {
        String str = cVar.option;
        int i2 = cVar.selected;
        int i3 = cVar.visible;
        String str2 = cVar.id;
        String str3 = cVar.operator;
        cVar.getClass();
        str.getClass();
        return new c(str, str2, i2, i3, str3);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getOption() {
        return this.option;
    }

    public final boolean g() {
        return this.selected == SELECTED;
    }

    public final boolean h() {
        return this.visible == VISIBLE;
    }

    public final void i(int i2) {
        this.selected = i2;
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.oldapi.models.listing.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }
}
