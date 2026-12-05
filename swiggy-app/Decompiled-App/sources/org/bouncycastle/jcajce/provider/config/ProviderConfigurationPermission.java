package org.bouncycastle.jcajce.provider.config;

import com.google.gson.internal.c;
import java.security.BasicPermission;
import java.security.Permission;
import java.util.StringTokenizer;
import org.bouncycastle.util.h;

/* JADX INFO: loaded from: classes8.dex */
public class ProviderConfigurationPermission extends BasicPermission {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f89534a;
    public final int b;

    public ProviderConfigurationPermission(String str) {
        super("BC", str);
        this.f89534a = str;
        StringTokenizer stringTokenizer = new StringTokenizer(h.c(str), " ,");
        int i2 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            if (strNextToken.equals("threadlocalecimplicitlyca")) {
                i2 |= 1;
            } else if (strNextToken.equals("ecimplicitlyca")) {
                i2 |= 2;
            } else if (strNextToken.equals("threadlocaldhdefaultparams")) {
                i2 |= 4;
            } else if (strNextToken.equals("dhdefaultparams")) {
                i2 |= 8;
            } else if (strNextToken.equals("acceptableeccurves")) {
                i2 |= 16;
            } else if (strNextToken.equals("additionalecparameters")) {
                i2 |= 32;
            } else if (strNextToken.equals("all")) {
                i2 = 63;
            }
        }
        if (i2 != 0) {
            this.b = i2;
        } else {
            c.t("unknown permissions passed to mask");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ProviderConfigurationPermission) {
            ProviderConfigurationPermission providerConfigurationPermission = (ProviderConfigurationPermission) obj;
            if (this.b == providerConfigurationPermission.b && getName().equals(providerConfigurationPermission.getName())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public final String getActions() {
        return this.f89534a;
    }

    public final int hashCode() {
        return getName().hashCode() + this.b;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public final boolean implies(Permission permission) {
        if (!(permission instanceof ProviderConfigurationPermission) || !getName().equals(permission.getName())) {
            return false;
        }
        int i2 = ((ProviderConfigurationPermission) permission).b;
        return (this.b & i2) == i2;
    }
}
