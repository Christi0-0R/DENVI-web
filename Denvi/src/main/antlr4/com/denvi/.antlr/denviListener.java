// Generated from c:/Users/Leonardo/Documents/Semestre_8/Automatas_II/Proyecto Denvi/Denvi/src/main/antlr4/com/denvi/denvi.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link denviParser}.
 */
public interface denviListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link denviParser#archivo}.
	 * @param ctx the parse tree
	 */
	void enterArchivo(denviParser.ArchivoContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#archivo}.
	 * @param ctx the parse tree
	 */
	void exitArchivo(denviParser.ArchivoContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#archprin}.
	 * @param ctx the parse tree
	 */
	void enterArchprin(denviParser.ArchprinContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#archprin}.
	 * @param ctx the parse tree
	 */
	void exitArchprin(denviParser.ArchprinContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#archclase}.
	 * @param ctx the parse tree
	 */
	void enterArchclase(denviParser.ArchclaseContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#archclase}.
	 * @param ctx the parse tree
	 */
	void exitArchclase(denviParser.ArchclaseContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#importar}.
	 * @param ctx the parse tree
	 */
	void enterImportar(denviParser.ImportarContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#importar}.
	 * @param ctx the parse tree
	 */
	void exitImportar(denviParser.ImportarContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#importext}.
	 * @param ctx the parse tree
	 */
	void enterImportext(denviParser.ImportextContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#importext}.
	 * @param ctx the parse tree
	 */
	void exitImportext(denviParser.ImportextContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#importint}.
	 * @param ctx the parse tree
	 */
	void enterImportint(denviParser.ImportintContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#importint}.
	 * @param ctx the parse tree
	 */
	void exitImportint(denviParser.ImportintContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#clasprin}.
	 * @param ctx the parse tree
	 */
	void enterClasprin(denviParser.ClasprinContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#clasprin}.
	 * @param ctx the parse tree
	 */
	void exitClasprin(denviParser.ClasprinContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProg(denviParser.ProgContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProg(denviParser.ProgContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#escclase}.
	 * @param ctx the parse tree
	 */
	void enterEscclase(denviParser.EscclaseContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#escclase}.
	 * @param ctx the parse tree
	 */
	void exitEscclase(denviParser.EscclaseContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#esccuerpo}.
	 * @param ctx the parse tree
	 */
	void enterEsccuerpo(denviParser.EsccuerpoContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#esccuerpo}.
	 * @param ctx the parse tree
	 */
	void exitEsccuerpo(denviParser.EsccuerpoContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#escmetodo}.
	 * @param ctx the parse tree
	 */
	void enterEscmetodo(denviParser.EscmetodoContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#escmetodo}.
	 * @param ctx the parse tree
	 */
	void exitEscmetodo(denviParser.EscmetodoContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#cuerpometodo}.
	 * @param ctx the parse tree
	 */
	void enterCuerpometodo(denviParser.CuerpometodoContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#cuerpometodo}.
	 * @param ctx the parse tree
	 */
	void exitCuerpometodo(denviParser.CuerpometodoContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#escfuncion}.
	 * @param ctx the parse tree
	 */
	void enterEscfuncion(denviParser.EscfuncionContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#escfuncion}.
	 * @param ctx the parse tree
	 */
	void exitEscfuncion(denviParser.EscfuncionContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#cuerpofuncion}.
	 * @param ctx the parse tree
	 */
	void enterCuerpofuncion(denviParser.CuerpofuncionContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#cuerpofuncion}.
	 * @param ctx the parse tree
	 */
	void exitCuerpofuncion(denviParser.CuerpofuncionContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#escretor}.
	 * @param ctx the parse tree
	 */
	void enterEscretor(denviParser.EscretorContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#escretor}.
	 * @param ctx the parse tree
	 */
	void exitEscretor(denviParser.EscretorContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#parametro}.
	 * @param ctx the parse tree
	 */
	void enterParametro(denviParser.ParametroContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#parametro}.
	 * @param ctx the parse tree
	 */
	void exitParametro(denviParser.ParametroContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#decparam}.
	 * @param ctx the parse tree
	 */
	void enterDecparam(denviParser.DecparamContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#decparam}.
	 * @param ctx the parse tree
	 */
	void exitDecparam(denviParser.DecparamContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#recparam}.
	 * @param ctx the parse tree
	 */
	void enterRecparam(denviParser.RecparamContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#recparam}.
	 * @param ctx the parse tree
	 */
	void exitRecparam(denviParser.RecparamContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#declaobj}.
	 * @param ctx the parse tree
	 */
	void enterDeclaobj(denviParser.DeclaobjContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#declaobj}.
	 * @param ctx the parse tree
	 */
	void exitDeclaobj(denviParser.DeclaobjContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#llamfun}.
	 * @param ctx the parse tree
	 */
	void enterLlamfun(denviParser.LlamfunContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#llamfun}.
	 * @param ctx the parse tree
	 */
	void exitLlamfun(denviParser.LlamfunContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#accmiem}.
	 * @param ctx the parse tree
	 */
	void enterAccmiem(denviParser.AccmiemContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#accmiem}.
	 * @param ctx the parse tree
	 */
	void exitAccmiem(denviParser.AccmiemContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#accmet}.
	 * @param ctx the parse tree
	 */
	void enterAccmet(denviParser.AccmetContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#accmet}.
	 * @param ctx the parse tree
	 */
	void exitAccmet(denviParser.AccmetContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#miembro}.
	 * @param ctx the parse tree
	 */
	void enterMiembro(denviParser.MiembroContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#miembro}.
	 * @param ctx the parse tree
	 */
	void exitMiembro(denviParser.MiembroContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#llamada}.
	 * @param ctx the parse tree
	 */
	void enterLlamada(denviParser.LlamadaContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#llamada}.
	 * @param ctx the parse tree
	 */
	void exitLlamada(denviParser.LlamadaContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#linin}.
	 * @param ctx the parse tree
	 */
	void enterLinin(denviParser.LininContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#linin}.
	 * @param ctx the parse tree
	 */
	void exitLinin(denviParser.LininContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#lincod}.
	 * @param ctx the parse tree
	 */
	void enterLincod(denviParser.LincodContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#lincod}.
	 * @param ctx the parse tree
	 */
	void exitLincod(denviParser.LincodContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DeclaracionSimple}
	 * labeled alternative in {@link denviParser#declaracion}.
	 * @param ctx the parse tree
	 */
	void enterDeclaracionSimple(denviParser.DeclaracionSimpleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DeclaracionSimple}
	 * labeled alternative in {@link denviParser#declaracion}.
	 * @param ctx the parse tree
	 */
	void exitDeclaracionSimple(denviParser.DeclaracionSimpleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DeclaracionAsig}
	 * labeled alternative in {@link denviParser#declaracion}.
	 * @param ctx the parse tree
	 */
	void enterDeclaracionAsig(denviParser.DeclaracionAsigContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DeclaracionAsig}
	 * labeled alternative in {@link denviParser#declaracion}.
	 * @param ctx the parse tree
	 */
	void exitDeclaracionAsig(denviParser.DeclaracionAsigContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AsigVar}
	 * labeled alternative in {@link denviParser#asignacion}.
	 * @param ctx the parse tree
	 */
	void enterAsigVar(denviParser.AsigVarContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AsigVar}
	 * labeled alternative in {@link denviParser#asignacion}.
	 * @param ctx the parse tree
	 */
	void exitAsigVar(denviParser.AsigVarContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AsigMiembro}
	 * labeled alternative in {@link denviParser#asignacion}.
	 * @param ctx the parse tree
	 */
	void enterAsigMiembro(denviParser.AsigMiembroContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AsigMiembro}
	 * labeled alternative in {@link denviParser#asignacion}.
	 * @param ctx the parse tree
	 */
	void exitAsigMiembro(denviParser.AsigMiembroContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#decla_glob}.
	 * @param ctx the parse tree
	 */
	void enterDecla_glob(denviParser.Decla_globContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#decla_glob}.
	 * @param ctx the parse tree
	 */
	void exitDecla_glob(denviParser.Decla_globContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#asig_glob}.
	 * @param ctx the parse tree
	 */
	void enterAsig_glob(denviParser.Asig_globContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#asig_glob}.
	 * @param ctx the parse tree
	 */
	void exitAsig_glob(denviParser.Asig_globContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#constante}.
	 * @param ctx the parse tree
	 */
	void enterConstante(denviParser.ConstanteContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#constante}.
	 * @param ctx the parse tree
	 */
	void exitConstante(denviParser.ConstanteContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#tipo}.
	 * @param ctx the parse tree
	 */
	void enterTipo(denviParser.TipoContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#tipo}.
	 * @param ctx the parse tree
	 */
	void exitTipo(denviParser.TipoContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#valor}.
	 * @param ctx the parse tree
	 */
	void enterValor(denviParser.ValorContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#valor}.
	 * @param ctx the parse tree
	 */
	void exitValor(denviParser.ValorContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#dato}.
	 * @param ctx the parse tree
	 */
	void enterDato(denviParser.DatoContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#dato}.
	 * @param ctx the parse tree
	 */
	void exitDato(denviParser.DatoContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#decar}.
	 * @param ctx the parse tree
	 */
	void enterDecar(denviParser.DecarContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#decar}.
	 * @param ctx the parse tree
	 */
	void exitDecar(denviParser.DecarContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#arreglo}.
	 * @param ctx the parse tree
	 */
	void enterArreglo(denviParser.ArregloContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#arreglo}.
	 * @param ctx the parse tree
	 */
	void exitArreglo(denviParser.ArregloContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#cont_arr}.
	 * @param ctx the parse tree
	 */
	void enterCont_arr(denviParser.Cont_arrContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#cont_arr}.
	 * @param ctx the parse tree
	 */
	void exitCont_arr(denviParser.Cont_arrContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#declt}.
	 * @param ctx the parse tree
	 */
	void enterDeclt(denviParser.DecltContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#declt}.
	 * @param ctx the parse tree
	 */
	void exitDeclt(denviParser.DecltContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#lista}.
	 * @param ctx the parse tree
	 */
	void enterLista(denviParser.ListaContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#lista}.
	 * @param ctx the parse tree
	 */
	void exitLista(denviParser.ListaContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#contev}.
	 * @param ctx the parse tree
	 */
	void enterContev(denviParser.ContevContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#contev}.
	 * @param ctx the parse tree
	 */
	void exitContev(denviParser.ContevContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#contevalt}.
	 * @param ctx the parse tree
	 */
	void enterContevalt(denviParser.ContevaltContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#contevalt}.
	 * @param ctx the parse tree
	 */
	void exitContevalt(denviParser.ContevaltContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#contrep}.
	 * @param ctx the parse tree
	 */
	void enterContrep(denviParser.ContrepContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#contrep}.
	 * @param ctx the parse tree
	 */
	void exitContrep(denviParser.ContrepContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#cuerpo}.
	 * @param ctx the parse tree
	 */
	void enterCuerpo(denviParser.CuerpoContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#cuerpo}.
	 * @param ctx the parse tree
	 */
	void exitCuerpo(denviParser.CuerpoContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#contcon}.
	 * @param ctx the parse tree
	 */
	void enterContcon(denviParser.ContconContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#contcon}.
	 * @param ctx the parse tree
	 */
	void exitContcon(denviParser.ContconContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#cuerpoev}.
	 * @param ctx the parse tree
	 */
	void enterCuerpoev(denviParser.CuerpoevContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#cuerpoev}.
	 * @param ctx the parse tree
	 */
	void exitCuerpoev(denviParser.CuerpoevContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#cuerpoevalt}.
	 * @param ctx the parse tree
	 */
	void enterCuerpoevalt(denviParser.CuerpoevaltContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#cuerpoevalt}.
	 * @param ctx the parse tree
	 */
	void exitCuerpoevalt(denviParser.CuerpoevaltContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#cuerpoalt}.
	 * @param ctx the parse tree
	 */
	void enterCuerpoalt(denviParser.CuerpoaltContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#cuerpoalt}.
	 * @param ctx the parse tree
	 */
	void exitCuerpoalt(denviParser.CuerpoaltContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#cuerporep}.
	 * @param ctx the parse tree
	 */
	void enterCuerporep(denviParser.CuerporepContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#cuerporep}.
	 * @param ctx the parse tree
	 */
	void exitCuerporep(denviParser.CuerporepContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#cuerposuceso}.
	 * @param ctx the parse tree
	 */
	void enterCuerposuceso(denviParser.CuerposucesoContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#cuerposuceso}.
	 * @param ctx the parse tree
	 */
	void exitCuerposuceso(denviParser.CuerposucesoContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#escond}.
	 * @param ctx the parse tree
	 */
	void enterEscond(denviParser.EscondContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#escond}.
	 * @param ctx the parse tree
	 */
	void exitEscond(denviParser.EscondContext ctx);
	/**
	 * Enter a parse tree produced by the {@code RepDeclaracion}
	 * labeled alternative in {@link denviParser#esrep}.
	 * @param ctx the parse tree
	 */
	void enterRepDeclaracion(denviParser.RepDeclaracionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code RepDeclaracion}
	 * labeled alternative in {@link denviParser#esrep}.
	 * @param ctx the parse tree
	 */
	void exitRepDeclaracion(denviParser.RepDeclaracionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code RepAsignacion}
	 * labeled alternative in {@link denviParser#esrep}.
	 * @param ctx the parse tree
	 */
	void enterRepAsignacion(denviParser.RepAsignacionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code RepAsignacion}
	 * labeled alternative in {@link denviParser#esrep}.
	 * @param ctx the parse tree
	 */
	void exitRepAsignacion(denviParser.RepAsignacionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AutoIncSimple}
	 * labeled alternative in {@link denviParser#autoinc}.
	 * @param ctx the parse tree
	 */
	void enterAutoIncSimple(denviParser.AutoIncSimpleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AutoIncSimple}
	 * labeled alternative in {@link denviParser#autoinc}.
	 * @param ctx the parse tree
	 */
	void exitAutoIncSimple(denviParser.AutoIncSimpleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AutoIncPaso}
	 * labeled alternative in {@link denviParser#autoinc}.
	 * @param ctx the parse tree
	 */
	void enterAutoIncPaso(denviParser.AutoIncPasoContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AutoIncPaso}
	 * labeled alternative in {@link denviParser#autoinc}.
	 * @param ctx the parse tree
	 */
	void exitAutoIncPaso(denviParser.AutoIncPasoContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#incre}.
	 * @param ctx the parse tree
	 */
	void enterIncre(denviParser.IncreContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#incre}.
	 * @param ctx the parse tree
	 */
	void exitIncre(denviParser.IncreContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#increesp}.
	 * @param ctx the parse tree
	 */
	void enterIncreesp(denviParser.IncreespContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#increesp}.
	 * @param ctx the parse tree
	 */
	void exitIncreesp(denviParser.IncreespContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#paso}.
	 * @param ctx the parse tree
	 */
	void enterPaso(denviParser.PasoContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#paso}.
	 * @param ctx the parse tree
	 */
	void exitPaso(denviParser.PasoContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#impcons}.
	 * @param ctx the parse tree
	 */
	void enterImpcons(denviParser.ImpconsContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#impcons}.
	 * @param ctx the parse tree
	 */
	void exitImpcons(denviParser.ImpconsContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#impconssl}.
	 * @param ctx the parse tree
	 */
	void enterImpconssl(denviParser.ImpconsslContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#impconssl}.
	 * @param ctx the parse tree
	 */
	void exitImpconssl(denviParser.ImpconsslContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#imprimible}.
	 * @param ctx the parse tree
	 */
	void enterImprimible(denviParser.ImprimibleContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#imprimible}.
	 * @param ctx the parse tree
	 */
	void exitImprimible(denviParser.ImprimibleContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#obtdatos}.
	 * @param ctx the parse tree
	 */
	void enterObtdatos(denviParser.ObtdatosContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#obtdatos}.
	 * @param ctx the parse tree
	 */
	void exitObtdatos(denviParser.ObtdatosContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#escsuceso}.
	 * @param ctx the parse tree
	 */
	void enterEscsuceso(denviParser.EscsucesoContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#escsuceso}.
	 * @param ctx the parse tree
	 */
	void exitEscsuceso(denviParser.EscsucesoContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#escnivel}.
	 * @param ctx the parse tree
	 */
	void enterEscnivel(denviParser.EscnivelContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#escnivel}.
	 * @param ctx the parse tree
	 */
	void exitEscnivel(denviParser.EscnivelContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#propiedades}.
	 * @param ctx the parse tree
	 */
	void enterPropiedades(denviParser.PropiedadesContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#propiedades}.
	 * @param ctx the parse tree
	 */
	void exitPropiedades(denviParser.PropiedadesContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#propiedad}.
	 * @param ctx the parse tree
	 */
	void enterPropiedad(denviParser.PropiedadContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#propiedad}.
	 * @param ctx the parse tree
	 */
	void exitPropiedad(denviParser.PropiedadContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#cuerponivel}.
	 * @param ctx the parse tree
	 */
	void enterCuerponivel(denviParser.CuerponivelContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#cuerponivel}.
	 * @param ctx the parse tree
	 */
	void exitCuerponivel(denviParser.CuerponivelContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#subzona}.
	 * @param ctx the parse tree
	 */
	void enterSubzona(denviParser.SubzonaContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#subzona}.
	 * @param ctx the parse tree
	 */
	void exitSubzona(denviParser.SubzonaContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#enlace}.
	 * @param ctx the parse tree
	 */
	void enterEnlace(denviParser.EnlaceContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#enlace}.
	 * @param ctx the parse tree
	 */
	void exitEnlace(denviParser.EnlaceContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#conexion}.
	 * @param ctx the parse tree
	 */
	void enterConexion(denviParser.ConexionContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#conexion}.
	 * @param ctx the parse tree
	 */
	void exitConexion(denviParser.ConexionContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#destino}.
	 * @param ctx the parse tree
	 */
	void enterDestino(denviParser.DestinoContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#destino}.
	 * @param ctx the parse tree
	 */
	void exitDestino(denviParser.DestinoContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#situar}.
	 * @param ctx the parse tree
	 */
	void enterSituar(denviParser.SituarContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#situar}.
	 * @param ctx the parse tree
	 */
	void exitSituar(denviParser.SituarContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#retirar}.
	 * @param ctx the parse tree
	 */
	void enterRetirar(denviParser.RetirarContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#retirar}.
	 * @param ctx the parse tree
	 */
	void exitRetirar(denviParser.RetirarContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#viajar}.
	 * @param ctx the parse tree
	 */
	void enterViajar(denviParser.ViajarContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#viajar}.
	 * @param ctx the parse tree
	 */
	void exitViajar(denviParser.ViajarContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#expresion}.
	 * @param ctx the parse tree
	 */
	void enterExpresion(denviParser.ExpresionContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#expresion}.
	 * @param ctx the parse tree
	 */
	void exitExpresion(denviParser.ExpresionContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#logor}.
	 * @param ctx the parse tree
	 */
	void enterLogor(denviParser.LogorContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#logor}.
	 * @param ctx the parse tree
	 */
	void exitLogor(denviParser.LogorContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#logand}.
	 * @param ctx the parse tree
	 */
	void enterLogand(denviParser.LogandContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#logand}.
	 * @param ctx the parse tree
	 */
	void exitLogand(denviParser.LogandContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#logig}.
	 * @param ctx the parse tree
	 */
	void enterLogig(denviParser.LogigContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#logig}.
	 * @param ctx the parse tree
	 */
	void exitLogig(denviParser.LogigContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#logrel}.
	 * @param ctx the parse tree
	 */
	void enterLogrel(denviParser.LogrelContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#logrel}.
	 * @param ctx the parse tree
	 */
	void exitLogrel(denviParser.LogrelContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#logar}.
	 * @param ctx the parse tree
	 */
	void enterLogar(denviParser.LogarContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#logar}.
	 * @param ctx the parse tree
	 */
	void exitLogar(denviParser.LogarContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#termino}.
	 * @param ctx the parse tree
	 */
	void enterTermino(denviParser.TerminoContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#termino}.
	 * @param ctx the parse tree
	 */
	void exitTermino(denviParser.TerminoContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#simbun}.
	 * @param ctx the parse tree
	 */
	void enterSimbun(denviParser.SimbunContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#simbun}.
	 * @param ctx the parse tree
	 */
	void exitSimbun(denviParser.SimbunContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#valp}.
	 * @param ctx the parse tree
	 */
	void enterValp(denviParser.ValpContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#valp}.
	 * @param ctx the parse tree
	 */
	void exitValp(denviParser.ValpContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#base}.
	 * @param ctx the parse tree
	 */
	void enterBase(denviParser.BaseContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#base}.
	 * @param ctx the parse tree
	 */
	void exitBase(denviParser.BaseContext ctx);
	/**
	 * Enter a parse tree produced by {@link denviParser#valsimple}.
	 * @param ctx the parse tree
	 */
	void enterValsimple(denviParser.ValsimpleContext ctx);
	/**
	 * Exit a parse tree produced by {@link denviParser#valsimple}.
	 * @param ctx the parse tree
	 */
	void exitValsimple(denviParser.ValsimpleContext ctx);
}