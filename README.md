# FIT2099 Assignment (Semester 1, 2025)

```
`7MM"""YMM  `7MMF'      `7MM"""Yb. `7MM"""YMM  `7MN.   `7MF'    MMP""MM""YMM `7MMF'  `7MMF'`7MMF'`7MN.   `7MF' .g8"""bgd  
  MM    `7    MM          MM    `Yb. MM    `7    MMN.    M      P'   MM   `7   MM      MM    MM    MMN.    M .dP'     `M  
  MM   d      MM          MM     `Mb MM   d      M YMb   M           MM        MM      MM    MM    M YMb   M dM'       `  
  MMmmMM      MM          MM      MM MMmmMM      M  `MN. M           MM        MMmmmmmmMM    MM    M  `MN. M MM           
  MM   Y  ,   MM      ,   MM     ,MP MM   Y  ,   M   `MM.M           MM        MM      MM    MM    M   `MM.M MM.    `7MMF'
  MM     ,M   MM     ,M   MM    ,dP' MM     ,M   M     YMM           MM        MM      MM    MM    M     YMM `Mb.     MM  
.JMMmmmmMMM .JMMmmmmMMM .JMMmmmdP' .JMMmmmmMMM .JML.    YM         .JMML.    .JMML.  .JMML..JMML..JML.    YM   `"bmmmdPY  
```

CONTRIBUTIONS LOG (A2):
https://docs.google.com/spreadsheets/d/1UOikAYQ3pEr28ol-rW8eSP5oKR5BI__7ismVFWIW9x4/edit?gid=0#gid=0 

REQ3: Using 4. Realistic farming system. For instance, plants need to be watered, grounds can be shovelled, etc. as our inspiration.
* The player will be able to break certain grounds. 
* They will be able to gain items after breaking the grounds and certain effects will be applied to the player after. 
* This will involve a BreakAction (class extending Action) which breaks a Breakable (interface) which will have certain grounds that implement the interface.
  *  This ensures we follow the required template.
* The effects could include damaging/healing and certain special effects like going berserk
* The materials gained could include raw materials like stone, iron and wood.

REQ4: Using 1. A really cool idea that we'd love to see is the use of an API (not limited to LLM API). For example: A new merchant that sells items according to the actual market price, which can be obtained via an API as  our inspiration. 
* The main idea is that we want to be able to use the raw materials to craft into weapons (or other items in the future) which can then be sold for a higher price (we like money)
* So first we need to introduce the crafting aspect:
  * This involves using a CraftingTable (ground) which will have certain CraftActions (action) in its allowable action depending on if the Player has the required materials to craft it
  * These recipes are defined in the things that implement the Craftable interface and we can add a WeaponItem item into the players inventory.
* For the selling aspect:
  * There will be a sellable interface for which anything that can be sold will implement, this will have a sell method where specific items can use an API call to fetch a price for the item.
  * Selling will then reward the player with this amount of money.