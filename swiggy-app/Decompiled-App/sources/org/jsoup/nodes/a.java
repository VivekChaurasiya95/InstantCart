package org.jsoup.nodes;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import org.jsoup.SerializationException;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements Map.Entry, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f90264d = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", in.swiggy.android.tejas.oldapi.models.help.b.OPEN, "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f90265a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f90266c;

    public a(String str, String str2, b bVar) {
        coil3.network.g.M(str);
        String strTrim = str.trim();
        coil3.network.g.K(strTrim);
        this.f90265a = strTrim;
        this.b = str2;
        this.f90266c = bVar;
    }

    public static boolean a(String str, String str2, f fVar) {
        if (fVar.f90275g != Document$OutputSettings$Syntax.html) {
            return false;
        }
        if (str2 != null) {
            return ("".equals(str2) || str2.equalsIgnoreCase(str)) && Arrays.binarySearch(f90264d, str) >= 0;
        }
        return true;
    }

    public final Object clone() {
        try {
            return (a) super.clone();
        } catch (CloneNotSupportedException e2) {
            kotlinx.io.a.n(e2);
            return null;
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            String str = aVar.f90265a;
            String str2 = this.f90265a;
            if (str2 == null ? str != null : !str2.equals(str)) {
                return false;
            }
            String str3 = this.b;
            String str4 = aVar.b;
            if (str3 != null) {
                return str3.equals(str4);
            }
            if (str4 == null) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f90265a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        String str = this.b;
        return str == null ? "" : str;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        String str = this.f90265a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        String str = (String) obj;
        String str2 = this.b;
        b bVar = this.f90266c;
        if (bVar != null) {
            String str3 = this.f90265a;
            String strF = bVar.f(str3);
            int iH = bVar.h(str3);
            if (iH != -1) {
                bVar.f90269c[iH] = str;
            }
            str2 = strF;
        }
        this.b = str;
        return str2 == null ? "" : str2;
    }

    public final String toString() {
        StringBuilder sbA = org.jsoup.internal.b.a();
        try {
            f fVar = new g("").f90276i;
            String str = this.f90265a;
            String str2 = this.b;
            sbA.append((CharSequence) str);
            if (!a(str, str2, fVar)) {
                sbA.append((CharSequence) "=\"");
                k.b(sbA, str2 == null ? "" : str2, fVar, true, false, false);
                sbA.append('\"');
            }
            return org.jsoup.internal.b.g(sbA);
        } catch (IOException e2) {
            throw new SerializationException(e2);
        }
    }
}
