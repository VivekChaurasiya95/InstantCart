package androidx.compose.ui.text.input;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.ui.text.a1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f.b f8529a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y f8531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f8534g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8535h = true;

    public u(y yVar, f.b bVar, boolean z) {
        this.f8529a = bVar;
        this.b = z;
        this.f8531d = yVar;
    }

    public final void a(f fVar) {
        this.f8530c++;
        try {
            this.f8534g.add(fVar);
        } finally {
            b();
        }
    }

    public final boolean b() {
        int i2 = this.f8530c - 1;
        this.f8530c = i2;
        if (i2 == 0) {
            ArrayList arrayList = this.f8534g;
            if (!arrayList.isEmpty()) {
                ((c0) this.f8529a.f27420a).f8493e.invoke(new ArrayList(arrayList));
                arrayList.clear();
            }
        }
        return this.f8530c > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z = this.f8535h;
        if (!z) {
            return z;
        }
        this.f8530c++;
        return true;
    }

    public final void c(int i2) {
        sendKeyEvent(new KeyEvent(0, i2));
        sendKeyEvent(new KeyEvent(1, i2));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i2) {
        boolean z = this.f8535h;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f8534g.clear();
        this.f8530c = 0;
        this.f8535h = false;
        ArrayList arrayList = ((c0) this.f8529a.f27420a).f8497i;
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
        boolean z = this.f8535h;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i2, Bundle bundle) {
        boolean z = this.f8535h;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z = this.f8535h;
        return z ? this.b : z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i2) {
        boolean z = this.f8535h;
        if (z) {
            a(new a(String.valueOf(charSequence), i2));
        }
        return z;
    }

    public final void d(y yVar) {
        this.f8531d = yVar;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i2, int i3) {
        boolean z = this.f8535h;
        if (!z) {
            return z;
        }
        a(new d(i2, i3));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i2, int i3) {
        boolean z = this.f8535h;
        if (!z) {
            return z;
        }
        a(new e(i2, i3));
        return true;
    }

    public final void e(y yVar, k kVar) {
        if (this.f8535h) {
            this.f8531d = yVar;
            if (this.f8533f) {
                ((InputMethodManager) kVar.b.getF87262a()).updateExtractedText(kVar.f8520a, this.f8532e, in.swiggy.android.nux.fragments.b.m0(yVar));
            }
            a1 a1Var = yVar.f8541c;
            long j2 = yVar.b;
            int iF = a1Var != null ? a1.f(a1Var.f8309a) : -1;
            a1 a1Var2 = yVar.f8541c;
            int iE = a1Var2 != null ? a1.e(a1Var2.f8309a) : -1;
            ((InputMethodManager) kVar.b.getF87262a()).updateSelection(kVar.f8520a, a1.f(j2), a1.e(j2), iF, iE);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z = this.f8535h;
        if (!z) {
            return z;
        }
        a(new h());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i2) {
        y yVar = this.f8531d;
        return TextUtils.getCapsMode(yVar.f8540a.b, a1.f(yVar.b), i2);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i2) {
        boolean z = (i2 & 1) != 0;
        this.f8533f = z;
        if (z) {
            this.f8532e = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return in.swiggy.android.nux.fragments.b.m0(this.f8531d);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i2) {
        if (a1.c(this.f8531d.b)) {
            return null;
        }
        return com.google.android.play.core.appupdate.b.l0(this.f8531d).b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i2, int i3) {
        return com.google.android.play.core.appupdate.b.o0(this.f8531d, i2).b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i2, int i3) {
        return com.google.android.play.core.appupdate.b.p0(this.f8531d, i2).b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i2) {
        boolean z = this.f8535h;
        if (z) {
            z = false;
            switch (i2) {
                case R.id.selectAll:
                    a(new x(0, this.f8531d.f8540a.b.length()));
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
        boolean z = this.f8535h;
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
            ((c0) this.f8529a.f27420a).f8494f.invoke(new i(i3));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z = this.f8535h;
        if (z) {
            return true;
        }
        return z;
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
        b bVar;
        boolean z4 = this.f8535h;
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
            bVar = ((c0) this.f8529a.f27420a).f8500l;
            synchronized (bVar.f8478c) {
                try {
                    bVar.f8481f = z2;
                    bVar.f8482g = z3;
                    bVar.f8483h = z5;
                    bVar.f8484i = z;
                    if (z6) {
                        bVar.f8480e = true;
                        if (bVar.f8485j != null) {
                            bVar.a();
                        }
                    }
                    bVar.f8479d = z7;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        z = false;
        z2 = true;
        z3 = z2;
        bVar = ((c0) this.f8529a.f27420a).f8500l;
        synchronized (bVar.f8478c) {
            bVar.f8481f = z2;
            bVar.f8482g = z3;
            bVar.f8483h = z5;
            bVar.f8484i = z;
            if (z6) {
                bVar.f8480e = true;
                if (bVar.f8485j != null) {
                    bVar.a();
                }
            }
            bVar.f8479d = z7;
            return true;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z = this.f8535h;
        if (!z) {
            return z;
        }
        ((BaseInputConnection) ((c0) this.f8529a.f27420a).f8498j.getF87262a()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i2, int i3) {
        boolean z = this.f8535h;
        if (z) {
            a(new v(i2, i3));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i2) {
        boolean z = this.f8535h;
        if (z) {
            a(new w(String.valueOf(charSequence), i2));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i2, int i3) {
        boolean z = this.f8535h;
        if (!z) {
            return z;
        }
        a(new x(i2, i3));
        return true;
    }
}
