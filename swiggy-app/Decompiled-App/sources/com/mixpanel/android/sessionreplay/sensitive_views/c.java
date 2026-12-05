package com.mixpanel.android.sessionreplay.sensitive_views;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.ui.node.v1;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.semantics.k;
import androidx.compose.ui.semantics.m;
import androidx.compose.ui.semantics.n;
import androidx.compose.ui.semantics.o;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.w;
import com.bumptech.glide.e;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.a0;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static LinkedHashSet f23729a = new LinkedHashSet();
    public static final Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Paint f23730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f23731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set f23732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set f23733f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ConcurrentHashMap f23734g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List f23735h;

    static {
        Class<ComposeView> cls;
        try {
            cls = ComposeView.class;
            int i2 = ComposeView.f7945l;
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        b = cls;
        Paint paint = new Paint();
        paint.setColor(-3355444);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        f23730c = paint;
        f23731d = Collections.synchronizedSet(new HashSet());
        f23732e = Collections.synchronizedSet(new HashSet());
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        setNewSetFromMap.add(EditText.class);
        f23733f = setNewSetFromMap;
        f23734g = new ConcurrentHashMap();
        f23735h = a0.j(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "picture", "photo", "icon", "logo", "avatar", "thumbnail", "banner", "illustration", "graphic");
    }

    public static void a(View view, ArrayList arrayList) {
        if (view instanceof v1) {
            arrayList.add(view);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                a(viewGroup.getChildAt(i2), arrayList);
            }
        }
    }

    public static d b(View view) {
        boolean z;
        boolean zBooleanValue;
        if (view == null) {
            return new d(EmptySet.f87282a, false);
        }
        HashSet hashSet = new HashSet();
        r rVar = new r();
        HashSet hashSet2 = new HashSet();
        Set set = f23732e;
        rVar.addLast(new b(view, set.contains(view)));
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (rVar.isEmpty()) {
                break;
            }
            b bVar = (b) rVar.removeFirst();
            View view2 = bVar.f23728a;
            boolean z4 = bVar.b;
            if (Build.VERSION.SDK_INT >= 29 && view2.getTransitionAlpha() != 1.0f) {
                z2 = true;
            }
            boolean zContains = f23731d.contains(view2);
            Class<?> cls = view2.getClass();
            ConcurrentHashMap concurrentHashMap = f23734g;
            Boolean bool = (Boolean) concurrentHashMap.get(cls);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                Set set2 = f23733f;
                set2.getClass();
                Set set3 = set2;
                if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                    Iterator it = set3.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (((Class) it.next()).isAssignableFrom(cls)) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                concurrentHashMap.put(cls, Boolean.valueOf(z));
                zBooleanValue = z;
            }
            if (zContains || zBooleanValue) {
                boolean z5 = z4 || set.contains(view2);
                boolean zIsAssignableFrom = EditText.class.isAssignableFrom(view2.getClass());
                if (zContains || zIsAssignableFrom || !z5) {
                    Rect rect = new Rect();
                    if (view2.getGlobalVisibleRect(rect)) {
                        hashSet.add(new Rect(rect));
                    }
                } else {
                    com.mixpanel.android.sessionreplay.utils.b.f23824c = true;
                }
            }
            boolean z6 = view2 instanceof v1;
            if ((b != null && (view2 instanceof ComposeView)) || z6) {
                ArrayList arrayList = new ArrayList(5);
                a(view2, arrayList);
                Iterator it2 = arrayList.iterator();
                it2.getClass();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    next.getClass();
                    v1 v1Var = (v1) next;
                    if (hashSet2.add(Integer.valueOf(System.identityHashCode(v1Var.getSemanticsOwner())))) {
                        d(e.c(v1Var.getSemanticsOwner().f8252a, true), hashSet, false);
                    }
                }
            }
            if (view2 instanceof ViewGroup) {
                if (!z4 && !set.contains(view2)) {
                    z3 = false;
                }
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    if (childAt != null) {
                        rVar.addLast(new b(childAt, z3));
                    }
                }
            }
        }
        if (!hashSet.isEmpty()) {
            com.mixpanel.android.sessionreplay.utils.b.b = true;
        }
        return new d(hashSet, z2);
    }

    public static void c(Set set) {
        set.getClass();
        LinkedHashSet linkedHashSetH0 = CollectionsKt.H0(set);
        f23729a = linkedHashSetH0;
        boolean zContains = linkedHashSetH0.contains(AutoMaskedView.Text);
        Set set2 = f23733f;
        if (zContains) {
            set2.add(TextView.class);
        } else {
            set2.remove(TextView.class);
        }
        if (f23729a.contains(AutoMaskedView.Image)) {
            set2.add(ImageView.class);
        } else {
            set2.remove(ImageView.class);
        }
        if (f23729a.contains(AutoMaskedView.Web)) {
            set2.add(WebView.class);
        } else {
            set2.remove(WebView.class);
        }
        f23734g.clear();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00da  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e7  */
    public static void d(t tVar, HashSet hashSet, boolean z) {
        Collection collection;
        boolean z2;
        List list;
        Collection collection2;
        Boolean bool;
        n nVarK = tVar.k();
        boolean zBooleanValue = false;
        boolean z3 = o.e(nVarK, w.G) != null;
        boolean z4 = z || Intrinsics.e((Boolean) o.e(nVarK, com.mixpanel.android.sessionreplay.extensions.a.b), Boolean.FALSE);
        if (z3) {
            zBooleanValue = true;
        } else if (!z4) {
            if (!f23729a.contains(AutoMaskedView.Text) || (collection2 = (Collection) o.e(nVarK, w.C)) == null || collection2.isEmpty()) {
                if (f23729a.contains(AutoMaskedView.Image)) {
                    k kVar = (k) o.e(nVarK, w.z);
                    if (kVar == null || kVar.f8227a != 5) {
                        List list2 = (List) o.e(nVarK, w.f8255a);
                        if (list2 != null) {
                            List list3 = list2;
                            if ((list3 instanceof Collection) && list3.isEmpty()) {
                                collection = (Collection) o.e(nVarK, w.C);
                                if (collection != null) {
                                    if (o.e(nVarK, m.b) != null) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    List list4 = (List) o.e(nVarK, w.f8255a);
                                    if (!z2) {
                                    }
                                } else {
                                    if (o.e(nVarK, m.b) != null) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    List list5 = (List) o.e(nVarK, w.f8255a);
                                    if (!z2) {
                                    }
                                }
                            } else {
                                Iterator it = list3.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        String str = (String) it.next();
                                        List list6 = f23735h;
                                        if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                                            Iterator it2 = list6.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    continue;
                                                } else if (StringsKt.K(str, (String) it2.next(), true)) {
                                                }
                                            }
                                        }
                                    } else {
                                        collection = (Collection) o.e(nVarK, w.C);
                                        if ((collection != null || collection.isEmpty()) && o.e(nVarK, w.G) == null) {
                                            if (o.e(nVarK, m.b) != null) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            List list7 = (List) o.e(nVarK, w.f8255a);
                                            if (!z2 || ((list = list7) != null && !list.isEmpty())) {
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            collection = (Collection) o.e(nVarK, w.C);
                            if (collection != null) {
                                if (o.e(nVarK, m.b) != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                List list8 = (List) o.e(nVarK, w.f8255a);
                                if (!z2) {
                                }
                            } else {
                                if (o.e(nVarK, m.b) != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                List list9 = (List) o.e(nVarK, w.f8255a);
                                if (!z2) {
                                }
                            }
                        }
                    }
                    zBooleanValue = true;
                }
                f23729a.contains(AutoMaskedView.Web);
            } else {
                zBooleanValue = true;
            }
        }
        if (!z3 && (bool = (Boolean) o.e(nVarK, com.mixpanel.android.sessionreplay.extensions.a.b)) != null && !(zBooleanValue = bool.booleanValue())) {
            com.mixpanel.android.sessionreplay.utils.b.f23824c = true;
        }
        if (zBooleanValue) {
            hashSet.add(new Rect((int) tVar.h().f6993a, (int) tVar.h().b, (int) tVar.h().f6994c, (int) tVar.h().f6995d));
        }
        Iterator it3 = t.j(7, tVar).iterator();
        while (it3.hasNext()) {
            d((t) it3.next(), hashSet, z4);
        }
    }
}
