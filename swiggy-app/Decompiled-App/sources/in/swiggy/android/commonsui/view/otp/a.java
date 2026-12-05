package in.swiggy.android.commonsui.view.otp;

import android.os.Build;
import android.text.Editable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.internal.e;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commonsui.view.storyView.BrandPagesView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.p;
import in.swiggy.android.dls.addbutton.q;
import in.swiggy.android.dls.addbutton.r;
import in.swiggy.android.dls.addbutton.s;
import in.swiggy.android.dls.addbutton.t;
import in.swiggy.android.dls.addbutton.u;
import in.swiggy.android.dls.addbutton.v;
import in.swiggy.android.dls.addbutton.w;
import in.swiggy.android.dls.button.TextButton;
import in.swiggy.android.dls.filterchip.active.ActiveChip;
import in.swiggy.android.dls.filterchip.button.ButtonChip;
import in.swiggy.android.dls.filterchip.dropdown.DropdownChip;
import in.swiggy.android.dochatbot.ui.ChatBotScreenFragment;
import in.swiggy.android.menu.header.h;
import in.swiggy.android.view.SearchRecyclerView;
import in.swiggy.dls.componentkit.srp.CompactMenuItem;
import in.swiggy.dls.im.componentkit.croutons.cart.InstamartCartCroutonV2;
import in.swiggy.dls.im.componentkit.image.ZoomableImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32865a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f32865a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:200:0x031d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0049  */
    /* JADX WARN: Code duplicated, block: B:245:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0062  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        in.swiggy.android.commonsui.view.storyView.callback.a aVar;
        int i2 = this.f32865a;
        RecyclerView recyclerView = null;
        Object obj = this.b;
        switch (i2) {
            case 0:
                LinePinField linePinField = (LinePinField) obj;
                int i3 = LinePinField.K;
                if (motionEvent.getAction() == 0) {
                    linePinField.setXPos(motionEvent.getX());
                    linePinField.setYPos(motionEvent.getY());
                    Editable text = linePinField.getText();
                    int length = text != null ? text.length() : 0;
                    int singleFieldWidth = linePinField.getSingleFieldWidth() * length;
                    if (singleFieldWidth >= linePinField.getSingleFieldWidth()) {
                        float f2 = singleFieldWidth;
                        if (linePinField.getXPos() <= f2 || linePinField.getXPos() - f2 >= linePinField.getSingleFieldWidth()) {
                            z = false;
                        } else {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                    if (linePinField.getText() != null && (linePinField.getXPos() <= singleFieldWidth || z)) {
                        try {
                            int numberOfFields = linePinField.getNumberOfFields();
                            if (1 <= numberOfFields) {
                                int i4 = 1;
                                while (linePinField.getXPos() > linePinField.getSingleFieldWidth() * i4) {
                                    if (z) {
                                        linePinField.setCurrentTouchPosition(Integer.valueOf(length));
                                        Integer currentTouchPosition = linePinField.getCurrentTouchPosition();
                                        int numberOfFields2 = linePinField.getNumberOfFields();
                                        if (currentTouchPosition != null && currentTouchPosition.intValue() == numberOfFields2) {
                                            linePinField.setCurrentTouchPosition(Integer.valueOf(linePinField.getNumberOfFields() - 1));
                                        }
                                        if (linePinField.getCurrentTouchPosition() != null) {
                                            Integer currentTouchPosition2 = linePinField.getCurrentTouchPosition();
                                            currentTouchPosition2.getClass();
                                            if (currentTouchPosition2.intValue() < 0) {
                                                linePinField.setCurrentTouchPosition(null);
                                            }
                                        }
                                        linePinField.f();
                                        Integer currentTouchPosition3 = linePinField.getCurrentTouchPosition();
                                        if (currentTouchPosition3 != null) {
                                            length = currentTouchPosition3.intValue();
                                        }
                                        linePinField.setSelection(length);
                                    } else if (i4 != numberOfFields) {
                                        i4++;
                                        break;
                                    }
                                }
                                linePinField.setCurrentTouchPosition(Integer.valueOf(i4 - 1));
                                linePinField.f();
                                Integer currentTouchPosition4 = linePinField.getCurrentTouchPosition();
                                if (currentTouchPosition4 != null) {
                                    length = currentTouchPosition4.intValue();
                                }
                                linePinField.setSelection(length);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                return false;
            case 1:
                BrandPagesView brandPagesView = (BrandPagesView) obj;
                int i5 = BrandPagesView.o;
                motionEvent.getClass();
                int action = motionEvent.getAction();
                if (action == 0) {
                    in.swiggy.android.commonsui.view.storyView.callback.a aVar2 = brandPagesView.f32946f;
                    if (aVar2 != null) {
                        float x = motionEvent.getX();
                        motionEvent.getY();
                        ((BrandPagesView) aVar2).v(x);
                    }
                } else if ((action == 1 || action == 3) && (aVar = brandPagesView.f32946f) != null) {
                    float x2 = motionEvent.getX();
                    motionEvent.getY();
                    ((BrandPagesView) aVar).w(x2);
                }
                return true;
            case 2:
                in.swiggy.android.crosspollination.feature.bottommediasheet.a aVar3 = (in.swiggy.android.crosspollination.feature.bottommediasheet.a) obj;
                if (aVar3 != null) {
                    aVar3.a();
                }
                return false;
            case 3:
                AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) obj;
                if (addItemButtonV2.getDropShadowEnabled$lib_release()) {
                    if (motionEvent.getAction() == 0) {
                        addItemButtonV2.getButtonContainer$lib_release().setPressed(true);
                        w buttonSize = addItemButtonV2.getButtonSize();
                        if (Intrinsics.e(buttonSize, u.f43985c) || Intrinsics.e(buttonSize, r.f43982c) || (buttonSize instanceof v) || (buttonSize instanceof s)) {
                            in.swiggy.android.orderdetails.utils.b.V(addItemButtonV2, false);
                        } else if (Intrinsics.e(buttonSize, t.f43984c)) {
                            in.swiggy.android.orderdetails.utils.b.U(addItemButtonV2, false);
                        } else if (Intrinsics.e(buttonSize, p.f43980c)) {
                            in.swiggy.android.orderdetails.utils.b.S(addItemButtonV2, false);
                        } else if (Intrinsics.e(buttonSize, q.f43981c)) {
                            in.swiggy.android.orderdetails.utils.b.T(addItemButtonV2, false);
                        }
                        addItemButtonV2.performHapticFeedback(1);
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        addItemButtonV2.getButtonContainer$lib_release().setPressed(false);
                        in.swiggy.android.orderdetails.utils.b.O(addItemButtonV2);
                        if (motionEvent.getX() >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && motionEvent.getX() <= addItemButtonV2.getWidth() && motionEvent.getY() >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && motionEvent.getY() <= addItemButtonV2.getHeight()) {
                            if (Build.VERSION.SDK_INT >= 27) {
                                addItemButtonV2.performHapticFeedback(8);
                            } else {
                                addItemButtonV2.performHapticFeedback(1);
                            }
                        }
                    } else if (motionEvent.getAction() == 2 && (motionEvent.getX() < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || motionEvent.getX() > addItemButtonV2.getWidth() || motionEvent.getY() < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || motionEvent.getY() > addItemButtonV2.getHeight())) {
                        addItemButtonV2.getButtonContainer$lib_release().setPressed(false);
                        in.swiggy.android.orderdetails.utils.b.O(addItemButtonV2);
                    }
                }
                return false;
            case 4:
                TextButton textButton = (TextButton) obj;
                int i6 = TextButton.w;
                if (motionEvent.getAction() == 0 && textButton.hasOnClickListeners() && textButton.isClickable()) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(textButton, textButton.u);
                }
                return false;
            case 5:
                ActiveChip activeChip = (ActiveChip) obj;
                int i7 = ActiveChip.f45021h;
                if (motionEvent.getAction() == 0 && activeChip.hasOnClickListeners() && activeChip.isClickable()) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(activeChip, activeChip.f45024d);
                }
                return false;
            case 6:
                ButtonChip buttonChip = (ButtonChip) obj;
                int i8 = ButtonChip.z;
                if (motionEvent.getAction() == 0 && buttonChip.hasOnClickListeners() && buttonChip.isClickable()) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(buttonChip, buttonChip.y);
                }
                return false;
            case 7:
                DropdownChip dropdownChip = (DropdownChip) obj;
                int i9 = DropdownChip.f45038k;
                if (motionEvent.getAction() == 0 && dropdownChip.hasOnClickListeners() && dropdownChip.isClickable()) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(dropdownChip, dropdownChip.f45043f);
                }
                return false;
            case 8:
                int i10 = ChatBotScreenFragment.g1;
                if (!((GestureDetector) obj).onTouchEvent(motionEvent)) {
                    view.performClick();
                }
                return false;
            case 9:
                ((Function1) obj).invoke(Boolean.TRUE);
                return true;
            case 10:
                ((h) obj).invoke(Boolean.TRUE);
                return true;
            case 11:
                SearchRecyclerView searchRecyclerView = (SearchRecyclerView) obj;
                boolean z2 = searchRecyclerView.w2;
                int i11 = searchRecyclerView.q2;
                if (z2 && searchRecyclerView.p2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    e.F(view.getContext(), view.getWindowToken());
                } else if (motionEvent != null) {
                    int action2 = motionEvent.getAction();
                    if (action2 == 0) {
                        searchRecyclerView.s2 = motionEvent.getX();
                        searchRecyclerView.t2 = motionEvent.getY();
                        searchRecyclerView.u2 = System.currentTimeMillis();
                        return true;
                    }
                    if (action2 == 1) {
                        float x3 = motionEvent.getX();
                        float y = motionEvent.getY();
                        if (System.currentTimeMillis() - searchRecyclerView.u2 < searchRecyclerView.r2) {
                            float f3 = i11;
                            if (Math.abs(x3 - searchRecyclerView.s2) < f3 && Math.abs(y - searchRecyclerView.t2) < f3) {
                                Function0 function0 = searchRecyclerView.v2;
                                if (function0 == null) {
                                    return true;
                                }
                                function0.invoke();
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 12:
                RecyclerView recyclerView2 = ((in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter.e) obj).f80261f;
                int action3 = motionEvent.getAction();
                if (action3 == 0) {
                    recyclerView2.requestDisallowInterceptTouchEvent(true);
                } else if (action3 == 1 || action3 == 3) {
                    recyclerView2.requestDisallowInterceptTouchEvent(false);
                }
                view.onTouchEvent(motionEvent);
                return true;
            case 13:
                CompactMenuItem compactMenuItem = (CompactMenuItem) obj;
                int i12 = CompactMenuItem.f82074f;
                int action4 = motionEvent.getAction();
                if (action4 == 0) {
                    compactMenuItem.setPressed(true);
                } else {
                    if (action4 == 1) {
                        compactMenuItem.setPressed(false);
                        view.performClick();
                        return true;
                    }
                    if (action4 == 3) {
                        compactMenuItem.setPressed(false);
                    }
                }
                return false;
            case 14:
                InstamartCartCroutonV2.l((InstamartCartCroutonV2) obj, view, motionEvent);
                return true;
            default:
                in.swiggy.dls.im.componentkit.items.viewholder.b bVar = (in.swiggy.dls.im.componentkit.items.viewholder.b) obj;
                View view2 = bVar.f11577a;
                if (((ZoomableImageView) bVar.u.f31141c).getScaleFactor$im_component_kit() <= 1.0f && motionEvent.getPointerCount() < 2) {
                    return true;
                }
                int action5 = motionEvent.getAction();
                if (action5 != 0) {
                    if (action5 != 1) {
                        if (action5 != 2) {
                            if (action5 != 3) {
                                return true;
                            }
                        }
                    }
                    for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
                        if (parent instanceof RecyclerView) {
                            recyclerView = (RecyclerView) parent;
                            if (recyclerView != null) {
                                return true;
                            }
                            recyclerView.requestDisallowInterceptTouchEvent(false);
                            return true;
                        }
                    }
                    if (recyclerView != null) {
                        return true;
                    }
                    recyclerView.requestDisallowInterceptTouchEvent(false);
                    return true;
                }
                for (ViewParent parent2 = view2.getParent(); parent2 != null; parent2 = parent2.getParent()) {
                    if (parent2 instanceof RecyclerView) {
                        recyclerView = (RecyclerView) parent2;
                        if (recyclerView != null) {
                            recyclerView.requestDisallowInterceptTouchEvent(true);
                        }
                        return false;
                    }
                }
                if (recyclerView != null) {
                    recyclerView.requestDisallowInterceptTouchEvent(true);
                }
                return false;
        }
    }
}
