package androidx.compose.ui.node;

import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.j2;
import androidx.compose.ui.platform.r2;
import androidx.compose.ui.platform.v2;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes.dex */
public interface o1 {
    androidx.compose.ui.platform.g getAccessibilityManager();

    androidx.compose.ui.autofill.h getAutofill();

    androidx.compose.ui.autofill.m getAutofillManager();

    androidx.compose.ui.autofill.n getAutofillTree();

    androidx.compose.ui.platform.b1 getClipboard();

    androidx.compose.ui.platform.c1 getClipboardManager();

    CoroutineContext getCoroutineContext();

    androidx.compose.ui.unit.d getDensity();

    androidx.compose.ui.draganddrop.d getDragAndDropManager();

    androidx.compose.ui.focus.j getFocusOwner();

    androidx.compose.ui.text.font.h getFontFamilyResolver();

    androidx.compose.ui.text.font.g getFontLoader();

    androidx.compose.ui.graphics.g0 getGraphicsContext();

    androidx.compose.ui.hapticfeedback.a getHapticFeedBack();

    androidx.compose.ui.input.b getInputModeManager();

    LayoutDirection getLayoutDirection();

    androidx.compose.ui.text.intl.b getLocaleList();

    m1 getOutOfFrameExecutor();

    androidx.compose.ui.layout.s1 getPlacementScope();

    androidx.compose.ui.input.pointer.o getPointerIconService();

    androidx.compose.ui.spatial.b getRectManager();

    androidx.compose.runtime.retain.d getRetainedValuesStore();

    f0 getRoot();

    androidx.compose.ui.semantics.v getSemanticsOwner();

    h0 getSharedDrawScope();

    boolean getShowLayoutBounds();

    q1 getSnapshotObserver();

    f2 getSoftwareKeyboardController();

    androidx.compose.ui.text.input.z getTextInputService();

    j2 getTextToolbar();

    r2 getViewConfiguration();

    v2 getWindowInfo();

    void setShowLayoutBounds(boolean z);
}
