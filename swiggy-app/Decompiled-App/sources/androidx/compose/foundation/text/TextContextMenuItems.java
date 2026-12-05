package androidx.compose.foundation.text;

import android.R;
import android.content.res.Resources;
import android.os.Build;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/text/TextContextMenuItems;", "", "", PayU3DS2Constants.KEY, "stringId", "drawableId", "<init>", "(Ljava/lang/String;ILjava/lang/Object;II)V", "", "resolvedString", "(Landroidx/compose/runtime/m;I)Ljava/lang/String;", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "I", "getStringId-9Hzcbyc", "()I", "getDrawableId-3I4p1mQ", "Cut", "Copy", "Paste", "SelectAll", "Autofill", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum TextContextMenuItems {
    Cut(androidx.compose.foundation.text.contextmenu.data.e.f4589a, R.string.cut, R.attr.actionModeCutDrawable),
    Copy(androidx.compose.foundation.text.contextmenu.data.e.b, R.string.copy, R.attr.actionModeCopyDrawable),
    Paste(androidx.compose.foundation.text.contextmenu.data.e.f4590c, R.string.paste, R.attr.actionModePasteDrawable),
    SelectAll(androidx.compose.foundation.text.contextmenu.data.e.f4591d, R.string.selectAll, R.attr.actionModeSelectAllDrawable),
    Autofill(androidx.compose.foundation.text.contextmenu.data.e.f4592e, Build.VERSION.SDK_INT <= 26 ? androidx.compose.foundation.e2.androidx_compose_foundation_autofill : R.string.autofill, 0);

    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private final int drawableId;

    @NotNull
    private final Object key;
    private final int stringId;

    static {
        $ENTRIES = kotlin.enums.b.a(values());
    }

    TextContextMenuItems(Object obj, int i2, int i3) {
        this.key = obj;
        this.stringId = i2;
        this.drawableId = i3;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: getDrawableId-3I4p1mQ, reason: not valid java name and from getter */
    public final int getDrawableId() {
        return this.drawableId;
    }

    @NotNull
    public final Object getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: getStringId-9Hzcbyc, reason: not valid java name and from getter */
    public final int getStringId() {
        return this.stringId;
    }

    @NotNull
    public final String resolvedString(androidx.compose.runtime.m mVar, int i2) {
        return ((Resources) ((androidx.compose.runtime.i0) mVar).k(AndroidCompositionLocals_androidKt.f7933c)).getString(this.stringId);
    }
}
