// $ANTLR 3.5.2 gramatica.g 2026-05-19 09:41:35

    import java.util.HashMap; 
    import java.util.ArrayList;


import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class gramaticaParser extends Parser {
	public static final String[] tokenNames = new String[] {
		"<invalid>", "<EOR>", "<DOWN>", "<UP>", "CDOUBLE", "CINT", "CLASS", "COMMA", 
		"DOUBLE", "ID", "INT", "PRIVATE", "PROTECTED", "PUBLIC", "SEMICOLON", 
		"VOID", "WS", "'!='", "'('", "')'", "'*'", "'+'", "'-'", "'/'", "'<'", 
		"'='", "'=='", "'>'", "'if'", "'read()'", "'while'", "'{'", "'}'"
	};
	public static final int EOF=-1;
	public static final int T__17=17;
	public static final int T__18=18;
	public static final int T__19=19;
	public static final int T__20=20;
	public static final int T__21=21;
	public static final int T__22=22;
	public static final int T__23=23;
	public static final int T__24=24;
	public static final int T__25=25;
	public static final int T__26=26;
	public static final int T__27=27;
	public static final int T__28=28;
	public static final int T__29=29;
	public static final int T__30=30;
	public static final int T__31=31;
	public static final int T__32=32;
	public static final int CDOUBLE=4;
	public static final int CINT=5;
	public static final int CLASS=6;
	public static final int COMMA=7;
	public static final int DOUBLE=8;
	public static final int ID=9;
	public static final int INT=10;
	public static final int PRIVATE=11;
	public static final int PROTECTED=12;
	public static final int PUBLIC=13;
	public static final int SEMICOLON=14;
	public static final int VOID=15;
	public static final int WS=16;

	// delegates
	public Parser[] getDelegates() {
		return new Parser[] {};
	}

	// delegators


	public gramaticaParser(TokenStream input) {
		this(input, new RecognizerSharedState());
	}
	public gramaticaParser(TokenStream input, RecognizerSharedState state) {
		super(input, state);
	}

	@Override public String[] getTokenNames() { return gramaticaParser.tokenNames; }
	@Override public String getGrammarFileName() { return "gramatica.g"; }

	   
	    HashMap<String, Integer> BTA_Table = new HashMap<String, Integer>();
	    public ArrayList<String> logResultados = new ArrayList<String>();

	    public void declararVar(String id){
	        if(!BTA_Table.containsKey(id)){
	            BTA_Table.put(id, 1); 
	        }
	    } 

	    public int obtenerEstado(String id){
	        Integer estado = BTA_Table.get(id);
	        if(estado == null){ return 2; }
	        return estado;
	    }

	    public void imprimirResumen() {
	        logResultados.add("\n--- TABLA DE SÍMBOLOS: ESTADO FINAL BTA ---");
	        for (String key : BTA_Table.keySet()) {
	            String tipo = (BTA_Table.get(key) == 1) ? "Estática (S)" : "Dinámica (D)";
	            logResultados.add(" [Var] " + key + " terminó como: " + tipo);
	        }
	    }



	// $ANTLR start "program"
	// gramatica.g:33:1: program : ( clase )+ ;
	public final void program() throws RecognitionException {
		try {
			// gramatica.g:33:10: ( ( clase )+ )
			// gramatica.g:33:13: ( clase )+
			{
			// gramatica.g:33:13: ( clase )+
			int cnt1=0;
			loop1:
			while (true) {
				int alt1=2;
				int LA1_0 = input.LA(1);
				if ( ((LA1_0 >= PRIVATE && LA1_0 <= PUBLIC)) ) {
					alt1=1;
				}

				switch (alt1) {
				case 1 :
					// gramatica.g:33:13: clase
					{
					pushFollow(FOLLOW_clase_in_program22);
					clase();
					state._fsp--;

					}
					break;

				default :
					if ( cnt1 >= 1 ) break loop1;
					EarlyExitException eee = new EarlyExitException(1, input);
					throw eee;
				}
				cnt1++;
			}

			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "program"



	// $ANTLR start "clase"
	// gramatica.g:35:1: clase : modif_acceso CLASS ID '{' ( member )* '}' ;
	public final void clase() throws RecognitionException {
		try {
			// gramatica.g:35:10: ( modif_acceso CLASS ID '{' ( member )* '}' )
			// gramatica.g:35:13: modif_acceso CLASS ID '{' ( member )* '}'
			{
			pushFollow(FOLLOW_modif_acceso_in_clase39);
			modif_acceso();
			state._fsp--;

			match(input,CLASS,FOLLOW_CLASS_in_clase41); 
			match(input,ID,FOLLOW_ID_in_clase43); 
			match(input,31,FOLLOW_31_in_clase45); 
			// gramatica.g:35:39: ( member )*
			loop2:
			while (true) {
				int alt2=2;
				int LA2_0 = input.LA(1);
				if ( (LA2_0==DOUBLE||(LA2_0 >= INT && LA2_0 <= PUBLIC)||LA2_0==VOID) ) {
					alt2=1;
				}

				switch (alt2) {
				case 1 :
					// gramatica.g:35:39: member
					{
					pushFollow(FOLLOW_member_in_clase47);
					member();
					state._fsp--;

					}
					break;

				default :
					break loop2;
				}
			}

			match(input,32,FOLLOW_32_in_clase50); 
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "clase"



	// $ANTLR start "member"
	// gramatica.g:37:1: member : ( method | attribute );
	public final void member() throws RecognitionException {
		try {
			// gramatica.g:37:10: ( method | attribute )
			int alt3=2;
			int LA3_0 = input.LA(1);
			if ( ((LA3_0 >= PRIVATE && LA3_0 <= PUBLIC)) ) {
				int LA3_1 = input.LA(2);
				if ( (LA3_1==DOUBLE||LA3_1==INT||LA3_1==VOID) ) {
					int LA3_2 = input.LA(3);
					if ( (LA3_2==ID) ) {
						int LA3_3 = input.LA(4);
						if ( (LA3_3==18) ) {
							alt3=1;
						}
						else if ( (LA3_3==COMMA||LA3_3==SEMICOLON) ) {
							alt3=2;
						}

						else {
							int nvaeMark = input.mark();
							try {
								for (int nvaeConsume = 0; nvaeConsume < 4 - 1; nvaeConsume++) {
									input.consume();
								}
								NoViableAltException nvae =
									new NoViableAltException("", 3, 3, input);
								throw nvae;
							} finally {
								input.rewind(nvaeMark);
							}
						}

					}

					else {
						int nvaeMark = input.mark();
						try {
							for (int nvaeConsume = 0; nvaeConsume < 3 - 1; nvaeConsume++) {
								input.consume();
							}
							NoViableAltException nvae =
								new NoViableAltException("", 3, 2, input);
							throw nvae;
						} finally {
							input.rewind(nvaeMark);
						}
					}

				}

				else {
					int nvaeMark = input.mark();
					try {
						input.consume();
						NoViableAltException nvae =
							new NoViableAltException("", 3, 1, input);
						throw nvae;
					} finally {
						input.rewind(nvaeMark);
					}
				}

			}
			else if ( (LA3_0==DOUBLE||LA3_0==INT||LA3_0==VOID) ) {
				int LA3_2 = input.LA(2);
				if ( (LA3_2==ID) ) {
					int LA3_3 = input.LA(3);
					if ( (LA3_3==18) ) {
						alt3=1;
					}
					else if ( (LA3_3==COMMA||LA3_3==SEMICOLON) ) {
						alt3=2;
					}

					else {
						int nvaeMark = input.mark();
						try {
							for (int nvaeConsume = 0; nvaeConsume < 3 - 1; nvaeConsume++) {
								input.consume();
							}
							NoViableAltException nvae =
								new NoViableAltException("", 3, 3, input);
							throw nvae;
						} finally {
							input.rewind(nvaeMark);
						}
					}

				}

				else {
					int nvaeMark = input.mark();
					try {
						input.consume();
						NoViableAltException nvae =
							new NoViableAltException("", 3, 2, input);
						throw nvae;
					} finally {
						input.rewind(nvaeMark);
					}
				}

			}

			else {
				NoViableAltException nvae =
					new NoViableAltException("", 3, 0, input);
				throw nvae;
			}

			switch (alt3) {
				case 1 :
					// gramatica.g:37:13: method
					{
					pushFollow(FOLLOW_method_in_member64);
					method();
					state._fsp--;

					}
					break;
				case 2 :
					// gramatica.g:37:22: attribute
					{
					pushFollow(FOLLOW_attribute_in_member68);
					attribute();
					state._fsp--;

					}
					break;

			}
		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "member"



	// $ANTLR start "attribute"
	// gramatica.g:39:1: attribute : ( modif_acceso )? tipo id1= ID ( COMMA id2= ID )* SEMICOLON ;
	public final void attribute() throws RecognitionException {
		Token id1=null;
		Token id2=null;

		try {
			// gramatica.g:39:10: ( ( modif_acceso )? tipo id1= ID ( COMMA id2= ID )* SEMICOLON )
			// gramatica.g:39:13: ( modif_acceso )? tipo id1= ID ( COMMA id2= ID )* SEMICOLON
			{
			// gramatica.g:39:13: ( modif_acceso )?
			int alt4=2;
			int LA4_0 = input.LA(1);
			if ( ((LA4_0 >= PRIVATE && LA4_0 <= PUBLIC)) ) {
				alt4=1;
			}
			switch (alt4) {
				case 1 :
					// gramatica.g:39:13: modif_acceso
					{
					pushFollow(FOLLOW_modif_acceso_in_attribute77);
					modif_acceso();
					state._fsp--;

					}
					break;

			}

			pushFollow(FOLLOW_tipo_in_attribute80);
			tipo();
			state._fsp--;

			id1=(Token)match(input,ID,FOLLOW_ID_in_attribute84); 
			declararVar((id1!=null?id1.getText():null));
			// gramatica.g:40:13: ( COMMA id2= ID )*
			loop5:
			while (true) {
				int alt5=2;
				int LA5_0 = input.LA(1);
				if ( (LA5_0==COMMA) ) {
					alt5=1;
				}

				switch (alt5) {
				case 1 :
					// gramatica.g:40:14: COMMA id2= ID
					{
					match(input,COMMA,FOLLOW_COMMA_in_attribute102); 
					id2=(Token)match(input,ID,FOLLOW_ID_in_attribute106); 
					declararVar((id2!=null?id2.getText():null));
					}
					break;

				default :
					break loop5;
				}
			}

			match(input,SEMICOLON,FOLLOW_SEMICOLON_in_attribute112); 
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "attribute"



	// $ANTLR start "method"
	// gramatica.g:42:1: method : ( modif_acceso )? tipo ID '(' ( decl_args )? ')' '{' ( sentence )* '}' ;
	public final void method() throws RecognitionException {
		try {
			// gramatica.g:42:10: ( ( modif_acceso )? tipo ID '(' ( decl_args )? ')' '{' ( sentence )* '}' )
			// gramatica.g:42:13: ( modif_acceso )? tipo ID '(' ( decl_args )? ')' '{' ( sentence )* '}'
			{
			// gramatica.g:42:13: ( modif_acceso )?
			int alt6=2;
			int LA6_0 = input.LA(1);
			if ( ((LA6_0 >= PRIVATE && LA6_0 <= PUBLIC)) ) {
				alt6=1;
			}
			switch (alt6) {
				case 1 :
					// gramatica.g:42:13: modif_acceso
					{
					pushFollow(FOLLOW_modif_acceso_in_method124);
					modif_acceso();
					state._fsp--;

					}
					break;

			}

			pushFollow(FOLLOW_tipo_in_method127);
			tipo();
			state._fsp--;

			match(input,ID,FOLLOW_ID_in_method129); 
			BTA_Table.clear(); logResultados.clear();
			match(input,18,FOLLOW_18_in_method148); 
			// gramatica.g:43:19: ( decl_args )?
			int alt7=2;
			int LA7_0 = input.LA(1);
			if ( (LA7_0==DOUBLE||LA7_0==INT||LA7_0==VOID) ) {
				alt7=1;
			}
			switch (alt7) {
				case 1 :
					// gramatica.g:43:19: decl_args
					{
					pushFollow(FOLLOW_decl_args_in_method150);
					decl_args();
					state._fsp--;

					}
					break;

			}

			match(input,19,FOLLOW_19_in_method154); 
			match(input,31,FOLLOW_31_in_method156); 
			// gramatica.g:43:39: ( sentence )*
			loop8:
			while (true) {
				int alt8=2;
				int LA8_0 = input.LA(1);
				if ( ((LA8_0 >= DOUBLE && LA8_0 <= INT)||LA8_0==VOID||LA8_0==28||LA8_0==30) ) {
					alt8=1;
				}

				switch (alt8) {
				case 1 :
					// gramatica.g:43:39: sentence
					{
					pushFollow(FOLLOW_sentence_in_method158);
					sentence();
					state._fsp--;

					}
					break;

				default :
					break loop8;
				}
			}

			match(input,32,FOLLOW_32_in_method161); 
			 imprimirResumen(); 
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "method"



	// $ANTLR start "decl_args"
	// gramatica.g:45:1: decl_args : tipo id1= ID ( COMMA tipo id2= ID )* ;
	public final void decl_args() throws RecognitionException {
		Token id1=null;
		Token id2=null;

		try {
			// gramatica.g:45:15: ( tipo id1= ID ( COMMA tipo id2= ID )* )
			// gramatica.g:45:17: tipo id1= ID ( COMMA tipo id2= ID )*
			{
			pushFollow(FOLLOW_tipo_in_decl_args177);
			tipo();
			state._fsp--;

			id1=(Token)match(input,ID,FOLLOW_ID_in_decl_args181); 
			BTA_Table.put((id1!=null?id1.getText():null), 2);
			// gramatica.g:46:17: ( COMMA tipo id2= ID )*
			loop9:
			while (true) {
				int alt9=2;
				int LA9_0 = input.LA(1);
				if ( (LA9_0==COMMA) ) {
					alt9=1;
				}

				switch (alt9) {
				case 1 :
					// gramatica.g:46:18: COMMA tipo id2= ID
					{
					match(input,COMMA,FOLLOW_COMMA_in_decl_args203); 
					pushFollow(FOLLOW_tipo_in_decl_args205);
					tipo();
					state._fsp--;

					id2=(Token)match(input,ID,FOLLOW_ID_in_decl_args209); 
					BTA_Table.put((id2!=null?id2.getText():null), 2);
					}
					break;

				default :
					break loop9;
				}
			}

			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "decl_args"



	// $ANTLR start "declVar_local"
	// gramatica.g:48:1: declVar_local : tipo id1= ID ( COMMA id2= ID )* SEMICOLON ;
	public final void declVar_local() throws RecognitionException {
		Token id1=null;
		Token id2=null;

		try {
			// gramatica.g:48:15: ( tipo id1= ID ( COMMA id2= ID )* SEMICOLON )
			// gramatica.g:48:17: tipo id1= ID ( COMMA id2= ID )* SEMICOLON
			{
			pushFollow(FOLLOW_tipo_in_declVar_local222);
			tipo();
			state._fsp--;

			id1=(Token)match(input,ID,FOLLOW_ID_in_declVar_local226); 
			declararVar((id1!=null?id1.getText():null));
			// gramatica.g:49:19: ( COMMA id2= ID )*
			loop10:
			while (true) {
				int alt10=2;
				int LA10_0 = input.LA(1);
				if ( (LA10_0==COMMA) ) {
					alt10=1;
				}

				switch (alt10) {
				case 1 :
					// gramatica.g:49:21: COMMA id2= ID
					{
					match(input,COMMA,FOLLOW_COMMA_in_declVar_local250); 
					id2=(Token)match(input,ID,FOLLOW_ID_in_declVar_local254); 
					declararVar((id2!=null?id2.getText():null));
					}
					break;

				default :
					break loop10;
				}
			}

			match(input,SEMICOLON,FOLLOW_SEMICOLON_in_declVar_local280); 
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "declVar_local"



	// $ANTLR start "modif_acceso"
	// gramatica.g:52:1: modif_acceso : ( PUBLIC | PRIVATE | PROTECTED );
	public final void modif_acceso() throws RecognitionException {
		try {
			// gramatica.g:52:13: ( PUBLIC | PRIVATE | PROTECTED )
			// gramatica.g:
			{
			if ( (input.LA(1) >= PRIVATE && input.LA(1) <= PUBLIC) ) {
				input.consume();
				state.errorRecovery=false;
			}
			else {
				MismatchedSetException mse = new MismatchedSetException(null,input);
				throw mse;
			}
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "modif_acceso"



	// $ANTLR start "tipo"
	// gramatica.g:53:1: tipo : ( INT | DOUBLE | VOID );
	public final void tipo() throws RecognitionException {
		try {
			// gramatica.g:53:13: ( INT | DOUBLE | VOID )
			// gramatica.g:
			{
			if ( input.LA(1)==DOUBLE||input.LA(1)==INT||input.LA(1)==VOID ) {
				input.consume();
				state.errorRecovery=false;
			}
			else {
				MismatchedSetException mse = new MismatchedSetException(null,input);
				throw mse;
			}
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "tipo"



	// $ANTLR start "sentence"
	// gramatica.g:55:1: sentence : ( assignment | declVar_local | if_stat | while_stat );
	public final void sentence() throws RecognitionException {
		try {
			// gramatica.g:55:13: ( assignment | declVar_local | if_stat | while_stat )
			int alt11=4;
			switch ( input.LA(1) ) {
			case ID:
				{
				alt11=1;
				}
				break;
			case DOUBLE:
			case INT:
			case VOID:
				{
				alt11=2;
				}
				break;
			case 28:
				{
				alt11=3;
				}
				break;
			case 30:
				{
				alt11=4;
				}
				break;
			default:
				NoViableAltException nvae =
					new NoViableAltException("", 11, 0, input);
				throw nvae;
			}
			switch (alt11) {
				case 1 :
					// gramatica.g:55:16: assignment
					{
					pushFollow(FOLLOW_assignment_in_sentence332);
					assignment();
					state._fsp--;

					}
					break;
				case 2 :
					// gramatica.g:55:30: declVar_local
					{
					pushFollow(FOLLOW_declVar_local_in_sentence337);
					declVar_local();
					state._fsp--;

					}
					break;
				case 3 :
					// gramatica.g:55:46: if_stat
					{
					pushFollow(FOLLOW_if_stat_in_sentence341);
					if_stat();
					state._fsp--;

					}
					break;
				case 4 :
					// gramatica.g:55:56: while_stat
					{
					pushFollow(FOLLOW_while_stat_in_sentence345);
					while_stat();
					state._fsp--;

					}
					break;

			}
		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "sentence"



	// $ANTLR start "if_stat"
	// gramatica.g:57:1: if_stat : 'if' '(' expr ')' '{' ( sentence )* '}' ;
	public final void if_stat() throws RecognitionException {
		try {
			// gramatica.g:57:13: ( 'if' '(' expr ')' '{' ( sentence )* '}' )
			// gramatica.g:57:15: 'if' '(' expr ')' '{' ( sentence )* '}'
			{
			match(input,28,FOLLOW_28_in_if_stat358); 
			match(input,18,FOLLOW_18_in_if_stat360); 
			pushFollow(FOLLOW_expr_in_if_stat362);
			expr();
			state._fsp--;

			match(input,19,FOLLOW_19_in_if_stat364); 
			match(input,31,FOLLOW_31_in_if_stat366); 
			// gramatica.g:57:37: ( sentence )*
			loop12:
			while (true) {
				int alt12=2;
				int LA12_0 = input.LA(1);
				if ( ((LA12_0 >= DOUBLE && LA12_0 <= INT)||LA12_0==VOID||LA12_0==28||LA12_0==30) ) {
					alt12=1;
				}

				switch (alt12) {
				case 1 :
					// gramatica.g:57:37: sentence
					{
					pushFollow(FOLLOW_sentence_in_if_stat368);
					sentence();
					state._fsp--;

					}
					break;

				default :
					break loop12;
				}
			}

			match(input,32,FOLLOW_32_in_if_stat371); 
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "if_stat"



	// $ANTLR start "while_stat"
	// gramatica.g:58:1: while_stat : 'while' '(' expr ')' '{' ( sentence )* '}' ;
	public final void while_stat() throws RecognitionException {
		try {
			// gramatica.g:58:13: ( 'while' '(' expr ')' '{' ( sentence )* '}' )
			// gramatica.g:58:15: 'while' '(' expr ')' '{' ( sentence )* '}'
			{
			match(input,30,FOLLOW_30_in_while_stat380); 
			match(input,18,FOLLOW_18_in_while_stat382); 
			pushFollow(FOLLOW_expr_in_while_stat384);
			expr();
			state._fsp--;

			match(input,19,FOLLOW_19_in_while_stat386); 
			match(input,31,FOLLOW_31_in_while_stat388); 
			// gramatica.g:58:40: ( sentence )*
			loop13:
			while (true) {
				int alt13=2;
				int LA13_0 = input.LA(1);
				if ( ((LA13_0 >= DOUBLE && LA13_0 <= INT)||LA13_0==VOID||LA13_0==28||LA13_0==30) ) {
					alt13=1;
				}

				switch (alt13) {
				case 1 :
					// gramatica.g:58:40: sentence
					{
					pushFollow(FOLLOW_sentence_in_while_stat390);
					sentence();
					state._fsp--;

					}
					break;

				default :
					break loop13;
				}
			}

			match(input,32,FOLLOW_32_in_while_stat393); 
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "while_stat"



	// $ANTLR start "assignment"
	// gramatica.g:60:1: assignment : ID '=' expr SEMICOLON ;
	public final void assignment() throws RecognitionException {
		Token ID2=null;
		int expr1 =0;

		try {
			// gramatica.g:60:12: ( ID '=' expr SEMICOLON )
			// gramatica.g:60:14: ID '=' expr SEMICOLON
			{
			ID2=(Token)match(input,ID,FOLLOW_ID_in_assignment402); 
			match(input,25,FOLLOW_25_in_assignment404); 
			pushFollow(FOLLOW_expr_in_assignment406);
			expr1=expr();
			state._fsp--;

			  
			                 int estado = expr1;
			                 BTA_Table.put((ID2!=null?ID2.getText():null), estado);
			                 String tipoBTA = (estado == 1) ? "Estática" : "Dinámica";
			                 logResultados.add("Línea " + (ID2!=null?ID2.getLine():0) + " -> Asignación a '" + (ID2!=null?ID2.getText():null) + "' evaluada como: " + tipoBTA);
			              
			match(input,SEMICOLON,FOLLOW_SEMICOLON_in_assignment439); 
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "assignment"



	// $ANTLR start "expr"
	// gramatica.g:69:1: expr returns [int btaVal] : m1= addExpr ( ( '>' | '<' | '==' | '!=' ) m2= addExpr )* ;
	public final int expr() throws RecognitionException {
		int btaVal = 0;


		int m1 =0;
		int m2 =0;

		try {
			// gramatica.g:69:27: (m1= addExpr ( ( '>' | '<' | '==' | '!=' ) m2= addExpr )* )
			// gramatica.g:70:19: m1= addExpr ( ( '>' | '<' | '==' | '!=' ) m2= addExpr )*
			{
			pushFollow(FOLLOW_addExpr_in_expr475);
			m1=addExpr();
			state._fsp--;

			btaVal = m1;
			// gramatica.g:71:20: ( ( '>' | '<' | '==' | '!=' ) m2= addExpr )*
			loop14:
			while (true) {
				int alt14=2;
				int LA14_0 = input.LA(1);
				if ( (LA14_0==17||LA14_0==24||(LA14_0 >= 26 && LA14_0 <= 27)) ) {
					alt14=1;
				}

				switch (alt14) {
				case 1 :
					// gramatica.g:71:22: ( '>' | '<' | '==' | '!=' ) m2= addExpr
					{
					if ( input.LA(1)==17||input.LA(1)==24||(input.LA(1) >= 26 && input.LA(1) <= 27) ) {
						input.consume();
						state.errorRecovery=false;
					}
					else {
						MismatchedSetException mse = new MismatchedSetException(null,input);
						throw mse;
					}
					pushFollow(FOLLOW_addExpr_in_expr514);
					m2=addExpr();
					state._fsp--;

					 if(btaVal == 2 || m2 == 2) { btaVal = 2; } 
					}
					break;

				default :
					break loop14;
				}
			}

			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
		return btaVal;
	}
	// $ANTLR end "expr"



	// $ANTLR start "addExpr"
	// gramatica.g:75:1: addExpr returns [int btaAdd] : m1= multExpr ( ( '+' | '-' ) m2= multExpr )* ;
	public final int addExpr() throws RecognitionException {
		int btaAdd = 0;


		int m1 =0;
		int m2 =0;

		try {
			// gramatica.g:75:30: (m1= multExpr ( ( '+' | '-' ) m2= multExpr )* )
			// gramatica.g:76:19: m1= multExpr ( ( '+' | '-' ) m2= multExpr )*
			{
			pushFollow(FOLLOW_multExpr_in_addExpr596);
			m1=multExpr();
			state._fsp--;

			btaAdd = m1;
			// gramatica.g:77:20: ( ( '+' | '-' ) m2= multExpr )*
			loop15:
			while (true) {
				int alt15=2;
				int LA15_0 = input.LA(1);
				if ( ((LA15_0 >= 21 && LA15_0 <= 22)) ) {
					alt15=1;
				}

				switch (alt15) {
				case 1 :
					// gramatica.g:77:22: ( '+' | '-' ) m2= multExpr
					{
					if ( (input.LA(1) >= 21 && input.LA(1) <= 22) ) {
						input.consume();
						state.errorRecovery=false;
					}
					else {
						MismatchedSetException mse = new MismatchedSetException(null,input);
						throw mse;
					}
					pushFollow(FOLLOW_multExpr_in_addExpr631);
					m2=multExpr();
					state._fsp--;

					 if(btaAdd == 2 || m2 == 2) { btaAdd = 2; } 
					}
					break;

				default :
					break loop15;
				}
			}

			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
		return btaAdd;
	}
	// $ANTLR end "addExpr"



	// $ANTLR start "multExpr"
	// gramatica.g:81:1: multExpr returns [int btaMul] : a1= atom ( ( '*' | '/' ) a2= atom )* ;
	public final int multExpr() throws RecognitionException {
		int btaMul = 0;


		int a1 =0;
		int a2 =0;

		try {
			// gramatica.g:81:32: (a1= atom ( ( '*' | '/' ) a2= atom )* )
			// gramatica.g:82:18: a1= atom ( ( '*' | '/' ) a2= atom )*
			{
			pushFollow(FOLLOW_atom_in_multExpr712);
			a1=atom();
			state._fsp--;

			btaMul = a1;
			// gramatica.g:83:18: ( ( '*' | '/' ) a2= atom )*
			loop16:
			while (true) {
				int alt16=2;
				int LA16_0 = input.LA(1);
				if ( (LA16_0==20||LA16_0==23) ) {
					alt16=1;
				}

				switch (alt16) {
				case 1 :
					// gramatica.g:83:20: ( '*' | '/' ) a2= atom
					{
					if ( input.LA(1)==20||input.LA(1)==23 ) {
						input.consume();
						state.errorRecovery=false;
					}
					else {
						MismatchedSetException mse = new MismatchedSetException(null,input);
						throw mse;
					}
					pushFollow(FOLLOW_atom_in_multExpr743);
					a2=atom();
					state._fsp--;

					 if(btaMul == 2 || a2 == 2) { btaMul = 2; } 
					}
					break;

				default :
					break loop16;
				}
			}

			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
		return btaMul;
	}
	// $ANTLR end "multExpr"



	// $ANTLR start "atom"
	// gramatica.g:87:1: atom returns [int btaAt] : ( ID | CINT | CDOUBLE | 'read()' | '(' expr ')' );
	public final int atom() throws RecognitionException {
		int btaAt = 0;


		Token ID3=null;
		int expr4 =0;

		try {
			// gramatica.g:87:26: ( ID | CINT | CDOUBLE | 'read()' | '(' expr ')' )
			int alt17=5;
			switch ( input.LA(1) ) {
			case ID:
				{
				alt17=1;
				}
				break;
			case CINT:
				{
				alt17=2;
				}
				break;
			case CDOUBLE:
				{
				alt17=3;
				}
				break;
			case 29:
				{
				alt17=4;
				}
				break;
			case 18:
				{
				alt17=5;
				}
				break;
			default:
				NoViableAltException nvae =
					new NoViableAltException("", 17, 0, input);
				throw nvae;
			}
			switch (alt17) {
				case 1 :
					// gramatica.g:88:19: ID
					{
					ID3=(Token)match(input,ID,FOLLOW_ID_in_atom824); 
					 btaAt = obtenerEstado((ID3!=null?ID3.getText():null)); 
					}
					break;
				case 2 :
					// gramatica.g:89:19: CINT
					{
					match(input,CINT,FOLLOW_CINT_in_atom854); 
					 btaAt = 1; 
					}
					break;
				case 3 :
					// gramatica.g:90:19: CDOUBLE
					{
					match(input,CDOUBLE,FOLLOW_CDOUBLE_in_atom883); 
					 btaAt = 1; 
					}
					break;
				case 4 :
					// gramatica.g:91:19: 'read()'
					{
					match(input,29,FOLLOW_29_in_atom909); 
					 btaAt = 2; 
					}
					break;
				case 5 :
					// gramatica.g:92:19: '(' expr ')'
					{
					match(input,18,FOLLOW_18_in_atom934); 
					pushFollow(FOLLOW_expr_in_atom936);
					expr4=expr();
					state._fsp--;

					match(input,19,FOLLOW_19_in_atom938); 
					 btaAt = expr4; 
					}
					break;

			}
		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
		return btaAt;
	}
	// $ANTLR end "atom"

	// Delegated rules



	public static final BitSet FOLLOW_clase_in_program22 = new BitSet(new long[]{0x0000000000003802L});
	public static final BitSet FOLLOW_modif_acceso_in_clase39 = new BitSet(new long[]{0x0000000000000040L});
	public static final BitSet FOLLOW_CLASS_in_clase41 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_clase43 = new BitSet(new long[]{0x0000000080000000L});
	public static final BitSet FOLLOW_31_in_clase45 = new BitSet(new long[]{0x000000010000BD00L});
	public static final BitSet FOLLOW_member_in_clase47 = new BitSet(new long[]{0x000000010000BD00L});
	public static final BitSet FOLLOW_32_in_clase50 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_method_in_member64 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_attribute_in_member68 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_modif_acceso_in_attribute77 = new BitSet(new long[]{0x0000000000008500L});
	public static final BitSet FOLLOW_tipo_in_attribute80 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_attribute84 = new BitSet(new long[]{0x0000000000004080L});
	public static final BitSet FOLLOW_COMMA_in_attribute102 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_attribute106 = new BitSet(new long[]{0x0000000000004080L});
	public static final BitSet FOLLOW_SEMICOLON_in_attribute112 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_modif_acceso_in_method124 = new BitSet(new long[]{0x0000000000008500L});
	public static final BitSet FOLLOW_tipo_in_method127 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_method129 = new BitSet(new long[]{0x0000000000040000L});
	public static final BitSet FOLLOW_18_in_method148 = new BitSet(new long[]{0x0000000000088500L});
	public static final BitSet FOLLOW_decl_args_in_method150 = new BitSet(new long[]{0x0000000000080000L});
	public static final BitSet FOLLOW_19_in_method154 = new BitSet(new long[]{0x0000000080000000L});
	public static final BitSet FOLLOW_31_in_method156 = new BitSet(new long[]{0x0000000150008700L});
	public static final BitSet FOLLOW_sentence_in_method158 = new BitSet(new long[]{0x0000000150008700L});
	public static final BitSet FOLLOW_32_in_method161 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_tipo_in_decl_args177 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_decl_args181 = new BitSet(new long[]{0x0000000000000082L});
	public static final BitSet FOLLOW_COMMA_in_decl_args203 = new BitSet(new long[]{0x0000000000008500L});
	public static final BitSet FOLLOW_tipo_in_decl_args205 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_decl_args209 = new BitSet(new long[]{0x0000000000000082L});
	public static final BitSet FOLLOW_tipo_in_declVar_local222 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_declVar_local226 = new BitSet(new long[]{0x0000000000004080L});
	public static final BitSet FOLLOW_COMMA_in_declVar_local250 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_ID_in_declVar_local254 = new BitSet(new long[]{0x0000000000004080L});
	public static final BitSet FOLLOW_SEMICOLON_in_declVar_local280 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_assignment_in_sentence332 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_declVar_local_in_sentence337 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_if_stat_in_sentence341 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_while_stat_in_sentence345 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_28_in_if_stat358 = new BitSet(new long[]{0x0000000000040000L});
	public static final BitSet FOLLOW_18_in_if_stat360 = new BitSet(new long[]{0x0000000020040230L});
	public static final BitSet FOLLOW_expr_in_if_stat362 = new BitSet(new long[]{0x0000000000080000L});
	public static final BitSet FOLLOW_19_in_if_stat364 = new BitSet(new long[]{0x0000000080000000L});
	public static final BitSet FOLLOW_31_in_if_stat366 = new BitSet(new long[]{0x0000000150008700L});
	public static final BitSet FOLLOW_sentence_in_if_stat368 = new BitSet(new long[]{0x0000000150008700L});
	public static final BitSet FOLLOW_32_in_if_stat371 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_30_in_while_stat380 = new BitSet(new long[]{0x0000000000040000L});
	public static final BitSet FOLLOW_18_in_while_stat382 = new BitSet(new long[]{0x0000000020040230L});
	public static final BitSet FOLLOW_expr_in_while_stat384 = new BitSet(new long[]{0x0000000000080000L});
	public static final BitSet FOLLOW_19_in_while_stat386 = new BitSet(new long[]{0x0000000080000000L});
	public static final BitSet FOLLOW_31_in_while_stat388 = new BitSet(new long[]{0x0000000150008700L});
	public static final BitSet FOLLOW_sentence_in_while_stat390 = new BitSet(new long[]{0x0000000150008700L});
	public static final BitSet FOLLOW_32_in_while_stat393 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_ID_in_assignment402 = new BitSet(new long[]{0x0000000002000000L});
	public static final BitSet FOLLOW_25_in_assignment404 = new BitSet(new long[]{0x0000000020040230L});
	public static final BitSet FOLLOW_expr_in_assignment406 = new BitSet(new long[]{0x0000000000004000L});
	public static final BitSet FOLLOW_SEMICOLON_in_assignment439 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_addExpr_in_expr475 = new BitSet(new long[]{0x000000000D020002L});
	public static final BitSet FOLLOW_set_in_expr501 = new BitSet(new long[]{0x0000000020040230L});
	public static final BitSet FOLLOW_addExpr_in_expr514 = new BitSet(new long[]{0x000000000D020002L});
	public static final BitSet FOLLOW_multExpr_in_addExpr596 = new BitSet(new long[]{0x0000000000600002L});
	public static final BitSet FOLLOW_set_in_addExpr622 = new BitSet(new long[]{0x0000000020040230L});
	public static final BitSet FOLLOW_multExpr_in_addExpr631 = new BitSet(new long[]{0x0000000000600002L});
	public static final BitSet FOLLOW_atom_in_multExpr712 = new BitSet(new long[]{0x0000000000900002L});
	public static final BitSet FOLLOW_set_in_multExpr735 = new BitSet(new long[]{0x0000000020040230L});
	public static final BitSet FOLLOW_atom_in_multExpr743 = new BitSet(new long[]{0x0000000000900002L});
	public static final BitSet FOLLOW_ID_in_atom824 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_CINT_in_atom854 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_CDOUBLE_in_atom883 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_29_in_atom909 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_18_in_atom934 = new BitSet(new long[]{0x0000000020040230L});
	public static final BitSet FOLLOW_expr_in_atom936 = new BitSet(new long[]{0x0000000000080000L});
	public static final BitSet FOLLOW_19_in_atom938 = new BitSet(new long[]{0x0000000000000002L});
}
