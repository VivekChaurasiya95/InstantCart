package androidx.compose.ui.text.input;

import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public class n implements InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f8524a;
    public androidx.compose.foundation.text.input.internal.u b;

    public n(androidx.compose.foundation.text.input.internal.u uVar, Function1 function1) {
        this.f8524a = function1;
        this.b = uVar;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.beginBatchEdit();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i2) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.clearMetaKeyStates(i2);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            if (uVar != null) {
                uVar.closeConnection();
                this.b = null;
            }
            this.f8524a.invoke(this);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.commitCompletion(completionInfo);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(InputContentInfo inputContentInfo, int i2, Bundle bundle) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.commitCorrection(correctionInfo);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i2) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.commitText(charSequence, i2);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i2, int i3) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.deleteSurroundingText(i2, i3);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i2, int i3) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.deleteSurroundingTextInCodePoints(i2, i3);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.b();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.finishComposingText();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i2) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.getCursorCapsMode(i2);
        }
        return 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i2) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.getExtractedText(extractedTextRequest, i2);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i2) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.getSelectedText(i2);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i2, int i3) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.getTextAfterCursor(i2, i3);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i2, int i3) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.getTextBeforeCursor(i2, i3);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i2) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.performContextMenuAction(i2);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i2) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.performEditorAction(i2);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.performPrivateCommand(str, bundle);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i2) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.requestCursorUpdates(i2);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.sendKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i2, int i3) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.setComposingRegion(i2, i3);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i2) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.setComposingText(charSequence, i2);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i2, int i3) {
        androidx.compose.foundation.text.input.internal.u uVar = this.b;
        if (uVar != null) {
            return uVar.setSelection(i2, i3);
        }
        return false;
    }
}
