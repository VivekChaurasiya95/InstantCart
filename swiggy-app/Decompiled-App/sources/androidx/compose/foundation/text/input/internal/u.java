package androidx.compose.foundation.text.input.internal;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import androidx.appcompat.app.v;
import androidx.compose.foundation.o1;
import androidx.compose.foundation.text.i1;
import androidx.compose.foundation.text.selection.p0;
import androidx.compose.ui.platform.r2;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.input.w;
import androidx.compose.ui.text.input.x;
import androidx.compose.ui.text.input.y;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class u implements InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f4838a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i1 f4839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p0 f4840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r2 f4841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public y f4843g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4844h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4845i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f4846j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4847k = true;

    public u(y yVar, v vVar, boolean z, i1 i1Var, p0 p0Var, r2 r2Var) {
        this.f4838a = vVar;
        this.b = z;
        this.f4839c = i1Var;
        this.f4840d = p0Var;
        this.f4841e = r2Var;
        this.f4843g = yVar;
    }

    public final void a(androidx.compose.ui.text.input.f fVar) {
        this.f4842f++;
        try {
            this.f4846j.add(fVar);
        } finally {
            b();
        }
    }

    public final boolean b() {
        int i2 = this.f4842f - 1;
        this.f4842f = i2;
        if (i2 == 0) {
            ArrayList arrayList = this.f4846j;
            if (!arrayList.isEmpty()) {
                ((t) this.f4838a.b).f4827c.invoke(new ArrayList(arrayList));
                arrayList.clear();
            }
        }
        return this.f4842f > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z = this.f4847k;
        if (!z) {
            return z;
        }
        this.f4842f++;
        return true;
    }

    public final void c(int i2) {
        sendKeyEvent(new KeyEvent(0, i2));
        sendKeyEvent(new KeyEvent(1, i2));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i2) {
        boolean z = this.f4847k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f4846j.clear();
        this.f4842f = 0;
        this.f4847k = false;
        ArrayList arrayList = ((t) this.f4838a.b).f4834j;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (Intrinsics.e(((WeakReference) arrayList.get(i2)).get(), this)) {
                arrayList.remove(i2);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z = this.f4847k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i2, Bundle bundle) {
        boolean z = this.f4847k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z = this.f4847k;
        return z ? this.b : z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i2) {
        boolean z = this.f4847k;
        if (z) {
            a(new androidx.compose.ui.text.input.a(String.valueOf(charSequence), i2));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i2, int i3) {
        boolean z = this.f4847k;
        if (!z) {
            return z;
        }
        a(new androidx.compose.ui.text.input.d(i2, i3));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i2, int i3) {
        boolean z = this.f4847k;
        if (!z) {
            return z;
        }
        a(new androidx.compose.ui.text.input.e(i2, i3));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z = this.f4847k;
        if (!z) {
            return z;
        }
        a(new androidx.compose.ui.text.input.h());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i2) {
        y yVar = this.f4843g;
        return TextUtils.getCapsMode(yVar.f8540a.b, a1.f(yVar.b), i2);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i2) {
        boolean z = (i2 & 1) != 0;
        this.f4845i = z;
        if (z) {
            this.f4844h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return in.swiggy.android.widget.rxcards.viewmodels.rig.h.n(this.f4843g);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i2) {
        if (a1.c(this.f4843g.b)) {
            return null;
        }
        return com.google.android.play.core.appupdate.b.l0(this.f4843g).b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i2, int i3) {
        return com.google.android.play.core.appupdate.b.o0(this.f4843g, i2).b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i2, int i3) {
        return com.google.android.play.core.appupdate.b.p0(this.f4843g, i2).b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i2) {
        boolean z = this.f4847k;
        if (z) {
            z = false;
            switch (i2) {
                case R.id.selectAll:
                    a(new x(0, this.f4843g.f8540a.b.length()));
                    break;
                case R.id.cut:
                    c(277);
                    return false;
                case R.id.copy:
                    c(278);
                    return false;
                case R.id.paste:
                    c(279);
                    return false;
                default:
                    return false;
            }
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i2) {
        int i3;
        boolean z = this.f4847k;
        if (z) {
            z = true;
            if (i2 != 0) {
                switch (i2) {
                    case 2:
                        i3 = 2;
                        break;
                    case 3:
                        i3 = 3;
                        break;
                    case 4:
                        i3 = 4;
                        break;
                    case 5:
                        i3 = 6;
                        break;
                    case 6:
                        i3 = 7;
                        break;
                    case 7:
                        i3 = 5;
                        break;
                    default:
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i2);
                        i3 = 1;
                        break;
                }
            } else {
                i3 = 1;
            }
            ((t) this.f4838a.b).f4828d.invoke(new androidx.compose.ui.text.input.i(i3));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        if (Build.VERSION.SDK_INT >= 34) {
            com.facebook.appevents.iap.t.J(this.f4839c, this.f4840d, handwritingGesture, this.f4841e, executor, intConsumer, new o1(this, 14));
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z = this.f4847k;
        if (z) {
            return true;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        if (Build.VERSION.SDK_INT >= 34) {
            return com.facebook.appevents.iap.t.L(cancellationSignal, previewableHandwritingGesture, this.f4839c, this.f4840d);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0065 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:51:0x0071), top: B:57:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:48:0x006b A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:51:0x0071), top: B:57:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:57:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        r rVar;
        boolean z4 = this.f4847k;
        if (!z4) {
            return z4;
        }
        boolean z5 = false;
        boolean z6 = (i2 & 1) != 0;
        boolean z7 = (i2 & 2) != 0;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33) {
            z2 = (i2 & 16) != 0;
            z3 = (i2 & 8) != 0;
            boolean z8 = (i2 & 4) != 0;
            if (i3 >= 34 && (i2 & 32) != 0) {
                z5 = true;
            }
            if (z2 || z3 || z8 || z5) {
                z = z5;
                z5 = z8;
            } else {
                if (i3 >= 34) {
                    z = true;
                    z5 = true;
                } else {
                    z = z5;
                    z5 = true;
                }
                z2 = z5;
            }
            rVar = ((t) this.f4838a.b).f4837m;
            synchronized (rVar.f4814c) {
                try {
                    rVar.f4817f = z2;
                    rVar.f4818g = z3;
                    rVar.f4819h = z5;
                    rVar.f4820i = z;
                    if (z6) {
                        rVar.f4816e = true;
                        if (rVar.f4821j != null) {
                            rVar.a();
                        }
                    }
                    rVar.f4815d = z7;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        z = false;
        z2 = true;
        z3 = z2;
        rVar = ((t) this.f4838a.b).f4837m;
        synchronized (rVar.f4814c) {
            rVar.f4817f = z2;
            rVar.f4818g = z3;
            rVar.f4819h = z5;
            rVar.f4820i = z;
            if (z6) {
                rVar.f4816e = true;
                if (rVar.f4821j != null) {
                    rVar.a();
                }
            }
            rVar.f4815d = z7;
            return true;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z = this.f4847k;
        if (!z) {
            return z;
        }
        ((BaseInputConnection) ((t) this.f4838a.b).f4835k.getF87262a()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i2, int i3) {
        boolean z = this.f4847k;
        if (z) {
            a(new androidx.compose.ui.text.input.v(i2, i3));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i2) {
        boolean z = this.f4847k;
        if (z) {
            a(new w(String.valueOf(charSequence), i2));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i2, int i3) {
        boolean z = this.f4847k;
        if (!z) {
            return z;
        }
        a(new x(i2, i3));
        return true;
    }
}
