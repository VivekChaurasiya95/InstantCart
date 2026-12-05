package androidx.core.view.accessibility;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f9869e = new b(1, (CharSequence) null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f9870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f9871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f9872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f9873i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f9874j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f9875k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f9876l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f9877m;
    public static final b n;
    public static final b o;
    public static final b p;
    public static final b q;
    public static final b r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9878a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f9879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f9880d;

    static {
        new b(2, (CharSequence) null);
        new b(4, (CharSequence) null);
        new b(8, (CharSequence) null);
        f9870f = new b(16, (CharSequence) null);
        new b(32, (CharSequence) null);
        f9871g = new b(64, (CharSequence) null);
        f9872h = new b(128, (CharSequence) null);
        new b(256, i.class);
        new b(512, i.class);
        new b(1024, j.class);
        new b(Barcode.FORMAT_PDF417, j.class);
        f9873i = new b(4096, (CharSequence) null);
        f9874j = new b(8192, (CharSequence) null);
        new b(16384, (CharSequence) null);
        new b(MessageValidator.MAX_MESSAGE_LEN, (CharSequence) null);
        new b(Streams.DEFAULT_BUFFER_SIZE, (CharSequence) null);
        new b(131072, n.class);
        f9875k = new b(262144, (CharSequence) null);
        f9876l = new b(524288, (CharSequence) null);
        f9877m = new b(1048576, (CharSequence) null);
        new b(2097152, o.class);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, l.class);
        n = new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        o = new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        p = new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        q = new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        int i2 = Build.VERSION.SDK_INT;
        new b(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
        new b(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
        new b(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
        new b(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
        new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        r = new b(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, m.class);
        new b(i2 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, k.class);
        new b(i2 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
        new b(i2 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
        new b(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        new b(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        new b(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
        new b(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
        new b(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
        new b(i2 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
        new b(i2 >= 34 ? c.b() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
    }

    public b(Object obj, int i2, CharSequence charSequence, p pVar, Class cls) {
        this.b = i2;
        this.f9880d = pVar;
        if (obj == null) {
            this.f9878a = new AccessibilityNodeInfo.AccessibilityAction(i2, charSequence);
        } else {
            this.f9878a = obj;
        }
        this.f9879c = cls;
    }

    public final int a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f9878a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        Object obj2 = ((b) obj).f9878a;
        Object obj3 = this.f9878a;
        if (obj3 == null) {
            return obj2 == null;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f9878a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String strE = e.e(this.b);
        if (strE.equals("ACTION_UNKNOWN")) {
            Object obj = this.f9878a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                strE = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(strE);
        return sb.toString();
    }

    public b(int i2, Class cls) {
        this(null, i2, null, null, cls);
    }

    public b(int i2, CharSequence charSequence) {
        this(null, i2, charSequence, null, null);
    }
}
