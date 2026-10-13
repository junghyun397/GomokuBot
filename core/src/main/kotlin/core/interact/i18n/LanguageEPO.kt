package core.interact.i18n

import core.assets.UNICODE_INFORMATION
import core.assets.UNICODE_RIGHT
import core.assets.UNICODE_WHITE_FLAG
import core.engine.EngineLevel
import renju.notation.ColorContainer

class LanguageEPO : LanguageENG() {

    override val languageCode = "EPO"

    override val languageName = "\uD83C\uDF10 Esperanto"
    override val languageSuggestion = "Bonvolu uzi la komandon `/lang` `EPO`."

    override fun engineLevel(engine: EngineLevel) = when (engine) {
        EngineLevel.AMOEBA -> "Amebo"
        EngineLevel.APE -> "Simio"
        EngineLevel.BEGINNER -> "Komencanto"
        EngineLevel.MODERATE -> "Meznivelulo"
        EngineLevel.EXPERT -> "Spertulo"
        EngineLevel.GURU -> "Majstro"
        EngineLevel.SAGE -> "Saĝulo"
    }

    override val swapSelectYes = "Jes"
    override val swapSelectNo = "Ne"

    override val branchSelectSwap = "Interŝanĝi"
    override val branchSelectOffer = "Proponi"

    override val ruleSelectRenju = "Renju (Defaŭlta)"
    override val ruleSelectTaraguchi10 = "Taraguchi-10"
    override val ruleSelectSoosyrv8 = "Soosyrv-8"

    override val helpCommand = "helpo"
    override val helpCommandDescription = "Montri helpon."
    override val helpCommandOptionShortcut = "ŝparvojo"
    override val helpCommandOptionShortcutDescription = "Iri rekte al la elektita helppaĝo."
    override val helpCommandOptionAnnouncements = "anoncoj"

    override val settingsCommand = "agordoj"
    override val settingsCommandDescription = "Montri la agordpanelon."

    override val helpAboutEmbedTitle = "GomokuBot / Helpo"
    override fun helpAboutEmbedDescription(platform: String) =
        "Nun ludu **Gomoku** ĉe **$platform** per **GomokuBot**." +
                " ― GomokuBot estas roboto kun artefarita inteligenteco, kiu ebligas ludi Gomoku([Renju](https://www.renju.net/rules/)) ĉe $platform."
    override val helpAboutEmbedDeveloper = "Programisto"
    override val helpAboutEmbedRepository = "Git-deponejo"
    override val helpAboutEmbedVersion = "Versio"
    override val helpAboutEmbedSupport = "Subtenkanalo"
    override val helpAboutEmbedInvite = "Invitligilo"

    override val commandUsageEmbedTitle = "GomokuBot / Komandoj"
    override val commandUsageHelp = "Montri helpon."
    override val commandUsageSettings = "Montri la agordpanelon."
    override val commandUsageRankGlobal = "Montri la ĝeneralan rangliston de GomokuBot de la 1-a ĝis la 10-a loko."
    override val commandUsageRankServer = "Montri la rangliston de ĉi tiu servilo."
    override val commandUsageRankUser = "Montri la rangliston de la kontraŭuloj de la menciita uzanto."
    override val commandUsageReplay = "Montri liston de lastatempe luditaj partioj por reludi."
    override val commandUsageRating = "Montri la rangpoentojn de `GomokuBot ELO`."

    override val commandUsageLang =
        "Ŝanĝi la lingvon uzatan en ĉi tiu servilo. Ekz.) `/lang` `EPO`"
    override val commandUsageStyle =
        "Ŝanĝi la stilon de la Gomoku-tabulo uzatan en ĉi tiu servilo. Ekz.) `/style` `A`"

    override val commandUsageStartEngine = "Komenci novan partion kontraŭ GomokuBot."
    override val commandUsageStartPvp =
        "Sendi ludinviton al la menciita uzanto. Ekz.) `/start` `@user`"
    override val commandUsageResign = "Rezigni la nunan partion."

    override val commandUsageBoard = "Montri la nunan partion en nova mesaĝo."

    override val replayCommand = "reludo"
    override val replayCommandDescription = "Reludi lastatempe luditajn partiojn."

    override val rankCommand = "ranglisto"
    override val rankCommandDescription = "Montri la rangliston de la 1-a ĝis la 10-a loko."
    override val rankCommandSubGlobal = "ĝenerala"
    override val rankCommandSubGlobalDescription = "Montri la ĝeneralan rangliston de GomokuBot."
    override val rankCommandSubServer = "servilo"
    override val rankCommandSubServerDescription = "Montri la rangliston de ĉi tiu servilo."
    override val rankCommandSubUser = "uzanto"
    override val rankCommandSubUserDescription = "Montri la rangliston de la kontraŭuloj de uzanto."
    override val rankCommandOptionPlayer = "ludanto"
    override val rankCommandOptionPlayerDescription = "Elekti ludanton por vidi la rangliston de ties kontraŭuloj."

    override val rankErrorNotFound = "Neniu registro de la uzanto troviĝis. Bonvolu elekti uzanton, kiu ludis kontraŭ alia ludanto per GomokuBot."

    override val rankEmbedTitle = "GomokuBot / Ranglisto"
    override val rankEmbedDescription = "Ranglisto de la 1-a ĝis la 10-a loko."
    override val rankEmbedWin = "Venkoj"
    override val rankEmbedLose = "Malvenkoj"
    override val rankEmbedDraw = "Egalvenkoj"

    override val ratingCommand = "rangpoentoj"
    override val ratingCommandDescription = "Montri rangpoentojn."
    override val ratingCommandOptionUser = "uzanto"
    override val ratingCommandOptionUserDescription = "Elekti uzanton por vidi ties rangpoentojn."

    override val ratingNoRecord = "Neniu registro troviĝis."

    override val languageCommand = "lingvo"
    override val languageCommandDescription = "Ŝanĝi la lingvon uzatan en ĉi tiu servilo."
    override val languageCommandOptionCode = "lingvo"
    override val languageCommandOptionCodeDescription = "Elekti lingvokodon."

    override val languageUpdated = "La lingvo estas ŝanĝita al Esperanto!"

    override val styleEmbedTitle = "GomokuBot / Stilo"
    override val styleEmbedDescription =
        "La defaŭlta stilo de la Gomoku-tabulo (`Style A`) uzata en ĉi tiu servilo eble ne montriĝas ĝuste. " +
                "Elektu unu el la kvar stiloj laŭ via plaĉo."
    override fun styleEmbedSuggestion(styleName: String) = "Enigu `/style` $styleName por uzi ĉi tiun stilon."

    override val styleErrorNotfound =
        "La stilkodo estas malĝusta. Bonvolu uzi la formaton `/style` `stilkodo`."

    override fun styleUpdated(styleName: String) =
        "La stilo estas ŝanĝita al `$styleName`!"

    override fun settingApplied(kind: String, choice: String) = "La agordo $kind estas ŝanĝita al $choice."

    override val style = "Stilo"

    override val styleSelectImage = "Bildo"
    override val styleSelectImageDescription =
        "Montri kiel bildon. Povas esti prokrasto laŭ la stato de la servilo de la platformo."

    override val styleSelectText = "Teksto"
    override val styleSelectTextDescription = "Montri kiel tekston kun egallarĝaj signoj. La plej rapida."

    override val styleSelectDottedText = "Punktita teksto"
    override val styleSelectDottedTextDescription = "Same kiel teksto, sed kun punktoj anstataŭ spacoj."

    override val focus = "Fokuso"

    override val focusEmbedTitle = "GomokuBot / Fokuso"
    override val focusEmbedDescription =
        "GomokuBot uzas malgrandan butonan tabulon por intuicia enigo. Elektu kiel GomokuBot enfokusigu la tabulon."

    override val focusSelectIntelligence = "Inteligenta"
    override val focusSelectIntelligenceDescription =
        "La analizilo de GomokuBot enfokusigos la plej taŭgajn lokojn."

    override val focusSelectCenter = "Centro"
    override val focusSelectCenterDescription =
        "Ĉiam enfokusigi la lastan meton."

    override val hint = "Konsilo"

    override val hintEmbedTitle = "GomokuBot / Konsilo"
    override val hintEmbedDescription =
        "En Gomoku iuj gravaj metoj decidas venkon aŭ malvenkon. Elektu kiel GomokuBot emfazu gravajn metojn."

    override val hintSelectFive = "Kvinopo"
    override val hintSelectFiveDescription = "Emfazi meton, kiu formas kvin ŝtonojn en vico."

    override val hintSelectOff = "Malŝaltita"
    override val hintSelectOffDescription = "Emfazi neniun meton."

    override val mark = "Markado"

    override val markEmbedTitle = "GomokuBot / Markado"
    override val markEmbedDescription =
        "Ne estas facile memori la lastan meton inter multaj ŝtonoj. Elektu kiel GomokuBot montru la lastajn metojn."

    override val markSelectLast = "Lasta meto"
    override val markSelectLastDescription =
        "Desegni malgrandan punkton sur la lasta meto de la kontraŭulo."

    override val markSelectRecent = "Lastaj metoj"
    override val markSelectRecentDescription =
        "Desegni malgrandan punkton sur la lasta meto de la kontraŭulo kaj maldikan krucon sur via lasta meto."

    override val markSelectSequence = "Sinsekvo"
    override val markSelectSequenceDescription =
        "Numeri ĉiujn ŝtonojn laŭ la ordo de ilia metado."

    override val archive = "Arkivo"

    override val archiveEmbedTitle = "GomokuBot / Arkivo"
    override val archiveEmbedDescription =
        "GomokuBot arkivas la rezultojn de la belaj partioj de ludantoj en sia oficiala kanalo. " +
                "La privateco de ludantoj estas prioritato. Elektu kiel arkivi la rezultojn de viaj partioj."

    override val archiveSelectByAnonymous = "Anonime"
    override val archiveSelectByAnonymousDescription =
        "Kunhavigi la rezultojn de viaj partioj anonime."

    override val archiveSelectWithProfile = "Kun profilo"
    override val archiveSelectWithProfileDescription =
        "Kunhavigi la rezultojn de viaj partioj kun via profilbildo kaj nomo."

    override val archiveSelectPrivacy = "Private"
    override val archiveSelectPrivacyDescription =
        "Kunhavigi la rezultojn de viaj partioj kun neniu."

    override val sessionNotFound: String =
        "Neniu partio estas en progreso. Komencu novan partion per la komando `/start`."

    override val startCommand = "komenci"
    override val startCommandDescription = "Komenci novan partion."
    override val startCommandOptionOpponent = "kontraŭulo"
    override val startCommandOptionOpponentDescription = "Elekti la uzanton kun kiu komenci partion."
    override val startCommandOptionRule = "regulo"
    override val startCommandOptionRuleDescription = "Elekti la regulojn por la nova partio."

    override val startErrorSessionAlready =
        "Jam estas partio en progreso. Bonvolu unue fini vian nunan partion."
    override fun startErrorOpponentSessionAlready(opponent: String) =
        "$opponent jam ludas alian partion. Bonvolu atendi ĝis la partio de $opponent finiĝos."
    override fun startErrorRequestAlreadySent(opponent: String) =
        "Ludinvito sendita al $opponent ankoraŭ atendas respondon. Bonvolu atendi la respondon de $opponent."
    override fun startErrorRequestAlready(opponent: String) =
        "Vi ankoraŭ ne respondis al la ludinvito de $opponent. Bonvolu unue respondi al la ludinvito de $opponent."
    override fun startErrorOpponentRequestAlready(opponent: String) =
        "$opponent ankoraŭ ne respondis al alia ludinvito. Bonvolu atendi ĝis $opponent respondos al tiu ludinvito."

    override val setCommandDescription = "Meti ŝtonon."
    override val setCommandOptionPosition = "pozicio"
    override val setCommandOptionPositionDescription = "Koordinato de a1 ĝis o15."

    override val setErrorIllegalArgument =
        "La formato de la komando estas malĝusta. Bonvolu uzi la formaton `/s` `pozicio`."

    override fun setErrorExist(move: String) =
        "Jam estas ŝtono ĉe $move. Bonvolu elekti alian lokon."

    override fun setErrorForbidden(move: String, forbiddenKind: String) =
        "$move estas malpermesita meto de tipo $forbiddenKind. Bonvolu elekti alian lokon."

    override val resignCommand = "rezigni"
    override val resignCommandDescription = "Rezigni la nunan partion."

    override val undoCommand = "malfari"
    override val undoCommandDescription = "Peti malfaron de la lasta meto."
    override val undoErrorOpening = "Ne eblas malfari meton dum la malfermo."
    override val undoErrorNoMoves = "Ankoraŭ estas neniu meto por malfari."
    override val undoErrorLimit = "Vi jam uzis ĉiujn 5 malfarojn en ĉi tiu partio."
    override fun undoCompleted(remainingUndos: Int) = "La meto estas malfarita. Restantaj malfaroj: $remainingUndos."
    override val undoPvpCompleted = "La lasta meto estas malfarita."
    override val undoRequestEmbedTitle = "Ĉu malfari unu meton?"
    override fun undoRequestEmbedDescription(requester: String, opponent: String) =
        "$requester petis al $opponent malfari meton. Bonvolu respondi per la subaj butonoj. La sekva meto nuligas ĉi tiun peton."
    override fun undoRequestRejected(requester: String, opponent: String) =
        "$opponent rifuzis la peton de $requester malfari meton."
    override fun undoRequestExpired(requester: String, opponent: String) =
        "La peto de $requester al $opponent malfari meton eksvalidiĝis."

    override val boardCommand = "tabulo"
    override val boardCommandDescription = "Montri la nunan partion en nova mesaĝo."

    override val requestEmbedTitle = "Ĉu vi volas ludi Gomoku?"
    override fun requestEmbedDescription(requester: String, opponent: String) =
        "$requester sendis ludinviton al $opponent. Bonvolu respondi premante butonon."
    override val requestEmbedButtonAccept = "Akcepti"
    override val requestEmbedButtonReject = "Rifuzi"

    override fun requestRejected(requester: String, opponent: String) =
        "$opponent rifuzis la ludinviton de $requester."

    override fun requestExpired(requester: String, opponent: String) =
        "La ludinvito de $requester al $opponent eksvalidiĝis. Se vi ankoraŭ volas ludi kontraŭ $opponent, bonvolu sendi novan inviton."

    override val requestExpiredNewRequest =
        "Reinviti"

    override fun beginPvp(players: ColorContainer<String>) =
        "La partio de ${players.black} kontraŭ ${players.white} komenciĝis. ${players.black} ludas nigre. Bonvolu fari la unuan meton."

    override fun beginOpening(players: ColorContainer<String>) =
        "La Renju-malfermo de ${players.black} kontraŭ ${players.white} komenciĝis. ${players.black} ludas nigre. ${players.white} devas decidi ĉu interŝanĝi kolorojn aŭ plu ludi blanke."

    override fun beginEngineBlack(player: String, gomokubot: String) =
        "La partio de $player kontraŭ $gomokubot komenciĝis. $player ludas blanke. GomokuBot metis ŝtonon ĉe `h8`. Bonvolu fari la sekvan meton."

    override fun beginEngineWhite(player: String, gomokubot: String) =
        "La partio de $player kontraŭ $gomokubot komenciĝis. $player ludas nigre. Bonvolu fari la unuan meton."

    override val gameStartBlack = "Nigra"
    override val gameStartWhite = "Blanka"
    override val gameStartRule = "Regulo"

    override fun processNextEngine(lastMove: String) =
        "Bonvolu fari la sekvan meton. GomokuBot metis ŝtonon ĉe $lastMove."

    override fun processNextPvp(opponent: String, lastMove: String) =
        "Bonvolu fari la sekvan meton. $opponent metis ŝtonon ĉe $lastMove."

    override fun processNextOpening(lastMove: String) =
        "Ŝtono estas metita ĉe $lastMove. Bonvolu sekvi la sekvan paŝon de la malfermo."

    override fun processErrorOrder(player: String) =
        "Nun estas la vico de $player. Bonvolu atendi ĝis $player faros la sekvan meton."

    override fun gameResultFiveInRow(winner: String, loser: String) =
        "$winner formis kvin ŝtonojn en vico kaj venkis kontraŭ $loser."

    override fun gameResultResign(winner: String, loser: String) =
        "$winner venkis pro la rezigno de $loser."

    override val gameResultDraw =
        "La partio finiĝis per egalvenko, ĉar ne plu restis lokoj por meti ŝtonon."

    override fun gameResultTimeout(winner: String, loser: String) =
        "$winner venkis, ĉar $loser ne faris la sekvan meton ĝustatempe."

    override val gameResultEngineRating = "Rangpoentoj"

    override val gameResultEngineRatingChange = "Ŝanĝo de rangpoentoj"

    override val boardInProgress = "En progreso"
    override val boardInOpening = "En malfermo"
    override val boardFinished = "Finita"

    override val boardMoves = "Metoj"
    override val boardLastMove = "Lasta meto"

    override val boardResult = "Rezulto"

    override fun boardWinDescription(winner: String) = "$winner venkis"
    override val boardTieDescription = "Egalvenko"

    override val boardCommandGuide =
        ":mag: Premu butonon aŭ uzu la komandon `/s` `pozicio` por fari la sekvan meton."
    override val boardUndoGuide =
        "$UNICODE_INFORMATION Uzu `/${this.undoCommand}` por peti malfaron de meto."
    override val boardUndoInitialGuide get() =
        "${this.boardUndoGuide} Vi povas uzi ĝin 5 fojojn en ĉiu partio."
    override fun boardUndoRemainingGuide(remainingUndos: Int) =
        "${this.boardUndoGuide} Vi povas uzi ĝin ankoraŭ $remainingUndos fojojn en ĉi tiu partio."
    override val boardResignGuide =
        "$UNICODE_WHITE_FLAG Uzu `/${this.resignCommand}` por rezigni."
    override val boardSwapGuide =
        ":arrows_counterclockwise: Premu butonon por elekti ĉu interŝanĝi la nigran kaj blankan kolorojn."
    override fun boardStatefulSwapGuide(offerCount: Int) =
        ":arrows_counterclockwise: Premu butonon por elekti ĉu interŝanĝi la nigran kaj blankan kolorojn. La nigra ludanto devas proponi `$offerCount` kandidatojn por la 5-a meto."
    override val boardBranchGuide =
        ":paperclips: Premu butonon por elekti ĉu uzi la eblon interŝanĝi kolorojn aŭ proponi al la kontraŭulo 10 kandidatojn por la 5-a meto."
    override val boardDeclareGuide =
        ":paperclips: Uzu la elektmenuon por elekti la nombron de kandidatoj por la 5-a meto."
    override val boardSelectGuide =
        ":dart: Premu butonon aŭ uzu la komandon `/s` `pozicio` por elekti la 5-an meton."
    override fun boardOfferGuide(remainingMoves: Int) =
        ":question: Premu butonon aŭ uzu la komandon `/s` `pozicio` por elekti `$remainingMoves` kandidatojn por la 5-a meto."

    override val replayEmbedWin = "Venko"
    override val replayEmbedLose = "Malvenko"
    override val replayEmbedDraw = "Egalvenko"
    override fun replayEmbedMatchInfo(totalMoves: Int) = "Entute $totalMoves metoj."
    override val replayEmbedUnableToReplayDescription = "Ĉi tiu partio estas malplena. Ne eblas reludi ĝin. Bonvolu elekti alian partion."

    override fun announceWrittenOn(date: String) = "Skribita je $date."

    override val somethingWrongEmbedTitle = "Io misfunkciis"

    override fun permissionNotGrantedEmbedDescription(channelName: String) =
        "GomokuBot ne havas permeson sendi mesaĝojn al $channelName! Bonvolu kontroli la agordojn de roloj kaj permesoj."

    override val permissionNotGrantedEmbedFooter = "Ĉi tiu mesaĝo estos forigita post unu minuto."

    override val notYetImplementedEmbedDescription = "Ĉi tiu funkcio ankoraŭ ne estas realigita."

    override val notYetImplementedEmbedFooter =
        "Eksciu pri ĝisdatigoj de GomokuBot en la subtenkanalo (https://discord.gg/vq8pkfF)."

    override val exploreAboutRenju = "Ĉu vi ne scias, kio estas Renju? Premu $UNICODE_RIGHT por lerni pri Renju."
}
