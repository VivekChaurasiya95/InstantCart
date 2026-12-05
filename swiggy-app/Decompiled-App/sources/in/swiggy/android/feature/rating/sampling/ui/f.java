package in.swiggy.android.feature.rating.sampling.ui;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.google.android.material.bottomsheet.g;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.feature.rating.ui.RatingBottomSheetDialogFragment;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements Window.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49940a;
    public final /* synthetic */ Window.Callback b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Window.Callback f49941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f49942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseBottomSheetDialogFragment f49943e;

    public /* synthetic */ f(Window.Callback callback, g gVar, BaseBottomSheetDialogFragment baseBottomSheetDialogFragment, int i2) {
        this.f49940a = i2;
        this.f49941c = callback;
        this.f49942d = gVar;
        this.f49943e = baseBottomSheetDialogFragment;
        this.b = callback;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        int i2 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i2) {
            case 0:
                break;
        }
        return callback.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i2 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i2) {
            case 0:
                break;
        }
        return callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        int i2 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i2) {
            case 0:
                break;
        }
        return callback.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        int i2 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i2) {
            case 0:
                break;
        }
        return callback.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        InputMethodManager inputMethodManager;
        int i2 = this.f49940a;
        Window.Callback callback = this.f49941c;
        BaseBottomSheetDialogFragment baseBottomSheetDialogFragment = this.f49943e;
        g gVar = this.f49942d;
        motionEvent.getClass();
        switch (i2) {
            case 0:
                if (motionEvent.getAction() == 1) {
                    View currentFocus = gVar.getCurrentFocus();
                    if (currentFocus instanceof EditText) {
                        Rect rect = new Rect();
                        EditText editText = (EditText) currentFocus;
                        editText.getGlobalVisibleRect(rect);
                        if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                            editText.clearFocus();
                            Object systemService = ((RatingSampleHalfCardFragment) baseBottomSheetDialogFragment).requireContext().getSystemService("input_method");
                            inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                            if (inputMethodManager != null) {
                                inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
                            }
                        }
                    }
                }
                break;
            default:
                if (motionEvent.getAction() == 1) {
                    View currentFocus2 = gVar.getCurrentFocus();
                    if (currentFocus2 instanceof EditText) {
                        Rect rect2 = new Rect();
                        EditText editText2 = (EditText) currentFocus2;
                        editText2.getGlobalVisibleRect(rect2);
                        if (!rect2.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                            editText2.clearFocus();
                            Object systemService2 = ((RatingBottomSheetDialogFragment) baseBottomSheetDialogFragment).requireContext().getSystemService("input_method");
                            inputMethodManager = systemService2 instanceof InputMethodManager ? (InputMethodManager) systemService2 : null;
                            if (inputMethodManager != null) {
                                inputMethodManager.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
                            }
                        }
                    }
                }
                break;
        }
        return callback.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        int i2 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i2) {
            case 0:
                break;
        }
        return callback.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        int i2 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i2) {
            case 0:
                callback.onActionModeFinished(actionMode);
                break;
            default:
                callback.onActionModeFinished(actionMode);
                break;
        }
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        int i2 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i2) {
            case 0:
                callback.onActionModeStarted(actionMode);
                break;
            default:
                callback.onActionModeStarted(actionMode);
                break;
        }
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        int i2 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i2) {
            case 0:
                callback.onAttachedToWindow();
                break;
            default:
                callback.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        int i2 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i2) {
            case 0:
                callback.onContentChanged();
                break;
            default:
                callback.onContentChanged();
                break;
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i2, Menu menu) {
        int i3 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i3) {
            case 0:
                menu.getClass();
                break;
            default:
                menu.getClass();
                break;
        }
        return callback.onCreatePanelMenu(i2, menu);
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i2) {
        int i3 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i3) {
            case 0:
                break;
        }
        return callback.onCreatePanelView(i2);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        int i2 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i2) {
            case 0:
                callback.onDetachedFromWindow();
                break;
            default:
                callback.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        int i3 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i3) {
            case 0:
                menuItem.getClass();
                break;
            default:
                menuItem.getClass();
                break;
        }
        return callback.onMenuItemSelected(i2, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i2, Menu menu) {
        int i3 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i3) {
            case 0:
                menu.getClass();
                break;
            default:
                menu.getClass();
                break;
        }
        return callback.onMenuOpened(i2, menu);
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i2, Menu menu) {
        int i3 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i3) {
            case 0:
                menu.getClass();
                callback.onPanelClosed(i2, menu);
                break;
            default:
                menu.getClass();
                callback.onPanelClosed(i2, menu);
                break;
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i2, View view, Menu menu) {
        int i3 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i3) {
            case 0:
                menu.getClass();
                break;
            default:
                menu.getClass();
                break;
        }
        return callback.onPreparePanel(i2, view, menu);
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        int i2 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i2) {
            case 0:
                break;
        }
        return callback.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        int i2 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i2) {
            case 0:
                callback.onWindowAttributesChanged(layoutParams);
                break;
            default:
                callback.onWindowAttributesChanged(layoutParams);
                break;
        }
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        int i2 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i2) {
            case 0:
                callback.onWindowFocusChanged(z);
                break;
            default:
                callback.onWindowFocusChanged(z);
                break;
        }
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        int i2 = this.f49940a;
        Window.Callback callback2 = this.b;
        switch (i2) {
            case 0:
                break;
        }
        return callback2.onWindowStartingActionMode(callback);
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        int i2 = this.f49940a;
        Window.Callback callback = this.b;
        switch (i2) {
            case 0:
                break;
        }
        return callback.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i2) {
        int i3 = this.f49940a;
        Window.Callback callback2 = this.b;
        switch (i3) {
            case 0:
                break;
        }
        return callback2.onWindowStartingActionMode(callback, i2);
    }
}
