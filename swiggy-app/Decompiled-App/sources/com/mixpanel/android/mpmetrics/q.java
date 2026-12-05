package com.mixpanel.android.mpmetrics;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f23543a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f23544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f23545d;

    public q(Context context, String str, o oVar) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 7);
        File databasePath = context.getDatabasePath(str);
        this.f23543a = databasePath;
        this.b = !databasePath.exists();
        this.f23544c = oVar;
        this.f23545d = context;
    }

    public final void a() {
        close();
        this.f23543a.delete();
    }

    public final void d(SQLiteDatabase sQLiteDatabase) {
        String str = r.f23549f;
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL(str);
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, str);
        }
        String str2 = r.f23553j;
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL(str2);
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, str2);
        }
        Context context = this.f23545d;
        File file = new File(context.getApplicationInfo().dataDir, "shared_prefs");
        if (file.exists() && file.isDirectory()) {
            for (String str3 : file.list(new p())) {
                SharedPreferences sharedPreferences = context.getSharedPreferences(str3.split("\\.xml")[0], 0);
                String string = sharedPreferences.getString("waiting_array", null);
                if (string != null) {
                    try {
                        JSONArray jSONArray = new JSONArray(string);
                        sQLiteDatabase.beginTransaction();
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            try {
                                try {
                                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                                    String string2 = jSONObject.getString("$token");
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("data", JSONObjectInstrumentation.toString(jSONObject));
                                    contentValues.put("created_at", Long.valueOf(System.currentTimeMillis()));
                                    contentValues.put("automatic_data", Boolean.FALSE);
                                    contentValues.put(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, string2);
                                    SQLiteInstrumentation.insert(sQLiteDatabase, MPDbAdapter$Table.ANONYMOUS_PEOPLE.getName(), null, contentValues);
                                } catch (JSONException unused) {
                                }
                            } catch (Throwable th) {
                                sQLiteDatabase.endTransaction();
                                throw th;
                            }
                        }
                        sQLiteDatabase.setTransactionSuccessful();
                        sQLiteDatabase.endTransaction();
                    } catch (JSONException unused2) {
                    }
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.remove("waiting_array");
                    editorEdit.apply();
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        coil3.svg.internal.a.Z("MixpanelAPI.Database", "Creating a new Mixpanel events DB");
        String str = r.f23546c;
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL(str);
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, str);
        }
        String str2 = r.f23547d;
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL(str2);
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, str2);
        }
        String str3 = r.f23548e;
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL(str3);
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, str3);
        }
        String str4 = r.f23549f;
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL(str4);
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, str4);
        }
        String str5 = r.f23550g;
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL(str5);
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, str5);
        }
        String str6 = r.f23551h;
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL(str6);
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, str6);
        }
        String str7 = r.f23552i;
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL(str7);
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, str7);
        }
        String str8 = r.f23553j;
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL(str8);
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, str8);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        int i4;
        int i5;
        coil3.svg.internal.a.Z("MixpanelAPI.Database", "Upgrading app, replacing Mixpanel events DB");
        if (i2 < 4 || i3 > 7) {
            String str = "DROP TABLE IF EXISTS " + MPDbAdapter$Table.EVENTS.getName();
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str);
            }
            String str2 = "DROP TABLE IF EXISTS " + MPDbAdapter$Table.PEOPLE.getName();
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str2);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str2);
            }
            String str3 = "DROP TABLE IF EXISTS " + MPDbAdapter$Table.GROUPS.getName();
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str3);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str3);
            }
            String str4 = "DROP TABLE IF EXISTS " + MPDbAdapter$Table.ANONYMOUS_PEOPLE.getName();
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str4);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str4);
            }
            String str5 = r.f23546c;
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str5);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str5);
            }
            String str6 = r.f23547d;
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str6);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str6);
            }
            String str7 = r.f23548e;
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str7);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str7);
            }
            String str8 = r.f23549f;
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str8);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str8);
            }
            String str9 = r.f23550g;
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str9);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str9);
            }
            String str10 = r.f23551h;
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str10);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str10);
            }
            String str11 = r.f23552i;
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str11);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str11);
            }
            String str12 = r.f23553j;
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str12);
                return;
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str12);
                return;
            }
        }
        if (i2 == 4) {
            StringBuilder sb = new StringBuilder("ALTER TABLE ");
            MPDbAdapter$Table mPDbAdapter$Table = MPDbAdapter$Table.EVENTS;
            sb.append(mPDbAdapter$Table.getName());
            sb.append(" ADD COLUMN automatic_data INTEGER DEFAULT 0");
            String string = sb.toString();
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(string);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, string);
            }
            StringBuilder sb2 = new StringBuilder("ALTER TABLE ");
            MPDbAdapter$Table mPDbAdapter$Table2 = MPDbAdapter$Table.PEOPLE;
            sb2.append(mPDbAdapter$Table2.getName());
            sb2.append(" ADD COLUMN automatic_data INTEGER DEFAULT 0");
            String string2 = sb2.toString();
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(string2);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, string2);
            }
            String str13 = "ALTER TABLE " + mPDbAdapter$Table.getName() + " ADD COLUMN token STRING NOT NULL DEFAULT ''";
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str13);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str13);
            }
            String str14 = "ALTER TABLE " + mPDbAdapter$Table2.getName() + " ADD COLUMN token STRING NOT NULL DEFAULT ''";
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str14);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str14);
            }
            String str15 = "SELECT * FROM " + mPDbAdapter$Table.getName();
            Cursor cursorRawQuery = sQLiteDatabase == null ? sQLiteDatabase.rawQuery(str15, null) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, str15, null);
            while (cursorRawQuery.moveToNext()) {
                try {
                    String string3 = new JSONObject(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("data") >= 0 ? cursorRawQuery.getColumnIndex("data") : 1)).getJSONObject("properties").getString(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN);
                    i5 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("_id") >= 0 ? cursorRawQuery.getColumnIndex("_id") : 0);
                    try {
                        String str16 = "UPDATE " + MPDbAdapter$Table.EVENTS.getName() + " SET " + CLConstants.SHARED_PREFERENCE_ITEM_TOKEN + " = '" + string3 + "' WHERE _id = " + i5;
                        if (sQLiteDatabase == null) {
                            sQLiteDatabase.execSQL(str16);
                        } else {
                            SQLiteInstrumentation.execSQL(sQLiteDatabase, str16);
                        }
                    } catch (JSONException unused) {
                        String name = MPDbAdapter$Table.EVENTS.getName();
                        String strI = androidx.camera.camera2.internal.l.i(i5, "_id = ");
                        if (sQLiteDatabase == null) {
                            sQLiteDatabase.delete(name, strI, null);
                        } else {
                            SQLiteInstrumentation.delete(sQLiteDatabase, name, strI, null);
                        }
                    }
                } catch (JSONException unused2) {
                    i5 = 0;
                }
            }
            String str17 = "SELECT * FROM " + MPDbAdapter$Table.PEOPLE.getName();
            Cursor cursorRawQuery2 = sQLiteDatabase == null ? sQLiteDatabase.rawQuery(str17, null) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, str17, null);
            while (cursorRawQuery2.moveToNext()) {
                try {
                    String string4 = new JSONObject(cursorRawQuery2.getString(cursorRawQuery2.getColumnIndex("data") >= 0 ? cursorRawQuery2.getColumnIndex("data") : 1)).getString("$token");
                    i4 = cursorRawQuery2.getInt(cursorRawQuery2.getColumnIndex("_id") >= 0 ? cursorRawQuery2.getColumnIndex("_id") : 0);
                    try {
                        String str18 = "UPDATE " + MPDbAdapter$Table.PEOPLE.getName() + " SET " + CLConstants.SHARED_PREFERENCE_ITEM_TOKEN + " = '" + string4 + "' WHERE _id = " + i4;
                        if (sQLiteDatabase == null) {
                            sQLiteDatabase.execSQL(str18);
                        } else {
                            SQLiteInstrumentation.execSQL(sQLiteDatabase, str18);
                        }
                    } catch (JSONException unused3) {
                        String name2 = MPDbAdapter$Table.PEOPLE.getName();
                        String strI2 = androidx.camera.camera2.internal.l.i(i4, "_id = ");
                        if (sQLiteDatabase == null) {
                            sQLiteDatabase.delete(name2, strI2, null);
                        } else {
                            SQLiteInstrumentation.delete(sQLiteDatabase, name2, strI2, null);
                        }
                    }
                } catch (JSONException unused4) {
                    i4 = 0;
                }
            }
            SQLiteInstrumentation.execSQL(sQLiteDatabase, r.f23548e);
            SQLiteInstrumentation.execSQL(sQLiteDatabase, r.f23552i);
            d(sQLiteDatabase);
        }
        if (i2 == 5) {
            String str19 = r.f23548e;
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str19);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str19);
            }
            String str20 = r.f23552i;
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str20);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str20);
            }
            d(sQLiteDatabase);
        }
        if (i2 == 6) {
            d(sQLiteDatabase);
        }
    }
}
