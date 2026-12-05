package androidx.compose.ui.semantics;

import androidx.compose.foundation.lazy.layout.i1;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.state.ToggleableState;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.k[] f8268a = {new MutablePropertyReference1Impl(y.class, "stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1), new MutablePropertyReference1Impl(y.class, "progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", 1), new MutablePropertyReference1Impl(y.class, "paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1), new MutablePropertyReference1Impl(y.class, "liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), new MutablePropertyReference1Impl(y.class, "focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new MutablePropertyReference1Impl(y.class, "isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new MutablePropertyReference1Impl(y.class, "isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new MutablePropertyReference1Impl(y.class, "isSensitiveData", "isSensitiveData(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new MutablePropertyReference1Impl(y.class, AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE, "getContentType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentType;", 1), new MutablePropertyReference1Impl(y.class, "contentDataType", "getContentDataType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentDataType;", 1), new MutablePropertyReference1Impl(y.class, "fillableData", "getFillableData(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/FillableData;", 1), new MutablePropertyReference1Impl(y.class, "traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", 1), new MutablePropertyReference1Impl(y.class, "horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1), new MutablePropertyReference1Impl(y.class, "verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1), new MutablePropertyReference1Impl(y.class, "role", "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), new MutablePropertyReference1Impl(y.class, "testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1), new MutablePropertyReference1Impl(y.class, "textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1), new MutablePropertyReference1Impl(y.class, "isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new MutablePropertyReference1Impl(y.class, "inputText", "getInputText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1), new MutablePropertyReference1Impl(y.class, "editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1), new MutablePropertyReference1Impl(y.class, "textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 1), new MutablePropertyReference1Impl(y.class, "textCompositionRange", "getTextCompositionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/TextRange;", 1), new MutablePropertyReference1Impl(y.class, "imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), new MutablePropertyReference1Impl(y.class, "selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new MutablePropertyReference1Impl(y.class, "collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;", 1), new MutablePropertyReference1Impl(y.class, "collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;", 1), new MutablePropertyReference1Impl(y.class, "toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;", 1), new MutablePropertyReference1Impl(y.class, "inputTextSuggestionState", "getInputTextSuggestionState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/InputTextSuggestionState;", 1), new MutablePropertyReference1Impl(y.class, "isEditable", "isEditable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new MutablePropertyReference1Impl(y.class, "maxTextLength", "getMaxTextLength(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), new MutablePropertyReference1Impl(y.class, "shape", "getShape(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/graphics/Shape;", 1), new MutablePropertyReference1Impl(y.class, "customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;", 1)};

    static {
        a0 a0Var = w.f8255a;
        a0 a0Var2 = m.f8229a;
    }

    public static void a(b0 b0Var, Function0 function0) {
        b0Var.a(m.v, new a(null, function0));
    }

    public static void b(b0 b0Var, final i1 i1Var) {
        b0Var.a(m.C, new a(null, new Function1<List<Float>, Boolean>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$getScrollViewportLength$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((List) obj).add((Float) i1Var.invoke());
                return true;
            }
        }));
    }

    public static void c(b0 b0Var, Function1 function1) {
        b0Var.a(m.f8229a, new a(null, function1));
    }

    public static final void d(b0 b0Var) {
        a0 a0Var = w.f8255a;
        b0Var.a(w.p, Unit.f87273a);
    }

    public static final void e(b0 b0Var, String str, Function0 function0) {
        b0Var.a(m.b, new a(str, function0));
    }

    public static void f(b0 b0Var, Function1 function1) {
        b0Var.a(m.f8235h, new a(null, function1));
    }

    public static final void g(b0 b0Var, d dVar) {
        a0 a0Var = w.f8255a;
        a0 a0Var2 = w.f8259f;
        kotlin.reflect.k kVar = f8268a[24];
        b0Var.a(a0Var2, dVar);
    }

    public static final void h(b0 b0Var, String str) {
        a0 a0Var = w.f8255a;
        b0Var.a(w.f8255a, kotlin.collections.z.c(str));
    }

    public static final void i(b0 b0Var, List list) {
        a0 a0Var = m.f8229a;
        a0 a0Var2 = m.x;
        kotlin.reflect.k kVar = f8268a[31];
        b0Var.a(a0Var2, list);
    }

    public static final void j(b0 b0Var, boolean z) {
        a0 a0Var = w.f8255a;
        a0 a0Var2 = w.f8265l;
        kotlin.reflect.k kVar = f8268a[4];
        b0Var.a(a0Var2, Boolean.valueOf(z));
    }

    public static final void k(b0 b0Var, int i2) {
        a0 a0Var = w.f8264k;
        kotlin.reflect.k kVar = f8268a[3];
        b0Var.a(a0Var, new h(i2));
    }

    public static final void l(b0 b0Var, int i2) {
        a0 a0Var = w.z;
        kotlin.reflect.k kVar = f8268a[14];
        b0Var.a(a0Var, new k(i2));
    }

    public static final void m(b0 b0Var, boolean z) {
        a0 a0Var = w.f8255a;
        a0 a0Var2 = w.J;
        kotlin.reflect.k kVar = f8268a[23];
        b0Var.a(a0Var2, Boolean.valueOf(z));
    }

    public static final void n(b0 b0Var, z0 z0Var) {
        a0 a0Var = w.f8255a;
        a0 a0Var2 = w.Q;
        kotlin.reflect.k kVar = f8268a[30];
        b0Var.a(a0Var2, z0Var);
    }

    public static final void o(b0 b0Var, String str) {
        a0 a0Var = w.f8255a;
        a0 a0Var2 = w.b;
        kotlin.reflect.k kVar = f8268a[0];
        b0Var.a(a0Var2, str);
    }

    public static final void p(b0 b0Var, ToggleableState toggleableState) {
        a0 a0Var = w.f8255a;
        a0 a0Var2 = w.K;
        kotlin.reflect.k kVar = f8268a[26];
        b0Var.a(a0Var2, toggleableState);
    }

    public static final void q(b0 b0Var) {
        a0 a0Var = w.n;
        kotlin.reflect.k kVar = f8268a[6];
        b0Var.a(a0Var, Boolean.TRUE);
    }
}
