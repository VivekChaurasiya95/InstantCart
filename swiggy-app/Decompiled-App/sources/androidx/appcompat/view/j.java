package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import androidx.appcompat.view.menu.q;
import androidx.appcompat.widget.l1;
import java.io.IOException;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class[] f387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f388f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f389a;
    public final Object[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f391d;

    static {
        Class[] clsArr = {Context.class};
        f387e = clsArr;
        f388f = clsArr;
    }

    public j(Context context) {
        super(context);
        this.f390c = context;
        Object[] objArr = {context};
        this.f389a = objArr;
        this.b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i2;
        XmlPullParser xmlPullParser2;
        ColorStateList colorStateList;
        int resourceId;
        i iVar = new i(this, menu);
        int eventType = xmlPullParser.getEventType();
        do {
            i2 = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                } else {
                    kotlinx.io.a.s("Expecting menu, got ".concat(name));
                    return;
                }
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                kotlinx.io.a.s("Unexpected end of document");
                return;
            }
            Menu menu2 = iVar.f375a;
            if (eventType != i2) {
                if (eventType != 3) {
                    xmlPullParser2 = xmlPullParser;
                } else {
                    String name2 = xmlPullParser.getName();
                    if (z2 && name2.equals(str)) {
                        xmlPullParser2 = xmlPullParser;
                        z2 = false;
                        str = null;
                    } else {
                        if (name2.equals("group")) {
                            iVar.b = 0;
                            iVar.f376c = 0;
                            iVar.f377d = 0;
                            iVar.f378e = 0;
                            iVar.f379f = true;
                            iVar.f380g = true;
                        } else if (name2.equals("item")) {
                            if (!iVar.f381h) {
                                q qVar = iVar.z;
                                if (qVar == null || !qVar.b.hasSubMenu()) {
                                    iVar.f381h = true;
                                    iVar.b(menu2.add(iVar.b, iVar.f382i, iVar.f383j, iVar.f384k));
                                } else {
                                    iVar.f381h = true;
                                    iVar.b(menu2.addSubMenu(iVar.b, iVar.f382i, iVar.f383j, iVar.f384k).getItem());
                                }
                            }
                        } else if (name2.equals("menu")) {
                            xmlPullParser2 = xmlPullParser;
                            z = true;
                        }
                        xmlPullParser2 = xmlPullParser;
                    }
                }
            } else if (z2) {
                xmlPullParser2 = xmlPullParser;
            } else {
                String name3 = xmlPullParser.getName();
                boolean zEquals = name3.equals("group");
                Context context = this.f390c;
                if (zEquals) {
                    TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.appcompat.j.MenuGroup);
                    iVar.b = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.j.MenuGroup_android_id, 0);
                    iVar.f376c = typedArrayObtainStyledAttributes.getInt(androidx.appcompat.j.MenuGroup_android_menuCategory, 0);
                    iVar.f377d = typedArrayObtainStyledAttributes.getInt(androidx.appcompat.j.MenuGroup_android_orderInCategory, 0);
                    iVar.f378e = typedArrayObtainStyledAttributes.getInt(androidx.appcompat.j.MenuGroup_android_checkableBehavior, 0);
                    iVar.f379f = typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.j.MenuGroup_android_visible, true);
                    iVar.f380g = typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.j.MenuGroup_android_enabled, true);
                    typedArrayObtainStyledAttributes.recycle();
                } else if (name3.equals("item")) {
                    TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, androidx.appcompat.j.MenuItem);
                    iVar.f382i = typedArrayObtainStyledAttributes2.getResourceId(androidx.appcompat.j.MenuItem_android_id, 0);
                    iVar.f383j = (typedArrayObtainStyledAttributes2.getInt(androidx.appcompat.j.MenuItem_android_menuCategory, iVar.f376c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(androidx.appcompat.j.MenuItem_android_orderInCategory, iVar.f377d) & Blake2xsDigest.UNKNOWN_DIGEST_LENGTH);
                    iVar.f384k = typedArrayObtainStyledAttributes2.getText(androidx.appcompat.j.MenuItem_android_title);
                    iVar.f385l = typedArrayObtainStyledAttributes2.getText(androidx.appcompat.j.MenuItem_android_titleCondensed);
                    iVar.f386m = typedArrayObtainStyledAttributes2.getResourceId(androidx.appcompat.j.MenuItem_android_icon, 0);
                    String string = typedArrayObtainStyledAttributes2.getString(androidx.appcompat.j.MenuItem_android_alphabeticShortcut);
                    iVar.n = string == null ? (char) 0 : string.charAt(0);
                    iVar.o = typedArrayObtainStyledAttributes2.getInt(androidx.appcompat.j.MenuItem_alphabeticModifiers, 4096);
                    String string2 = typedArrayObtainStyledAttributes2.getString(androidx.appcompat.j.MenuItem_android_numericShortcut);
                    iVar.p = string2 == null ? (char) 0 : string2.charAt(0);
                    iVar.q = typedArrayObtainStyledAttributes2.getInt(androidx.appcompat.j.MenuItem_numericModifiers, 4096);
                    if (typedArrayObtainStyledAttributes2.hasValue(androidx.appcompat.j.MenuItem_android_checkable)) {
                        iVar.r = typedArrayObtainStyledAttributes2.getBoolean(androidx.appcompat.j.MenuItem_android_checkable, false) ? 1 : 0;
                    } else {
                        iVar.r = iVar.f378e;
                    }
                    iVar.s = typedArrayObtainStyledAttributes2.getBoolean(androidx.appcompat.j.MenuItem_android_checked, false);
                    iVar.t = typedArrayObtainStyledAttributes2.getBoolean(androidx.appcompat.j.MenuItem_android_visible, iVar.f379f);
                    iVar.u = typedArrayObtainStyledAttributes2.getBoolean(androidx.appcompat.j.MenuItem_android_enabled, iVar.f380g);
                    iVar.v = typedArrayObtainStyledAttributes2.getInt(androidx.appcompat.j.MenuItem_showAsAction, -1);
                    iVar.y = typedArrayObtainStyledAttributes2.getString(androidx.appcompat.j.MenuItem_android_onClick);
                    iVar.w = typedArrayObtainStyledAttributes2.getResourceId(androidx.appcompat.j.MenuItem_actionLayout, 0);
                    iVar.x = typedArrayObtainStyledAttributes2.getString(androidx.appcompat.j.MenuItem_actionViewClass);
                    String string3 = typedArrayObtainStyledAttributes2.getString(androidx.appcompat.j.MenuItem_actionProviderClass);
                    boolean z3 = string3 != null;
                    if (z3 && iVar.w == 0 && iVar.x == null) {
                        iVar.z = (q) iVar.a(string3, f388f, this.b);
                    } else {
                        if (z3) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        iVar.z = null;
                    }
                    iVar.A = typedArrayObtainStyledAttributes2.getText(androidx.appcompat.j.MenuItem_contentDescription);
                    iVar.B = typedArrayObtainStyledAttributes2.getText(androidx.appcompat.j.MenuItem_tooltipText);
                    if (typedArrayObtainStyledAttributes2.hasValue(androidx.appcompat.j.MenuItem_iconTintMode)) {
                        iVar.D = l1.c(typedArrayObtainStyledAttributes2.getInt(androidx.appcompat.j.MenuItem_iconTintMode, -1), iVar.D);
                    } else {
                        iVar.D = null;
                    }
                    if (typedArrayObtainStyledAttributes2.hasValue(androidx.appcompat.j.MenuItem_iconTint)) {
                        int i3 = androidx.appcompat.j.MenuItem_iconTint;
                        if (!typedArrayObtainStyledAttributes2.hasValue(i3) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(i3, 0)) == 0 || (colorStateList = androidx.compose.ui.graphics.b.b(context, resourceId)) == null) {
                            colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(i3);
                        }
                        iVar.C = colorStateList;
                    } else {
                        iVar.C = null;
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                    iVar.f381h = false;
                } else if (name3.equals("menu")) {
                    iVar.f381h = true;
                    SubMenu subMenuAddSubMenu = menu2.addSubMenu(iVar.b, iVar.f382i, iVar.f383j, iVar.f384k);
                    iVar.b(subMenuAddSubMenu.getItem());
                    xmlPullParser2 = xmlPullParser;
                    b(xmlPullParser2, attributeSet, subMenuAddSubMenu);
                } else {
                    xmlPullParser2 = xmlPullParser;
                    str = name3;
                    z2 = true;
                }
                xmlPullParser2 = xmlPullParser;
            }
            eventType = xmlPullParser2.next();
            i2 = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i2, Menu menu) {
        if (!(menu instanceof androidx.appcompat.view.menu.n)) {
            super.inflate(i2, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.f390c.getResources().getLayout(i2);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof androidx.appcompat.view.menu.n) {
                    androidx.appcompat.view.menu.n nVar = (androidx.appcompat.view.menu.n) menu;
                    if (!nVar.p) {
                        nVar.z();
                        z = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z) {
                    ((androidx.appcompat.view.menu.n) menu).y();
                }
                layout.close();
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (z) {
                ((androidx.appcompat.view.menu.n) menu).y();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
